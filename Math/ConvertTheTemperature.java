package Math;

import java.util.*;

// LeetCode #2469: Convert the Temperature (Easy)
public class ConvertTheTemperature {
    public double[] convertTemperature(double celsius) {
        double[] array=new double[2];
        double k;
        double f;
        k=celsius+273.15;
        f=celsius*1.80+32.00;
        array[0]=k;
        array[1]=f;
        return array;
        
    }
}
