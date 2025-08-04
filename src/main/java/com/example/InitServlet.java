package com.example;

import java.io.*;
import java.util.logging.Logger;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(name="InitServlet", value="/init-servlet")
public class InitServlet extends HttpServlet{

    private static final Logger logger = Logger.getLogger(InitServlet.class.getName());

    public void init() {
        logger.info("InitServlet is being initialized.");
    }
    
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException{
        System.out.println(request.toString());

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"en\">");
        out.println("<link rel=\"stylesheet\" type=\"text/css\" href=\"css/styles.css\">");
        out.println("<body>");
        out.println("<h1>Hola desde un Servlet</h1>");
        out.println("<form action='init-servlet' method='POST'>");
        out.println("<input type='text' id='name' name='name' placeholder='Nombre' />");
        out.println("<input type='text' id='age' name='age' placeholder='Edad' />");
        out.println("<input type='submit' value='Enviar' />");
        out.println("</form>");
        out.println("</body>");
        out.println("</html>");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        System.out.println(request.toString());

        String name = request.getParameter("name");
        String age = request.getParameter("age");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"en\">");
        out.println("<body>");
        out.println("<h1>Hola " + name + ", tienes " + age + " años.</h1>");
        out.println("</body>");
        out.println("</html>");
    }

    public void destroy() {
        logger.info("InitServlet is being destroyed.");
    }
}
