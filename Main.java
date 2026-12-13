import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("MAIN MENU");
        System.out.println("1. New Game");
        System.out.println("2. Exit");
        
        int menu = scanner.nextInt();
        if(menu!=1) System.exit(1);
        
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
    
            System.out.println("Movement (U/D/L/R): ");
            String moveKey = scanner.next().toUpperCase(); // Küçük harf girilirse de çalışması için
            exp.move(moveKey);
            String result = exp.move(moveKey);
            if (result.equals("BLOCKED") || result.equals("INVALID_COMMAND")) {
                System.out.println("Warning: " + result);
            }
        } while (exp.getStatus().equals("ACTIVE"));
        
        System.out.println(exp.renderMap());
        System.out.println("Game Over! Status: " + exp.getStatus());
        System.out.println("Final Score: " + exp.getScore());
        
    }
}