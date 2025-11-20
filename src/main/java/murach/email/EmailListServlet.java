package murach.email;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import murach.business.User;
// import murach.data.UserDB;

@WebServlet(name = "EmailListServlet", urlPatterns = {"/emailList"}) 
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Mặc định quay về index nếu không có action
        String url = "/index.html";

        // Lấy hành động hiện tại
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";  // hành động mặc định
        }

        if (action.equals("join")) {
            url = "/index.html";    
        }
        else if (action.equals("add")) {                
            // 1. Lấy tất cả tham số từ request (CẬP NHẬT PHẦN NÀY)
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");
            String heardFrom = request.getParameter("heardFrom");
            String updates = request.getParameter("updates");
            String contactVia = request.getParameter("contactVia");

            // Xử lý checkbox "updates": nếu check thì là "Yes", không thì là "No"
            if (updates == null) {
                updates = "No";
            } else {
                updates = "Yes";
            }

            // 2. Tạo đối tượng User với đầy đủ thông tin
            User user = new User(firstName, lastName, email, heardFrom, updates, contactVia);
            
            // UserDB.insert(user); // Tạm thời comment database
            
            // 3. Gán user vào request
            request.setAttribute("user", user);
            
            // 4. Chuyển hướng đến trang survey.jsp theo yêu cầu đề bài
            url = "/survey.jsp";   
        }
        
        getServletContext()
            .getRequestDispatcher(url)
            .forward(request, response);
    }    
    
    @Override
    protected void doGet(HttpServletRequest request, 
                         HttpServletResponse response) 
                         throws ServletException, IOException {
        doPost(request, response);
    }    
}