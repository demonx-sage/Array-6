import java.util.Scanner;
public class StudentArray{
    public static void main(String[] args){
        
        String[] names = {"Saroj", "Sushant", "Ujjwal", "Rabina", "Sandesh"};
        
        Scanner scan = new Scanner(System.in);
        System.out.println("All the names : ");
        
        for(int i = 0; i < names.length; i++)
        {
            System.out.println(names[i]);
        }
        
        System.out.println(names[2]);
        
        names[4] = "Safal";
        System.out.println(names[4]);
        
        System.out.println("Enter a new name to update the array : ");
        String newName = scan.nextLine();
        names[1] = newName;
        
        System.out.println("\nUpdate the array : ");
        for(String m : names)
        {
            System.out.println(m);
        }
            
    }
}