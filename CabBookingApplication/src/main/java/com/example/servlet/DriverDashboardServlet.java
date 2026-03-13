package com.example.servlet;

import java.io.*;
import java.util.Map;

import com.example.manager.SeatManager;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/driverRequests")
public class DriverDashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if(session == null){
            out.println("Login required");
            return;
        }

        String role = (String) session.getAttribute("role");

        if(!role.equalsIgnoreCase("driver")){
            out.println("Only driver allowed");
            return;
        }

        String slot = request.getParameter("slot");

        Map<String,String> requests = SeatManager.getRequests(slot);

        out.println("Pending Requests for Slot : " + slot);

        for(String seat : requests.keySet()){

            out.println("Passenger : " + requests.get(seat));
            out.println("Seat : " + seat);
            out.println("---------------------");
        }
    }
}