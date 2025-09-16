package controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.core.Response;
import org.example.web4_ee.controllers.AuthController;
import org.example.web4_ee.dto.UserDTO;
import org.example.web4_ee.services.UserServiceEJB;
import org.example.web4_ee.utils.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuthControllerTest {
    @InjectMocks
    private AuthController authController;
    @Mock
    private HttpServletRequest request;
    @Mock
    private UserDTO userDTO;
    @Mock
    private User user;
    @Mock
    private UserServiceEJB userService;
    @Mock
    private HttpSession session;

    @Test
    void registerValidUserTest () {
        when(userDTO.getUsername()).thenReturn("testUser");
        when(userDTO.getPassword()).thenReturn("testPassword");
        when(userService.registerUser(any(), any())).thenReturn(user);
        when(request.getSession(true)).thenReturn(session);
        Response response = authController.register(userDTO, request);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        verify(userService).registerUser(any(), any());
    }

    @Test
    void registerInvalidUserTest () {
        when(userDTO.getUsername()).thenReturn(null);
        when(userDTO.getPassword()).thenReturn(null);
        when(userService.registerUser(any(), any())).thenThrow(new IllegalArgumentException());

        Response response = authController.register(userDTO, request);

        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
    }

    @Test
    void loginValidUserTest () {
        when(userDTO.getUsername()).thenReturn("testUser");
        when(userDTO.getPassword()).thenReturn("testPassword");

        when(userService.authenticateUser(any(), any())).thenReturn(user);
        when(request.getSession(true)).thenReturn(session);

        Response response = authController.login(userDTO, request);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
    }

    @Test
    void loginInvalidUserTest () {
        when(userDTO.getUsername()).thenReturn("testUser");
        when(userDTO.getPassword()).thenReturn("wrongPassword");
        when(userService.authenticateUser(any(), any())).thenReturn(null);

        Response response = authController.login(userDTO, request);

        assertEquals(Response.Status.UNAUTHORIZED.getStatusCode(), response.getStatus());
    }

    @Test
    void logoutTest() {
        when(request.getSession(false)).thenReturn(session);

        authController.logout(request);

        verify(session).invalidate();
    }

    @Test
    void logoutNoSessionTest() {
        when(request.getSession(false)).thenReturn(null);

        Response response = authController.logout(request);

        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
    }

    @Test
    void testCheckSession() {
        when(request.getSession(any(Boolean.class))).thenReturn(session);
        when(session.getAttribute("currentUser")).thenReturn(user);

        Response response = authController.checkSession(request);
        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
    }

    @Test
    void testCheckSessionNoUser() {
        when(request.getSession(any(Boolean.class))).thenReturn(session);
        when(session.getAttribute("currentUser")).thenReturn(null);
        Response response = authController.checkSession(request);
        assertEquals(Response.Status.UNAUTHORIZED.getStatusCode(), response.getStatus());
    }
}
