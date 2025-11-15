package interface_adapter;

import use_case.AccessoryOutputBoundary;
import use_case.AccessoryOutputData;

import java.util.StringJoiner;

/**
 * Presenter for accessory recommendations. Appends accessory list to the view model's advice text.
 */
public class AccessoryOutputPresenter implements AccessoryOutputBoundary {

    private final WeatherViewModel viewModel;

    public AccessoryOutputPresenter(WeatherViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void presentAccessorySuggestions(AccessoryOutputData outputData) {
        // Put accessory list into its own view-model field (UI will render separately)
        viewModel.setAccessories(outputData.accessories);
        // Debug print so running the app shows presenter activity in console
        System.out.println("AccessoryOutputPresenter: accessories=" + outputData.accessories + " message=" + outputData.message);
        // Do not overwrite existing advice text; only set status/success
        viewModel.setStatusMessage(outputData.message != null ? outputData.message : "");
        viewModel.setSuccess(outputData.success);
    }
}
