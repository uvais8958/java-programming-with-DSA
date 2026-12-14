package Array.Prectice;

/**
 * MaximumProductBrute
 */
public class MaximumProductBrute {

    public static void main(String args[]){
        int arr[]={2,3,-2,4};
        int n=arr.length;
        int maxProduct=Integer.MIN_VALUE;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int product=1;
                for(int k=i;k<=j;k++){
                    product*=arr[k];
                }
                maxProduct=Math.max(maxProduct,product);
            }
        }
        System.out.print(maxProduct);
    }
}