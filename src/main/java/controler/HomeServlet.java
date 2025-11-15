package controller;


import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.TheLoai;
import model.SanPham;

@WebServlet(name = "HomeServlet", urlPatterns = {"/trang-chu"})
public class HomeServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        try {
            TheLoaiDAO tlDAO = new TheLoaiDAO();
            SanPhamDAO spDAO = new SanPhamDAO();

           
            List<TheLoai> listTL = tlDAO.getAllTheLoai();
            
            List<SanPham> listSP = spDAO.getAllSanPham(); 

            request.setAttribute("listTL", listTL); 
            request.setAttribute("listSP", listSP); 
            
            
            request.getRequestDispatcher("home.jsp").forward(request, response);
            
        } catch (IOException | ServletException ex) {
           
            System.out.println("Loi HomeServlet: " + ex.toString());
            response.getWriter().println("Lỗi khi tải trang chủ.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    private static class SanPhamDAO {

        public SanPhamDAO() {
        }

        private List<SanPham> getAllSanPham() {
           
            return null;
           
        }
    }

    private static class TheLoaiDAO {

        public TheLoaiDAO() {
        }

        private List<TheLoai> getAllTheLoai() {
          
            return null;
          
        }
    }
}