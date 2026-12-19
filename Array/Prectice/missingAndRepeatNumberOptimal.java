package Array.Prectice;

/**
 * missingAndRepeatNumberOptimal
 */
public class missingAndRepeatNumberOptimal {

    public static void main(String args[]){
        int arr[]={3,1,2,5,3};
        int n=arr.length;
      
        long sn=(long)n*(n+1)/2;
        long s2n=(long)n*(n+1)*(2l*n+1)/6;
        long s=0;
        long s2=0;

        for(int num:arr){
            s+=num;
            s2+=(long)num*num;
        }
        long val1=s-sn;
        long val2=s2-s2n;

        long val3=val2/val1;
        
        long repeating=(val1+val3)/2;
        long missing=repeating-val1;

        System.out.println("Repeating Number:"+repeating);
        System.out.println("Missing Number:"+missing);
    }
}