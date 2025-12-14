public class Multi{
    public static void main(String[] args){
        
        int[][] matrix;
        matrix = new int[2][3];
        
        matrix[0][0] = 10;
        matrix[0][1] = 20;
        matrix[0][2] = 30;
        
        
        int[][] matrixx = { {1,2,3}, {4,5,6}, {7,8,9} };
        
        
        for(int i = 0; i < matrixx.length; i++)
        {
            for(int j = 0; j < matrixx[i].length; j++)
            {
                System.out.print(matrixx[i][j]);
            }
            
            System.out.println();
        }
    }
}