import java.util.Scanner;

/**
 * Write a description of class Question_5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question_5 
{
    public static void main(String[] args){
        String[] disc={"Morang", "Kathmandu", "Kaski", "Sindhuli"};
        int lth=0;

        System.out.println("Original list:");
        for (int i=0; i<disc.length; i++){
            lth=lth + 1;
            System.out.println("Disctrict number "+lth+": "+disc[i]);
        }

        Scanner val=new Scanner(System.in);
        System.out.print("Enter the number of disctricts: ");
        int l=val.nextInt(); 
        val.nextLine(); 

        String[] new1=new String[l];  

        lth=0;
        for (int i=0; i<l; i++){
            
            lth=lth+1;
            System.out.print("Updated district " + lth + ": ");
            new1[i]=val.nextLine();  
        }
        
        System.out.println("Modified list:");
        lth=0;

        for (int i=0; i<new1.length; i++){
            
            lth=lth+1;
            System.out.println("Updated Disctrict number "+lth+": "+new1[i]);
            
        }

        
    }
}   