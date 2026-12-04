package Array.Prectice;

/**
 * missingNumber
 */
public class missingNumber {

    // public static int missingN(int arr[],int N){
    //     for(int i=1;i<=N;i++){
    //         boolean found=false;
    //         for(int j=0;j<arr.length;j++){
    //            if(arr[j]==i){
    //          found=true;
    //          break;
    //            }
    //         }
    //         if(!found){
    //             return i;
    //         }
    //     }
    //     return -1;
    // }




    //2nd time
    public static int missingN(int arr[],int N){
        for(int i=1;i<=N;i++){
            boolean found=false;
            for(int j=0;j<arr.length;j++){
                if(arr[j]==i){
                    found=true;
                    break;
                }
            }
            if(!found){
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int arr[]={1,3,4,5,6};
        int N=6;
        System.out.print(missingN(arr, N));
    }
}