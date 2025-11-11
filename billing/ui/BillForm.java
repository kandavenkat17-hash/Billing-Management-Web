package com.billing.ui;

import javax.swing.*;
import com.billing.dao.BillDAO;
import com.billing.model.Bill;
import java.awt.event.*;
import java.util.*;

public class BillForm extends JFrame {
    JTextField txtName, txtAmount, txtDate, txtStatus;
    JButton btnSave, btnView;

    public BillForm() {
        setTitle("Billing System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lbl1 = new JLabel("Customer Name:");
        lbl1.setBounds(30, 30, 100, 30);
        add(lbl1);
        txtName = new JTextField();
        txtName.setBounds(150, 30, 150, 30);
        add(txtName);

        JLabel lbl2 = new JLabel("Amount:");
        lbl2.setBounds(30, 70, 100, 30);
        add(lbl2);
        txtAmount = new JTextField();
        txtAmount.setBounds(150, 70, 150, 30);
        add(txtAmount);

        JLabel lbl3 = new JLabel("Date (YYYY-MM-DD):");
        lbl3.setBounds(30, 110, 150, 30);
        add(lbl3);
        txtDate = new JTextField();
        txtDate.setBounds(180, 110, 120, 30);
        add(txtDate);

        JLabel lbl4 = new JLabel("Status:");
        lbl4.setBounds(30, 150, 100, 30);
        add(lbl4);
        txtStatus = new JTextField();
        txtStatus.setBounds(150, 150, 150, 30);
        add(txtStatus);

        btnSave = new JButton("Save Bill");
        btnSave.setBounds(50, 200, 100, 30);
        add(btnSave);

        btnView = new JButton("View Bills");
        btnView.setBounds(200, 200, 120, 30);
        add(btnView);

        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Bill bill = new Bill();
                bill.setCustomerName(txtName.getText());
                bill.setAmount(Double.parseDouble(txtAmount.getText()));
                bill.setDate(txtDate.getText());
                bill.setStatus(txtStatus.getText());

                if (BillDAO.saveBill(bill)) {
                    JOptionPane.showMessageDialog(null, "Bill Saved Successfully!");
                } else {
                    JOptionPane.showMessageDialog(null, "Error saving bill!");
                }
            }
        });

        btnView.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                java.util.List<Bill> list = BillDAO.getAllBills();
                StringBuilder sb = new StringBuilder();
                for (Bill b : list) {
                    sb.append(b.getId() + " - " + b.getCustomerName() + " - " + b.getAmount() + " - " + b.getStatus() + "\n");
                }
                JOptionPane.showMessageDialog(null, sb.toString());
            }
        });
    }

    public static void main(String[] args) {
        new BillForm().setVisible(true);
    }
}
