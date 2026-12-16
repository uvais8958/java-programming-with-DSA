package Array.Prectice;

/**
 * ReversPairsAprBrute
 */
public class ReversPairsAprBrute {

    public static int reversePair(int arr[]){

        int count=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>2L*arr[j]){
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String args[]){
        int arr[]={2,4,3,5,1};
      System.out.print(reversePair(arr));
    }
}