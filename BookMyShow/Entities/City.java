package LLD_Practice.BookMyShow.Entities;

import java.util.List;

public class City {
    private String cityName;
    private Integer zipCode;
    private List<Event> eventList;

    public String getCityName() {
        return cityName;
    }

    public Integer getZipCode() {
        return zipCode;
    }

    public List<Event> getEventList() {
        return eventList;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public void setZipCode(Integer zipCode) {
        this.zipCode = zipCode;
    }

    public void setEventList(List<Event> eventList) {
        this.eventList = eventList;
    }
    public void addEvent(Event event)
    {
        this.eventList.add(event);
    }
}
