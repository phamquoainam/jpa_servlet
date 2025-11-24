package vn.hoainam.controller;

import java.io.IOException;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import vn.hoainam.entity.User;
import vn.hoainam.service.IUserService;
import vn.hoainam.service.impl.UserServiceImp;
import vn.hoainam.utils.MailUtils;

@WebServlet(urlPatterns = {"/forgotpassword"})
public class ForgotPasswordController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private IUserService userService = new UserServiceImp();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html");

        String email = req.getParameter("email");
        String alertMsg = "";

        if (email.isEmpty()) {
            alertMsg = "Email không được để trống";
            req.setAttribute("alert", alertMsg);
            req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
            return;
        }

        User user = userService.findByEmail(email);
        if (user == null) {
            alertMsg = "Email không tồn tại trong hệ thống";
            req.setAttribute("alert", alertMsg);
            req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
            return;
        }

        // Tạo token reset và lưu vào database (user entity có resetToken)
        String token = UUID.randomUUID().toString();
        user.setResetToken(token);
        userService.update(user);

        // Gửi email chứa link reset
        String resetLink = req.getScheme() + "://" + req.getServerName() + ":" + req.getServerPort()+ req.getContextPath() + "/resetpassword?token=" + token;
        try {
            MailUtils.sendMail(email, "Reset Password", "Click vào link: " + resetLink);
        } catch (Exception e) {
            alertMsg = "Không thể gửi email, vui lòng thử lại sau";
            req.setAttribute("alert", alertMsg);
            req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
            return;
        }

        // Hiển thị thông báo
        alertMsg = "Link reset mật khẩu đã được gửi đến email của bạn";
        req.setAttribute("alert", alertMsg);
        req.getRequestDispatcher("/views/forgotpassword.jsp").forward(req, resp);
    }
}
