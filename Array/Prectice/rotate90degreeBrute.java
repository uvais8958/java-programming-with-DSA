package Array.Prectice;

/**
 * rotate90degreeBrute
 */
public class rotate90degreeBrute {
    public static void main(String args[]){

        int [][]matrix={{ 1,2,3},
                        { 4,5,6},
                         {7,8,9}};
        int n=matrix.length;
        //new Matrix
        int [][]ans=new int[n][n];

           //Brute force
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                ans[j][n-1-i]=matrix[i][j];
            }
        }

        //print rotate matrix
        System.out.println("Rotate Matrix");
              
                for(int i=0;i<n;i++){
                 for(int j=0;j<n;j++){
                    System.out.print(ans[i][j]+" ");
                 }

                 System.out.println();
                }

                

    }
}