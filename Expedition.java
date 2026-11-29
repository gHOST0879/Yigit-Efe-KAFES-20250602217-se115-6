
import java.util.Random;

public class Expedition {  
    //this class owns the map and game states
    public void map(int mapRow,int mapCol){
        Random r=new Random();
        int[][] map=new int[mapCol][mapRow];
        //coordinates of exit X
        int exit_x=r.nextInt(1,mapCol);
        int exit_y=r.nextInt(1,mapRow);
        //0.0 is start S
        int start_x=0;
        int start_y=0;
        //3 relics R
        int[] relic_x=new int[2];
        int[] relic_y=new int[2];
        //3 hazards H
        int[] hazards_x=new int[2];
        int[] hazards_y=new int[2];
        //1 supply cache C
        int supply;
        //player display is X
        //other empty points are .
    }
    
}
