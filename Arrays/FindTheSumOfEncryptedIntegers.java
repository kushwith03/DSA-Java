package Arrays;

import java.util.*;

// LeetCode #3079: Find the Sum of Encrypted Integers (Easy)
public class FindTheSumOfEncryptedIntegers {
    public int sumOfEncryptedInt(int[] nums) {
        int index=0;
        int sum=0;
        for(int i=0;i<nums.length;i++){
            int l;
            int count=0;
            int max=0;
            int n=0;
            while(nums[index]>0){
                l=nums[index]%10;
                nums[index]=nums[index]/10;
                count++;
                if(l>max){
                    max=l;
                }
            }
            for(int j=0;j<count;j++){
                n=n*10+max;
            }
            nums[index]=n;
            sum=sum+nums[index];
            index++;
        } 
        return sum;
    }
}
