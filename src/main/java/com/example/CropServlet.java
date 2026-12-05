package com.example;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;

@WebServlet("/crops")
public class CropServlet extends HttpServlet {
    @Override protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("farmerId") == null) {
            res.sendRedirect("login.html"); return;
        }
        req.setAttribute("crops", AppData.CROPS.getOrDefault((Integer) session.getAttribute("farmerId"), new ArrayList<>()));
        try { req.getRequestDispatcher("/crops.jsp").forward(req, res); }
        catch (jakarta.servlet.ServletException e) { throw new IOException(e); }
    }

    @Override protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("farmerId") == null) {
            res.sendRedirect("login.html"); return;
        }
        String name = req.getParameter("cropName");
        if (name == null || name.isBlank()) { res.sendRedirect("crops?error=missing"); return; }
        int farmerId = (Integer) session.getAttribute("farmerId");
        AppData.CROPS.computeIfAbsent(farmerId, k -> new java.util.concurrent.CopyOnWriteArrayList<>())
            .add(new AppData.Crop(name.trim(), safe(req.getParameter("season")), safe(req.getParameter("landAcres")),
                safe(req.getParameter("sowingDate")), safe(req.getParameter("notes"))));
        res.sendRedirect("crops?saved=1");
    }
    private String safe(String value) { return value == null ? "" : value.trim(); }
}
