package utils;

import org.example.web4_ee.utils.Point;
import org.example.web4_ee.utils.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class UserTest {

    @Test
    void testDefaultConstructor() {
        User user = new User();

        assertAll(
                () -> assertNull(user.getId()),
                () -> assertNull(user.getUsername()),
                () -> assertNull(user.getPasswordHash()),
                () -> assertFalse(user.isSession()),
                () -> assertNull(user.getPoints())
        );
    }

    @Test
    void testParameterizedConstructor() {
        String username = "testUser";
        String passwordHash = "hashedPassword";

        User user = new User(username, passwordHash);

        assertAll(
                () -> assertEquals(username, user.getUsername()),
                () -> assertEquals(passwordHash, user.getPasswordHash()),
                () -> assertFalse(user.isSession())
        );
    }

    @Test
    void testSettersAndGetters() {
        User user = new User();
        Long id = 1L;
        String username = "testUser";
        String passwordHash = "hashedPassword";
        boolean session = true;
        Set<Point> points = new HashSet<>();
        points.add(new Point());

        user.setId(id);
        user.setUsername(username);
        user.setPasswordHash(passwordHash);
        user.setSession(session);
        user.setPoints(points);

        assertAll(
                () -> assertEquals(id, user.getId()),
                () -> assertEquals(username, user.getUsername()),
                () -> assertEquals(passwordHash, user.getPasswordHash()),
                () -> assertEquals(session, user.isSession()),
                () -> assertEquals(1, user.getPoints().size())
        );
    }

    @Test
    void testPointsAssociation() {
        User user = new User();
        Point point = new Point();
        point.setAuthor(user);
        Set<Point> points = new HashSet<>();
        points.add(point);

        user.setPoints(points);

        assertAll(
                () -> assertEquals(1, user.getPoints().size()),
                () -> assertEquals(user, point.getAuthor()),
                () -> assertTrue(user.getPoints().contains(point))
        );
    }

    @Test
    void testSessionStateChange() {
        User user = new User();

        user.setSession(true);
        assertTrue(user.isSession());

        user.setSession(false);
        assertFalse(user.isSession());
    }
}