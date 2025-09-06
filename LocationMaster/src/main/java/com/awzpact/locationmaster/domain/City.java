package com.awzpact.locationmaster.domain;

import javax.swing.JOptionPane;
import lombok.Data;
@Data

public class City {

    private String country_name;
    private String state_name;
    private String city_name;
    private String name_hindi;
    private String city_code;
    private String detail;

  
    // Validation Method
    public boolean isValid() {
        if (country_name.isEmpty() || country_name.equals("-- Select Country --")) {
            JOptionPane.showMessageDialog(null, "Please select a valid country.");
            return false;
        }
        if (state_name.isEmpty() || state_name.equals("-- Select State --")) {
            JOptionPane.showMessageDialog(null, "Please select a valid state.");
            return false;
        }
        if (city_name.isEmpty()) {
            JOptionPane.showMessageDialog(null, "City name cannot be empty.");
            return false;
        }
        if (name_hindi.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Hindi name cannot be empty.");
            return false;
        }
        if (city_code.isEmpty()) {
            JOptionPane.showMessageDialog(null, "City code cannot be empty.");
            return false;
        }
        if (detail.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Details field cannot be empty.");
            return false;
        }
        return true;
    }
}
