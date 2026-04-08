public class Game{

    private int[][] field1;
    private int[][] field2;
    private int direction;

    public Game(int x, int y){
       field1 = new int[y][x];
       field2 = new int[y][x];
       direction = 4;
       Snake snake = new Snake();
    }

    public int[][] getField1(){
        return field1;
    }

    public int[][] geField2(){
        return field2;
    }

    public int getDirection(){
        return direction;
    }

    public void setDirection(int direction){
        this.direction = direction;
    }
}