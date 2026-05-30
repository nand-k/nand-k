package LLD_Practice.VehicleRentalSystem.src.model;

import LLD_Practice.VehicleRentalSystem.src.enums.VehicleType;

import java.util.HashMap;
import java.util.Map;

public class Branch {

    private String name;
    // vehicle type -> total count at this branch
    private Map<VehicleType, Integer> inventory;
    // vehicle type -> price per hour at this branch
    private Map<VehicleType, Integer> priceMap;

    public Branch(String name) {
        this.name = name;
        this.inventory = new HashMap<>();
        this.priceMap = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public Map<VehicleType, Integer> getInventory() {
        return inventory;
    }

    public Map<VehicleType, Integer> getPriceMap() {
        return priceMap;
    }

    // add vehicles of a type with price
    public void addVehicle(VehicleType type, int count, int pricePerHour) {
        // if type already exists just add count, keep existing price
        if (inventory.containsKey(type)) {
            inventory.put(type, inventory.get(type) + count);
        } else {
            inventory.put(type, count);
            priceMap.put(type, pricePerHour);
        }
    }
}
