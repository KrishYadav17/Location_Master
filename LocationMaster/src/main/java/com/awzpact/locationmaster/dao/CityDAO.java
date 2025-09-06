package com.awzpact.locationmaster.dao;

import com.awzpact.locationmaster.domain.City;
import com.awzpact.db.ConnectionProvider;

import javax.swing.JOptionPane;
import java.sql.*;
import java.util.ArrayList;

public class CityDAO {

    // ✅ Save a City
    public static boolean save(City c) {
        if (!c.isValid()) {
            return false; // Validation failed
        }

        try (Connection con = ConnectionProvider.getCon()) {
            if (con == null) {
                JOptionPane.showMessageDialog(null, "Database connection failed!");
                return false;
            }

            String query = "INSERT INTO city (country_name, state_name, city_name, name_hindi, city_code, details) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, c.getCountry_name());
            pst.setString(2, c.getState_name());
            pst.setString(3, c.getCity_name());
            pst.setString(4, c.getName_hindi());
            pst.setString(5, c.getCity_code());
            pst.setString(6, c.getDetail());

            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error saving city: " + e.getMessage());
            return false;
        }
    }

    

 
   
}
