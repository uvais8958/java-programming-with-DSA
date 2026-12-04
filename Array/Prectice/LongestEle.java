package Array.Prectice;

public class LongestEle {
    public static void main(String args[]){
        int arr[]={3,2,1,4,5};
       int  largest=arr[0];
       for(int i=0;i<arr.length;i++){
        if(arr[i]>=largest){
            largest=arr[i];
        }
       
       }
 System.out.print(largest);
    }
}
