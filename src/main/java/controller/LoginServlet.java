package controller;

import dao.MemberDAO;
import dao.HrStaffDAO;
import dao.AccountingDAO;
import model.Member;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private MemberDAO memberDAO = new MemberDAO();
    private HrStaffDAO hrDAO = new HrStaffDAO();
    private AccountingDAO accountingDAO = new AccountingDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        Member m = memberDAO.findByUsernamePassword(username, password);
        if (m == null) {
            req.setAttribute("error", "Sai tên đăng nhập hoặc mật khẩu!");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
            return;
        }

        HttpSession session = req.getSession();
        session.setAttribute("member", m);
        session.setAttribute("memberId", m.getId());
        session.setAttribute("memberName", m.getName() != null && !m.getName().isEmpty() ? m.getName() : m.getUsername());

        // Phân quyền hiển thị vị trí
        String role = "Employee";
        String roleDisplay = "Nhân viên";

        if (hrDAO.isHr(m.getId())) {
            role = "HR";
            roleDisplay = "Nhân viên nhân sự";
        } else if (accountingDAO.isAccounting(m.getId())) {
            role = "Accounting";
            roleDisplay = "Nhân viên kế toán";
        }

        session.setAttribute("role", role);
        session.setAttribute("roleDisplay", roleDisplay);

        resp.sendRedirect("home.jsp");
    }
}