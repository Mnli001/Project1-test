package com.grocery.controllers;

import com.grocery.App;
import com.grocery.models.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.io.IOException;

/**
 * Нэвтрэх цонхны (login.fxml) үйлдлүүдийг удирддаг Контроллер класс.
 */
public class LoginController {

    // FXML файл дахь удирдлагын элементүүдийн холболт (Bindings)
    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblError;
    @FXML private Button btnLogin;

    /**
     * "Нэвтрэх" товчийг дарах үед дуудагдах функц.
     */
    @FXML
    private void handleLogin(ActionEvent event) {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        // 1. Оролтын мэдээлэл хоосон эсэхийг шалгана
        if (username.isEmpty() || password.isEmpty()) {
            lblError.setText("Хэрэглэгчийн нэр болон нууц үгээ оруулна уу.");
            return;
        }

        // 2. Хэрэглэгчийн мэдээллийг сантай тулган шалгана
        User user = User.login(username, password);
        if (user != null) {
            // Шинэ цонхонд хэрэглэгчийн мэдээллийг хадгалж үлдээнэ
            MainController.setCurrentUser(user);
            try {
                // 3. Үндсэн цэс (main.fxml) рүү шилжинэ
                App.setRoot("main");
            } catch (IOException e) {
                lblError.setText("Үндсэн цэсийг ачаалахад алдаа гарлаа: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            // Нууц үг эсвэл нэр буруу бол алдааны анхааруулга харуулна
            lblError.setText("Хэрэглэгчийн нэр эсвэл нууц үг буруу байна!");
        }
    }
}
