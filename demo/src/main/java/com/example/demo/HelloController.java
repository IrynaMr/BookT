package com.example.demo;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class HelloController {

    @FXML
    public void onAddClick(ActionEvent event) {
        Button source = (Button) event.getSource();
        Object ud = source.getUserData();
        String key = ud == null ? "" : ud.toString();

        String filmName;
        switch (key) {
            case "ZLIT": filmName = "Зліт"; break;
            case "ILLUSION": filmName = "Ілюзія обману"; break;
            case "BERLIN": filmName = "Берлін"; break;
            case "AMATOR": filmName = "Аматор"; break;
            default: filmName = "Фільм";
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    HelloApplication.class.getResource("ind2.fxml")
            );
            Scene scene = new Scene(loader.load(), 620, 400);

            BookingController controller = loader.getController();
            controller.setFilmData(null, filmName); // картинку НЕ міняємо

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(source.getScene().getWindow());
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void onBookingClick(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    HelloApplication.class.getResource("ind3.fxml")
            );
            Scene scene = new Scene(loader.load(), 600, 400);

            Stage stage = new Stage();
            stage.setScene(scene);
            stage.initModality(Modality.WINDOW_MODAL);
            stage.initOwner(((Button) event.getSource()).getScene().getWindow());
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
