package Array.Prectice;

import java.util.HashSet;
import java.util.Set;
import java.util.*;
/**
 * FourSumBrute
 */
public class FourSumBrute {


     public static void main(String args[]){
        int arr[]={1,0,-1,0,-2,2};
        int target=0;
        int n=arr.length;
        Set<List<Integer>>ans=new HashSet<>();
        
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    for(int l=k+1;l<n;l++){
                        long sum=(long)arr[i]+arr[j]+arr[k]+arr[l];

                        if(sum==target){
                            List<Integer>temp=Arrays.asList(arr[i],arr[j],arr[k],arr[l]);
                            Collections.sort(temp);
                            ans.add(temp);
                        }
                    }
                }
            }
        }
        System.out.println(ans);
    }
}
