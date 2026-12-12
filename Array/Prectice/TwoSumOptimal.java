package Array.Prectice;

import java.lang.reflect.Array;
import java.util.Arrays;

/**
 * TwoSumOptimal
 */
public class TwoSumOptimal {

    public static void main(String args[]){
        int arr[]={2,4,6,5,8,11};
        int target=14;
        
        Arrays.sort(arr);
        int left=0;
        int right=arr.length-1;

        while(left<right){
            int sum=arr[left]+arr[right];
            if(sum==target){
                System.out.print("pair is found");
                return ;
            }
            else if(sum<target){
                left++;
            }else{
                right--;
            }
        }
        System.out.print("pair is not found");

    }
}