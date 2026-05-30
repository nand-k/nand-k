package LLD_Practice.ObserverPattern;

public class TvDisplay implements DisplayDeviceObserver{

    WeatherStationObservable weatherStation = new FirstWeatherStation();
    public TvDisplay(WeatherStationObservable weatherStation)
    {
        this.weatherStation=weatherStation;
    }

    @Override
    public void display() {
        System.out.println("Temp of Tv : "+weatherStation.getCurrentState());
    }
}
