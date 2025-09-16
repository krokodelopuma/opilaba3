package controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.example.web4_ee.controllers.PointController;
import org.example.web4_ee.services.PointService;
import org.example.web4_ee.utils.Point;
import org.example.web4_ee.utils.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import jakarta.ws.rs.core.Response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PointControllerTest {

    @Mock
    private PointService pointService;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpSession session;

    @InjectMocks
    private PointController pointController;

    @BeforeEach
    void setUp() {
        when(request.getSession(false)).thenReturn(session);

    }

    @Test
    void addPointUnauthorized() {
        when(request.getSession(false)).thenReturn(null);

        Response response = pointController.addPoint(null, request);
        assertEquals(Response.Status.UNAUTHORIZED.getStatusCode(), response.getStatus());
    }

    @Test
    void addPointSuccess() {
        User user = new User();
        Point point = new Point();

        when(request.getSession(false)).thenReturn(session);
        when(session.getAttribute("currentUser")).thenReturn(user);
        when(pointService.savePoint(any())).thenReturn(point);

        Response response = pointController.addPoint(point, request);

        assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        verify(pointService).savePoint(point);
    }
}
