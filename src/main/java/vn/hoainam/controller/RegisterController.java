package vn.hoainam.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.hoainam.entity.User;
import vn.hoainam.service.IUserService;
import vn.hoainam.service.impl.UserServiceImp;

@WebServlet(urlPatterns = {"/register"})
public class RegisterController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private IUserService userService = new UserServiceImp();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html");

        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email = req.getParameter("email");

        String alertMsg = "";

        // 1. Kiểm tra các trường không được rỗng
        if (username == null || username.isEmpty() ||
            password == null || password.isEmpty() ||
            email == null || email.isEmpty()) {
            alertMsg = "Các trường không được để trống";
            req.setAttribute("alert", alertMsg);
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
            return;
        }

        // 2. Kiểm tra username đã tồn tại
        if (userService.findByUsername(username) != null) {
            alertMsg = "Username đã tồn tại";
            req.setAttribute("alert", alertMsg);
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
            return;
        }

        // 3. Kiểm tra email đã tồn tại
        if (userService.findByEmail(email) != null) {
            alertMsg = "Email đã được đăng ký";
            req.setAttribute("alert", alertMsg);
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
            return;
        }

        // 4. Tạo user mới
        User user = new User();
        user.setUsername(username);
        user.setPassword(password); 
        user.setEmail(email);
        user.setRoleId(1); // default là user

        // 5. Persist user vào database
        userService.insert(user);

        // 6. Sau khi đăng ký xong -> redirect login
        resp.sendRedirect(req.getContextPath() + "/login");
    }
}
