package dto;

import jdk.jfr.Name;
import org.example.web4_ee.dto.PointDTO;
import org.example.web4_ee.utils.Point;
import org.example.web4_ee.utils.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class PointDTOTest {

    @Mock
    private Point mockPoint;

    @Mock
    private User mockUser;

    @Test
    @DisplayName("Test valid point")
    void testConstructorWithValidPoint() {
        when(mockPoint.getId()).thenReturn(1L);
        when(mockPoint.getX()).thenReturn(1.5);
        when(mockPoint.getY()).thenReturn(2.5);
        when(mockPoint.getR()).thenReturn(3.0);
        when(mockPoint.isHit()).thenReturn(true);
        when(mockPoint.getAuthor()).thenReturn(mockUser);
        when(mockUser.getUsername()).thenReturn("testUser");

        PointDTO pointDTO = new PointDTO(mockPoint);

        assertAll(
                () -> assertEquals(1L, pointDTO.getId()),
                () -> assertEquals(1.5, pointDTO.getX()),
                () -> assertEquals(2.5, pointDTO.getY()),
                () -> assertEquals(3.0, pointDTO.getR()),
                () -> assertTrue(pointDTO.getHit()),
                () -> assertEquals("testUser", pointDTO.getAuthorUsername())
        );
    }

    @Test
    void testGettersAndSetters() {
        when(mockPoint.getId()).thenReturn(1L);
        when(mockPoint.getX()).thenReturn(1.5);
        when(mockPoint.getY()).thenReturn(2.5);
        when(mockPoint.getR()).thenReturn(3.0);
        when(mockPoint.isHit()).thenReturn(true);
        when(mockPoint.getAuthor()).thenReturn(mockUser);
        when(mockUser.getUsername()).thenReturn("testUser");
        PointDTO pointDTO = new PointDTO(mockPoint);

        pointDTO.setId(2L);
        pointDTO.setX(4.5);
        pointDTO.setY(5.5);
        pointDTO.setR(6.0);
        pointDTO.setHit(false);
        pointDTO.setAuthorUsername("anotherUser");

        assertAll(
                () -> assertEquals(2L, pointDTO.getId()),
                () -> assertEquals(4.5, pointDTO.getX()),
                () -> assertEquals(5.5, pointDTO.getY()),
                () -> assertEquals(6.0, pointDTO.getR()),
                () -> assertFalse(pointDTO.getHit()),
                () -> assertEquals("anotherUser", pointDTO.getAuthorUsername())
        );
    }


    @Test
    void testConstructorWithEdgeCaseValues() {
        when(mockPoint.getId()).thenReturn(Long.MAX_VALUE);
        when(mockPoint.getX()).thenReturn(Double.MAX_VALUE);
        when(mockPoint.getY()).thenReturn(Double.MIN_VALUE);
        when(mockPoint.getR()).thenReturn(0.0);
        when(mockPoint.isHit()).thenReturn(false);
        when(mockPoint.getAuthor()).thenReturn(mockUser);
        when(mockUser.getUsername()).thenReturn("");

        PointDTO pointDTO = new PointDTO(mockPoint);

        assertAll(
                () -> assertEquals(Long.MAX_VALUE, pointDTO.getId()),
                () -> assertEquals(Double.MAX_VALUE, pointDTO.getX()),
                () -> assertEquals(Double.MIN_VALUE, pointDTO.getY()),
                () -> assertEquals(0.0, pointDTO.getR()),
                () -> assertFalse(pointDTO.getHit()),
                () -> assertEquals("", pointDTO.getAuthorUsername())
        );
    }
}