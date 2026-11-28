import java.util.Random;

public class Player2 extends Animal {

    public Player2 (String name, int x, int y) {
        super(name, x, y);
    }

    @Override
    public void move() {
        Random random = new Random();
        int direction1 = random.nextInt(2);
        int direction2 = random.nextInt(2);

        int a = random.nextInt(-10, 10);

        if (direction1 == 0 && x + a >= 0 && x + a <= Game.fieldWidth) { // горизонтально
            if (direction2 == 0 && y - 1 >= 0 && y - 1 <= Game.fieldHeight) { // вверх
                x += a;
                y -= 1;
            }
            else if (direction2 == 1 && y + 1 >= 0 && y + 1 <= Game.fieldHeight) { // вниз
                x += a;
                y += 1;
            }
        }
        else if (direction1 == 1 && y + a >= 0 && y + a <= Game.fieldHeight) { // вертикально
            if (direction2 == 0 && x - 1 >= 0 && x - 1 <= Game.fieldWidth) { // влево
                y += a;
                x -= 1;
            }
            else if (direction2 == 1 && x + 1 >= 0 && x + 1 <= Game.fieldWidth) { // вправо
                y += a;
                x += 1;
            }
        }

    }


}