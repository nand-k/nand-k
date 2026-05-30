package LLD_Practice.ObserverPattern;

public class Main {
    public static void main(String[] args)
    {
        WeatherStationObservable firstWeatherStation= new FirstWeatherStation();
        firstWeatherStation.addDevice(new MobileDisplay(firstWeatherStation));
        firstWeatherStation.addDevice(new TvDisplay(firstWeatherStation));

        firstWeatherStation.updateData(20);
        firstWeatherStation.updateData(30);

    }
}
