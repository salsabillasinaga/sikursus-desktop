package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.User;
import util.PasswordUtil;

public class UserDAO {

    /**
     * Mengembalikan User jika username + password cocok dan akun aktif,
     * atau null jika gagal. SQLException sengaja DILEMPAR ke pemanggil
     * supaya LoginFrame bisa menampilkan "Database Error" (skenario T10).
     */
    public User authenticate(String username, char[] password)
            throws SQLException {

        String sql = "SELECT id_user, username, password_hash, role, aktif "
                + "FROM users WHERE username=? AND aktif=1";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()
                        && PasswordUtil.verify(
                                password,
                                rs.getString("password_hash"))) {

                    return new User(
                            rs.getInt("id_user"),
                            rs.getString("username"),
                            rs.getString("role"),
                            rs.getBoolean("aktif")
                    );
                }
            }
        }
        return null;
    }

    // =====================================================
    // PROFIL SAYA (UAS I)
    // =====================================================

    /** Mengambil data profil lengkap berdasarkan id user yang sedang login. */
    public User findById(int idUser) throws SQLException {
        String sql = "SELECT id_user, username, role, aktif, "
                + "nama_lengkap, email, no_hp, foto "
                + "FROM users WHERE id_user=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUser);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User user = new User(
                            rs.getInt("id_user"),
                            rs.getString("username"),
                            rs.getString("role"),
                            rs.getBoolean("aktif"));
                    user.setNamaLengkap(rs.getString("nama_lengkap"));
                    user.setEmail(rs.getString("email"));
                    user.setNoHp(rs.getString("no_hp"));
                    user.setFoto(rs.getString("foto"));
                    return user;
                }
            }
        }
        return null;
    }

    /** Menyimpan perubahan profil. Username, role, dan status tidak diubah. */
    public boolean updateProfil(User user) throws SQLException {
        String sql = "UPDATE users SET nama_lengkap=?, email=?, no_hp=?, foto=? "
                + "WHERE id_user=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getNamaLengkap());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getNoHp());
            ps.setString(4, user.getFoto());
            ps.setInt(5, user.getIdUser());
            return ps.executeUpdate() > 0;
        }
    }

    /** Memeriksa apakah password cocok dengan hash milik user di database. */
    public boolean cekPassword(int idUser, char[] password) throws SQLException {
        String sql = "SELECT password_hash FROM users WHERE id_user=? AND aktif=1";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUser);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next()
                        && PasswordUtil.verify(password, rs.getString("password_hash"));
            }
        }
    }

    /** Menyimpan password baru dalam bentuk hash. */
    public boolean resetPassword(int idUser, char[] password) throws SQLException {
        String sql = "UPDATE users SET password_hash=? WHERE id_user=?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, PasswordUtil.hash(password));
            ps.setInt(2, idUser);
            return ps.executeUpdate() > 0;
        }
    }
}