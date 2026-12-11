package Array.Prectice;

import java.util.Arrays;
import java.util.HashMap;

/**
 * TwoSumBetter
 */
public class TwoSumBetter {

    public static int[] twoSum(int arr[],int target){
        HashMap<Integer,Integer>map=new HashMap<>();

        for(int i=0;i<arr.length;i++){
           
            int remaining=target-arr[i];

            if(map.containsKey(remaining)){
                return new int[]{map.get(remaining),i};
            }
            map.put(arr[i],i);
        }
        return new int[]{-1,-1};
    }
    public static void main(String args[]){
        int arr[]={2,6,5,8,11};
        int target=14;
        System.out.print(Arrays.toString(twoSum(arr, target)));
    }
}