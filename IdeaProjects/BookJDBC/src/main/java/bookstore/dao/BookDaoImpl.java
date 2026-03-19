package bookstore.dao;
import bookstore.model.Book;
import bookstore.db.DatabaseConnection;
import bookstore.model.BookStatus;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import bookstore.model.Category;
    public class BookDaoImpl implements BookDao {

        private Connection connection;

        public BookDaoImpl() {
            connection = DatabaseConnection.getConnection();
        }

        @Override
        public void addBook(Book book) {
            String sql = "INSERT INTO books(title, author, price, status, category_id) VALUES(?,?,?,?,?)";
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, book.getTitle());
                ps.setString(2, book.getAuthor());
                ps.setBigDecimal(3, book.getPrice());
                ps.setString(4, book.getStatus().name());
                ps.setInt(5, book.getCategory().getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        @Override
        public Book getBookById(int id) {
            String sql = "SELECT * FROM books WHERE id = ?";
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    return mapResultSetToBook(rs);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return null;
        }

        @Override
        public List<Book> getAllBooks() {
            List<Book> list = new ArrayList<>();
            String sql = "SELECT * FROM books";
            try (Statement stmt = connection.createStatement()) {
                ResultSet rs = stmt.executeQuery(sql);
                while (rs.next()) {
                    list.add(mapResultSetToBook(rs));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return list;
        }

        @Override
        public void updateBook(Book book) {
            String sql = "UPDATE books SET title=?, author=?, price=?, status=?, category_id=? WHERE id=?";
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setString(1, book.getTitle());
                ps.setString(2, book.getAuthor());
                ps.setBigDecimal(3, book.getPrice());
                ps.setString(4, book.getStatus().name());
                ps.setInt(5, book.getCategory().getId());
                ps.setInt(6, book.getId());
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        @Override
        public void deleteBook(int id) {
            String sql = "DELETE FROM books WHERE id=?";
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        private Book mapResultSetToBook(ResultSet rs) throws SQLException {
            Book book = new Book();
            book.setId(rs.getInt("id"));
            book.setTitle(rs.getString("title"));
            book.setAuthor(rs.getString("author"));
            book.setPrice(rs.getBigDecimal("price"));
            book.setStatus(Enum.valueOf(BookStatus.class, rs.getString("status")));
            book.setCategory(new Category(rs.getInt("category_id"), ""));
            return book;
        }
    }
