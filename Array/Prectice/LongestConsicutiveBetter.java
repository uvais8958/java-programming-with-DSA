package Array.Prectice;

import java.util.Arrays;

/**
 * LongestConsicutiveBetter
 */
public class LongestConsicutiveBetter {

    static int longestConse(int arr[]){
        if(arr.length==0) return 0;
        Arrays.sort(arr);

        int count=1;
        int longest=1;

        for(int i=1;i<arr.length;i++){
            if(arr[i]==arr[i-1]){
                continue;
            }else if(arr[i]==arr[i-1]+1){
                count++;
            }
            else{
                count=1;
            }
            longest=Math.max(longest, count);
        }
        return longest;
    }
    public static void main(String args[]){
        int []arr={100,4,200,1,3,2};
        System.out.print(longestConse(arr));
    }
}