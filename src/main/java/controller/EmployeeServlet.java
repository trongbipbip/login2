package controller;

import dao.EmployeeDAO;
import dao.PhongBanDAO;
import model.Employee;
import model.PhongBan;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/employee")
public class EmployeeServlet extends HttpServlet {
    private EmployeeDAO dao = new EmployeeDAO();
    private PhongBanDAO phongBanDAO = new PhongBanDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch(action){
            case "add":
                List<PhongBan> pListAdd = phongBanDAO.getAll();
                req.setAttribute("phongbans", pListAdd);
                req.getRequestDispatcher("employee-add.jsp").forward(req, resp);
                break;
            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                Employee e = dao.getById(id);
                req.setAttribute("emp", e);
                req.setAttribute("phongbans", phongBanDAO.getAll());
                req.getRequestDispatcher("employee-edit.jsp").forward(req, resp);
                break;
            case "delete":
                dao.delete(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect("employee");
                break;
            default:
                List<Employee> list = dao.getAll();
                req.setAttribute("list", list);
                req.getRequestDispatcher("employee-list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("add".equals(action)){
            Employee e = new Employee();
            e.setTblMemberId(Integer.parseInt(req.getParameter("tblMemberId")));
            e.setTblPhongBanId(Integer.parseInt(req.getParameter("tblPhongBanId")));
            e.setBankAccount(req.getParameter("bankAccount"));
            e.setBaseSalary(Integer.parseInt(req.getParameter("baseSalary")));
            dao.add(e);
            resp.sendRedirect("employee");
        } else if ("edit".equals(action)){
            Employee e = new Employee();
            e.setId(Integer.parseInt(req.getParameter("id")));
            e.setTblMemberId(Integer.parseInt(req.getParameter("tblMemberId")));
            e.setTblPhongBanId(Integer.parseInt(req.getParameter("tblPhongBanId")));
            e.setBankAccount(req.getParameter("bankAccount"));
            e.setBaseSalary(Integer.parseInt(req.getParameter("baseSalary")));
            dao.update(e);
            resp.sendRedirect("employee");
        }
    }
}
