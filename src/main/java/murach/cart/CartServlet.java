package murach.cart;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import murach.business.Cart;
import murach.business.LineItem;
import murach.business.Product;

@WebServlet(urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        // 1. QUAN TRỌNG: Nếu mới vào chưa làm gì, mặc định là chế độ "shop" (xem hàng)
        if (action == null) {
            action = "shop";
        }

        String url = "/index.jsp"; // Mặc định trả về trang danh sách

        // TRƯỜNG HỢP 1: XEM DANH SÁCH HÀNG (Hiện ảnh CD List)
        if (action.equals("shop")) {
            // Tạo dữ liệu sản phẩm
            List<Product> products = new ArrayList<>();
            products.add(new Product("8601", "86 (the band) - True Life Songs and Pictures", 14.95));
            products.add(new Product("pf01", "Paddlefoot - The first CD", 12.95));
            products.add(new Product("pf02", "Paddlefoot - The second CD", 14.95));
            products.add(new Product("jr01", "Joe Rut - Genuine Wood Grained Finish", 14.95));
            
            // Gửi danh sách sang index.jsp để hiển thị
            request.setAttribute("products", products);
            url = "/index.jsp"; 
        } 
        
        // TRƯỜNG HỢP 2: THÊM VÀO GIỎ (Hiện ảnh Your Cart)
        else if (action.equals("cart")) {
            String productCode = request.getParameter("productCode");
            String quantityString = request.getParameter("quantity");

            HttpSession session = request.getSession();
            Cart cart = (Cart) session.getAttribute("cart");
            if (cart == null) {
                cart = new Cart();
            }

            Product product;
            int quantity;
            try {
                quantity = Integer.parseInt(quantityString);
                if (quantity < 0) quantity = 1;
            } catch (NumberFormatException e) {
                quantity = 1;
            }

            product = getProduct(productCode);
            
            if (product != null && quantity >= 0) {
                LineItem lineItem = new LineItem();
                lineItem.setProduct(product);
                lineItem.setQuantity(quantity);

                if (quantity > 0) {
                    cart.addItem(lineItem);
                } else {
                    cart.removeItem(lineItem);
                }
            }

            session.setAttribute("cart", cart);
            
            // QUAN TRỌNG: Chuyển sang trang cart.jsp
            url = "/cart.jsp"; 
        }

        getServletContext().getRequestDispatcher(url).forward(request, response);
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    private Product getProduct(String code) {
        if (code == null) return null;
        if (code.equalsIgnoreCase("8601")) return new Product("8601", "86 (the band) - True Life Songs and Pictures", 14.95);
        if (code.equalsIgnoreCase("pf01")) return new Product("pf01", "Paddlefoot - The first CD", 12.95);
        if (code.equalsIgnoreCase("pf02")) return new Product("pf02", "Paddlefoot - The second CD", 14.95);
        if (code.equalsIgnoreCase("jr01")) return new Product("jr01", "Joe Rut - Genuine Wood Grained Finish", 14.95);
        return null;
    }
}