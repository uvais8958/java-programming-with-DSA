package Array.Prectice;
import java.util.*;
/**
 * FourSumOptimal
 */
public class FourSumOptimal {

    public static List<List<Integer>>fourSum(int arr[],int target){
        int n=arr.length;
        List<List<Integer>>ans=new ArrayList<>();
        Arrays.sort(arr);

        for(int i=0;i<n;i++){
            //skip dupliacate first element
            if(i>0 && arr[i]==arr[i-1]){
                continue;
            }
            for(int j=i+1;j<n;j++){
                //skip duplicate second element
                if(j>i && arr[j]==arr[j-1]){
                    continue;
                }
                int k=j+1;
                int l=n-1;
                while(k<l){
                    long sum=(long)arr[i]+arr[j]+arr[k]+arr[l];

                    if(sum<target){
                        k++;
                    }
                    else if(sum>target){
                        l--;
                    }
                    else{
                        ans.add(Arrays.asList(arr[i],arr[j],arr[k],arr[l]));
                        k++;
                        l--;

                        //skip duplicate third element
                        while(k<l && arr[k]==arr[k-1]){
                            k++;
                        }

                        //skip duplicate fourth elemnt
                        while(k<l && arr[l]==arr[l+1]){
                            l--;
                        }
                    }
                }
            }
        }
        return ans;
    }
    public static void main(String args[]){
        int arr[]={1,0,-1,0,-2,2};
        int target=0;
        System.out.println(fourSum(arr,target));
    }
}