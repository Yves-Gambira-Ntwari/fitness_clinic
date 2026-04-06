package com;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("login.html").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        DBConnection db = new DBConnection();
        User user = db.userLogin(email, password);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            // Redirect based on role
            switch (user.getRoleId()) {
                case 1:
                    response.sendRedirect("admin/dashboard.jsp");
                    break;
                case 2:
                    response.sendRedirect("doctor/home.jsp");
                    break;
                case 3:
                    response.sendRedirect("trainer/home.jsp");
                    break;
                case 4:
                    response.sendRedirect("patient/home.jsp");
                    break;
                default:
                    response.sendRedirect("login.html?error=role");
            }
        } else {
            response.sendRedirect("login.html?error=invalid");
        }
    }
}