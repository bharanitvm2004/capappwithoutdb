package com.example.servlet;

import java.io.*;
import java.util.List;

import com.example.manager.SeatManager;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/selectSlot")
public class SlotServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null) {
            out.println("Login required");
            return;
        }

        String slot = request.getParameter("slot");
        String tripType = (String) session.getAttribute("tripType");

        // check if morning slot already booked
        String bookedSlot = (String) session.getAttribute("bookedMorningSlot");

        if (tripType.equalsIgnoreCase("morning") && bookedSlot != null) {

            out.println("You can select only one morning slot.");
            return;
        }

        // store slot
        session.setAttribute("slot", slot);

        // store morning booking
        if (tripType.equalsIgnoreCase("morning")) {
            session.setAttribute("bookedMorningSlot", slot);
        }

        out.println("Slot Selected : " + slot);

        List<String> seats = SeatManager.getAvailableSeats(slot);

        out.println("Available Seats");

        for (String seat : seats) {
            out.println(seat + " ");
        }
    }
}