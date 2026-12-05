package Array.Prectice;

/**
 * missingNumberBetter
 */
public class missingNumberBetter {


    // public static int missingNumber(int arr[],int N){

    //     int hash[]=new int [N+1];
    //     //mark present elements
    //     for(int i=0;i<arr.length;i++){
    //         hash[arr[i]]=1;
    //     }
    //     //find missing number 
    //     for(int i=1;i<=N;i++){
    //         if(hash[i]==0){
    //             return i;
    //         }
    //     }
    //     return -1;
    // }

    public static int missingNumber(int arr[],int N){

        int [] hash=new int[N+1];
          for(int i=0;i<arr.length;i++){
            hash[arr[i]]=1;
            
          }
          for(int i=1;i<=N;i++){
            if(arr[i]==0){
                return i;
            }
          }
          return -1;
    }
    public static void main(String []args){
        int arr[]={1,3,4,5,6};
        int N=6;

        System.out.print(missingNumber(arr, N));
    }
}