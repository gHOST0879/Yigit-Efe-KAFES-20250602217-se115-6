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
        if(mapCol>12 || mapCol<5 || mapRow>12 || mapRow<5){
            System.out.println("Please obey the border rules.");
            System.exit(1);
        }
        Expedition exp = new Expedition();
        exp.status = 1;//Status 1.active 2.abandoned 3.defeat 4.victory
        exp.relicPlayer=0;
        exp.energy=4*mapCol*mapRow;
        exp.isExit=false;
        char[][] map=exp.createMap(mapRow, mapCol);
        do{
            exp.printmap(map);
            exp.printStats(exp.energy, exp.status, exp.relicPlayer, exp.isExit);
            System.out.println("Movement: ");
            char moveKey = scanner.next().charAt(0);
            exp.move(moveKey, mapRow, mapCol);
        }while(exp.status==1);
    }
}