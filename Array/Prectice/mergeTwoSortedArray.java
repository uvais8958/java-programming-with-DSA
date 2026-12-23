package Array.Prectice;

import java.util.Arrays;

/**
 * mergeTwoSortedArray
 */
public class mergeTwoSortedArray {
    public static void main(String args[]){
              
            int []arr1={1,4,8,10};
            
            int arr2[]={2,3,9};
    
            int n=arr1.length;
            int m=arr2.length;
            //create third array
            int []temp=new int[n+m];
           //copy1
            for(int i=0;i<n;i++){
            temp[i]=arr1[i];
        }

        //copy2
        for(int j=0;j<m;j++){
            temp[n+j]=arr2[j];
        }
        //Sort 
        Arrays.sort(temp);
        //copy back to arr1
        System.out.println("After Sorting");
        System.out.println(Arrays.toString(temp));

        //copy elements into arr1
        for(int i=0;i<n;i++){
            arr1[i]=temp[i];
        }

        //copy back to arr2
        for(int j=0;j<m;j++){
            arr2[j]=temp[n+j];
        }

        //print final arrays
        System.out.println("Array 1:");
        System.out.println(Arrays.toString(arr1));
        System.out.println("Arrays2:");
        System.out.println(Arrays.toString(arr2));
    }
}