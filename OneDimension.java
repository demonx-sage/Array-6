public class OneDimension{
    public static void main(String[] args){
        int[] age;
        age = new int[5];
        
        age[0] = 10;
        age[1] = 20;
        age[2] = 30;
        age[3] = 40;
        age[4] = 50;
        
        System.out.println(age.length);
        
        
        int[] agr = {10, 20, 30, 40, 50};
        
        for(int i = 0; i < agr.length; i++)
        {
            System.out.println(agr[i]);
        }
    }
}