import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import service.DBConnection;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        DBConnection.connect();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/LoginView.fxml"));
        Scene scene = new Scene(loader.load(), 400, 300);

        stage.setTitle("Car Rental System");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}