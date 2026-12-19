package Array.Prectice;

/**
 * missingAndRepeatNumberHashing
 */
public class missingAndRepeatNumberHashing {

    public static void main(String args[]){
        int arr[]={3,2,1,3,5};
        int n=arr.length;
        int []hash=new int[n+1];
        for(int i=0;i<n;i++){
            hash[arr[i]]++;
        }
        int repeat=-1;
        int missing=-1;
        for(int i=1;i<=n;i++){
            if(hash[i]==2){
                repeat=i;
            }
            if(hash[i]==0){
                missing=i;
            }
        }
        System.out.println("Repeating Number:"+repeat);
        System.out.print("Missing Number:"+missing);

    }
}