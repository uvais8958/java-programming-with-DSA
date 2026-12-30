package Array.Prectice;

import java.util.ArrayList;
import java.util.Collections;

/**
 * LeaderInArrayOptimal
 */
public class LeaderInArrayOptimal {

    public static void main(String args[]){
        int arr[]={10,22,12,3,0,6};
        ArrayList<Integer>ans=new ArrayList<>();
        int maxRight=Integer.MIN_VALUE;

        //right to left treverse
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]>=maxRight){
                ans.add(arr[i]);
                maxRight=arr[i];
            }

        }
        //Reverse answer to get original order
        Collections.reverse(ans);
        System.out.println("Leaders:"+ans);
    }
}