package com.example.servlet;

import java.io.*;

import com.example.manager.SeatManager;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/driverAction")
public class DriverActionServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if(session == null){
            out.println("Login required");
            return;
        }

        String role = (String) session.getAttribute("role");

        if(role == null || !role.equalsIgnoreCase("driver")){
            out.println("Access Denied. Only driver allowed");
            return;
        }

        String slot = request.getParameter("slot");
        String seat = request.getParameter("seat");
        String action = request.getParameter("action");

        
        if(action == null){
            out.println("Please provide action (accept / reject)");
            return;
        }

        if(action.equalsIgnoreCase("accept")){

            out.println(SeatManager.confirmSeat(slot,seat));

        }
        else if(action.equalsIgnoreCase("reject")){

            out.println(SeatManager.rejectSeat(slot,seat));
        }
        else{

            out.println("Invalid action");
        }
    }
}