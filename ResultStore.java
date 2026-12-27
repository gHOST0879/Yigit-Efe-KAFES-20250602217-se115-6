
import java.io.File;
import java.util.Scanner;

public class ResultStore {

    

    public static boolean appendScore(String path , String name , int score , String outcome){
        //if it appends result will be writed to file
        File resultStoreFile = new File(path);
        
        try(Scanner fileScanner=new Scanner(resultStoreFile)) {
            while(fileScanner.hasNextLine()){
                String temporaryLine=fileScanner.nextLine();
                String[] temporaryParts=temporaryLine.split("\\|");
                if(temporaryParts.length!=4){continue;}
                int scoreInFile=Integer.parseInt(temporaryParts[1]);
                if( temporaryParts[0].equals(name) && scoreInFile==score && temporaryParts[2].equals(outcome) ){
                    return false;
                }
                

            }
            
        }
        catch(NumberFormatException e){
            System.out.println("numberformat exception ");
            System.exit(1);
        }
        catch (Exception e) {
            System.out.println("something Went wrong (error in file handling)");
            System.exit(1);
        }
        return true;

    }
    public static void writeScore(){
        //main içinde append scores true gelirse çalışacak ve girilen skorları dosyaya yazacak append mode açık ve değer aralarında | olacak isim skor durum olarak kayıt edilecek
    }

    public static String[][] loadRecords(String path){
        //dosyadaki skorları okuyup yazdıracak ekrana 
    }

    public static int highestScore(String[][] records){
        //en yüksek skor döndürülecek
    }
    //try catch is mandatorry
    
}
