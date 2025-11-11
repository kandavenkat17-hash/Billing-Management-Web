package com.billing.dao;
import com.billing.model.Bill;
import com.billing.util.DBConnection;
import java.sql.*;
import java.util.*;

public class BillDAO {

    public static boolean saveBill(Bill bill) {
        boolean result = false;
        String sql = "INSERT INTO bills (customer_name, amount, date, status) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bill.getCustomerName());
            ps.setDouble(2, bill.getAmount());
            ps.setString(3, bill.getDate());
            ps.setString(4, bill.getStatus());

            result = ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public static List<Bill> getAllBills() {
        List<Bill> list = new ArrayList<>();
        String sql = "SELECT * FROM bills";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Bill b = new Bill();
                b.setId(rs.getInt("id"));
                b.setCustomerName(rs.getString("customer_name"));
                b.setAmount(rs.getDouble("amount"));
                b.setDate(rs.getString("date"));
                b.setStatus(rs.getString("status"));
                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
