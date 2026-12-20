package Array.Prectice;

import java.text.CollationElementIterator;
import java.util.*;

/**
 * ThreeSumBetter
 */
public class ThreeSumBetter {

    public static void main(String args[]){
        int arr[]={-1,0,1,2,-1,-4};
        Set<List <Integer>>answer=new HashSet<>();
        int n=arr.length;
        for(int i=0;i<n;i++){
            Set <Integer>hashSet=new HashSet<>();
            for(int j=i+1;j<n;j++){
                int third=-(arr[i]+arr[j]);
                if(hashSet.contains(third)){
                    List<Integer>temp=Arrays.asList(arr[i],arr[j],third);
                    Collections.sort(temp);
                    answer.add(temp);
                }
                hashSet.add(arr[j]);

            }

        }
        System.out.print(answer);
    
    }
}