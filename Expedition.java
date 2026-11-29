
import java.util.Random;

public class Expedition {  
    public void map(int mapRow, int mapCol) {
        Random r = new Random();
        char[][] map = new char[mapRow][mapCol];

        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                map[i][j] = '.';
            }
        }

        int start_x = 0;
        int start_y = 0;
        map[start_x][start_y] = 'S';

        int player_x = start_x;
        int player_y = start_y;

        int exit_x, exit_y;
        do {
            exit_x = r.nextInt(mapRow);
            exit_y = r.nextInt(mapCol);
        } while (map[exit_x][exit_y] != '.');
        map[exit_x][exit_y] = 'E';

        int[] relic_x = new int[3];
        int[] relic_y = new int[3];
        for (int i = 0; i < 3; i++) {
            do {
                relic_x[i] = r.nextInt(mapRow);
                relic_y[i] = r.nextInt(mapCol);
            } while (map[relic_x[i]][relic_y[i]] != '.');
            map[relic_x[i]][relic_y[i]] = 'R';
        }

        int[] hazards_x = new int[3];
        int[] hazards_y = new int[3];
        for (int i = 0; i < 3; i++) {
            do {
                hazards_x[i] = r.nextInt(mapRow);
                hazards_y[i] = r.nextInt(mapCol);
            } while (map[hazards_x[i]][hazards_y[i]] != '.');
            map[hazards_x[i]][hazards_y[i]] = 'H';
        }

        int supply_x, supply_y;
        do {
            supply_x = r.nextInt(mapRow);
            supply_y = r.nextInt(mapCol);
        } while (map[supply_x][supply_y] != '.');
        map[supply_x][supply_y] = 'C';

        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                System.out.print(map[i][j] + " ");
            }
            System.out.println();
        }
    }
}