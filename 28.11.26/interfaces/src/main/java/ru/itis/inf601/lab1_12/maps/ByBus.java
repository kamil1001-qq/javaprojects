package ru.itis.inf601.lab1_12.maps;

public class ByBus implements ICalculateRoute {
    @Override
    public RouteData calculate(String start, String end) {
        return new RouteData(46, 50);
    }
}