public class Queen extends Figure {
    public Queen(int column, int row, String color) {
        super(column, row, color);
    }

    @Override // это контролирует сигнатуру переопределяемого метода
    public boolean checkPosition(int column, int row) {
        if (this.column == column || this.row == row) return true; // по вертикали и горизонтали
        if (Math.abs(this.row - row) == Math.abs(this.column - column) && (this.column - column) != 0) return true; // по диагонали
        return false;
    }

    @Override
    public String getPresent() {
        return color.equals("white") ? String.valueOf('\u2655') : String.valueOf('\u265B');
    }
}