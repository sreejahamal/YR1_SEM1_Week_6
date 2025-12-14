
/**
 * Write a description of class Question_6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question_6
{
    public static void main(String[] args){
        int[][] num={{27,40},{23,39}};
        
        System.out.print("\t\tNepali\t\tEnglish");
        
        for (int i=0; i<=num.length-1; i++){

        int Total=0;
        System.out.print("\nFor student "+i+":");
        
            for (int j=0; j<=num[i].length-1; j++){
                System.out.print("\t"+num[i][j]+"\t"); 
                Total=Total+num[i][j];
            }
            
        System.out.println();
        System.out.println("\nThe total marks is:" + Total); 
        System.out.print("\n");
        }
    }
}