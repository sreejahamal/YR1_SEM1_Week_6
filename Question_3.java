
import java.util.Scanner;

/**
 * Write a description of class Question_3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question_3
{
    public static void main(String[] args){
        
        String[] names={"Sandesh","Sagar","Sushant","Lokesh","Satoru"};
        
        for (int i=0; i<=(names.length-1); i++){
            
            System.out.println(names[i]);
        }
        System.out.println();
        
        System.out.println("The 3rd element is:"+ names[2]);
        System.out.println();
        
        Scanner sc=new Scanner(System.in);
        System.out.println("choose the index to change");
        int index=sc.nextInt();
        sc.nextLine();
        System.out.println("Input value to be changed");
        String val=sc.nextLine();
    
        names[index]=val;
        System.out.println(names[index]);
        
        System.out.println();
        
        for (int i=0; i<=(names.length-1); i++){
            
            System.out.println(names[i]);
            
        }
            
        }
        
}
