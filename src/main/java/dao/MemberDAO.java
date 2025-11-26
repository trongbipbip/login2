package dao;

import model.Member;
import utils.DBConnect;

import java.sql.*;

public class MemberDAO {

    public Member findByUsernamePassword(String username, String password){
        String sql = "SELECT * FROM tblMember WHERE username=? AND password=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    Member m = new Member();
                    m.setId(rs.getInt("id"));
                    m.setUsername(rs.getString("username"));
                    m.setPassword(rs.getString("password"));
                    m.setName(rs.getString("name"));
                    m.setBirth(rs.getDate("birth"));
                    m.setEmail(rs.getString("email"));
                    return m;
                }
            }
        } catch (Exception e){ e.printStackTrace(); }
        return null;
    }

    public boolean register(Member m){
        String sql = "INSERT INTO tblMember(username,password,name,birth,email) VALUES(?,?,?,?,?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getUsername());
            ps.setString(2, m.getPassword());
            ps.setString(3, m.getName());
            ps.setDate(4, m.getBirth());
            ps.setString(5, m.getEmail());
            int added = ps.executeUpdate();
            if (added > 0){
                try (ResultSet keys = ps.getGeneratedKeys()){
                    if (keys.next()){
                        m.setId(keys.getInt(1));
                        return true;
                    }
                }
            }
        } catch (SQLIntegrityConstraintViolationException ex){
            // username duplicate
            System.err.println("Username already exists");
        } catch (Exception e){ e.printStackTrace(); }
        return false;
    }

    public Member findById(int id){
        String sql = "SELECT * FROM tblMember WHERE id=?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    Member m = new Member();
                    m.setId(rs.getInt("id"));
                    m.setUsername(rs.getString("username"));
                    m.setPassword(rs.getString("password"));
                    m.setName(rs.getString("name"));
                    m.setBirth(rs.getDate("birth"));
                    m.setEmail(rs.getString("email"));
                    return m;
                }
            }
        } catch (Exception e){ e.printStackTrace(); }
        return null;
    }
}
