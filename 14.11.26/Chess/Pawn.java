public class Pawn extends Figure {
    public Pawn(int column, int row, String color) {
        super(column, row, color);
    }

    @Override // это контролирует сигнатуру переопределяемого метода
    public boolean checkPosition(int column, int row) {
        if (this.color.equals("white")) {
            if (this.row == row && this.column + 1 == column) return true;
            if (this.row == row && this.column == 1 && column == 3) return true;
            if ((this.row + 1 == row || this.row - 1 == row) &&
                    (this.column + 1 == column)) return true;
        } else {
            if (this.row == row && this.column - 1 == column) return true;
            if (this.row == row && this.column == 6 && column == 4) return true;
            if ((this.row + 1 == row || this.row - 1 == row) &&
                    (this.column - 1 == column)) return true;
        }

        return false;
    }

    @Override
    public String getPresent() {
        return color.equals("white") ? String.valueOf('\u2659') : String.valueOf('\u265f');
    }
}