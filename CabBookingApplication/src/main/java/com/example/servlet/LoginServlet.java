package com.example.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        if(role.equalsIgnoreCase("passenger") &&
           username.equals("passenger") &&
           password.equals("1234")){

            HttpSession session = request.getSession();
            session.setAttribute("user", username);
            session.setAttribute("role", role);

            out.println("Passenger Login Successful");
        }

        else if(role.equalsIgnoreCase("driver") &&
                username.equals("driver") &&
                password.equals("1234")){

            HttpSession session = request.getSession();
            session.setAttribute("user", username);
            session.setAttribute("role", role);

            out.println("Driver Login Successful");
        }

        else{
            out.println("Invalid Login");
        }
    }
}