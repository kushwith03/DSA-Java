package Strings;

import java.util.*;

// LeetCode #3280: Convert Date to Binary (Easy)
public class ConvertDateToBinary {
    public String convertDateToBinary(String date) {
        
        String[] parts = date.split("-");
        
        // Parse each part as an integer
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);
        
        // Convert each part to binary representation without leading zeroes
        String yearBinary = Integer.toBinaryString(year);
        String monthBinary = Integer.toBinaryString(month);
        String dayBinary = Integer.toBinaryString(day);
        
        // Concatenate the binary representations in year-month-day order
       return yearBinary + "-" + monthBinary + "-" + dayBinary;
    }
}
