package Array.Prectice;

/**
 * missingNumberOptimal
 */
public class missingNumberOptimal {


    public static int missingNum(int arr[]){
        int n=arr.length;
        int totalSum=n*(n+1)/2;
        int arraySum=0;

        for(int i=0;i<n;i++){
            arraySum+=arr[i];
        }
        return totalSum-arraySum;
    }

    public static void main(String args[]){
        int arr[]={3,0,1};
        System.out.print(missingNum(arr));
    }
}