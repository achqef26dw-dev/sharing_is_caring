package requirement1;

public class RenfeSystem {
    private final Route[] routes = new Route[20];
    private final Train[] trains = new Train[20];
    private final Passenger[] passengers = new Passenger[50];
    private final Reservation[] reservations = new Reservation[100];
    private int routeCount, trainCount, passengerCount, reservationCount;

    public boolean addPassenger(Passenger p) {
        if (passengerCount == passengers.length) return false;
        passengers[passengerCount++] = p;
        return true;
    }
    public boolean addRoute(Route r) {
        if (routeCount == routes.length) return false;
        routes[routeCount++] = r;
        return true;
    }
    public boolean addTrain(Train t) {
        if (trainCount == trains.length) return false;
        trains[trainCount++] = t;
        return true;
    }
    public boolean addReserve(Reservation rv) {
        if (reservationCount == reservations.length) return false;
        reservations[reservationCount++] = rv;
        return true;
    }

    // Reading what is stored (null if the position does not exist yet) *(created by Claude)
    public Train getTrain(int i) {
        if (i >= 0 && i<trainCount){
            return trains[i];
        }
        else {
            return null;
        }
    }

    public Passenger getPassenger(int i) {
        if (i >= 0 && i<passengerCount){
            return passengers[i];
        }
        else {
            return null;
        }
    }

    public Reservation getReservation(int i) {
        if (i >= 0 && i<reservationCount){
            return reservations[i];
        }
        else {
            return null;
        }
    }

    public Route getRoute(int i) {
        if (i >= 0 && i<routeCount){
            return routes[i];
        }
        else {
            return null;
        }
    }

    public int getRouteCount() { return routeCount; }
    public int getTrainCount() { return trainCount; }
    public int getPassengerCount() { return passengerCount; }
    public int getReservationCount() { return reservationCount; }
}
