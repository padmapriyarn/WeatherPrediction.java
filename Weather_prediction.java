import java.util.Scanner;


class WeatherData {
    String place;
    String today;
    String afterTwoDays;

    WeatherData(String place, String today, String afterTwoDays) {
        this.place = place.toLowerCase();
        this.today = today;
        this.afterTwoDays = afterTwoDays;
    }
}


class WeatherEngine {

    WeatherData[] data;
    WeatherEngine() {
        data = new WeatherData[10];

        data[0] = new WeatherData("chennai", "Sunny 32°C", "Rainy 29°C");
        data[1] = new WeatherData("coimbatore", "Cloudy 28°C", "Sunny 30°C");
        data[2] = new WeatherData("madurai", "Rainy 27°C", "Cloudy 26°C");
        data[3] = new WeatherData("trichy", "Sunny 33°C", "Sunny 34°C");
        data[4] = new WeatherData("salem", "Foggy 24°C", "Cloudy 26°C");
        data[5] = new WeatherData("ooty", "Cloudy 24°C", "Foggy 35°C");
        data[6] = new WeatherData("kodaikanal", "Cloudy 23°C", "Foggy 30°C");
        data[7] = new WeatherData("hydrabad", "Cloudy 28°C", "Sunny 20°C");
        data[8] = new WeatherData("maharastra", "Cloudy 28°C", "Sunny 30°C");
        data[9] = new WeatherData("kerala", "Cloudy 25°C", "Rainy 30°C");
    }


    WeatherData getWeather(String place) {
        place = place.toLowerCase();
        for (WeatherData w : data) {
            if (w.place.equals(place)) {
                return w;
            }
        }
        return null;
    }
}


public class WeatherPredictionApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        WeatherEngine engine = new WeatherEngine();

        System.out.println("===== WEATHER PREDICTION SYSTEM =====");
        System.out.print("Enter your place: ");
        String userPlace = sc.nextLine();

        WeatherData result = engine.getWeather(userPlace);

        if (result != null) {
            System.out.println("\nWeather Report for: " + userPlace.toUpperCase());
            System.out.println("------------------------------------");
            System.out.println("Today's Weather          : " + result.today);
            System.out.println("Day After Tomorrow       : " + result.afterTwoDays);
            System.out.println("------------------------------------");
        } else {
            System.out.println("Sorry! Weather data not available for this location.");
        }
    }
}
