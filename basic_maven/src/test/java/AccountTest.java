import com.example.Account;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class AccountTest {
    private Account account;

    @BeforeEach
    void setup() {
        this.account = new Account(0);
    }

    @Test
    void AddValidAmountToBalanceAccumulate() {
        account.addBalance(10);
        Assertions.assertThat(account.balance).isEqualTo(10);
    }

    @Test
    void AddInValidErrorToBalanceThrowError() {
        Assertions.assertThatThrownBy(() -> account.addBalance(-10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("-10");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, - 500})
    void rejectedNonPositiveArguments(int amount) {
        Assertions.assertThatThrownBy(() -> account.addBalance(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("%d".formatted(amount));
    }
}
