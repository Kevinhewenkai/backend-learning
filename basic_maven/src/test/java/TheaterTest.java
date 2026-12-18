import com.example.Theater;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class TheaterTest {
    private Theater theater;
    private final PrintStream originalOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
        // Redirect System.out to our custom stream
        System.setOut(new PrintStream(outputStreamCaptor, true, StandardCharsets.UTF_8));
        theater = new Theater("A1,A2");
    }

    @AfterEach
    void tearDown() {
        // Always restore System.out so other tests aren't affected
        System.setOut(originalOut);
    }

    @Test
    void throwErrorIfInputStringIsBlank() {
        Assertions.assertThatThrownBy(
                () -> new Theater(" ")
        ).isInstanceOf(RuntimeException.class)
                .hasMessage("Invalid file format");
    }


    @Test
    void printErrorLogWhenBookInvalidSeat() {
        theater.bookSeat("A4");
        Assertions.assertThat(outputStreamCaptor.toString(StandardCharsets.UTF_8))
                .isEqualToNormalizingNewlines("A4 is not valid\n");
    }

    @Test
    void printSuccessLogWhenBookValidSeat() {
        theater.bookSeat("A1");
        Assertions.assertThat(outputStreamCaptor.toString(StandardCharsets.UTF_8))
                .isEqualToNormalizingNewlines("A1 booked\n");
    }

    @Test
    void printErrorLogWhenBookBookedSeat() {
        theater.bookSeat("A1");
        theater.bookSeat("A1");
        Assertions.assertThat(outputStreamCaptor.toString(StandardCharsets.UTF_8))
                .contains("A1 has been booked\n");
    }

    @Test
    void printErrorWhenCancelInvalidSeat() {
        theater.cancelBooking("A3");
        Assertions.assertThat(outputStreamCaptor.toString(StandardCharsets.UTF_8))
                .isEqualToNormalizingNewlines("A3 is not valid\n");
    }

    @Test
    void printErrorWhenCancelFreeSeat() {
        theater.cancelBooking("A1");
        Assertions.assertThat(outputStreamCaptor.toString(StandardCharsets.UTF_8))
                .isEqualToNormalizingNewlines("A1 is already free\n");
    }

    @Test
    void printSuccessLogWhenCancelSeat() {
        theater.bookSeat("A1");
        theater.cancelBooking("A1");
        Assertions.assertThat(outputStreamCaptor.toString(StandardCharsets.UTF_8))
                .contains("A1 Cancelled\n");
    }

    @Test
    void printSuccessReport() {
        theater.bookSeat("A1");
        theater.report();
        Assertions.assertThat(outputStreamCaptor.toString(StandardCharsets.UTF_8))
                .contains("Row A: 1 out of 2 sold\n")
                .contains("Total: 1 of 2 sold")
                .contains("50%")
        ;
    }
}
