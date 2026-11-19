public class King extends Figure {
    public King(int column, int row, String color) {
        super(column, row, color);
    }

    @Override // это контролирует сигнатуру переопределяемого метода
    public boolean checkPosition(int column, int row) {
        if (this.column == column || this.row == row) return true;
        return false;
    }

    @Override
    public String getPresent() {
        return color.equals("white") ? String.valueOf('\u2654') : String.valueOf('\u265A');
    }
}