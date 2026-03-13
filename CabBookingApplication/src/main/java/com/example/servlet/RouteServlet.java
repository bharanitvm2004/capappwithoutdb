package com.example.servlet;

import java.io.*;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/selectRoute")
public class RouteServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null) {
            out.println("Please login first");
            return;
        }

        String location = request.getParameter("location");
        String tripType = request.getParameter("tripType");

        // store values in session
        session.setAttribute("location", location);
        session.setAttribute("tripType", tripType);

        if (tripType.equalsIgnoreCase("morning")) {

            out.println("Pickup : " + location);
            out.println("Drop : Zoho Madurai Office");

            out.println("vailable Slots");
            out.println("7:00");
            out.println("7:30");
            out.println("8:00");

        } else {

            out.println("Pickup : Zoho Madurai Office");
            out.println("Drop : " + location);

            out.println("Available Slots");
            out.println("5:30");
            out.println("6:00");
            out.println("6:30");
        }
    }
}