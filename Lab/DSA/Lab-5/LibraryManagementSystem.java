class LibraryManagementSystem {
    int bookID;
    String bookTitle;
    int copies;
    LibraryManagementSystem next;

    public LibraryManagementSystem(int bookID, String bookTitle, int copies) {
        this.bookID = bookID;
        this.bookTitle = bookTitle;
        this.copies = copies;
        this.next = null;
    }

    public void displayLink() {
        System.out.println("ID: " + bookID + ", Title: " + bookTitle + ", Copies: " + copies);
    }
}

class LinkedList {
    private LibraryManagementSystem first;

    public LinkedList() {
        first = null;
    }

    public boolean isEmpty() {
        return (first == null);
    }

    public void insertFirst(int bookID, String bookTitle, int copies) {
        LibraryManagementSystem newLink = new LibraryManagementSystem(bookID, bookTitle, copies);
        newLink.next = first;
        first = newLink;
    }

    public void insertAfter(int key, int bookID, String bookTitle, int copies) {
        LibraryManagementSystem current = first;

        while (current != null && current.bookID != key) {
            current = current.next;
        }

        if (current != null) {
            LibraryManagementSystem newLink = new LibraryManagementSystem(bookID, bookTitle, copies);
            newLink.next = current.next;
            current.next = newLink;
        } else {
            System.out.println("Book with ID " + key + " not found.");
        }
    }

    public LibraryManagementSystem find(int key) {
        LibraryManagementSystem current = first;
        while (current != null) {
            if (current.bookID == key) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public void deleteFirst() {
        if (!isEmpty()) {
            first = first.next;
        } else {
            System.out.println("List is empty.");
        }
    }

    public void delete(int key) {
        if (isEmpty()) {
            System.out.println("List is empty.");
            return;
        }

        if (first.bookID == key) {
            first = first.next;
            return;
        }

        LibraryManagementSystem current = first;
        LibraryManagementSystem previous = null;
        while (current != null && current.bookID != key) {
            previous = current;
            current = current.next;
        }

        if (current != null) {
            previous.next = current.next;
        } else {
            System.out.println("Book with ID " + key + " not found.");
        }
    }

    public void displayList() {
        if (isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        LibraryManagementSystem current = first;
        while (current != null) {
            current.displayLink();
            current = current.next;
        }
    }
}

class LibraryManagement_System {
    public static void main(String[] args) {
        LinkedList library = new LinkedList();

        library.insertFirst(3, "Welcome", 8);
        library.insertFirst(1, "Hello", 15);
        library.insertFirst(2, "World", 4);

        System.out.println("List after insertion:");
        library.displayList();

        library.delete(2);

        System.out.println("\nList after deleting book with ID 2:");
        library.displayList();

        library.deleteFirst();

        System.out.println("\nList after deleting the first element:");
        library.displayList();
    }
}