package Array.Prectice;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * ReversePairsApprOptimal
 */
public class ReversePairsApprOptimal {

    public static int reversePair(int arr[]){
        return mergeSort(arr,0,arr.length-1);
    }
    public static int  mergeSort(int arr[],int low ,int high){
       
        if(low>=high){
            return 0;
        }
       
        int mid=low+(high-low)/2;
        int count=0;
        count+=mergeSort(arr, low, mid);
        count+=mergeSort(arr, mid+1,high );
        count+=countPair(arr,low,mid,high);
        merge(arr, low,mid, high);
        return count;
    }

    //counts pairs
    public static int countPair(int []arr,int low,int mid,int high){
    
        int right=mid+1;
        int count=0;

        for(int i=low;i<=mid;i++){
            while(right<=high && arr[i]>2L*arr[right]){
             right++;
            }
            count+=right-(mid+1);
        }
        return count;
    }

    //merge two sorted halves
    public static void merge(int arr[],int low,int mid,int high){
        ArrayList<Integer>temp=new ArrayList<>();
        int left=low;
        int right=mid+1;

        while(left<=mid && right<=high){
            if(arr[left]<=arr[right]){
                temp.add(arr[left]);
                left++;
            }else{
                temp.add(arr[right]);
                right++;
            }
        }
        while(left<=mid){
            temp.add(arr[left]);
            left++;
        }
        while(right<=high){
            temp.add(arr[right]);
            right++;
        }

        //copy sorted elements back
        for(int i=low;i<=high;i++){
            arr[i]=temp.get(i -low);
        }
    }
    public static void main(String args[]){
        int arr[]={1,3,2,3,1};
        int result=reversePair(arr);
        System.out.println("Numbers of reverse pairs:"+ " "+result);
        System.out.println("Sorrted Array:"+ " "+Arrays.toString(arr));
         
    }
}