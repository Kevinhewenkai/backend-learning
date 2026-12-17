import com.example.Book;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

public class BookRecordTest {
    private Book book;

    @BeforeEach
    void setup() {
        this.book = new Book(11, 12, "book1", "author1");
    }

    @Test
    void NewBookWithTheSameValueSuccess() {
        Book newBook = new Book(11, 12, "book1", "author1");
        Assertions.assertThat(book).isEqualTo(newBook);
    }

    @Test
    void BookRecordCanBeUsedAsKey() {
        Map<Book,Integer> map = new HashMap<>();
        map.put(book, 1);
        Book newBook = new Book(11, 12, "book1", "author1");
        map.put(newBook, 2);

        Assertions.assertThat(map.get(book)).isEqualTo(2);
    }
}
