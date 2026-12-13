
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

    public Expedition() {
        this.map = new char[0][0];
        this.player_x = -1;
        this.player_y = -1;
        this.status = "NOT_STARTED";
        this.relicPlayer = 0;
        this.requiredRelics = 0;
        this.energy = 0;
        this.maxEnergy = 0;
        this.moves = 0;
    }

    public char[][] getMap() {
        if (map == null || map.length == 0) {
            return new char[0][0];
        }
        char[][] copy = new char[map.length][map[0].length];
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                copy[i][j] = map[i][j];
            }
        }
        return copy;
    }

    public int getRow() { return player_y; }
    public int getColumn() { return player_x; }
    public int getEnergy() { return energy; }
    public int getMaxEnergy() { return maxEnergy; }
    public int getCollectedRelics() { return relicPlayer; }
    public int getRequiredRelics() { return requiredRelics; }
    public int getMoves() { return moves; }
    public String getStatus() { return status; }

    public int getScore() {
        if (status.equals("NOT_STARTED")) return 0;
        return (100 * relicPlayer) + (5 * energy);
    }

    public boolean startNewGame(int rows,int cols) {
        if (rows < 5 || rows > 12 || cols < 5 || cols > 12) {
            return false;
        }
        Random r = new Random();
        map = new char[rows][cols];

        for (char[] map1 : map) {
            for (int j = 0; j < map1.length; j++) {
                map1[j] = '.';
            }
        }


        player_x = 0;
        player_y = 0;
        map[player_y][player_x] = 'S';
        do {
            exit_x = r.nextInt(cols);
            exit_y = r.nextInt(rows);
        } while (map[exit_y][exit_x] != '.');
        map[exit_y][exit_x] = 'X';

        relic_x = new int[3];
        relic_y = new int[3];
        for (int i = 0; i < 3; i++) {
            do {
                relic_x[i] = r.nextInt(cols);
                relic_y[i] = r.nextInt(rows);
            } while (map[relic_y[i]][relic_x[i]] != '.');
            map[relic_y[i]][relic_x[i]] = 'R';
        }

        hazards_x = new int[3];
        hazards_y = new int[3];
        for (int i = 0; i < 3; i++) {
            do {
                hazards_x[i] = r.nextInt(cols);
                hazards_y[i] = r.nextInt(rows);
            } while (map[hazards_y[i]][hazards_x[i]] != '.');
            map[hazards_y[i]][hazards_x[i]] = 'H';
        }

        
        
        do {
            supply_x = r.nextInt(cols);
            supply_y = r.nextInt(rows);
        } while (map[supply_y][supply_x] != '.');
        map[supply_y][supply_x] = 'C';
        
        this.requiredRelics = 3;
        this.relicPlayer = 0;
        this.moves = 0;
        this.maxEnergy = 4 * rows * cols;
        this.energy = this.maxEnergy;
        this.status = "ACTIVE";
        return true;
    }

    public String renderMap() {
        if (status.equals("NOT_STARTED") || map.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (i == player_y && j == player_x) {
                    sb.append('@');
                } else {
                    sb.append(map[i][j]);
                }
                if (j < map[i].length - 1) {
                    sb.append(' ');
                }
            }
            if (i < map.length - 1) {
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    public String move(String direction) {
        if (!status.equals("ACTIVE")) {
            return "NOT_ACTIVE";
        }
        if (!direction.equals("W") && !direction.equals("S") 
                && !direction.equals("A") && !direction.equals("D")) {
            return "INVALID_COMMAND";
        }

        int next_x = player_x;
        int next_y = player_y;

        if (direction.equals("W")) next_y--;
        else if (direction.equals("S")) next_y++;
        else if (direction.equals("A")) next_x--;
        else if (direction.equals("D")) next_x++;

        if (next_y < 0 || next_y >= map.length || next_x < 0 || next_x >= map[0].length) {
            return "BLOCKED";
        }

        player_x = next_x;
        player_y = next_y;
        moves++;
        energy--;

        if (energy <= 0) {
            energy = 0;
            status = "DEFEAT";
            return "DEFEAT";
        }

        char currentTile = map[player_y][player_x];

        if (currentTile == 'R') {
            relicPlayer++;
            map[player_y][player_x] = '.';
        } else if (currentTile == 'H') {
            energy -= 2;
        } else if (currentTile == 'C') {
            energy = Math.min(maxEnergy, energy + 5);
            map[player_y][player_x] = '.';
        }

        if (energy <= 0) {
            energy = 0;
            status = "DEFEAT";
            return "DEFEAT";
        }

        if (currentTile == 'X') {
            if (relicPlayer == requiredRelics) {
                status = "VICTORY";
                return "VICTORY";
            } else {
                status = "ABANDONED";
                return "ABANDONED";
            }
        }

        return "MOVED";
    }




}