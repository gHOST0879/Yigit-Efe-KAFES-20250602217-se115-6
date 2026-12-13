
import java.util.Random;

public class Expedition {
    private char[][] map;
    private int player_x;
    private int player_y;
    private int[] relic_x;
    private int[] relic_y;
    private int supply_x;
    private int supply_y;
    private int[] hazards_x;
    private int[] hazards_y;
    private int exit_x;
    private int exit_y;

    private String status;      // int yerine String: "NOT_STARTED", "ACTIVE", "VICTORY", "DEFEAT", "ABANDONED"
    private int relicPlayer;    // Toplanan relic sayısı
    private int requiredRelics; // Başlangıçtaki relic sayısı (3)
    private int energy;
    private int maxEnergy;      // 4 * rows * cols
    private int moves;          // Geçerli hamle sayısı

    public char[][] createMap(int mapRow, int mapCol) {
        Random r = new Random();
        map = new char[mapRow][mapCol];

        for (char[] map1 : map) {
            for (int j = 0; j < map1.length; j++) {
                map1[j] = '.';
            }
        }


        player_x = 0;
        player_y = 0;
        map[player_y][player_x] = '@';
        do {
            exit_x = r.nextInt(mapCol);
            exit_y = r.nextInt(mapRow);
        } while (map[exit_y][exit_x] != '.');
        map[exit_y][exit_x] = 'X';

        relic_x = new int[3];
        relic_y = new int[3];
        for (int i = 0; i < 3; i++) {
            do {
                relic_x[i] = r.nextInt(mapCol);
                relic_y[i] = r.nextInt(mapRow);
            } while (map[relic_y[i]][relic_x[i]] != '.');
            map[relic_y[i]][relic_x[i]] = 'R';
        }

        hazards_x = new int[3];
        hazards_y = new int[3];
        for (int i = 0; i < 3; i++) {
            do {
                hazards_x[i] = r.nextInt(mapCol);
                hazards_y[i] = r.nextInt(mapRow);
            } while (map[hazards_y[i]][hazards_x[i]] != '.');
            map[hazards_y[i]][hazards_x[i]] = 'H';
        }

        
        
        do {
            supply_x = r.nextInt(mapCol);
            supply_y = r.nextInt(mapRow);
        } while (map[supply_y][supply_x] != '.');
        map[supply_y][supply_x] = 'C';
        
        return map;
    }
    public void printmap(char[][] map){
        for (char[] map1 : map) {
            for (int j = 0; j < map1.length; j++) {
                System.out.print(map1[j] + " ");
            }
            System.out.println();
        }
    }
    public void printStats(int energy,int status,int relicPlayer,boolean isExit){
        System.out.println("Energy: "+energy);
        System.out.println("Relic: "+relicPlayer);
    }
    int status;
    int relicPlayer;
    int energy;
    boolean isExit;
    public char[][] move(char moveKey ,int mapRow ,int mapCol){
        map[player_y][player_x]='.';
        if(moveKey=='w'){
            if(player_y!=0){
                player_y-=1;
            }
        }
        if(moveKey=='a'){
            if(player_x!=0)player_x-=1; 
        }
        if(moveKey=='s'){
           if(player_y!=mapRow-1)player_y+=1;
        }
        if(moveKey=='d'){
           if(player_x!=mapCol-1)player_x+=1;  
        }
        for (int i = 0; i < 3; i++) {
          if(player_y==relic_y[i]&&player_x==relic_x[i]){
            relicPlayer+=1;
            relic_x[i]=-1;
            relic_y[i]=-1;
          }   
        }
        for (int i = 0; i < 3; i++) {
         if(player_y==hazards_y[i]&&player_x==hazards_x[i])energy-=2;   
        }
        if(player_y==supply_y&&player_x==supply_x)energy+=5;   
        if(player_y==exit_y&&player_x==exit_x) isExit=true;
        map[player_y][player_x]='@';
        return map;
    }
}