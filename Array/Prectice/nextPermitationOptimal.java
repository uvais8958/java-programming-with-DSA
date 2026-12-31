package Array.Prectice;

import java.util.Arrays;

/**
 * nextPermitationOptimal
 */
public class nextPermitationOptimal {

    public static void nextPermitation(int arr[]){
        int n=arr.length;
        //setp1 find break point 
        int index=-1;

        for(int i=n-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                index=i;
                break;
            }
        }
        //step2 greater element and swap
        if(index!=-1){
            for(int i=n-1;i>index;i--){
                if(arr[i]>arr[index]){
                    int temp=arr[i];
                    arr[i]=arr[index];
                    arr[index]=temp;
                    break;

                }
            }
        }

        //step3 Reverse right position
        int start=index+1;
        int end=n-1;

        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
    public static void main(String args[]){
        int arr[]={1,2,3};
        nextPermitation(arr);
         System.out.println(Arrays.toString(arr));
    }
}