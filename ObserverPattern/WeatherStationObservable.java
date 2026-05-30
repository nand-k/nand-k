package LLD_Practice.ObserverPattern;

public interface WeatherStationObservable {
     void addDevice(DisplayDeviceObserver displayDeviceObserver);
     void removeDevice(DisplayDeviceObserver displayDeviceObserver);
     void updateData(int newTemp);
     void notifyDevices();

     int getCurrentState();

}
