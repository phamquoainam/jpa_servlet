package vn.hoainam.controller.admin;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.hoainam.entity.Category;
import vn.hoainam.service.ICategoryService;
import vn.hoainam.service.impl.CategoryServiceImp;

@WebServlet(urlPatterns = {"/admin/home"})
public class AdminHomeController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ICategoryService categoryService = new CategoryServiceImp();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Category> list = categoryService.findAll();
        request.setAttribute("listcate", list);

        request.getRequestDispatcher("/views/category-list.jsp").forward(request, response);
    }
}
