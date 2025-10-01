package Behavioral.Strategy_Pattern;
interface RoutingStrategy {
    String calculateRoute(String origin, String destination);
}

class RoadStrategy implements RoutingStrategy {
    @Override
    public String calculateRoute(String origin, String destination) {
        return String.format("Calculating road route from %s to %s. Expected traffic jams. Duration: 45 mins.", origin, destination);
    }
}

class AirStrategy implements RoutingStrategy {
    @Override
    public String calculateRoute(String origin, String destination) {
        return String.format("Calculating flight path from %s to %s. Avoiding restricted airspace. Duration: 10 mins.", origin, destination);
    }
}

class TunnelStrategy implements RoutingStrategy {
    @Override
    public String calculateRoute(String origin, String destination) {
        return String.format("Calculating hyper-tunnel route from %s to %s. High-speed magnetic levitation. Duration: 5 mins.", origin, destination);
    }
}

class Navigator {
    private RoutingStrategy strategy;

    public void setStrategy(RoutingStrategy strategy) {
        this.strategy = strategy;
    }

    public void navigate(String origin, String destination) {
        if (strategy == null) {
            System.out.println("Error: Please set a routing strategy first.");
            return;
        }
        String route = strategy.calculateRoute(origin, destination);
        System.out.println(route);
    }
}

public class NAVIGATE {
    public static void main(String[] args) {
        Navigator navigator = new Navigator();
        String origin = "City Center";
        String destination = "Spaceport";

        System.out.println("--- Trip 1: It's raining, let's take the road. ---");
        navigator.setStrategy(new RoadStrategy());
        navigator.navigate(origin, destination);

        System.out.println("\n--- Trip 2: Need to get there fast! Let's fly. ---");
        navigator.setStrategy(new AirStrategy());
        navigator.navigate(origin, destination);

        System.out.println("\n--- Trip 3: Max speed! To the hyper-tunnel! ---");
        navigator.setStrategy(new TunnelStrategy());
        navigator.navigate(origin, destination);
    }
}