package Array.Prectice;

import java.util.ArrayList;

/**
 * LeadersInArrayBrute
 */
public class LeadersInArrayBrute {

    public static void main(String args[]){
        int arr[]={10,22,12,3,0,6};
        ArrayList<Integer>ans=new ArrayList<>();

        for(int i=0;i<arr.length;i++){
            boolean leader=true;

            for(int j=i+1;j<arr.length;j++){

                if(arr[j]>arr[i]){
                    leader=false;
                    break;
                }
            }
            if(leader){
                ans.add(arr[i]);
            }
        }
        System.out.println("leaders"+ans);
    }
}