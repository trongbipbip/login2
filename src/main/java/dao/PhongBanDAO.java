package dao;

import model.PhongBan;
import utils.DBConnect;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PhongBanDAO {
    public List<PhongBan> getAll(){
        List<PhongBan> list = new ArrayList<>();
        String sql = "SELECT * FROM tblPhongBan";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                PhongBan p = new PhongBan();
                p.setId(rs.getInt("id"));
                p.setTenPhong(rs.getString("tenPhong"));
                list.add(p);
            }
        } catch(Exception e){ e.printStackTrace(); }
        return list;
    }
}
