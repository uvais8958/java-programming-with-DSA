package Array.Prectice;

/**
 * moveToZeroEnd
 */
public class moveToZeroEnd {

    public static void main(String args[]){
        int arr[]={1,0,2,3,0,4,0,5};
        int n=arr.length;

        int []temp=new int[n];
        int j=0;

        //Store non zero elements
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                temp[j]=arr[i];
                j++;
            }
        }
        //Fill remaining position with zero
        while(j<n){
             temp[j]=0;
             j++;
        }
        //copy temp into original array
        for(int i=0;i<n;i++){
            arr[i]=temp[i];
        }
        //print
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}