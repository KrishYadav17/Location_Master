package com.awzpact.locationmaster.dao;

import com.awzpact.locationmaster.domain.SignUp;
import com.awzpact.db.ConnectionProvider;

import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

public class SignUpDAO {

    public boolean save(SignUp user) {
        if (!user.isValid()) {
            JOptionPane.showMessageDialog(null, "Invalid signup details!");
            return false;
        }

        try {
            Connection con = ConnectionProvider.getCon();
            if (con == null) {
                JOptionPane.showMessageDialog(null, "Database connection failed!");
                return false;
            }

            String sql = "INSERT INTO signup (name, phoneno, email, password) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, user.getName());
            ps.setString(2, user.getPhoneno());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getPassword());

            int rows = ps.executeUpdate();
            ps.close();
            con.close();

            return rows > 0;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error saving user: " + e.getMessage());
            return false;
        }
    }
}
