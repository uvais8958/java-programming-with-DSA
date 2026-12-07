package Array.Prectice;

import java.util.HashMap;

/**
 * findSingleBetter
 */
public class findSingleBetter {

    public static int findSingle(int arr[]){
        HashMap<Integer,Integer>map=new HashMap<>();
        
        //step1 count frequency
        for(int i=0;i<arr.length;i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }


        //step2:find element with frequency 1
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1){
             return arr[i];
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int arr[]={1,1,2,2,5};
        System.out.print(findSingle(arr));
     
    }
}