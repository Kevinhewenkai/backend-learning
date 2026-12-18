import com.example.Seat;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SeatTest {
    private Seat seat;

    @BeforeEach
    void setup() {
        this.seat = new Seat('A', 1);
    }

    @Test
    void cannotCreateASeatIfRowIsInvalid() {
        Assertions.assertThatThrownBy(
                () -> {
                    new Seat('2', 2);
                }
        );
    }

    @Test
    void cannotCreateASeatIfNumberIsInvalid() {
        Assertions.assertThatThrownBy(
                () -> {
                    new Seat('A', -2);
                }
        );
    }

    @Test
    void uppercaseSeatRowWhenCreate() {
        Seat seat1 = Seat.parse("a1");
        Assertions.assertThat(seat1.row()).isEqualTo('A');
    }

    @Test
    void returnFullNameWhenRowIsValid() {
        Assertions.assertThat(seat.toString()).isEqualTo("A1");
    }

}
