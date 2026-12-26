package Array.Prectice;

import java.util.ArrayList;
import java.util.List;

/**
 * MajorityElementN3Optimal
 */
public class MajorityElementN3Optimal {

       public static List<Integer>mojorityElement(int nums[]){
           int n=nums.length;
        int condidate1=0;
        int condidate2=0;

        int count1=0;
        int count2=0;

        //step1 find condidates
        for(int num:nums){

            if(count1==0 && num!=condidate2){
                condidate1=num;
                count1++;
            }
            else if(count2==0 && num!=condidate1){
                condidate2=num;
                count2++;
            }
            else if(num==condidate1){
                count1++;
            }
            else if(num==condidate2){
                count2++;
            }
            else{
                count1--;
                count2--;
            }
        }
        //step2 verify condidates
        count1=0;
        count2=0;

        for(int num:nums){
            if(num==condidate1){
                count1++;
            }
            else if(num==condidate2){
                count2++;
            }
        }
        List<Integer>ans=new ArrayList<>();
        if(count1>n/3){
            ans.add(condidate1);
        }
        if(count2>n/3){
            ans.add(condidate2);
        }
        return ans;


} 
    
    
    public static void main(String args[]){
           int nums[]={1,2,2,2,3,1,1};
         List<Integer>ans=mojorityElement(nums);
        System.out.print("Majority Element"+" "+ans);
    }
}