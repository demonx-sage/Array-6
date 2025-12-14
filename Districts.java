
import java.util.Scanner;

public class Districts{
    public static void main(String[] args){
        
        Scanner scan = new Scanner(System.in);
        
        String[] districts = {"Morang", "Kathmandu", "Kaski", "Sindhuli"};
        
        for(int i = 0; i < districts.length; i++)
        {
            System.out.println((i+1) + ". " + districts[i]);
        }
        
        System.out.println("Enter the number of districts: ");
        int districtNum = scan.nextInt();
        scan.nextLine();
        
        String[] updatedDistricts = new String[districtNum];
        
        System.out.println("Enter the name of districts: ");
        for(int i = 0; i < districtNum; i++)
        {
            updatedDistricts[i] = scan.nextLine();
        }
        for(int i = 0; i < districtNum; i++)
        {
            System.out.println((i+1) + " . " + updatedDistricts[i]);
        }
    }
}
