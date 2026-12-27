package Builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BuilderTest {

    @Test
    public void buildTest() {
        Book book = new Book("J. R. R. Tolkien", 1937, 310, true);
        Book buildedBook = new Book.BookBuilder()
                .author("J. R. R. Tolkien")
                .publishYear(1937)
                .pageNum(310)
                .inStock(true)
                .build();

        assertEquals(book, buildedBook);
    }
}
