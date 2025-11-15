import interface_adapter.*;
import use_case.*;
import view.WeatherApp;
import data_access.*;

public class Main {
    public static void main(String[] args) {
        // ViewModel
        WeatherViewModel viewModel = new WeatherViewModel();

        // Presenter
        DailyForecastPresenter presenter = new DailyForecastPresenter(viewModel);

        // Gateways & services
        ForecastAPIGateway forecastGateway = new ForecastAPIGatewayImpl();
        LocationService locationService = new LocationServiceImpl();
    AdviceService adviceService = new RuleBasedAdviceService();

    // Interactor (daily forecast use case)
    DailyForecastInputBoundary interactor =
        new DailyForecastInteractor(forecastGateway, locationService, adviceService, presenter);

    // Controller (daily forecast)
    DailyForecastController controller = new DailyForecastController(interactor, viewModel);

    // Accessory use case wiring
    use_case.AccessoryService accessoryService = new interface_adapter.RuleBasedAccessoryService();
    interface_adapter.AccessoryOutputPresenter accessoryPresenter = new interface_adapter.AccessoryOutputPresenter(viewModel);
    use_case.AccessoryInputBoundary accessoryInteractor = new use_case.AccessoryInteractor(
        forecastGateway, locationService, accessoryService, accessoryPresenter
    );
    interface_adapter.AccessoryController accessoryController = new interface_adapter.AccessoryController(accessoryInteractor);

    // View (Swing)
    WeatherApp app = new WeatherApp(controller, accessoryController, viewModel);
        app.setVisible(true);
    }
}
