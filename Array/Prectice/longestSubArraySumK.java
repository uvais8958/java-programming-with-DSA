package Array.Prectice;

/**
 * longestSubArraySumK
 */
public class longestSubArraySumK {

    public static int longestSubArraySum(int arr[],int k){
     
        int maxLen=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];

                if(sum==k){
                    int len=j-i+1;
                    maxLen=Math.max(maxLen, len);
                }
            }
        }
        return maxLen;
    }
    public static void main(String args[]){
        int arr[]={1,2,3,1,1,1};
        int k=3;
        System.out.print(longestSubArraySum(arr, k));
    }
}