package dao;

import model.Employee;
import utils.DBConnect;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public List<Employee> getAll(){
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM tblEmployee";
        try(Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                Employee e = new Employee();
                e.setId(rs.getInt("id"));
                e.setTblMemberId(rs.getInt("tblMemberId"));
                e.setTblPhongBanId(rs.getInt("tblPhongBanId"));
                e.setBankAccount(rs.getString("bankAccount"));
                e.setBaseSalary(rs.getInt("BaseSalary"));
                list.add(e);
            }
        } catch(Exception ex){ ex.printStackTrace(); }
        return list;
    }

    public Employee getById(int id){
        String sql = "SELECT * FROM tblEmployee WHERE id=?";
        try(Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    Employee e = new Employee();
                    e.setId(rs.getInt("id"));
                    e.setTblMemberId(rs.getInt("tblMemberId"));
                    e.setTblPhongBanId(rs.getInt("tblPhongBanId"));
                    e.setBankAccount(rs.getString("bankAccount"));
                    e.setBaseSalary(rs.getInt("BaseSalary"));
                    return e;
                }
            }
        } catch(Exception e){ e.printStackTrace(); }
        return null;
    }

    public boolean add(Employee e){
        String sql = "INSERT INTO tblEmployee(tblMemberId, tblPhongBanId, bankAccount, BaseSalary) VALUES(?,?,?,?)";
        try(Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, e.getTblMemberId());
            ps.setInt(2, e.getTblPhongBanId());
            ps.setString(3, e.getBankAccount());
            ps.setInt(4, e.getBaseSalary());
            return ps.executeUpdate() > 0;
        } catch(Exception ex){ ex.printStackTrace(); }
        return false;
    }

    public boolean update(Employee e){
        String sql = "UPDATE tblEmployee SET tblMemberId=?, tblPhongBanId=?, bankAccount=?, BaseSalary=? WHERE id=?";
        try(Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, e.getTblMemberId());
            ps.setInt(2, e.getTblPhongBanId());
            ps.setString(3, e.getBankAccount());
            ps.setInt(4, e.getBaseSalary());
            ps.setInt(5, e.getId());
            return ps.executeUpdate() > 0;
        } catch(Exception ex){ ex.printStackTrace(); }
        return false;
    }

    public boolean delete(int id){
        String sql = "DELETE FROM tblEmployee WHERE id=?";
        try(Connection conn = DBConnect.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch(Exception ex){ ex.printStackTrace(); }
        return false;
    }
}
