package com.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        AppData.User user = email == null ? null : AppData.USERS.get(email.trim().toLowerCase());
        if (user != null && user.password.equals(password)) {
            HttpSession session = req.getSession();
            session.setAttribute("farmerId", user.id);
            session.setAttribute("farmerName", user.name);
            res.sendRedirect("dashboard");
        } else {
            res.sendRedirect("login.html?error=1");
        }
    }
}
