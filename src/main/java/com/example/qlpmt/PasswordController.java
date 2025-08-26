package com.example.qlpmt;

import io.github.palexdev.materialfx.controls.MFXTextField;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.net.URL;
import java.util.Properties;
import java.util.ResourceBundle;
import java.util.Date;

public class PasswordController implements Initializable {
    @FXML
    private ImageView exit;
    @FXML
    private ImageView minimize;
    @FXML
    private Button quenmk;
    @FXML
    private MFXTextField username;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        exit.setOnMouseClicked(event -> {
            Stage stage = (Stage) ((ImageView) event.getSource()).getScene().getWindow();
            stage.close();
        });

        minimize.setOnMouseClicked(event -> {
            Stage stage = (Stage) ((ImageView) event.getSource()).getScene().getWindow();
            stage.setIconified(true);
        });

        quenmk.setOnMouseClicked(event -> {
            // Test gửi mail tĩnh
            sendNewAccountInfo("tnhan20152016@gmail.com", "123456");
        });
    }

    private void sendNewAccountInfo(String email, String newPassword) {
        final String fromEmail = "tnhan20151016@gmail.com";
        final String password = "gyazsbjyvkkcoiep"; // Mật khẩu ứng dụng
        final String toEmail = email;

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true"); // TLS
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(fromEmail, password);
            }
        });

        sendEmail(session, toEmail, "Mật khẩu mới của bạn", "Mật khẩu mới là: " + newPassword);
    }

    private static void sendEmail(Session session, String toEmail, String subject, String body) {
        try {
            MimeMessage msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress("tnhan20151016@gmail.com", "Quản lý PMT"));
            msg.setReplyTo(InternetAddress.parse("tnhan20151016@gmail.com", false));
            msg.setSubject(subject, "UTF-8");
            msg.setText(body, "UTF-8");
            msg.setSentDate(new Date());
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail, false));

            System.out.println("Sending email...");
            Transport.send(msg);
            System.out.println("Email Sent Successfully!!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
