public class MiniSeating2D{
    public static void main(String[] args){
        
        String[][] seats = new String[2][3];
        seats[0][0] = "Safal";
        seats[0][1] = "Saish";
        seats[0][2] = "Ujjen";
        
        for(int i = 0; i < seats.length; i++){
            for(int j = 0; j < seats[i].length; j++){
                if(seats[i][j] == null){
                    System.out.print("[Empty] ");
                }else{
                    System.out.print("[" + seats[i][j] + "] ");
                }
            }
            System.out.println();
        }
    }
}