package Array.Prectice;

import java.util.*;
/**
 * mergeOverlapingBrute
 */
public class mergeOverlapingBrute {


    public static int [][]merge(int [][]intervals){

        Arrays.sort(intervals,(a,b)->Integer.compare(a[0], b[0]));

        List<int[]> ans=new ArrayList<>();

        for(int i=0;i<intervals.length;i++){
            int start=intervals[i][0];
            int end=intervals[i][1];

            //Already merged interval ko skip karo
            if(!ans.isEmpty()&& start<=ans.get(ans.size()-1)[1]){
                int []last=ans.get(ans.size()-1);
                last[1]=Math.max(last[1], end);
            }else{
                ans.add(new int[]{start,end});
            }
        
        }

        return ans.toArray(new int[]{start,end});

        

    }

    public static void main(String args[]){
     int intervals[][]={
        {1,3},
        {2,6},
        {8,10},
        {15,18}
     };


        
}
}