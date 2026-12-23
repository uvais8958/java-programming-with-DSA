package Array.Prectice;

import java.util.Arrays;

/**
 * mergeTwoSortedArrayBruteTwoPointer
 */
public class mergeTwoSortedArrayBruteTwoPointer {

    public static void merge(int []arr1,int arr2[]){
            int n=arr1.length;
            int m=arr2.length;
              int left=n-1;
              int right=0;

              System.out.println("Before Swapping");
              System.out.println("arra1"+Arrays.toString(arr1));
              System.out.println("arr2"+Arrays.toString(arr2));

              
                //compare and swap
        while(left>=0 && right<m){
            System.out.println("Comparing"+arr1[left]+" "+"and"+" "+arr2[right]);
            if(arr1[left]>arr2[right]){
                System.out.println("Swapping...");
                int temp=arr1[left];
                arr1[left]=arr2[right];
                arr2[right]=temp;

                  System.out.println("arr1:"+Arrays.toString(arr1));
                System.out.println("arr2:"+Arrays.toString(arr2));
                left--;
                right++;
            }else{
                System.out.println("No swapping needed");
                break;

                
            }
        } 
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        System.out.println("arr1:"+Arrays.toString(arr1));
        System.out.println("arr2:"+Arrays.toString(arr2));

    }
    public static void main(String args[]){
        int arr1[]={1,4,8,10};
        int arr2[]={2,3,9};
       merge(arr1, arr2);       
    }
}