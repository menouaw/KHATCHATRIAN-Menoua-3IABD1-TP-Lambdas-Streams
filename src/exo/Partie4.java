package exo;

import models.Trip;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Collectors;

public class Partie4 {
    private final ToDoubleFunction<Trip> priceMapper = Trip::price;
    private final Function<Trip, String> cityMapper = Trip::city;

    private final Predicate<Trip> expensiveTrip = trip -> trip.price() > 30;
    private final Predicate<Trip> wellRatedTrip = trip -> trip.rating() > 4;
    private final Predicate<Trip> premiumTrip = expensiveTrip.and(wellRatedTrip);

    public double totalRevenueSequential(List<Trip> trips) {
        return trips.stream()
                .mapToDouble(priceMapper)
                .sum();
    }

    public double totalRevenueParallel(List<Trip> trips) {
        return trips.parallelStream()
                .mapToDouble(priceMapper)
                .sum();
    }

    public Map<String, Long> countByCityParallel(List<Trip> trips) {
        return trips.parallelStream()
                .collect(Collectors.groupingByConcurrent(
                        cityMapper,
                        Collectors.counting()
                ));
    }

    public List<Trip> premiumTripsParallel(List<Trip> trips) {
        return trips.parallelStream()
                .filter(premiumTrip)
                .toList();
    }
}
