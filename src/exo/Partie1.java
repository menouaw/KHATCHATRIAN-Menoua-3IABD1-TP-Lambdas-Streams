package exo;

import models.Trip;

import java.time.LocalDate;
import java.util.List;
import java.util.function.Predicate;

public class Partie1 {

    private final Predicate<Trip> longTrip = trip -> trip.distanceKm() > 10;
    private final Predicate<Trip> expensiveTrip = trip -> trip.price() > 20;
    private final Predicate<Trip> longAndExpensiveTrip = longTrip.and(expensiveTrip);

    private final Predicate<Trip> badTrip = trip -> trip.rating() < 3;

    private final Predicate<Trip> recentTrip = trip -> {
        LocalDate tripDate = trip.startTime().toLocalDate();
        LocalDate today = LocalDate.now();
        LocalDate yesterday = today.minusDays(1);

        return tripDate.equals(today) || tripDate.equals(yesterday);
    };

    public List<Trip> longAndExpensiveTrips(List<Trip> trips) {
        // distance > 10km et prix > 20€
        return trips.stream()
                .filter(longAndExpensiveTrip)
                .toList();
    }

    public List<Trip> badTrips(List<Trip> trips) {
        // rating < 3
        return trips.stream()
                .filter(badTrip)
                .toList();
    }

    public List<Trip> recentTrips(List<Trip> trips) {
        // aujourd’hui ou hier
        return trips.stream()
                .filter(recentTrip)
                .toList();
    }
}
