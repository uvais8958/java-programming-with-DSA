package Array.Prectice;

/**
 * SortedArrayBetter
 */
public class SortedArrayBetter {

public static void main(String args[]){
        int arr[]={2,2,1,1,0,0};
        int count0=0;
        int count1=0;
        int count2=0;

        //count element
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                count0++;
            }
            else if(arr[i]==1){
                count1++;
            }else{
                count2++;
            }
            
        }
        //fill 0
        for(int i=0;i<count0;i++){
            arr[i]=0;
        }
        //fill 1
        for(int i=count0;i<count0+count1;i++){
            arr[i]=1;
        }
        //fill 2s
        for(int i=count0+count1;i<arr.length;i++){
            arr[i]=2;
        }
        for(int num:arr){
            System.out.print(num+" ");
        }

}
    
}