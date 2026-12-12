package Array.Prectice;

import java.util.Arrays;

/**
 * SortedArrayBrute
 */
public class SortedArrayBrute {

    public static void main(String args[]){
        int arr[]={2,1,0,1,2,0};
        
        //Array built in function
        Arrays.sort(arr);
        System.out.print(Arrays.toString(arr));
    }
}