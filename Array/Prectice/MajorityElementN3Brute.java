package Array.Prectice;
import java.util.*;
/**
 * MajorityElementN3Brute
 */
public class MajorityElementN3Brute {
         public static  List<Integer>mojorityElement(int []nums){
         int n=nums.length;
         List<Integer>ans=new ArrayList<>();
         for(int i=0;i<n;i++){
            //Avoid duplicate checking
            if(ans.contains(nums[i])){
                continue;
            }
            int count=0;
            for(int j=0;j<n;j++){
                if(nums[i]==nums[j]){
                    count++;

                }
            }
            if(count>3/2){
                ans.add(nums[i]);
            }
         }
         return ans;
         }
    public static void main(String args[]){
        int nums[]={1,2,2,2,3,1,1};
         List<Integer>ans=mojorityElement(nums);
        System.out.print("Majority Element"+ans);
    }
}