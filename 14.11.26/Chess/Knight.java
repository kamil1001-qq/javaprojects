public class Knight extends Figure {
    public Knight(int column, int row, String color) {
        super(column, row, color);
    }

    @Override // это контролирует сигнатуру переопределяемого метода
    public boolean checkPosition(int column, int row) {
        if ((this.column + 1 == column || this.column - 1 == column) &&
                (this.row + 2 == row)) return true;
        if ((this.column + 1 == column || this.column - 1 == column) &&
                (this.row - 2 == row)) return true;

        if ((this.row + 1 == row || this.row - 1 == row) &&
                (this.column + 2 == column)) return true;
        if ((this.row + 1 == row || this.row - 1 == row) &&
                (this.column - 2 == column)) return true;

        return false;
    }

    @Override
    public String getPresent() {
        return color.equals("white") ? String.valueOf('\u2658') : String.valueOf('\u265e');
    }
}