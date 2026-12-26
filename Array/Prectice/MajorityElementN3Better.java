package Array.Prectice;
import java.util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * MajorityElementN3Better
 */
public class MajorityElementN3Better {
   public static List<Integer>mojorityElement(int nums[]){
    int n=nums.length;
    HashMap<Integer,Integer>map=new HashMap<>();
    List<Integer>ans=new ArrayList<>();
    for(int num:nums){
        map.put(num, map.getOrDefault(num, 0)+1);


    }
    for(int key:map.keySet()){
        if(map.get(key)>n/3){

            ans.add(key);
        }
    }
    return ans;
   }
    public static void main(String args[]){
           int nums[]={1,2,2,2,3,1,1};
         List<Integer>ans=mojorityElement(nums);
        System.out.print("Majority Element"+" "+ans);
    }

}