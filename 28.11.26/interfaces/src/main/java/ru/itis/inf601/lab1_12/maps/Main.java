package ru.itis.inf601.lab1_12.maps;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите стартовую точку: ");
        String start = scanner.nextLine();

        System.out.println("Введите конечную точку: ");
        String end = scanner.nextLine();

        System.out.println("Выберите вид транспорта:" +
                "\n1 - Пешком, 2 - Такси, 3 - Автобус");
        int transportSelect = scanner.nextInt();

        ICalculateRoute transport = null;
        switch (transportSelect) {
            case 1:
                transport = new OnFoot();
                break;
            case 2:
                transport = new ByTaxi();
                break;
            case 3:
                transport = new ByBus();
                break;
        }

        MapService mapService = new MapService(transport);

        RouteData result = mapService.calculateRoute(start, end);

        System.out.println("Время в пути: " + result.getTime() +
                "\nСтоимость поездки: " + result.getCost());

    }
}
