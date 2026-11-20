import java.util.Scanner;

public class ChessDesk {
    private Figure[][] desk = new Figure[8][8];

    public ChessDesk() {
        createDesk();
        System.out.println("Desk created");
    }

    // расставляем фигуры
    public void createDesk() {
        for (int i = 0; i < 8; i++) {
            Pawn whitePawn = new Pawn(1, i, "White"); // создаем белую пешка
            Pawn blackPawn = new Pawn(6, i, "Black"); // создаем черную пешка
            desk[1][i] = whitePawn; // вносим фигуру в поле (перевернутое)
            desk[6][i] = blackPawn;
        }

        // создаем коней и вносим в поле
        for (int i = 1; i < 8; i += 5) {
            Knight whiteKnight = new Knight(0, i, "White");
            Knight blackKnight = new Knight(7, i, "Black");
            desk[0][i] = whiteKnight;
            desk[7][i] = blackKnight;
        }


        // создаем ладьи и вносим в поле
        for (int i = 0; i < 8; i += 7) {
            Rook whiteRook = new Rook(0, i, "White");
            Rook blackRook = new Rook(7, i, "Black");
            desk[0][i] = whiteRook;
            desk[7][i] = blackRook;
        }

        // создаем слонов и вносим в поле
        for (int i = 2; i < 8; i += 3) {
            Bishop whiteBishop = new Bishop(0, i, "White");
            Bishop blackBishop = new Bishop(7, i, "Black");
            desk[0][i] = whiteBishop;
            desk[7][i] = blackBishop;
        }

        // создаем королей и вносим в поле
        King whiteKing = new King(0, 3, "White");
        King blackKing = new King(7, 3, "Black");
        desk[0][3] = whiteKing;
        desk[7][3] = blackKing;

        // создаем ферзей и вносим в поле
        Queen whiteQueen = new Queen(0, 4, "White");
        Queen blackQueen = new Queen(7, 4, "Black");
        desk[0][4] = whiteQueen;
        desk[7][4] = blackQueen;
    }

    public void moveFigure(char moveFromColumnChar, char moveFromRowChar, char moveToColumnChar, char moveToRowChar, Figure figure) {
        int moveFromColumn = getIntColumn(moveFromColumnChar);
        int moveFromRow = Character.getNumericValue(moveFromRowChar) - 1;
        int moveToColumn = getIntColumn(moveToColumnChar);
        int moveToRow = Character.getNumericValue(moveToRowChar) - 1;

        desk[moveFromColumn][moveFromRow] = null;
        desk[moveToColumn][moveToRow] = figure;
    }

    // получаем фигуру по позиции
    /**
     * column 'A' - 'H', 'a' - 'h'
     * row 1 - 8
     */
    public Figure getFigure(char column, char row) {
        int c = getIntColumn(column);

        int r = Character.getNumericValue(row) - 1;
        if (r <= 7 && r >= 0 && c <= 7 && c >= 0) return desk[c][r];
        else return null;
    }

    public int getIntColumn(char columnChar) {
        int c = switch (columnChar) {
            case 'a', 'A' -> 0;
            case 'b', 'B' -> 1;
            case 'c', 'C' -> 2;
            case 'd', 'D' -> 3;
            case 'e', 'E' -> 4;
            case 'f', 'F' -> 5;
            case 'g', 'G' -> 6;
            case 'h', 'H' -> 7;
            default -> -1;
        };
        return c;
    }

    public void show() {
        char letter = 'H';
        for (int i = 8; i >= 0; i--) {
            if (i != 8) System.out.print(letter-- + " ");
            else System.out.print("  ");
            for (int j = 0; j <= 7; j++) {
                if (i == 8) {
                    System.out.print((j + 1) + " ");
                }
                else {
                    String c = desk[i][j] == null ? "— " : desk[i][j].getPresent() + " ";
                    System.out.print(c);
                }
            }
            System.out.println();
        }
    }
}