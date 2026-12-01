package Array.Prectice;

import java.util.ArrayList;

/**
 * unionTwoSortedOptimal
 */
public class unionTwoSortedOptimal {
       public static ArrayList<Integer> findUnion(int arr1[],int arr2[]){
        int n=arr1.length;
        int m=arr2.length;
        int i=0;
        int j=0;
        ArrayList<Integer>union=new ArrayList<>();
        while(i<n && j<m){
            if(arr1[i]<=arr2[j]){
                if(union.isEmpty()||union.get(union.size()-1)!=arr2[j]){
                    union.add(arr1[i]);
                }i++;
            }else{
                if(union.isEmpty()|| union.get(union.size()-1)!=arr2[j]){
                    union.add(arr2[j]);
                }
                j++;
            }
        }
        //Remaining elements of arr2
        while(j<m){
            if(union.isEmpty()||union.get(union.size()-1)!=arr2[j]){
                union.add(arr2[j]);
            }
            j++;
        }
        return union;
       }
    public static void main(String args[]){
        int arr1[]={1,2,3,4,5};
        int arr2[]={2,3,4,5,6};
        System.out.print(findUnion(arr1, arr2));

    }
}