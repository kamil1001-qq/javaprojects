public class Rook extends Figure {
    public Rook(int column, int row, String color) {
        super(column, row, color);
    }

    @Override // это контролирует сигнатуру переопределяемого метода
    public boolean checkPosition(int column, int row) {
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (this.column == column + i && this.row == row + j) return true;
            }
        }
        return false;
    }

    @Override
    public String getPresent() {
        return color.equals("white") ? String.valueOf('\u2656') : String.valueOf('\u265c');
    }
}