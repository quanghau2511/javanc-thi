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

@WebServlet(name = "ProductServlet", urlPatterns = {"/san-pham"}) // Mapping URL theo yêu cầu đề bài
public class ProductServlet extends HttpServlet {
    
    // Giả sử Mã Thể loại "Tập luyện" là "TL01" (BẠN PHẢI KIỂM TRA CSDL)
    private static final String DEFAULT_MA_TL = "TL01"; 

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        try {
            // 1. Lấy tham số maloai từ URL
            String maLoai = request.getParameter("maloai");
            
            // 2. Xử lý logic mặc định (Yêu cầu đề bài)
            if (maLoai == null || maLoai.isEmpty()) {
                maLoai = DEFAULT_MA_TL; // Mặc định hiển thị "Tập luyện"
            }

            TheLoaiDAO tlDAO = new TheLoaiDAO();
            SanPhamDAO spDAO = new SanPhamDAO();

            // 3. Lấy dữ liệu:
            // a) Lấy tất cả Thể loại (cho menu)
            List<TheLoai> listTL = tlDAO.getAllTheLoai();
            
            // b) Lấy danh sách sản phẩm theo mã loại (đã sắp xếp DonGia ASC)
            List<SanPham> listSP = spDAO.getSanPhamByMaTL(maLoai);
            
            // c) Lấy thông tin Thể loại đang chọn (cho Tiêu đề)
            TheLoai currentTL = tlDAO.getTheLoaiByMaTL(maLoai);
            
            // 4. Gán dữ liệu vào Request Scope
            request.setAttribute("listTL", listTL);
            request.setAttribute("listSP", listSP);
            request.setAttribute("currentTL", currentTL); // Dùng cho tiêu đề và thống kê
            
            // 5. Chuyển hướng đến View
            request.getRequestDispatcher("category.jsp").forward(request, response);
            
        } catch (IOException | ServletException ex) {
            System.out.println("Loi ProductServlet: " + ex.toString());
            response.getWriter().println("Lỗi khi tải trang sản phẩm.");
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

    private static class TheLoaiDAO {

        public TheLoaiDAO() {
        }

        private List<TheLoai> getAllTheLoai() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

        private TheLoai getTheLoaiByMaTL(String maLoai) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }

    private static class SanPhamDAO {

        public SanPhamDAO() {
        }

        private List<SanPham> getSanPhamByMaTL(String maLoai) {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
}