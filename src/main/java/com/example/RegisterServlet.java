package com.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        String name = req.getParameter("fullName");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String village = req.getParameter("village");

        if (name == null || email == null || password == null || name.isBlank()
                || email.isBlank() || password.length() < 6) {
            res.sendRedirect("register.html?error=invalid"); return;
        }
        email = email.trim().toLowerCase();
        if (AppData.USERS.containsKey(email)) {
            res.sendRedirect("register.html?error=exists"); return;
        }
        int id = AppData.nextUserId();
        AppData.USERS.put(email, new AppData.User(id, name.trim(), email, password, village == null ? "" : village.trim()));
        res.sendRedirect("login.html?registered=1");
    }
}
