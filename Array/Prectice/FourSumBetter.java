package Array.Prectice;
import java.util.*;
/**
 * FourSumBetter
 */
public class FourSumBetter {

    public static List<List<Integer>> fourSum(int arr[],int target){
           int n=arr.length;
           Set<List<Integer>>answer=new HashSet<>();
           for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
             Set <Long>hahSet=new HashSet<>();
             for(int k=j+1;k<n;k++){

                long fourth=(long)target
                -arr[i]-arr[j]-arr[k];
                
                if(hahSet.contains(fourth)){
                    List<Integer>temp=Arrays.asList(arr[i],arr[j],arr[k],(int)fourth);
                    Collections.sort(temp);
                    answer.add(temp);
                }
                hahSet.add((long)arr[k]);
             }
            }
           }
           return new ArrayList<>(answer);
    }
    public static void main(String args[]){
        int arr[]={1,0,-1,0,-2,2};
        int target=0;
        System.out.println(fourSum(arr,target));
    }
}