package com.taxi;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/BookTaxiServlet")
public class BookTaxiServlet extends HttpServlet {

    private static final String URL = "jdbc:mysql://localhost:3306/taxi_booking";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String pickup = request.getParameter("pickup");
        String destination = request.getParameter("destination");
        String taxiType = request.getParameter("taxiType");
        String bookingDate = request.getParameter("bookingDate");
        String bookingTime = request.getParameter("bookingTime");

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO bookings(username,pickup,destination,taxi_type,booking_date,booking_time,status) VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, pickup);
            ps.setString(3, destination);
            ps.setString(4, taxiType);
            ps.setString(5, bookingDate);
            ps.setString(6, bookingTime);
            ps.setString(7, "Booked");

            int result = ps.executeUpdate();

            if(result > 0){

                HttpSession session = request.getSession();
                session.setAttribute("username", username);

                response.sendRedirect("booking-history.html");

            }else{

                response.getWriter().println("<script>");
                response.getWriter().println("alert('Booking Failed');");
                response.getWriter().println("location='book-taxi.html';");
                response.getWriter().println("</script>");

            }

            ps.close();
            con.close();

        }catch(Exception e){

            e.printStackTrace();
            response.getWriter().println(e.getMessage());

        }

    }
}

