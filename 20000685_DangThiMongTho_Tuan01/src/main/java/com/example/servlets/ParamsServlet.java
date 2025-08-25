package com.example.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(
        name = "ParamsServlet",
        urlPatterns = {"/params"},
        initParams = {
                @WebInitParam(name = "author", value = "Your Name"),
                @WebInitParam(name = "version", value = "1.0")
        }
)
public class ParamsServlet extends HttpServlet {

    private String author;
    private String version;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        this.author = config.getInitParameter("author");
        this.version = config.getInitParameter("version");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        ServletContext ctx = getServletContext();
        String appName = ctx.getInitParameter("appName"); // context-param from web.xml

        response.getWriter().println("<html><body>");
        response.getWriter().println("<h2>Init & Context Params</h2>");
        response.getWriter().println("<ul>");
        response.getWriter().println("<li>author (init-param): " + author + "</li>");
        response.getWriter().println("<li>version (init-param): " + version + "</li>");
        response.getWriter().println("<li>appName (context-param): " + appName + "</li>");
        response.getWriter().println("</ul>");
        response.getWriter().println("</body></html>");
    }
}
