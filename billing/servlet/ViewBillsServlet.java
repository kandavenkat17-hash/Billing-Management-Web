package com.billing.servlet;

import com.billing.dao.BillDAO;
import com.billing.model.Bill;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class ViewBillsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        List<Bill> bills = BillDAO.getAllBills();

        response.setContentType("text/html");
        response.getWriter().println("<h2>All Bills</h2>");
        response.getWriter().println("<table border='1' cellpadding='5'>");
        response.getWriter().println("<tr><th>ID</th><th>Name</th><th>Amount</th><th>Date</th><th>Status</th></tr>");

        for (Bill b : bills) {
            response.getWriter().println("<tr>");
            response.getWriter().println("<td>" + b.getId() + "</td>");
            response.getWriter().println("<td>" + b.getCustomerName() + "</td>");
            response.getWriter().println("<td>" + b.getAmount() + "</td>");
            response.getWriter().println("<td>" + b.getDate() + "</td>");
            response.getWriter().println("<td>" + b.getStatus() + "</td>");
            response.getWriter().println("</tr>");
        }

        response.getWriter().println("</table>");
        response.getWriter().println("<br><a href='bill_form.html'>Back</a>");
    }
}
