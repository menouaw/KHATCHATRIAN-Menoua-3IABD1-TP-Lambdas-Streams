import exo.Partie1;
import exo.Partie2;
import exo.Partie3;
import exo.Partie4;
import factory.TripFactory;
import models.Trip;

import java.util.List;

void main() {
    List<Trip> trips = TripFactory.generateTrips(10);

    Partie1 partie1 = new Partie1();
    Partie2 partie2 = new Partie2();
    Partie3 partie3 = new Partie3();
    Partie4 partie4 = new Partie4();

    System.out.println("tous les trajets:");
    trips.forEach(System.out::println);

    System.out.println("\ntrajets longs et chers:");
    System.out.println(partie1.longAndExpensiveTrips(trips));

    System.out.println("\nmauvais trajets:");
    System.out.println(partie1.badTrips(trips));

    System.out.println("\ntrajets récents:");
    System.out.println(partie1.recentTrips(trips));

    System.out.println("\nnombre de trajets par ville:");
    System.out.println(partie2.countByCity(trips));

    System.out.println("\nrevenu par chauffeur:");
    System.out.println(partie2.revenueByDriver(trips));

    System.out.println("\ndurée moyenne par ville:");
    System.out.println(partie2.avgDurationByCity(trips));

    System.out.println("\ntop 10 trajets les plus chers:");
    System.out.println(partie3.top10ExpensiveTrips(trips));

    System.out.println("\nmeilleur trajet:");
    System.out.println(partie3.bestTrip(trips));

    System.out.println("\nrevenu total séquentiel:");
    System.out.println(partie4.totalRevenueSequential(trips));

    System.out.println("\nrevenu total parallèle:");
    System.out.println(partie4.totalRevenueParallel(trips));

    System.out.println("\nnombre de trajets par ville en parallèle:");
    System.out.println(partie4.countByCityParallel(trips));

    System.out.println("\ntrajets premium en parallèle:");
    System.out.println(partie4.premiumTripsParallel(trips));
}