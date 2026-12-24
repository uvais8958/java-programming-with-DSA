package Array.Prectice;
import java.util.*;
import java.util.List;
/**
 * PascleTriangleBrute
 */
public class PascleTriangleBrute {

    public static int ncr(int n,int r){
        int res=1;
        for(int i=0;i<r;i++){
            res=res*(n-i);
            res=res/(i+1);
        }
        return res;

    }
    public static List<List<Integer>>pasclTriangle(int n){
        
        List<List<Integer>>ans=new ArrayList<>();
        
        for(int row=0;row<n;row++){
        
            List<Integer>temp=new ArrayList<>();
        
            for(int col=0;col<=row;col++){
                temp.add(ncr(row,col));
            }
            ans.add(temp);
         }
         return ans;
    }
    public static void main(String args[]){
        int n=5;
        List<List<Integer>>ans=pasclTriangle(n);
        for(List<Integer> row:ans){
            System.out.println(row);
        }

    }
}