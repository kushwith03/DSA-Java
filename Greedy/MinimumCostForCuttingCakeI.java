package Greedy;

import java.util.*;

// LeetCode #3218: Minimum Cost for Cutting Cake I (Medium)
public class MinimumCostForCuttingCakeI {
    public int minimumCost(int m, int n, int[] horizontalCut, int[] verticalCut) {
        int hp=1;
        int vp=1;
        int hptr=0;
        int vptr=0;
        Arrays.sort(horizontalCut);
        Arrays.sort(verticalCut);
        int i=0;
        while(i<horizontalCut.length/2){
            int temp=horizontalCut[i];
            horizontalCut[i]=horizontalCut[horizontalCut.length-1-i];
            horizontalCut[horizontalCut.length-1-i]=temp;
            i++;
        }
        i=0;
        while(i<verticalCut.length/2){
            int temp=verticalCut[i];
            verticalCut[i]=verticalCut[verticalCut.length-1-i];
            verticalCut[verticalCut.length-1-i]=temp;
            i++;
        }
        int cost=0;
        while(hptr<horizontalCut.length && vptr<verticalCut.length){
            if(horizontalCut[hptr]>verticalCut[vptr]){
                cost=cost+horizontalCut[hptr]*(vptr+1);
                hp++;
                hptr++;
            }else{
                cost=cost+verticalCut[vptr]*(hptr+1);
                vp++;
                vptr++;
            }
        }
        while(hptr<horizontalCut.length){
            cost=cost+horizontalCut[hptr]*(vptr+1);
            hp++;
            hptr++;
        }
        while(vptr<verticalCut.length){
            cost=cost+verticalCut[vptr]*(hptr+1);
            vp++;
            vptr++;
        }
        return cost;
    }
}
