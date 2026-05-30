package LLD_Practice.ObserverPattern;

import java.util.ArrayList;

public class FirstWeatherStation implements WeatherStationObservable{

    ArrayList<DisplayDeviceObserver> devices= new ArrayList<>();

    int temp;

    @Override
    public void addDevice(DisplayDeviceObserver displayDeviceObserver) {
        devices.add(displayDeviceObserver);
    }

    @Override
    public void removeDevice(DisplayDeviceObserver displayDeviceObserver) {
        devices.remove(displayDeviceObserver);

    }

    @Override
    public void updateData(int newTemp) {
        this.temp=newTemp;
        notifyDevices();
    }

    @Override
    public void notifyDevices() {
        devices.forEach(device->device.display());
    }

    @Override
    public int getCurrentState() {
        return this.temp;
    }
}
