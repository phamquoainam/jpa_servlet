package vn.hoainam.controller.manager;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import vn.hoainam.entity.User;
import vn.hoainam.entity.Category;
import vn.hoainam.service.ICategoryService;
import vn.hoainam.service.impl.CategoryServiceImp;

@WebServlet(urlPatterns = {"/manager/home"})
public class ManagerHomeController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ICategoryService categoryService = new CategoryServiceImp();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("account") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        // User đang đăng nhập (manager)
        User manager = (User) session.getAttribute("account");

        // Lấy toàn bộ category
        List<Category> all = categoryService.findAll();

        // Lọc category có user != null và thuộc về manager
        List<Category> managerList = all.stream()
                .filter(c -> c.getUser() != null && c.getUser().getUserId() == manager.getUserId())
                .collect(Collectors.toList());

        // Gửi danh sách qua JSP
        request.setAttribute("listcate", managerList);
        request.getRequestDispatcher("/views/manager/category-list.jsp")
               .forward(request, response);
    }
}
