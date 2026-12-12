
import java.util.Random;

public class Expedition {
    char[][] map;  
    int player_x;
    int player_y;
    int[] relic_x;
    int[] relic_y;
    int supply_x;
    int supply_y;
    int[] hazards_x;
    int[] hazards_y;
    int exit_x;
    int exit_y;

    public char[][] createMap(int mapCol, int mapRow) {
        Random r = new Random();
        map = new char[mapCol][mapRow];

        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                map[i][j] = '.';
            }
        }


        player_x = 0;
        player_y = 0;
        map[player_x][player_y] = '@';
        int exit_x, exit_y;
        do {
            exit_x = r.nextInt(mapCol);
            exit_y = r.nextInt(mapRow);
        } while (map[exit_x][exit_y] != '.');
        map[exit_y][exit_x] = 'E';

        relic_x = new int[3];
        relic_y = new int[3];
        for (int i = 0; i < 3; i++) {
            do {
                relic_x[i] = r.nextInt(mapCol);
                relic_y[i] = r.nextInt(mapRow);
            } while (map[relic_x[i]][relic_y[i]] != '.');
            map[relic_y[i]][relic_x[i]] = 'R';
        }

        hazards_x = new int[3];
        hazards_y = new int[3];
        for (int i = 0; i < 3; i++) {
            do {
                hazards_x[i] = r.nextInt(mapCol);
                hazards_y[i] = r.nextInt(mapRow);
            } while (map[hazards_x[i]][hazards_y[i]] != '.');
            map[hazards_y[i]][hazards_x[i]] = 'H';
        }

        
        
        do {
            supply_x = r.nextInt(mapCol);
            supply_y = r.nextInt(mapRow);
        } while (map[supply_x][supply_y] != '.');
        map[supply_y][supply_x] = 'C';
        
        return map;
    }
    public void printmap(char[][] map){
         for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
    
        }
    }

    public char[][] move(char moveKey ,int mapCol ,int mapRow,int relicPlayer, int energy,int status,boolean isExit){
        map[player_y][player_x]='.';
        if(moveKey=='w'){
            if(player_y!=0)player_y-=1;
        }
        if(moveKey=='a'){
            if(player_x!=0)player_x-=1; 
        }
        if(moveKey=='s'){
           if(player_y!=mapCol-1)player_y+=1;
        }
        if(moveKey=='d'){
           if(player_x!=mapRow-1)player_x+=1;  
        }
        for (int i = 0; i < 3; i++) {
         if(player_y==relic_y[i]&&player_x==relic_x[i])relicPlayer+=1;   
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