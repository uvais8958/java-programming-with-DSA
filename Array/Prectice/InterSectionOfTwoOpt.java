package Array.Prectice;

import java.util.ArrayList;

/**
 * InterSectionOfTwoOpt
 */
public class InterSectionOfTwoOpt {
      public static ArrayList<Integer> interSec(int arr1[],int arr2[]){
        ArrayList<Integer>ans=new ArrayList<>();
        int n=arr1.length;
        int m=arr2.length;
        int i=0;
        int j=0;
        while(i<n && j<m){
                 if(arr1[i]<arr2[j]){
                    i++;
                 }
                 else if(arr2[j]<arr1[i]){
                    j++;
                 }else{
                    ans.add(arr1[i]);
                    i++;
                    j++;
                 }
        }
        return ans;


      }
    public static void main(String args[]){
        int arr1[]={1,2,3,4,5};
        int arr2[]={2,3,4,6};
              System.out.print(interSec(arr1, arr2));
    }
}