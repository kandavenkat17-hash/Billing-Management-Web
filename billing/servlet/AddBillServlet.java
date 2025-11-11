package com.billing.servlet;

import com.billing.dao.BillDAO;
import com.billing.model.Bill;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AddBillServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String customerName = request.getParameter("customerName");
        double amount = Double.parseDouble(request.getParameter("amount"));
        String date = request.getParameter("date");
        String status = request.getParameter("status");

        Bill bill = new Bill();
        bill.setCustomerName(customerName);
        bill.setAmount(amount);
        bill.setDate(date);
        bill.setStatus(status);

        boolean success = BillDAO.saveBill(bill);

        response.setContentType("text/html");
        if (success) {
            response.getWriter().println("<h3>Bill saved successfully!</h3>");
        } else {
            response.getWriter().println("<h3>Error saving bill.</h3>");
        }
        response.getWriter().println("<a href='bill_form.html'>Back</a>");
    }
}
