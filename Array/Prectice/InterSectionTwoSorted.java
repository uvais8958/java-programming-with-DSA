package Array.Prectice;

import java.util.ArrayList;

/**
 * InterSectionTwoSorted
 */
public class InterSectionTwoSorted {

    public static ArrayList<Integer> intersect(int arr1[],int arr2[]){
        ArrayList<Integer>ans=new ArrayList<>();
        int n=arr1.length;
        int m=arr2.length;
        boolean[] visited=new boolean[m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr1[i]==arr2[j] && !visited[j]){
                    ans.add(arr1[i]);
                    visited[j]=true;
                    break;
                }
                if(arr2[j]>arr1[i]){
                    break;
                }
            }
        }
        return ans;
    }
    public static void main(String args[]){
        int arr1[]={1,2,2,3,4,5};
        int arr2[]={2,2,3,4,6};
        System.out.print(intersect(arr1, arr2));
    }
}