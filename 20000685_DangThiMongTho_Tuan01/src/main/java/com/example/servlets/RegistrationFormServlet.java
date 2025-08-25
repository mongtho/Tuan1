package com.example.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

@WebServlet(name = "RegistrationFormServlet", urlPatterns = {"/register"})
public class RegistrationFormServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        handle(request, response, "GET");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8"); // ensure UTF-8 for POST body
        handle(request, response, "POST");
    }

    private void handle(HttpServletRequest request, HttpServletResponse response, String method) throws IOException {
        response.setContentType("text/html;charset=UTF-8");

        String name = param(request, "name");
        String email = param(request, "email");
        String facebook = param(request, "facebook");
        String gender = param(request, "gender");
        String country = param(request, "country");
        String shortBio = param(request, "shortBio");
        String[] hobbies = request.getParameterValues("hobbies");
        // Do NOT echo password
        boolean valid = notBlank(name) && notBlank(email);

        var out = response.getWriter();
        out.println("<!doctype html><html><head><meta charset='utf-8'><title>Kết quả</title></head><body>");
        out.println("<h1>Kết quả đăng ký (" + method + ")</h1>");

        if (valid) {
            out.println("<p><strong>Họ tên:</strong> " + escape(name) + "</p>");
            out.println("<p><strong>Email:</strong> " + escape(email) + "</p>");
            out.println("<p><strong>Facebook:</strong> " + escape(facebook) + "</p>");
            out.println("<p><strong>Giới tính:</strong> " + escape(gender) + "</p>");
            out.println("<p><strong>Quốc gia:</strong> " + escape(country) + "</p>");
            out.println("<p><strong>Sở thích:</strong> " + (hobbies == null ? "(không)" : escape(Arrays.toString(hobbies))) + "</p>");
            out.println("<p><strong>Giới thiệu:</strong> " + escape(shortBio) + "</p>");
        } else {
            out.println("<p style='color:red'>Thiếu thông tin bắt buộc (Họ tên/Email).</p>");
        }

        // Show raw request info for comparison
        out.println("<hr><h2>HTTP Request Info</h2>");
        out.println("<p><strong>Method:</strong> " + request.getMethod() + "</p>");
        out.println("<p><strong>Request URI:</strong> " + request.getRequestURI() + "</p>");
        out.println("<p><strong>Query String:</strong> " + (request.getQueryString() == null ? "(none)" : escape(request.getQueryString())) + "</p>");
        out.println("<p><strong>Content-Type:</strong> " + (request.getContentType() == null ? "(none)" : escape(request.getContentType())) + "</p>");
        out.println("<p><strong>Character Encoding:</strong> " + (request.getCharacterEncoding() == null ? "(default)" : escape(request.getCharacterEncoding())) + "</p>");

        out.println("</body></html>");
    }

    private static boolean notBlank(String s) { return s != null && !s.trim().isEmpty(); }
    private static String param(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        return v == null ? "" : v;
    }
    private static String escape(String s) {
        if (s == null) return "";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
    }
}
