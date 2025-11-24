package vn.hoainam.controller.admin;

import java.io.File; 
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import vn.hoainam.entity.Category;
import vn.hoainam.entity.User;
import vn.hoainam.service.ICategoryService;
import vn.hoainam.service.impl.CategoryServiceImp;
import vn.hoainam.utils.Constant; 

@MultipartConfig(fileSizeThreshold = 1024 * 1024,
        maxFileSize = 1024 * 1024 * 5, maxRequestSize = 1024 * 1024 * 5 * 5)
@WebServlet(urlPatterns = {
        "/category/list",
        "/category/add",
        "/category/insert",
        "/category/edit",
        "/category/update",
        "/category/delete"
})
public class CategoryController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private ICategoryService cateService = new CategoryServiceImp(); 

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("account") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("account");
        String url = req.getRequestURI();

        // ===================== LIST ======================
        if (url.contains("list")) {

            List<Category> list = cateService.findAll();

            // manager chỉ xem category của mình
            if (user.getRoleId() == 2) { // 2 = MANAGER
                list = list.stream()
                        .filter(c -> c.getUser() != null && 
                                     c.getUser().getUserId() == user.getUserId())
                        .collect(Collectors.toList());
            }

            req.setAttribute("listcate", list);
            req.getRequestDispatcher("/views/category-list.jsp").forward(req, resp);
        }

        // ===================== ADD ======================
        else if (url.contains("add")) {
            req.setAttribute("cate", new Category());
            req.getRequestDispatcher("/views/category-add.jsp").forward(req, resp);
        }

        // ===================== EDIT ======================
        else if (url.contains("edit")) {
            try {
                int id = Integer.parseInt(req.getParameter("id"));
                Category cate = cateService.findById(id);

                // Manager chỉ được sửa category của mình
                if (user.getRoleId() == 2 && cate.getUser().getUserId() != user.getUserId()) {
                    resp.sendRedirect(req.getContextPath() + "/403");
                    return;
                }

                req.setAttribute("cate", cate);
                req.getRequestDispatcher("/views/category-edit.jsp").forward(req, resp);

            } catch (Exception e) {
                resp.sendRedirect(req.getContextPath() + "/category/list");
            }
        }

        // ===================== DELETE ======================
        else if (url.contains("delete")) {
            try {
                int id = Integer.parseInt(req.getParameter("id"));
                Category cate = cateService.findById(id);

                if (user.getRoleId() == 2 && cate.getUser().getUserId() != user.getUserId()) {
                    resp.sendRedirect(req.getContextPath() + "/403");
                    return;
                }

                cateService.delete(id);
                resp.sendRedirect(req.getContextPath() + "/category/list");

            } catch (Exception e) {
                resp.sendRedirect(req.getContextPath() + "/category/list");
            }
        }
    }


    // ===================== POST INSERT & UPDATE ======================
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute("account");
        String url = req.getRequestURI();

        String uploadPath = Constant.DIR;
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        // ========== INSERT ==========
        if (url.contains("insert")) {

            Category cate = new Category();
            cate.setCategoryname(req.getParameter("categoryname"));
            cate.setStatus(Integer.parseInt(req.getParameter("status")));

            // gán owner cho manager/admin
            cate.setUser(user); 

            handleFileUpload(req, cate, uploadPath);
            cateService.insert(cate);

            resp.sendRedirect(req.getContextPath() + "/category/list");
        }

        // ========== UPDATE ==========
        else if (url.contains("update")) {

            int id = Integer.parseInt(req.getParameter("categoryId"));
            Category old = cateService.findById(id);

            // Manager chỉ sửa category của mình
            if (user.getRoleId() == 2 && old.getUser().getUserId() != user.getUserId()) {
                resp.sendRedirect(req.getContextPath() + "/403");
                return;
            }

            Category cate = new Category();
            cate.setCategoryId(id);
            cate.setCategoryname(req.getParameter("categoryname"));
            cate.setStatus(Integer.parseInt(req.getParameter("status")));
            cate.setUser(user);

            handleFileUpload(req, cate, uploadPath, old.getImages());

            cateService.update(cate);
            resp.sendRedirect(req.getContextPath() + "/category/list");
        }
    }

    // ======= UPLOAD FILE ============
    private void handleFileUpload(HttpServletRequest req, Category cate,
            String uploadPath) throws IOException, ServletException {
        handleFileUpload(req, cate, uploadPath, "avatar.png");
    }

    private void handleFileUpload(HttpServletRequest req, Category cate,
            String uploadPath, String defaultImage)
            throws IOException, ServletException {

        try {
            Part part = req.getPart("images");
            if (part != null && part.getSize() > 0) {
                String fileName = Paths.get(part.getSubmittedFileName())
                        .getFileName().toString();

                String ext = fileName.substring(fileName.lastIndexOf(".") + 1);
                String newName = System.currentTimeMillis() + "." + ext;

                part.write(uploadPath + "/" + newName);
                cate.setImages(newName);

            } else {
                cate.setImages(defaultImage);
            }
        } catch (Exception e) {
            cate.setImages(defaultImage);
        }
    }
}