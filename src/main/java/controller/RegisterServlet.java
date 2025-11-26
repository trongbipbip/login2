package controller;

import dao.MemberDAO;
import model.Member;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private MemberDAO dao = new MemberDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Member m = new Member();
        m.setUsername(req.getParameter("username"));
        m.setPassword(req.getParameter("password"));
        m.setName(req.getParameter("name"));
        String birth = req.getParameter("birth");
        if (birth != null && !birth.isEmpty()) m.setBirth(Date.valueOf(birth));
        m.setEmail(req.getParameter("email"));

        boolean ok = dao.register(m);
        if (ok) {
            resp.sendRedirect("login.jsp");
        } else {
            req.setAttribute("error", "Đăng ký thất bại (username có thể đã tồn tại)");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }
}
