import java.util.*;

final class Book1 {

    private final String isbn;
    private final String title;
    private final String author;

    Book1(String isbn, String title, String author) {
        if (title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("Titre invalide");
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    public String getAuthor() { return author; }

    public String toString() {
        return isbn + " - " + title + " (" + author + ")";
    }
}

final class Member {

    private final String id;
    private final String name;
    private final String email;

    Member(String id, String name, String email) {
        if (email == null || !email.contains("@"))
            throw new IllegalArgumentException("Email invalide");
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String toString() {
        return id + " - " + name + " (" + email + ")";
    }
}

class LibraryService {

    private List<Book1> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public void addBook(Book1 b) { books.add(b); }
    public void addMember(Member m) { members.add(m); }

    public List<Book1> getBooks() { return new ArrayList<>(books); }
    public List<Member> getMembers() { return new ArrayList<>(members); }

    public List<Book1> findBooksByAuthor(String author) {
        List<Book1> result = new ArrayList<>();
        for (Book1 b : books) {
            if (b.getAuthor().equalsIgnoreCase(author))
                result.add(b);
        }
        return result;
    }
}

class Main {
    public static void main(String[] args) {

        LibraryService service = new LibraryService();

        service.addBook(new Book1("111", "Java", "John"));
        service.addBook(new Book1("222", "Patterns", "Gamma"));

        service.addMember(new Member("1", "Alice", "alice@mail.com"));
        service.addMember(new Member("2", "Bob", "bob@mail.com"));

        System.out.println(service.getBooks());
        System.out.println(service.getMembers());
        System.out.println(service.findBooksByAuthor("John"));
    }
}
