package Array.Prectice;

/**
 * longestSumArraySumKOptimal
 */
public class longestSumArraySumKOptimal {

    public static int logestSumArraySumK(int arr[],int k){
           //window ka starting index
        int left=0;
        //current window ka sum
        int sum=0;
        //longest subArray ki length
        int maxLen=0;

        for(int right=0;right<arr.length;right++){
            sum+=arr[right];
            while (sum>k && left<=right) {
                 sum-=arr[left];
                 left++;
            }
            if(sum==k){
                int len=right-left+1;
               maxLen= Math.max(maxLen,len);
            }
        }
        return maxLen;
    }
    public static void main(String args[]){
        int arr[]={1,2,3,1,1,1};
        int k=3;
        System.out.println("Print a longest Sum K Approach Optimal Sliding window");
        System.out.print("longest sub array is here=>"+" "+logestSumArraySumK(arr, k));
    }
}