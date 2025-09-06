 package com.awzpact.locationmaster.dao;

import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import com.awzpact.db.ConnectionProvider;
import com.awzpact.locationmaster.domain.State;
import java.util.List;

public class StateDAO {

    public static List<String> getStatesByCountry() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // Save method
    public boolean save(State s) {
        if (!s.isValid()) {
            JOptionPane.showMessageDialog(null, "All fields must be filled.");
            return false;
        }

        try (Connection con = ConnectionProvider.getCon(); PreparedStatement pst = con.prepareStatement(
                "INSERT INTO state (country_name, state_name, name_hindi, state_code, details) VALUES (?, ?, ?, ?, ?)")) {
            pst.setString(1, s.getCountry_name());
            pst.setString(2, s.getState_name());
            pst.setString(3, s.getName_hindi());
            pst.setString(4, s.getState_code());
            pst.setString(5, s.getDetail());

            return pst.executeUpdate() > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error saving state: " + e.getMessage());
            return false;
        }
    }

    // Load all country names for combo box
    public ArrayList<String> getAllCountries() {
        ArrayList<String> countries = new ArrayList<>();
        try (Connection con = ConnectionProvider.getCon(); PreparedStatement pst = con.prepareStatement("SELECT DISTINCT country_name FROM country ORDER BY country_name ASC"); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                countries.add(rs.getString("country_name"));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading countries: " + e.getMessage());
        }
        return countries;
    }
    public static List<String> getAllStateNames() {
    List<String> states = new ArrayList<>();
    try (Connection con = ConnectionProvider.getCon()) {
        String query = "SELECT state_name FROM state ORDER BY state_name ASC";
        PreparedStatement ps = con.prepareStatement(query);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            states.add(rs.getString("state_name"));
        }

        rs.close();
        ps.close();
    } catch (Exception e) {
        e.printStackTrace();
    }

    System.out.println("State List :::::: " + states);
    return states;
}

}
