public class Main{
    public static void main(String[] args) {
        Game game = new Game(10, 10);
        PrinterField.initField(game.getField1());
        PrinterField.addApple(game.getField1());
        PrinterField.pritnField(game.getField1());
    }
}