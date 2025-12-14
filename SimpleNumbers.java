
import java.util.Scanner;

public class SimpleNumbers{
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        int[] score = {10,20,30,40,50};
        int sum = 0;
        int highest = score[0];
        int lowest = score[0];

        for(int i = 0; i < score.length; i++)
        {
            if(score[i] > highest){
                highest = score[i];
            }else if(score[i] < lowest){
                lowest = score[i];
            }
            
            sum += score[i];
            System.out.print(score[i] + " ");
        }
        
        System.out.println("\nHighest: " + highest + " | " + "Lowest: " + lowest + " | " + "Sum: " + sum);

        System.out.println("Enter the number of subjects: ");
        int subNum = scan.nextInt();

        int[] updatedscores = new int[subNum];

        System.out.println("Enter the scores for the subject: ");
        for(int i = 0; i < subNum; i++)
        {
            updatedscores[i] = scan.nextInt();
        }
        for(int i = 0; i < subNum; i++)
        {
            System.out.println("Subject " + (i+1) + " : " + updatedscores[i]);
        }
        scan.close();
    }
}
