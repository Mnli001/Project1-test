package com.grocery;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Хүнсний дэлгүүрийн системийн гол эхлэл класс (Main Application).
 * JavaFX Application-ийг эхлүүлэх үүрэгтэй.
 */
public class App extends Application {

    // Системд ашиглагдах үндсэн дэлгэц (Scene)
    private static Scene scene;

    /**
     * JavaFX програм эхлэх үед хамгийн түрүүнд дуудагддаг старт функц.
     */
    @Override
    public void start(Stage stage) throws IOException {
        // Эхлээд Нэвтрэх (login.fxml) дэлгэцийг ачаална. Хэмжээ нь 800x600 пиксел байна.
        scene = new Scene(loadFXML("login"), 800, 600);
        stage.setTitle("Хүнсний Дэлгүүр - Барааны Бүртгэлийн Систем");
        stage.setScene(scene);
        stage.show(); // Цонхыг дэлгэцэнд харуулна
    }

    /**
     * Өөр FXML цонх руу шилжихэд ашиглагдах туслах функц.
     * Жишээ нь: Нэвтэрсний дараа main.fxml рүү шилжихэд ашиглана.
     */
    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * FXML файлыг уншиж (load) ачаалахад ашиглах функц.
     * Энэ нь resource хавтас дахь view/ хавтаснаас FXML-үүдийг хайна.
     */
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("view/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    /**
     * Програмын үндсэн main функц. Java програм ажиллаж эхлэх цэг.
     */
    public static void main(String[] args) {
        launch(); // JavaFX-ийн өөрийнх нь ажиллуулах функцийг дуудна
    }
}
