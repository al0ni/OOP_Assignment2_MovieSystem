import java.sql.*;
import java.util.ArrayList;

public class CinemaDatabase {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/cinema_db";
    private static final String USER = "cinema_user";
    private static final String PASSWORD = "cinema123";

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void saveFilm(Film film) {
        String sql = "INSERT INTO films (title, genre, duration, year, price) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, film.getTitle());
            stmt.setString(2, film.getGenre());
            stmt.setInt(3, film.getDuration());
            stmt.setInt(4, film.getYear());
            stmt.setDouble(5, film.getPrice());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Film> loadFilms() {
        ArrayList<Film> films = new ArrayList<>();
        String sql = "SELECT * FROM public.films";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Film film = new Film(
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getInt("duration"),
                        rs.getInt("year"),
                        rs.getDouble("price")
                );
                films.add(film);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return films;
    }

    public void deleteFilmByTitle(String title) {
        String sql = "DELETE FROM films WHERE title = ?";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, title);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void addSession(int filmId, int hallId, String time) {
        String sql = "INSERT INTO sessions (film_id, hall_id, session_time) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, filmId);
            stmt.setInt(2, hallId);
            stmt.setTimestamp(3, Timestamp.valueOf(time));

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
