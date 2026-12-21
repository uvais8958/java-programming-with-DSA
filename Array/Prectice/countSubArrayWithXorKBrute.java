package Array.Prectice;

/**
 * countSubArrayWithXorKBrute
 */
public class countSubArrayWithXorKBrute {

public static int countSubArray(int arr[],int k){
    int count=0;
    int n=arr.length; 
    for(int i=0;i<n;i++){
          int Xor=0;
          for(int j=i;j<n;j++){
            Xor=Xor^arr[j];
            if(Xor==k){
                count++;
            }
          }
      }
      return count;
}

    public static void main(String args[]){
    
    int arr[]={4,2,2,6,4};
    int k=6;
    System.out.print(countSubArray(arr, k));
    

}
}