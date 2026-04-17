package doa;

import beans.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDao {

    private static final String URL =
        "jdbc:mysql://localhost:3306/gestuser"
        + "?useSSL=false"
        + "&allowPublicKeyRetrieval=true"
        + "&serverTimezone=UTC"
        + "&characterEncoding=UTF-8";
    private static final String DB_USER     = "gestuser";
    private static final String DB_PASSWORD = "gestuser123";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(
                "Pilote MySQL introuvable. Ajoutez mysql-connector-j.jar dans WEB-INF/lib/", e);
        }
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, DB_USER, DB_PASSWORD);
    }

    /* ------------------------------------------------------------------ */
    /*  LIRE TOUS LES UTILISATEURS                                         */
    /* ------------------------------------------------------------------ */
    public static List<User> getAll() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT id, nom, prenom, login, password FROM users ORDER BY id";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                users.add(map(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur getAll", e);
        }
        return users;
    }

    /* ------------------------------------------------------------------ */
    /*  LIRE UN UTILISATEUR PAR ID                                         */
    /* ------------------------------------------------------------------ */
    public static User getById(int id) {
        String sql = "SELECT id, nom, prenom, login, password FROM users WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur getById id=" + id, e);
        }
        return null;
    }

    /* ------------------------------------------------------------------ */
    /*  AJOUTER UN UTILISATEUR                                             */
    /* ------------------------------------------------------------------ */
    public static void add(User user) {
        String sql = "INSERT INTO users (nom, prenom, login, password) VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user.getNom());
            ps.setString(2, user.getPrenom());
            ps.setString(3, user.getLogin());
            ps.setString(4, user.getPassword());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur add", e);
        }
    }

    /* ------------------------------------------------------------------ */
    /*  MODIFIER UN UTILISATEUR                                            */
    /* ------------------------------------------------------------------ */
    public static void update(User user) {
        String sql = "UPDATE users SET nom=?, prenom=?, login=?, password=? WHERE id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, user.getNom());
            ps.setString(2, user.getPrenom());
            ps.setString(3, user.getLogin());
            ps.setString(4, user.getPassword());
            ps.setInt(5, user.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur update", e);
        }
    }

    /* ------------------------------------------------------------------ */
    /*  SUPPRIMER UN UTILISATEUR                                           */
    /* ------------------------------------------------------------------ */
    public static void delete(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur delete id=" + id, e);
        }
    }

    /* ------------------------------------------------------------------ */
    /*  UNICITÉ DU LOGIN                                                   */
    /* ------------------------------------------------------------------ */
    public static boolean loginExists(String login) {
        String sql = "SELECT 1 FROM users WHERE login = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, login);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur loginExists", e);
        }
    }

    public static boolean loginExistsForOther(String login, int excludeId) {
        String sql = "SELECT 1 FROM users WHERE login = ? AND id != ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setInt(2, excludeId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur loginExistsForOther", e);
        }
    }

    /* ------------------------------------------------------------------ */
    /*  TROUVER PAR LOGIN (authentification)                               */
    /* ------------------------------------------------------------------ */
    public static User getByLogin(String login) {
        String sql = "SELECT id, nom, prenom, login, password FROM users WHERE login = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, login);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur getByLogin", e);
        }
        return null;
    }

    /* ------------------------------------------------------------------ */
    /*  HELPER                                                             */
    /* ------------------------------------------------------------------ */
    private static User map(ResultSet rs) throws SQLException {
        return new User(
            rs.getInt("id"),
            rs.getString("nom"),
            rs.getString("prenom"),
            rs.getString("login"),
            rs.getString("password")
        );
    }
}
