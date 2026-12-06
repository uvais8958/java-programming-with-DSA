package Array.Prectice;

public class missingNumberOptXor {
    
public static int  missingNumber(int arr[]){
    int n=arr.length;
    int xor=0;
    for(int i=0;i<n;i++){
        xor=xor^i^arr[i];
    }
    return xor^n;
}
    public static void main(String args[]){
        int arr[]={3,0,1};
        System.out.print(missingNumber(arr));
    }
}
