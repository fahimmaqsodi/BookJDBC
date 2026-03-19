package bookstore;
import bookstore.dao.BookDao;
import bookstore.dao.BookDaoImpl;
import bookstore.model.Book;
import bookstore.model.BookStatus;
import bookstore.model.Category;
import java.math.BigDecimal;
import java.util.List;

    public class Main {
        public static void main(String[] args) {

            BookDao bookDao = new BookDaoImpl();

            Category fiction = new Category(1, "Fiction");
            Category science = new Category(2, "Science");

            Book book1 = new Book(0, "The Alchemist", "Paulo Coelho", new BigDecimal("15.99"), BookStatus.AVAILABLE, fiction);
            Book book2 = new Book(0, "Brief History of Time", "Stephen Hawking", new BigDecimal("20.50"), BookStatus.AVAILABLE, science);

            bookDao.addBook(book1);
            bookDao.addBook(book2);

            List<Book> books = bookDao.getAllBooks();
            for (Book b : books) {
                System.out.println(
                        "ID: " + b.getId() +
                                ", Title: " + b.getTitle() +
                                ", Author: " + b.getAuthor() +
                                ", Price: " + b.getPrice() +
                                ", Status: " + b.getStatus() +
                                ", Category ID: " + b.getCategory().getId()
                );
            }
        }
    }
