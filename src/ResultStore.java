
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ResultStore {

    

    public static boolean appendScore(String path , String name , int score , String outcome){
        //if it appends result will be writed to file
        File resultStoreFile = new File(path);
        
        try(Scanner fileScanner=new Scanner(resultStoreFile)) {
            while(fileScanner.hasNextLine()){
                String temporaryLine=fileScanner.nextLine();
                String[] temporaryParts=temporaryLine.split("\\|");
                if(temporaryParts.length!=3){continue;}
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
    public static void writeScore(String path , String name , int score , String outcome){
        //(main içinde append scores true gelirse çalışacak)ve girilen skorları dosyaya yazacak append mode açık ve değer aralarında | olacak isim skor durum olarak kayıt edilecek
        try (FileWriter writer= new FileWriter(path,true);){
            writer.write(name+"|"+score+"|"+outcome+"\n");
            }
        catch (IOException e) {
            System.out.println("IO exception occurance");
        }
        
    }

    public static String[][] loadRecords(String path) {
    final int MAX_RECORDS = 50;
    String[][] tempRecords = new String[MAX_RECORDS][3];
    int count = 0;

    File file = new File(path);
    if (!file.exists()) {
        return new String[0][0];
    }

    try (Scanner fileScanner = new Scanner(file)) {
        while (fileScanner.hasNextLine() && count < MAX_RECORDS) {
            String line = fileScanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] parts = line.split("\\|");
            if (parts.length != 3) {
                continue;
            }

            String name = parts[0].trim();
            String scoreText = parts[1].trim();
            String outcome = parts[2].trim();

            try {
                Integer.parseInt(scoreText);
            } catch (NumberFormatException e) {
                System.out.println("numberformatexception!!!!!");
                continue;
            }

            tempRecords[count][0] = name;
            tempRecords[count][1] = scoreText;
            tempRecords[count][2] = outcome;
            count++;
        }
    } catch (FileNotFoundException e) {
        return new String[0][0];
    }

    String[][] records = new String[count][3];
    for (int i = 0; i < count; i++) {
        records[i][0] = tempRecords[i][0];
        records[i][1] = tempRecords[i][1];
        records[i][2] = tempRecords[i][2];
    }

    return records;
}

    public static int highestScore(String[][] records){
        String[] highestScore= new String[3];
        int tempScoreInt=0;
        int highestScoreLineArrayIndex=0;
        for(int i=0;i<records.length;i++){
            try {
                int currentScoreInt=Integer.parseInt(records[i][1]);
                if(currentScoreInt>tempScoreInt){
                tempScoreInt=currentScoreInt;
                highestScoreLineArrayIndex=i;
                
            }
            } catch (NumberFormatException e) {
                System.out.println("Score Cannot converted to int");
            }
            
            
        }
        return highestScoreLineArrayIndex;
    }

    
}
