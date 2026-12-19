package Array.Prectice;

/**
 * missingAndRepeatNumberBrute
 */
public class missingAndRepeatNumberBrute {

    public static void main(String args[]){
        int arr[]={3,2,1,3,5};
        int n=arr.length;
        int repeat=-1;
        int missing=-1;

        for(int i=1;i<=n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(arr[j]==i){
                    count++;
                }
            }
            if(count==2){
                repeat=i;
            }
            if(count==0){
                missing=i;
            }
        }
        System.out.println("Missing Number:"+missing);
        System.out.print("Repeat  Number:"+repeat);
    }
}