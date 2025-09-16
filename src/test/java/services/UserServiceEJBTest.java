package services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.example.web4_ee.services.UserServiceEJB;
import org.example.web4_ee.utils.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceEJBTest {

    @Mock
    private EntityManager entityManager;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @Mock
    private TypedQuery<User> query;

    @InjectMocks
    private UserServiceEJB userService;

    @Test
    void testRegisterUserSuccess() {
        String username = "testUser";
        String password = "testPass";
        String hashedPassword = "hashedTestPass";

        when(entityManager.createQuery(anyString(), eq(User.class))).thenReturn(query);
        when(query.getResultList()).thenReturn(Collections.emptyList());
        when(passwordEncoder.encode(password)).thenReturn(hashedPassword);

        User result = userService.registerUser(username, password);

        assertAll(
                () -> assertNotNull(result),
                () -> assertEquals(username, result.getUsername()),
                () -> assertEquals(hashedPassword, result.getPasswordHash()),
                () -> verify(entityManager).persist(any(User.class))
        );
    }

    @Test
    void testRegisterUserAlreadyExists() {
        String username = "existingUser";
        User existingUser = new User(username, "hash");

        when(entityManager.createQuery(anyString(), eq(User.class))).thenReturn(query);
        when(query.getResultList()).thenReturn(List.of(existingUser));

        assertThrows(IllegalArgumentException.class,
                () -> userService.registerUser(username, "anyPassword"),
                "Пользователь с таким именем уже существует");
    }

    @Test
    void testRegisterUserEmptyUsername() {
        assertThrows(NullPointerException.class,
                () -> userService.registerUser("", "password"),
                "Имя пользователя не может быть null или пустым");
    }

    @Test
    void testRegisterUserNullPassword() {
        assertThrows(NullPointerException.class,
                () -> userService.registerUser("username", null),
                "Пароль не может быть null или пустым");
    }

    @Test
    void testAuthenticateUserSuccess() {
        String username = "validUser";
        String password = "correctPass";
        String hashedPassword = "hashedPass";
        User user = new User(username, hashedPassword);

        when(entityManager.createQuery(anyString(), eq(User.class))).thenReturn(query);
        when(query.getResultList()).thenReturn(List.of(user));
        when(passwordEncoder.matches(password, hashedPassword)).thenReturn(true);

        User result = userService.authenticateUser(username, password);

        assertEquals(user, result);
    }

    @Test
    void testAuthenticateUserNotFound() {
        when(entityManager.createQuery(anyString(), eq(User.class))).thenReturn(query);
        when(query.getResultList()).thenReturn(Collections.emptyList());

        User result = userService.authenticateUser("unknown", "any");

        assertNull(result);
    }

    @Test
    void testAuthenticateUserWrongPassword() {
        String username = "validUser";
        User user = new User(username, "hashedPass");

        when(entityManager.createQuery(anyString(), eq(User.class))).thenReturn(query);
        when(query.getResultList()).thenReturn(List.of(user));
        when(passwordEncoder.matches("wrongPass", user.getPasswordHash())).thenReturn(false);

        User result = userService.authenticateUser(username, "wrongPass");

        assertNull(result);
    }

    @Test
    void testSetSession() {
        User user = new User("testUser", "hash");

        userService.setSession(user, true);

        verify(entityManager).merge(user);
        assertTrue(user.isSession());
    }
}
