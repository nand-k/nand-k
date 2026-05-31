package LLD_Practice.VehicleRentalSystem.src.model;

import LLD_Practice.VehicleRentalSystem.src.enums.VehicleType;

import java.util.HashMap;
import java.util.Map;

public class Branch {

    private String name;
    private Map<VehicleType, Integer> inventory;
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

    public void addVehicle(VehicleType type, int count, int pricePerHour) {
        if (inventory.containsKey(type)) {
            inventory.put(type, inventory.get(type) + count);
        } else {
            inventory.put(type, count);
            priceMap.put(type, pricePerHour);
        }
    }
}
