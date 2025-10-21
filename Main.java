import javafx.application.Application;
import javafx.application.HostServices;
import javafx.stage.Stage;

public class Main extends Application {

    private static HostServices hostServicesInstance;

    @Override
    public void init() {
        hostServicesInstance = getHostServices();
    }

    public static HostServices getHostServicesInstance() {
        return hostServicesInstance;
    }

    @Override
    public void start(Stage stage) {
        new LoginPage(stage).start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

