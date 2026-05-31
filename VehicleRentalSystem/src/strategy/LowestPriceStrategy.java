package LLD_Practice.VehicleRentalSystem.src.strategy;

import LLD_Practice.VehicleRentalSystem.src.enums.VehicleType;
import LLD_Practice.VehicleRentalSystem.src.model.Booking;
import LLD_Practice.VehicleRentalSystem.src.model.Branch;

import java.time.LocalDateTime;
import java.util.List;

public class LowestPriceStrategy implements VehicleSelectionStrategy {

    @Override
    public Branch select(List<Branch> branches,
                         VehicleType type,
                         LocalDateTime start,
                         LocalDateTime end,
                         List<Booking> existingBookings) {

        Branch bestBranch = null;
        int bestPrice = Integer.MAX_VALUE;
        for (int i = 0; i < branches.size(); i++) {
            Branch branch = branches.get(i);
            if (!branch.getInventory().containsKey(type)) {
                continue;
            }

            int totalCount = branch.getInventory().get(type);
            int bookedCount = 0;
            for (Booking b : existingBookings) {
                if (!b.getBranchName().equals(branch.getName())) {
                    continue;
                }
                if (b.getType() != type) {
                    continue;
                }
                //s1 e1
                //s2 e2
                if (b.getStart().isBefore(end) && start.isBefore(b.getEnd())) {
                    bookedCount++;
                }
            }

            int available = totalCount - bookedCount;
            if (available <= 0) {
                continue;
            }

            int price = branch.getPriceMap().get(type);
            if (price < bestPrice) {
                bestPrice = price;
                bestBranch = branch;
            }
        }

        return bestBranch;
    }
}
