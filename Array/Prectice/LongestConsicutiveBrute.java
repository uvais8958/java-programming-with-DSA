package Array.Prectice;

/**
 * LongestConsicutiveBrute
 */
public class LongestConsicutiveBrute {

    static boolean linearSearch(int []arr,int num){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==num){
                return true;
            }
        }
        return false;
    }
    static int longestConsicutive(int arr[]){
        int longest=0;

        for(int i=0;i<arr.length;i++){
            int x=arr[i];
            int count=1;

            while (linearSearch(arr, x+1)) {
                x++;
                count++;
                
            }
            longest=Math.max(longest, count);
        }
        return longest;
    }
    public static void main(String args[]){
        int arrp[]={100,4,200,1,3,2};
        System.out.println(longestConsicutive(arrp));

    }
}