public class LibraryManagementSystem {

    static class Book {
        private String isbn;
        private String title;
        private Library library;

        public Book(String isbn, String title) {
            this.isbn = isbn;
            this.title = title;
        }

        public void setLibrary(Library library) {
            this.library = library;
        }

        public void displayBookDetails() {
            System.out.println("ISBN: " + isbn + ", Title: " + title);
            if (library != null) {
                System.out.println("Belongs to Library: " + library.libraryName);
            } else {
                System.out.println("No library assigned.");
            }
        }
    }

    static class Library {
        private String libraryName;
        private Book[] books = new Book[3];
        private int bookCount = 0;

        public Library(String libraryName) {
            this.libraryName = libraryName;
        }

        public void addBook(Book book) {
            if (bookCount < 3) {
                books[bookCount] = book;
                book.setLibrary(this);
                bookCount++;
            } else {
                System.out.println("Cannot add more than 3 books.");
            }
        }

        public void displayLibraryDetails() {
            System.out.println("Library Name: " + libraryName);
            System.out.println("Books in Library:");
            for (int i = 0; i < bookCount; i++) {
                books[i].displayBookDetails();
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Library library = new Library("City Central Library");

        Book book1 = new Book("ISBN001", "sherlock Holmes 1");
        Book book2 = new Book("ISBN002", "sherlock Holmes 2");
        Book book3 = new Book("ISBN003", "sherlock Holmes 3");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        library.displayLibraryDetails();
    }
}