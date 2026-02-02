package com.db.data.utils;

import java.util.Arrays;
import java.util.List;

public class UtilFunctions {

    private UtilFunctions(){}

    public static List<String> getIndianCities() {
        return Arrays.asList(
                "MUMBAI", "DELHI", "BENGALURU", "CHENNAI",
                "KOLKATA", "HYDERABAD", "PUNE", "AHMEDABAD", "JAIPUR", "CHANDIGARH",
                "INDORE", "BHOPAL", "LUCKNOW", "KANPUR",
                "NOIDA", "GURGAON", "FARIDABAD", "PATNA",
                "RANCHI", "BHUBANESWAR", "CUTTACK", "VISAKHAPATNAM",
                "VIJAYAWADA", "GUNTUR", "COIMBATORE"
        );
    }
}
