
/**
 * Write a description of class MiniBookCorner_Scenario here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MiniBookCorner_Scenario
{
    public static void main(String[] args){
        
        String[] categories={"Fiction", "Nepali"};
        
        String[][] titles=new String[2][1];
        titles[0][0]="ABC";
        titles[1][0]="DEF";
        
        double[][] prices=new double[2][1];
        prices[0][0]=350.45;
        prices[1][0]=445.90;
        int n=0;
        
        for (int i=0; i<=categories.length-1; i++){
            
            System.out.println();
            n=n+1;
            System.out.println("category number "+(n)+": "+categories[i]);
            
            for (int j=0; j<=titles[i].length-1; j++){
                
                if (titles[i][j]==null){
                   System.out.println("No titles available EMPTY"); 
                   break;
                }
                else{
                    System.out.print("title: "+titles[i][j]+"\t");
                    System.out.printf("Price: %.2f\n", prices[i][j]);
                }
            }
            System.out.println();
        }
        
        
    }
}