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

import org.mindrot.jbcrypt.BCrypt;

@WebServlet(urlPatterns = {"/resetpassword"})
public class ResetPasswordController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private IUserService userService = new UserServiceImp();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String token = req.getParameter("token");
        if (token == null || token.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        User user = userService.findByResetToken(token);
        if (user == null) {
            req.setAttribute("alert", "Token không hợp lệ hoặc đã hết hạn");
            req.getRequestDispatcher("/views/resetpassword.jsp").forward(req, resp);
            return;
        }

        req.setAttribute("token", token);
        req.getRequestDispatcher("/views/resetpassword.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html");

        String token = req.getParameter("token");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        if (token == null || token.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        User user = userService.findByResetToken(token);
        if (user == null) {
            req.setAttribute("alert", "Token không hợp lệ hoặc đã hết hạn");
            req.getRequestDispatcher("/views/resetpassword.jsp").forward(req, resp);
            return;
        }

        String alertMsg = "";
        if (password == null || password.isEmpty() || confirmPassword == null || confirmPassword.isEmpty()) {
            alertMsg = "Mật khẩu không được để trống";
        } else if (!password.equals(confirmPassword)) {
            alertMsg = "Mật khẩu xác nhận không khớp";
        }

        if (!alertMsg.isEmpty()) {
            req.setAttribute("alert", alertMsg);
            req.setAttribute("token", token);
            req.getRequestDispatcher("/views/resetpassword.jsp").forward(req, resp);
            return;
        }

        try {
            // Hash mật khẩu mới
            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
            user.setPassword(hashedPassword);

            // Xóa token và (nếu có) hết hạn token
            user.setResetToken(null);

            // Cập nhật user vào DB
            userService.update(user);

            // Redirect về login với thông báo thành công
            req.getSession().setAttribute("alertSuccess", "Mật khẩu đã được đổi thành công. Vui lòng đăng nhập lại.");
            resp.sendRedirect(req.getContextPath() + "/login");

        } catch (Exception e) {
            e.printStackTrace();
            alertMsg = "Có lỗi xảy ra khi cập nhật mật khẩu. Vui lòng thử lại.";
            req.setAttribute("alert", alertMsg);
            req.setAttribute("token", token);
            req.getRequestDispatcher("/views/resetpassword.jsp").forward(req, resp);
        }
    }
}
