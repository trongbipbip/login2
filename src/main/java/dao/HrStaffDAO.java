package dao;

import model.HrStaff;
import utils.DBConnect;
import java.sql.*;

public class HrStaffDAO {
    public boolean isHr(int tblMemberId){
        String sql = "SELECT * FROM tblHrStaff WHERE tblMemberId=?";
        try(Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, tblMemberId);
            try(ResultSet rs = ps.executeQuery()){
                return rs.next();
            }
        } catch(Exception e){ e.printStackTrace(); }
        return false;
    }
}

