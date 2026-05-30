package LLD_Practice.ObserverPattern;

public class MobileDisplay implements DisplayDeviceObserver{

    WeatherStationObservable weatherStation ;

    public MobileDisplay(WeatherStationObservable weatherStation)
    {
        this.weatherStation=weatherStation;
    }
    @Override
    public void display() {
        System.out.println("Temp of Mobile is: "+this.weatherStation.getCurrentState() );
    }
}
