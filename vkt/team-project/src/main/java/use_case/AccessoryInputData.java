package use_case;

/**
 * Input data for accessory recommendation use case.
 */
public class AccessoryInputData {
    public final String cityName; // optional; null means use current location
    public final String purpose;  // e.g., "work", "gym", "travel"

    public AccessoryInputData(String cityName, String purpose) {
        this.cityName = cityName;
        this.purpose = purpose;
    }
}
