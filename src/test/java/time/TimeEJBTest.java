package time;

import org.example.web4_ee.time.TimeEJB;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.text.SimpleDateFormat;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TimeEJBTest {
    @InjectMocks
    private TimeEJB timeEJB;
    @Mock
    private SimpleDateFormat sdf;

    @BeforeEach
    void setUp() {
        sdf = new SimpleDateFormat("HH:mm:ss");
    }


    @Test
    void testGetTimeNow() {

        String currentTime = timeEJB.getCurrentTime();

        assertEquals(sdf.format(new Date()), currentTime);
    }
}
