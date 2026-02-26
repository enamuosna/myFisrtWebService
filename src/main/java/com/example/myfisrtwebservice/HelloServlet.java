package com.example.myfisrtwebservice;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        out.println("<h2>Hello from HelloServlet!</h2>");
        out.println("<p><a href='Calculator.jws'>Acceder au Web Service Calculator</a></p>");
        out.println("<p><a href='Calculator.jws?wsdl'>Voir le WSDL du service</a></p>");
        out.println("</body></html>");
    }
}
