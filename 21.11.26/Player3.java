import java.util.Random;

public class Player3 extends Animal {

    public Player3(String name, int x, int y) {
        super(name, x, y);
    }

    // по диагонали
    @Override
    public void move() {

        Random random = new Random();
        int a = random.nextInt(-20, 20);

        if ((x + y) % 2 == 0) {
            if (x + a >= 0 && x + a <= Game.fieldWidth && y + a >= 0 && y + a <= Game.fieldHeight) {
                x += a;
                y += a;
            }
        }
        else {
            if (x - a >= 0 && x - a <= Game.fieldWidth && y + a >= 0 && y + a <= Game.fieldHeight) {
                x -= a;
                y += a;
            }
        }
    }
}