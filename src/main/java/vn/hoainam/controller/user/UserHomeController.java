package vn.hoainam.controller.user;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import vn.hoainam.entity.Category;
import vn.hoainam.service.ICategoryService;
import vn.hoainam.service.impl.CategoryServiceImp;

@WebServlet(urlPatterns = {"/user/home"})
public class UserHomeController extends HttpServlet {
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

        // lấy toàn bộ category vì user được phép xem tất cả
        List<Category> list = categoryService.findAll();

        request.setAttribute("listcate", list);
        request.getRequestDispatcher("/views/user/category-list.jsp").forward(request, response);
    }
}
