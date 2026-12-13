package Array.Prectice;

/**
 * MajorityElementOptimal
 */
public class MajorityElementOptimal {

    public static void main(String args[]){
        int arr[]={2,2,1,1,2,3,4,1,1,1,};
        int count=0;
        int condidate=0;

        for(int i=0;i<arr.length;i++){
            if(count==0){
                condidate=arr[i];
            }
            if(arr[i]==condidate){
                count++;
            }else{
                count--;
            }
        }
        System.out.print(condidate);
    }
}