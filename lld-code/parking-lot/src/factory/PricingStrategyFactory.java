package factory;

import enums.PricingStrategyType;
import strategy.pricing.EventBasedPricingStrategy;
import strategy.pricing.PricingStrategy;
import strategy.pricing.TimeBasedPricingStrategy;

public class PricingStrategyFactory {
    public static PricingStrategy create(PricingStrategyType type) {
        return switch (type) {
            case TIME_BASED -> new TimeBasedPricingStrategy();
            case EVENT_BASED -> new EventBasedPricingStrategy();
        };
    }
}
