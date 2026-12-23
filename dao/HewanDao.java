package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HewanDao {
    public interface HewanFactory {
        Object buat(int id, String jenis, String nama, String kelamin, int umur,
                    boolean vaksin, boolean sudahDicek, String cekData);
    }

    public List<Object> findAllRaw() throws SQLException {
        List<Object> rows = new ArrayList<>();
        String sql = "SELECT id, jenis, nama, kelamin, umur, vaksin, sudah_dicek, cek_data FROM hewan ORDER BY id";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rows.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("jenis"),
                    rs.getString("nama"),
                    rs.getString("kelamin"),
                    rs.getInt("umur"),
                    rs.getBoolean("vaksin"),
                    rs.getBoolean("sudah_dicek"),
                    rs.getString("cek_data")
                });
            }
        }
        return rows;
    }

    public int insert(String jenis, String nama, String kelamin, int umur,
                      boolean vaksin, boolean sudahDicek, boolean[] cek) throws SQLException {
        String sql = "INSERT INTO hewan (jenis, nama, kelamin, umur, vaksin, sudah_dicek, cek_data) VALUES (?,?,?,?,?,?,?)";
        try (Connection c = DBUtil.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, jenis);
                ps.setString(2, nama);
                ps.setString(3, kelamin);
                ps.setInt(4, umur);
                ps.setBoolean(5, vaksin);
                ps.setBoolean(6, sudahDicek);
                ps.setString(7, encodeCek(cek));
                ps.executeUpdate();

                int id = 0;
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) id = keys.getInt(1);
                }
                c.commit();
                return id;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    public void update(int id, String jenis, String nama, String kelamin, int umur,
                       boolean vaksin, boolean sudahDicek, boolean[] cek) throws SQLException {
        String sql = "UPDATE hewan SET jenis=?, nama=?, kelamin=?, umur=?, vaksin=?, sudah_dicek=?, cek_data=? WHERE id=?";
        try (Connection c = DBUtil.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, jenis);
                ps.setString(2, nama);
                ps.setString(3, kelamin);
                ps.setInt(4, umur);
                ps.setBoolean(5, vaksin);
                ps.setBoolean(6, sudahDicek);
                ps.setString(7, encodeCek(cek));
                ps.setInt(8, id);
                ps.executeUpdate();
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM hewan WHERE id=?";
        try (Connection c = DBUtil.getConnection()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            } finally {
                c.setAutoCommit(true);
            }
        }
    }

    private String encodeCek(boolean[] cek) {
        StringBuilder sb = new StringBuilder(5);
        for (int i = 0; i < 5; i++) {
            sb.append((cek != null && i < cek.length && cek[i]) ? '1' : '0');
        }
        return sb.toString();
    }
}