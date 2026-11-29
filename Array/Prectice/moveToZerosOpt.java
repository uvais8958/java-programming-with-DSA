package Array.Prectice;

/**
 * moveToZerosOpt
 */
public class moveToZerosOpt {

    public static void moveZero(int arr[]){
        int n=arr.length;

        //Find first zero
        int j=-1;
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                j=i;
                break;

            }
        }
        //if no-zero elements
        if(j==-1) return ;
        //Move non-zero elements
        for(int i=j+1;i<n;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }
        
    }
    public static void main(String args[]){
       int arr[]={1,0,2,0,3,0,4,0,5,0}; 
         moveZero(arr);
         for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
         }
    }
}