package com.example.servlet;

import java.io.*;

import com.example.manager.SeatManager;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/bookSeat")
public class SeatBookingServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if(session == null){
            out.println("Login required");
            return;
        }

        String passenger = (String) session.getAttribute("user");
        String slot = (String) session.getAttribute("slot");

        String seat = request.getParameter("seat");

        String result = SeatManager.bookSeat(slot,seat,passenger);

        out.println(result);
    }
}