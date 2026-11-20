import java.util.Scanner;

public class Chess {

    public ChessDesk chessDesk;

    public Chess() {
        System.out.println("Chess");
        chessDesk = new ChessDesk();

        Scanner sc = new Scanner(System.in);

        while (true) {
            chessDesk.show();

            // получаем позицию, с которой хотят сходить
            System.out.println("Введите позицию, с которой хотите передвинуть фигуру: ");
            String moveFrom = sc.next();
            if (moveFrom.length() != 2) {
                System.out.println("Вы ввели неверную позицию. Попробуйте еще раз.");
                continue;
            }
            char moveFromColumnChar = moveFrom.charAt(0); // a
            char moveFromRowChar = moveFrom.charAt(1); // 2
            Figure figure;
            if (chessDesk.getFigure(moveFromColumnChar, moveFromRowChar) != null) {
                figure = chessDesk.getFigure(moveFromColumnChar, moveFromRowChar);
            }
            else {
                System.out.println("На данной позиции нет фигур. Попробуйте ещё раз.\n");
                continue;
            }
            System.out.println("Фигура, стоящая на данной позиции:" + figure.getPresent());

            // получаем позицию, на которую хотят сходить
            System.out.println("Введите позицию, на которую хотите передвинуть фигуру: ");
            String moveTo = sc.next();
            if (moveTo.length() != 2) {
                System.out.println("Вы ввели неверную позицию. Попробуйте еще раз.");
                continue;
            }
            char moveToColumnChar = moveTo.charAt(0); // a
            char moveToRowChar = moveTo.charAt(1); // 8

            int moveToColumn = chessDesk.getIntColumn(moveToColumnChar); // 0
            int moveToRow = Character.getNumericValue(moveToRowChar); // 8
            if (figure.checkPosition(moveToColumn, moveToRow - 1)) {
                chessDesk.moveFigure(moveFromColumnChar, moveFromRowChar, moveToColumnChar, moveToRowChar, figure);
                figure.setPosition(moveToColumn, moveToRow - 1);
                System.out.println("Отличный ход!");
            }
            else {
                System.out.println("Эта фигура не может так сходить, попробуйте еще раз.");
            }
        }
    }
}