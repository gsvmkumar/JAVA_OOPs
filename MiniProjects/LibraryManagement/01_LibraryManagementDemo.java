import java.util.ArrayList;
import java.util.List;

class BookItem {
    private final String title;
    private boolean issued;

    BookItem(String title) {
        this.title = title;
    }

    void issue() {
        if (issued) {
            throw new IllegalStateException("Book already issued");
        }
        issued = true;
    }

    @Override
    public String toString() {
        return title + " -> " + (issued ? "issued" : "available");
    }
}

class LibraryManagementDemo {
    public static void main(String[] args) {
        List<BookItem> books = new ArrayList<>();
        books.add(new BookItem("Effective Java"));
        books.add(new BookItem("Head First Java"));
        books.get(0).issue();
        for (BookItem book : books) {
            System.out.println(book);
        }
    }
}