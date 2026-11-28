package ru.itis.inf601.lab1_12.maps;

public class MapService {
    private ICalculateRoute calculateRoute;

    public MapService(ICalculateRoute calculateRoute) {
        this.calculateRoute = calculateRoute;
    }

    public RouteData calculateRoute(String start, String end) {
        return calculateRoute.calculate(start, end);
    }
}
