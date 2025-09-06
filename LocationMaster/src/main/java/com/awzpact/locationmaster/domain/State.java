package com.awzpact.locationmaster.domain;
import lombok.Data;
@Data
public class State {
    private String country_name;
    private String state_name;
    private String name_hindi;
    private String state_code;
    private String detail;

    

    // Validation logic
    public boolean isValid() {
        return !country_name.isEmpty() &&
               !state_name.isEmpty() &&
               !name_hindi.isEmpty() &&
               !state_code.isEmpty() &&
               !detail.isEmpty();
    }
}
