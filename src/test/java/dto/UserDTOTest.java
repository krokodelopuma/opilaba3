package dto;

import org.example.web4_ee.dto.UserDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class UserDTOTest {
    @Mock
    private UserDTO userDTO;

    @Test
    void testSetterAndGetterWithValidPoint() {
        UserDTO userDTO = new UserDTO();
        userDTO.setUsername("testUser");
        userDTO.setPassword("testPassword");
        assertAll(
                () -> assertEquals("testUser", userDTO.getUsername()),
                () -> assertEquals("testPassword", userDTO.getPassword())
        );
    }

    @Test
    void testToString() {
        UserDTO userDTO = new UserDTO();
        userDTO.setUsername("testUser");
        userDTO.setPassword("testPassword");
        String expectedString = "UserDTO{username='testUser', password='testPassword'}";
        assertEquals(expectedString, userDTO.toString());
    }
}