package LLD_Practice.BookMyShow.ServiceImp;

import LLD_Practice.BookMyShow.Entities.City;
import LLD_Practice.BookMyShow.Entities.Event;
import LLD_Practice.BookMyShow.Service.BookMyShowService;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookMyShowServiceImp implements BookMyShowService {

    private List<City> cities= new ArrayList<>();
//    private Map<City,List<Event>> mp =new HashMap<>();

    public BookMyShowServiceImp(List<City> cities) {
        this.cities = cities;
    }

    @Override
    public List<City> getListofCities() {
        return cities;
    }

    @Override
    public List<Event> getListofEvents(City city)
    {
        return city.getEventList();
    }
}
