package LLD_Practice.VehicleRentalSystem.src.strategy;

import LLD_Practice.VehicleRentalSystem.src.enums.SelectionCriteria;

public class SelectionStrategyFactory {
    public static VehicleSelectionStrategy getStrategy(SelectionCriteria criteria) {
        switch (criteria) {
            case LOWEST_PRICE:
                return new LowestPriceStrategy();
            default: //default strategy is Lowest price strategy
                return new LowestPriceStrategy();
        }
    }
}
