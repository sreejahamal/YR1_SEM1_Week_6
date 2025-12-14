import java.util.Scanner;

/**
 * Write a description of class Question_4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question_4
{
    public static void main(String[] args){
        
        int[] num1={10,20,30,40,50};
        int sum=0;
        int largest=0;
        int lowest=9999999;
        int lth = num1.length;
        for(int i=0;i<=num1.length-1;i=i+1){
            
            sum=sum+num1[i];
            
        }
        int avg=(sum/lth);
        System.out.println("The sum is: "+sum);
        System.out.println("The average is :"+avg);
        System.out.println();
        
        for (int i=0; i<=num1.length-1; i++){
            
            if (num1[i]>largest){
                largest=num1[i];
            }
            
        }
        
        for (int i=0; i<num1.length; i++){
            
            if (num1[i]<lowest){
                lowest=num1[i];
            }
            
        }
        
        System.out.println("The largest value is: "+largest);
        System.out.println("The lowest value is: "+lowest);
        
        Scanner input=new Scanner(System.in);
        System.out.println("Input the length of the array");
        int length=input.nextInt();
        input.nextLine();
        
        int[] num=new int[length];
        
        System.out.println("Now enter the values in the array");
        System.out.println();
        for (int i=0; i<num.length; i++){
            
            num[i]=input.nextInt();
       
        }
        System.out.println();
        for (int i=0; i<num.length; i++){
            
            System.out.print(" "+num[i]);
       
        }
        
    }
}