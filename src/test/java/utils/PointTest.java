package utils;

import org.example.web4_ee.utils.Point;
import org.example.web4_ee.utils.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PointTest {

    @Test
    void testDefaultConstructor() {
        Point point = new Point();

        assertAll(
                () -> assertNull(point.getId()),
                () -> assertNull(point.getAuthor()),
                () -> assertEquals(0.0, point.getX()),
                () -> assertEquals(0.0, point.getY()),
                () -> assertEquals(0.0, point.getR()),
                () -> assertFalse(point.isHit())
        );
    }

    @Test
    void testParameterizedConstructor() {
        User author = new User("testUser", "password");
        double x = 1.5;
        double y = 2.5;
        boolean hit = true;

        Point point = new Point(author, x, y, hit);

        assertAll(
                () -> assertEquals(author, point.getAuthor()),
                () -> assertEquals(x, point.getX()),
                () -> assertEquals(y, point.getY()),
                () -> assertTrue(point.isHit())
        );
    }

    @Test
    void testSettersAndGetters() {
        Point point = new Point();
        Long id = 1L;
        User author = new User("testUser", "password");
        double x = 1.0;
        double y = 2.0;
        double r = 3.0;
        boolean hit = true;

        point.setId(id);
        point.setAuthor(author);
        point.setX(x);
        point.setY(y);
        point.setR(r);
        point.setHit(hit);

        assertAll(
                () -> assertEquals(id, point.getId()),
                () -> assertEquals(author, point.getAuthor()),
                () -> assertEquals(x, point.getX()),
                () -> assertEquals(y, point.getY()),
                () -> assertEquals(r, point.getR()),
                () -> assertEquals(hit, point.isHit())
        );
    }

    @Test
    void testToString() {
        User author = new User("testUser", "password");
        author.setId(1L);
        Point point = new Point();
        point.setId(1L);
        point.setAuthor(author);
        point.setX(1.5);
        point.setY(2.5);
        point.setR(3.0);
        point.setHit(true);

        String result = point.toString();
        assertAll(
                () -> assertTrue(result.contains("x=1.5")),
                () -> assertTrue(result.contains("y=2.5")),
                () -> assertTrue(result.contains("r=3.0")),
                () -> assertTrue(result.contains("hit=true"))
        );
    }


}
