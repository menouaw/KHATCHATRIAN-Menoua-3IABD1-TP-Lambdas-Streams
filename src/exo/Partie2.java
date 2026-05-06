package exo;

import models.Trip;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;

public class Partie2 {
    private final Function<Trip, String> cityMapper = Trip::city;
    private final Function<Trip, String> driverMapper = Trip::driverId;
    private final ToDoubleFunction<Trip> priceMapper = Trip::price;
    private final ToDoubleFunction<Trip> durationMapper = Trip::durationMin;

    public Map<String, Long> countByCity(List<Trip> trips) {
        return trips.stream()
                .collect(Collectors.groupingBy(
                        cityMapper,
                        Collectors.counting()
                ));
    }

    public Map<String, Double> revenueByDriver(List<Trip> trips) {
        // revenu par chauffeur
        return trips.stream()
                .collect(Collectors.groupingBy(
                        driverMapper,
                        Collectors.summingDouble(priceMapper)
                ));
    }

    public Map<String, Double> avgDurationByCity(List<Trip> trips) {
        // coder ici
        return trips.stream()
                .collect(Collectors.groupingBy(
                        cityMapper,
                        Collectors.averagingDouble(durationMapper)
                ));
    }
}
