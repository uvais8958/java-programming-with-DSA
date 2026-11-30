package Array.Prectice;
import java.util.*;
/**
 * unionTwoStoredArray
 */
public class unionTwoStoredArray {

    public static void main(String args[]){
        int arr1[]={1,2,3,4,5};
        int arr2[]={2,3,4,4,5,5,6};
       HashSet<Integer> set=new HashSet<>();
            
       //First array
       for(int i=0;i<arr1.length;i++){
        set.add(arr1[i]);
       }

       //second array
       for(int i=0;i<arr2.length;i++){
        set.add(arr2[i]);
       }

       //store elements in arrayList
       ArrayList<Integer>union=new ArrayList<>(set);
       System.out.print(union);

    }
}