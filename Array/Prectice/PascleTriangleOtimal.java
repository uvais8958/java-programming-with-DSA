package Array.Prectice;

import java.util.ArrayList;
import java.util.List;

/**
 * PascleTriangleOtimal
 */
public class PascleTriangleOtimal {
    public static List<List<Integer>>generate(int n){
        List<List<Integer>>ans=new ArrayList<>();

        for(int row=1;row<=n;row++){
            List<Integer>temp=new ArrayList<>();
            int value=1;
            temp.add(value);

            for(int col=1;col<row;col++){
            value=value*(row-col)/col;
            temp.add(value);
            }
            ans.add(temp);
        }
        return ans;
    }

    public static void main(String args[]){
            int n=5;
    List<List<Integer>>ans=generate(n);
    for(List<Integer>row:ans){
        System.out.println(row);
    }
    }
}