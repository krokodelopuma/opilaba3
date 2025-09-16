package services;


import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.example.web4_ee.services.PointService;
import org.example.web4_ee.utils.Point;
import org.example.web4_ee.utils.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class PointServiceTest {

    @Mock
    private EntityManager entityManager;

    @InjectMocks
    private PointService pointService;

    @Test
    void testGetPointsByUserWithValidUser() {
        User user = new User();
        user.setUsername("testUser");

        Point point1 = new Point();
        Point point2 = new Point();
        List<Point> expectedPoints = List.of(point1, point2);

        TypedQuery<Point> query = mock(TypedQuery.class);
        when(entityManager.createQuery(anyString(), eq(Point.class))).thenReturn(query);
        when(query.setParameter("user", user)).thenReturn(query);
        when(query.getResultList()).thenReturn(expectedPoints);

        List<Point> result = pointService.getPointsByUser(user);

        assertAll(
                () -> assertEquals(2, result.size()),
                () -> assertEquals(expectedPoints, result)
        );
    }

    @Test
    void testGetPointsByUserWithNullUser() {

        assertThrows(IllegalArgumentException.class,
                () -> pointService.getPointsByUser(null));
    }

    @Test
    void testSavePointWithValidData() {
        User user = new User();
        user.setUsername("validUser");

        Point point = new Point();
        point.setX(1);
        point.setY(1);
        point.setR(2);
        point.setAuthor(user);


        Point result = pointService.savePoint(point);

        assertAll(
                () -> assertNotNull(result),
                () -> verify(entityManager).persist(point)
        );
    }

    @Test
    void testSavePointWithNullPoint() {
        assertThrows(IllegalArgumentException.class,
                () -> pointService.savePoint(null));
    }

    @Test
    void testSavePointWithNullAuthor() {
        Point point = new Point();
        point.setX(1);
        point.setY(1);
        point.setR(2);

        assertThrows(IllegalArgumentException.class,
                () -> pointService.savePoint(point));
    }

    @Test
    void testSavePointWithInvalidCoordinates() {
        User user = new User();
        user.setUsername("testUser");

        Point point = new Point();
        point.setX(10);
        point.setY(10);
        point.setR(1);
        point.setAuthor(user);

        assertThrows(IllegalArgumentException.class,
                () -> pointService.savePoint(point));
    }
}