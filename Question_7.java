
/**
 * Write a description of class Question_7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Question_7
{
    public static void main(String[] args){
        String[][] seating={{"name1","name2","name3"},{null,null,null}};
        int c=0;
        for(int i=0; i<=seating.length-1;i++){
            c=c+1;
            System.out.print("Row number "+(c)+": "+"\t"+"\n");
            System.out.println();
            
            for(int j=0; j<=seating[i].length-1; j++){
                
                if(seating[i][j]==null){
                    System.out.println("[empty]");  
                }
                else{
                    System.out.println(seating[i][j]+"\t");   
                }
            }
            System.out.print("\n");
        }
    }
}