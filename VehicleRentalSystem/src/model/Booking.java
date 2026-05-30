package LLD_Practice.VehicleRentalSystem.src.model;

import LLD_Practice.VehicleRentalSystem.src.enums.VehicleType;

import java.time.LocalDateTime;
import java.util.UUID;

public class Booking {

    private String id;
    private String branchName;
    private VehicleType type;
    private LocalDateTime start;
    private LocalDateTime end;
    private int price;

    public Booking(String branchName, VehicleType type, LocalDateTime start, LocalDateTime end, int price) {
        this.id = UUID.randomUUID().toString();
        this.branchName = branchName;
        this.type = type;
        this.start = start;
        this.end = end;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getBranchName() {
        return branchName;
    }

    public VehicleType getType() {
        return type;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public LocalDateTime getEnd() {
        return end;
    }

    public int getPrice() {
        return price;
    }
}
