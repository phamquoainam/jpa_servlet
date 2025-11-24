package vn.hoainam.filter;

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.hoainam.entity.User;

@WebFilter("/*") // Áp dụng cho toàn bộ request
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        String path = req.getRequestURI().substring(req.getContextPath().length());

        // Các trang không cần login
        String[] publicPages = {"/login", "/register", "/forgotpassword", "/resetpassword", "/home", "/css/", "/js/"};
        boolean isPublic = false;
        for (String p : publicPages) {
            if (path.startsWith(p)) {
                isPublic = true;
                break;
            }
        }
        if (isPublic) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        User user = null;
        if (session != null) {
            user = (User) session.getAttribute("account");
        }

        // Nếu chưa login -> redirect login
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // Kiểm tra RoleID và URL
        switch (user.getRoleId()) {
            case 1: // User
                if (path.startsWith("/manager") || path.startsWith("/admin")) {
                    resp.sendRedirect(req.getContextPath() + "/waiting");
                    return;
                }
                break;
            case 2: // Manager
                if (path.startsWith("/admin")) {
                    resp.sendRedirect(req.getContextPath() + "/waiting");
                    return;
                }
                break;
            case 3: // Admin
                // Admin có quyền truy cập tất cả
                break;
            default:
                // Role lạ
                resp.sendRedirect(req.getContextPath() + "/waiting");
                return;
        }

        // Nếu hợp lệ -> tiếp tục
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}
