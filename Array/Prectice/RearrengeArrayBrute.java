package Array.Prectice;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * RearrengeArrayBrute
 */
public class RearrengeArrayBrute {

    public static void main(String args[]){
        int arr[]={5,1,-2,-5,2,-4};

        ArrayList<Integer>pos=new ArrayList<>();
        ArrayList<Integer>neg=new ArrayList<>();

        //step1 Seprate Positive and negative 
        for(int num:arr){
            if(num>0){
                pos.add(num);
            }else{
                neg.add(num);
            }
        }
        //step2 create new array 
        int []ans=new int[arr.length];
        int index=0;
        for(int i=0;i<pos.size();i++){
            ans[index++]=pos.get(i);
            ans[index++]=neg.get(i);
        }
        System.out.println(Arrays.toString(ans));
    }
}