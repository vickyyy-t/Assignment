package use_case;

import entity.DailyForecast;
import java.util.List;

/**
 * AccessoryService: generates accessory recommendations given a forecast and outing purpose.
 */
public interface AccessoryService {
    List<String> recommendAccessories(DailyForecast forecast, String purpose);
}
