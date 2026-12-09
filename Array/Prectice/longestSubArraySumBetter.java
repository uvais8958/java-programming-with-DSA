package Array.Prectice;

import java.util.HashMap;

public class longestSubArraySumBetter {
    
    public static int longestSubArraySum(int arr[],int k){
        HashMap<Integer,Integer>map=new HashMap<>();
        int sum=0;
        int maxlen=0;
        map.put(0, -1);
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            int remaining=sum-k;
            if(map.containsKey(remaining)){
                int len=i-map.get(remaining);
                maxlen=Math.max(maxlen,len);
            }
            if(!map.containsKey(sum)){
                map.put(sum, i);
            }
        }
        return maxlen;
    }
    public static void main(String args[]){
        int arr[]={1,2,3,1,1,1,1};
        int k=3;
        System.out.print(longestSubArraySum(arr, k));
    }
}
