package Array.Prectice;

/**
 * setZeroesOptimal
 */
public class setZeroesOptimal {
    public static void setZeroes(int [][]matrix){
        int n=matrix.length;
        int m=matrix[0].length;

        boolean firstRow=false;
        boolean firstCol=false;

        //step1 check first row
        for(int j=0;j<m;j++){
            if(matrix[0][j]==0){
                firstRow=true;

            }
        }
        //step2 first column
        for(int i=0;i<n;i++){
            if(matrix[i][0]==0){
                firstCol=true;
            }
        }
        //step3 Mark rows and columns
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(matrix[i][j]==0){
                    matrix[i][0]=0;
                    matrix[0][j]=0;
                }
            }
        }

        //step4 set inner matrix zeroes
        for(int i=1;i<n;i++){
            for(int j=1;j<m;j++){
                if(matrix[i][0]==0 || matrix[0][j]==0){
                    matrix[i][j]=0;
                }
            }
        }

        //step5 set first row zeroes
        if(firstRow){
            for(int j=0;j<m;j++){
                matrix[0][j]=0;
            }
        }
        //step6 set first columns zeroes

        if(firstCol){
            for(int i=1;i<n;i++){
                matrix[i][0]=0;
            }
        }

    }
public static void main(String args[]){
    int [][]matrix={{1,1,1},{1,0,1},{1,1,1}};
                setZeroes(matrix);
                System.out.println("Final matrix");
                for(int i=0;i<matrix.length;i++){
                    for(int j=0;j<matrix[0].length;j++){
                        System.out.print(matrix[i][j]+ " ");
                    }
                    System.out.println();
                }
}
    
}