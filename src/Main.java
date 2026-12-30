import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("MAIN MENU");
        System.out.println("1. New Game");
        System.out.println("2. Exit");
        
        int menu = scanner.nextInt();
        if(menu!=1) System.exit(1);

        System.out.println("Game Rules and Info: main goal is reaching exit with all relics collected with a positive energy remained.\n if you reach exit without all the relics you lose. \n if your energy goes zero without reaching exit you lose.\n Movement with W/A/S/D.\n\n MAY THE FORCE BE WITH YOU.  ");
        
        System.out.println("Please enter the row value and column value of the map (Both between 5 and 12 both included)");
        System.out.println("Row: ");
        
        int mapRow=scanner.nextInt();
        System.out.println("Column: ");
        int mapCol=scanner.nextInt();

        Expedition exp = new Expedition();
        if (!exp.startNewGame(mapRow, mapCol)) {
            System.out.println("Please obey the border rules.");
            System.exit(1);
        }

        do {
            System.out.println(exp.renderMap());
            System.out.println("Energy: " + exp.getEnergy());
            System.out.println("Relic: " + exp.getCollectedRelics());
    
            System.out.println("Movement (W.A.S.D): ");
            String moveKey = scanner.next().toUpperCase();
            String result = exp.move(moveKey);
            if (result.equals("BLOCKED PATH") || result.equals("INVALID COMMAND")) {
                System.out.println("Warning: " + result);
            }
        } while (exp.getStatus().equals("ACTIVE"));
        
        System.out.println(exp.renderMap());
        System.out.println("Game Over! Status: " + exp.getStatus());
        System.out.println("Final Score: " + exp.getScore());
        
        String path="data\\Result.txt";
        
        System.out.println("Please Enter Your Name:");
        String currentPlayerName = scanner.next();
        if(ResultStore.appendScore(path, currentPlayerName, exp.getScore(), exp.getStatus())){
            ResultStore.writeScore(path, currentPlayerName, exp.getScore(), exp.getStatus());
        }
        String[][] loadRecordsOutcome=ResultStore.loadRecords(path);
        System.out.println("NAME | SCORE | STATUS");
        for(int i=0;i<loadRecordsOutcome.length;i++){
            System.out.println(loadRecordsOutcome[i][0]+" | "+loadRecordsOutcome[i][1]+" | "+loadRecordsOutcome[i][2]);
        }
        System.out.println("Highest Score: "+loadRecordsOutcome[ResultStore.highestScore(loadRecordsOutcome)][0]+" | "+loadRecordsOutcome[ResultStore.highestScore(loadRecordsOutcome)][1]+" | "+loadRecordsOutcome[ResultStore.highestScore(loadRecordsOutcome)][2]);


    }
}