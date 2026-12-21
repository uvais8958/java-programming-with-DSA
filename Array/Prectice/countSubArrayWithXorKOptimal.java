package Array.Prectice;

import java.util.HashMap;

/**
 * countSubArrayWithXorKOptimal
 */
public class countSubArrayWithXorKOptimal {
       public static int countSubArrayWithK(int arr[],int k){
        HashMap<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int Xor=0;
        int count=0;
        for(int num:arr){
            Xor=Xor^num;
            int required=Xor^k;
            count+=map.getOrDefault(required,0);
            map.put(Xor,map.getOrDefault(Xor, 0)+1);
        }
        return count;

    }
    public static void main(String args[]){
        int arr[]={4,2,2,6,4};
        int k=6;

        System.out.print(countSubArrayWithK(arr, k));
    }
}