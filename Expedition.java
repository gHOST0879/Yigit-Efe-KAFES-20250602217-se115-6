
import java.util.Random;

public class Expedition {
    char[][] map;  
    int player_x;
    int player_y;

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
        map[exit_x][exit_y] = 'E';

        int[] relic_x = new int[3];
        int[] relic_y = new int[3];
        for (int i = 0; i < 3; i++) {
            do {
                relic_x[i] = r.nextInt(mapCol);
                relic_y[i] = r.nextInt(mapRow);
            } while (map[relic_x[i]][relic_y[i]] != '.');
            map[relic_x[i]][relic_y[i]] = 'R';
        }

        int[] hazards_x = new int[3];
        int[] hazards_y = new int[3];
        for (int i = 0; i < 3; i++) {
            do {
                hazards_x[i] = r.nextInt(mapCol);
                hazards_y[i] = r.nextInt(mapRow);
            } while (map[hazards_x[i]][hazards_y[i]] != '.');
            map[hazards_x[i]][hazards_y[i]] = 'H';
        }

        int supply_x, supply_y;
        do {
            supply_x = r.nextInt(mapCol);
            supply_y = r.nextInt(mapRow);
        } while (map[supply_x][supply_y] != '.');
        map[supply_x][supply_y] = 'C';
        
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

    public char[][] move(char moveKey ,int mapCol ,int mapRow){
        map[player_y][player_x]='.';
        if(moveKey=='w'){
            if(player_y==0);
            else player_y-=1;
        }
        if(moveKey=='a'){
            if(player_x==0);
            else player_x-=1;
        }
        if(moveKey=='s'){
           if(player_x==mapRow-1);
            else player_x+=1; 
        }
        if(moveKey=='d'){
           if(player_x==mapCol-1);
            else player_x+=1;  
        }
        map[player_y][player_x]='@';
        return map;
    }
}