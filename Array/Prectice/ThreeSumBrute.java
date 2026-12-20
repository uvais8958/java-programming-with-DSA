package Array.Prectice;
import java.util.*;
import java.util.HashSet;
import java.util.Set;

/**
 * ThreeSumBrute
 */
public class ThreeSumBrute {

    public static void main(String args[]){
        int arr[]={-1,0,1,2,-1,-4};
      Set<List<Integer>>set=new HashSet<>();
        int n=arr.length;

        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                  if(arr[i]+arr[j]+arr[k]==0){
                    List<Integer>temp= Arrays.asList(arr[i],arr[j],arr[k]);
                     
                    Collections.sort(temp);
                    set.add(temp);
                  }

                }
            }
        }
        System.out.print(set);

    }
}