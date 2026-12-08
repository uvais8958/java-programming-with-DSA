package Array.Prectice;

/**
 * singleFindOptimal
 */
public class singleFindOptimal {

    public static int singleFind(int arr[]){
        int xor=0;
        for(int i=0;i<arr.length;i++){
            xor=xor^arr[i];
        }
        return xor;
    }
    public static void main(String args[]){
        int arr[]={1,1,2,2,4};
        System.out.print(singleFind(arr));
    }
}