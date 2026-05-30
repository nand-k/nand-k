package LLD_Practice.VehicleRentalSystem.src.service;

import LLD_Practice.VehicleRentalSystem.src.enums.VehicleType;
import LLD_Practice.VehicleRentalSystem.src.model.Branch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BranchService {

    // in-memory store for branches
    private Map<String, Branch> branchMap;

    public BranchService() {
        this.branchMap = new HashMap<>();
    }

    // onboard a new branch
    public void addBranch(String name) {
        if (branchMap.containsKey(name)) {
            throw new RuntimeException("Branch already exists: " + name);
        }
        branchMap.put(name, new Branch(name));
    }

    // add vehicles of a type to a branch with price
    public void addVehicle(String branchName, VehicleType type, int count, int pricePerHour) {
        if (!branchMap.containsKey(branchName)) {
            throw new RuntimeException("Branch not found: " + branchName);
        }
        if (count <= 0) {
            throw new RuntimeException("Count must be positive");
        }
        if (pricePerHour <= 0) {
            throw new RuntimeException("Price must be positive");
        }
        branchMap.get(branchName).addVehicle(type, count, pricePerHour);
    }

    // return all branches as a list
    public List<Branch> getAllBranches() {
        List<Branch> list = new ArrayList<>();
        for (Map.Entry<String, Branch> entry : branchMap.entrySet()) {
            list.add(entry.getValue());
        }
        return list;
    }
}
