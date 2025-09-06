package com.awzpact.locationmaster.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.awzpact.db.ConnectionProvider;
import com.awzpact.locationmaster.domain.Country;

public class CountryDAO {

    // Save country to DB
    public static boolean save(Country country) {
        if (!country.isValid()) {
            return false;
        }

        try (Connection con = ConnectionProvider.getCon()) {
            String query = "INSERT INTO country (countryname, namehindi, countrycode, details) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, country.getCountryname());
            ps.setString(2, country.getNamehindi());
            ps.setInt(3, country.getCountrycode());
            ps.setString(4, country.getDetails());

            int rows = ps.executeUpdate();
            ps.close();
            getAllCountryNames();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    
    public static List<String> getAllCountryNames() {
        List<String> countries = new ArrayList<>();
        try (Connection con = ConnectionProvider.getCon()) {
            String query = "SELECT countryname FROM country ORDER BY countryname ASC";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                countries.add(rs.getString("countryname"));
            }

            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("country List:::::: "+countries);
        return countries;
    }
}
