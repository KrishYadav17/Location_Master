package com.awzpact.locationmaster.domain;
import lombok.Data;
@Data
public class Country {

    private String countryname;
    private String namehindi;
    private Integer countrycode;
    private String details;


    // --- Validation Logic ---
    public boolean isValid() {
        return countryname != null && !countryname.isEmpty()
                && namehindi != null && !namehindi.isEmpty()
                && countrycode != null
                && details != null && !details.isEmpty();
    }
}
