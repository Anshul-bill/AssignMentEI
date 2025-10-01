package Structural.Adapter_Pattern;

interface WeatherService {
    String getTemperature();
}

class LegacyWeatherAPI {
    public int getTemperatureFahrenheit() {
        return 75;
    }
}

class WeatherAdapter implements WeatherService {
    private LegacyWeatherAPI legacyApi;

    public WeatherAdapter(LegacyWeatherAPI legacyApi) {
        this.legacyApi = legacyApi;
    }

    @Override
    public String getTemperature() {
        int tempF = legacyApi.getTemperatureFahrenheit();
        int tempC = (int) ((tempF - 32) * 5.0 / 9.0);
        return tempC + "°C";
    }
}

public class weather {
    public static void main(String[] args) {
        LegacyWeatherAPI legacyAPI = new LegacyWeatherAPI();
        WeatherService adapter = new WeatherAdapter(legacyAPI);
        System.out.println("Fetching current temperature for our app...");
        String temperature = adapter.getTemperature();
        System.out.println("Current Temperature: " + temperature);
    }
}
