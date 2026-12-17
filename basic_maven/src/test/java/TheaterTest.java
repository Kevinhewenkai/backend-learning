import com.example.Theater;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TheaterTest {
    private Theater theater;

    @BeforeEach
    void setup() {
        theater = new Theater("A1,A2");
    }

    @Test
    void bookFreeSeatShouldSuccuss() {
        Assertions.assertThatNoException().isThrownBy(() -> theater.bookSeat("A1") );
    }
}
