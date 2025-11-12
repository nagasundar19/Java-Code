public class matarr {
    public static void main(String[] args) {
        int[][] mat={{00,01,02,03},{10,11,12,13},{20,21,22,23},{30,31,32,33}};
        int n=4;
        int rowSum=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                rowSum += mat[i][j];
            }
            System.out.println("row "+i+" Sum is:"+rowSum);
        }
        int colSum=0;

        for(int j=0;j<n;j++){
            for(int i=0;i<n;i++){
                colSum += mat[i][j];
            }
             System.out.println("column "+j+" column is:"+colSum);
        }
        }
    
}
