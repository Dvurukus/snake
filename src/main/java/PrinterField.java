


public class PrinterField{

    public static void initField(int[][] field1, Snake snake){

        for(int y = 0; y < field1.length; y++){
            field1[y][0] = 0;
        }
        for(int y = 1; y < field1.length - 1; y++){
            for(int x = 0; x < field1[y].length; x++){
                if(x == 0 || x == field1[y].length - 1){
                    field1[y][x] = 0;
                } else if(y == field1.length / 2 && x == 1) {
                    field1[y][x] = snake.getTail();
                } else if(y == field1.length / 2 && x == 2 | x == 3) {
                    field1[y][x] = snake.getBody();
                } else if (y == field1.length / 2 && x == 4) {
                    field1[y][x] = snake.getHead();
                } else {
                    field1[y][x] = 5;
                }
            }
        }

        for(int y = field1.length - 1; y >= 0; y--){
            field1[y][field1[y].length - 1] = 0;
        }
    }

    public static void addApple(int[][] field1){
        boolean flag = false;

        while (!flag){
            int y = (int) (Math.random() * field1.length);
            int x = (int) (Math.random() * field1[0].length);
            if (field1[y][x] == 5) {
                field1[y][x] = 1;
                flag = true;
            }
        }
    }

    public static void updateField(int[][] field1, int [][] field2, int move){
        for(int y = 0; y < field1.length; y++){
            for(int x = 0; x < field1[y].length; x++){
                if (field1[y][x] == 3 && move == 1) {
                }
            }
        }
    }

    public static void move(int[][] field1, Snake snake, int direction, int y, int x){
    int yMinus = y - 1, yPlus = y + 1;
    int xMinus = x - 1, xPlus = x + 1;

        if(yMinus < 0) yMinus = field1.length - 1;
        if(yPlus >= field1.length) yPlus = 0;
        if(xMinus < 0) xMinus = field1.length - 1;
        if(xPlus >= field1.length) xPlus = 0;
        
        if(direction == 4) {
            for(int y = 0; )
        }
        }
    }

    public static void pritnField(int[][] field1){
        for(int i = 0; i < field1.length; i++){
            for(int j = 0; j < field1[i].length; j ++){
                System.out.print(field1[i][j]);
            }
            System.out.println();
        }
    }
}