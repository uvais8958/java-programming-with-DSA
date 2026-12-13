package Array.Prectice;

import java.util.HashMap;

/**
 * MajorityElementBetter
 */
public class MajorityElementBetter {

    public static void main(String args[]){
        int arr[]={1,1,2,2,1,1,1};
        int n=arr.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num, 0)+1);
        }
        for(int key:map.keySet()){
            if(map.get(key)>n/2){
                System.out.print(key);
            }
        }

    }
}