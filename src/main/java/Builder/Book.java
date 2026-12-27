package Builder;

public record Book(String author, int publishYear, int pageNum, boolean inStock) {

    public Book(BookBuilder bookBuilder) {
        this(bookBuilder.author, bookBuilder.publishYear, bookBuilder.pageNum, bookBuilder.inStock);
    }

    public static class BookBuilder {
        private String author;
        private int publishYear;
        private int pageNum;
        private boolean inStock;

        public BookBuilder author(String author) {
            this.author = author;
            return this;
        }
        public BookBuilder publishYear(int publishYear) {
            this.publishYear = publishYear;
            return this;
        }
        public BookBuilder pageNum(int pageNum) {
            this.pageNum = pageNum;
            return this;
        }
        public BookBuilder inStock(boolean inStock) {
            this.inStock = inStock;
            return this;
        }

        public Book build() {
            return new Book(this);
        }
    }
}
