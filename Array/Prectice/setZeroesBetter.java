package Array.Prectice;

/**
 * setZeroesBetter
 */
public class setZeroesBetter {
    public static void setZeroes(int [][]matrix){
        int n=matrix.length;
        int m=matrix[0].length;

        int row[]=new int[n];
        int col[]=new int[m];

        //set1 find zeros original
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==0){
                    row[i]=1;
                    col[j]=1;

                }
            }
        }
        //step2 set zeros
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(row[i]==1 || col[j]==1){
                    matrix[i][j]=0;
                }
            System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
            
        }

    }
public static void main(String args[]){
    int [][]matrix={{1,1,1},{1,0,1},{1,1,1}};
              setZeroes(matrix);
}
    
}