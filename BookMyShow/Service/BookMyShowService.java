package LLD_Practice.BookMyShow.Service;

import LLD_Practice.BookMyShow.Entities.City;
import LLD_Practice.BookMyShow.Entities.Event;

import java.util.List;

public interface BookMyShowService {
    List<City> getListofCities();
    List<Event> getListofEvents(City city);

    City a= new City();
}
