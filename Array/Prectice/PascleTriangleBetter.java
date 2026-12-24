package Array.Prectice;

import java.util.ArrayList;
import java.util.List;

/**
 * PascleTriangleBetter
 */
public class PascleTriangleBetter {
public static List<Integer>generateRow(int row){
    
     List<Integer>ans=new ArrayList<>();
     int value=1;
     ans.add(value);
     for(int col=1;col<row;col++){
        value=value*(row-col)/col;
        ans.add(value);
     }
     return ans;
}
public static List<List<Integer>>pascleTriangle(int n){
    List<List<Integer>>ans=new ArrayList<>();
    for(int row=1;row<=n;row++){
        ans.add(generateRow(row));
    }
    return ans;
}
     
    public static void main(String args[]){
        int n=5;
    List<List<Integer>>ans=pascleTriangle(n);
    for(List<Integer>row:ans){
        System.out.println(row);
    }

    }
    
}