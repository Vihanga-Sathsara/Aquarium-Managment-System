package com.aquaticplants.southernaquaticplantsfarm.Controller;

import com.aquaticplants.southernaquaticplantsfarm.bo.BOFactory;
import com.aquaticplants.southernaquaticplantsfarm.bo.custom.UserBO;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import javafx.event.ActionEvent;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Optional;
import java.util.Properties;
import java.util.Random;
import java.util.ResourceBundle;

public class RecoveryCodeEmailController implements Initializable {

    private final UserBO userBO = (UserBO) BOFactory.getInstance().getBO(BOFactory.BOType.USER);

    @FXML
    private JFXButton btnSend;

    @FXML
    private JFXTextField txtEmail;


    @FXML
    private JFXTextField txtUserName;

    private int code;

    public int genaratePasskey(){
        Random rand = new Random();
        code = 100000 + rand.nextInt(900000);
        return code;
    }

    @FXML
    void btnSendOnAction(ActionEvent event) throws SQLException, ClassNotFoundException {

       String userName = txtUserName.getText();
       String employeeEmail = userBO.checkUser(userName);

        if(employeeEmail.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "You haven't any account...!");
            alert.showAndWait();
            return;
        }

        ResetPasswordController resetPasswordController = new ResetPasswordController();

        int passkey = genaratePasskey();
        resetPasswordController.gotOtp(passkey);
        resetPasswordController.getUserGmail(employeeEmail);
        String subject = "Recovery Code";
        String body = String.valueOf(passkey);



        if (subject.isEmpty() || body.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Subject and body must not be empty!").show();
            return;
        }

        if (employeeEmail != null) {
            sendEmailWithGmail(employeeEmail, subject, body);
        }else {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Unknown email context");
            alert.showAndWait();
        }
    }


    void sendEmailWithGmail(String to, String subject, String body) {
        final String FROM = "sandeepay79@gmail.com";
        String PASSWORD = "ukhmbboniuagksgx";

        // Create a new Properties object to hold configuration settings for the SMTP (Simple Mail Transfer Protocol) connection
        Properties props = new Properties();

        // Enable SMTP authentication. This requires the server to authenticate the sender before sending emails.
        props.put("mail.smtp.auth", "true");

        // Enable STARTTLS, which upgrades an insecure connection to a secure one (TLS encryption).
        props.put("mail.smtp.starttls.enable", "true");

        // Specify the SMTP server host. For Gmail, it is "smtp.gmail.com".
        props.put("mail.smtp.host", "smtp.gmail.com");

        // Specify the port to use for SMTP. Port 587 is used for TLS connections. Alternatively, port 465 can be used for SSL.
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {

            // Replace with your email and app password
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM,PASSWORD); // Replace with your email and password
            }
        });

        try {
            // Create a new MimeMessage object to represent the email message.
            Message message = new MimeMessage(session);

            // Set the sender's email address using the from parameter.
            message.setFrom(new InternetAddress(FROM));

            // Set the recipient(s) of the email. The to parameter is parsed to handle multiple recipients, if necessary.
            // Message.RecipientType.TO defines that this is the primary recipient (To field).
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));

            // Set the subject of the email using the subject parameter.
            message.setSubject(subject);

            // Set the body (content) of the email using the messageBody parameter.
            message.setText(body);

            // Send the email message using the Transport.send() method.
            // This sends the email through the SMTP server configured in the session.
            Transport.send(message);

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Email sent successfully!", ButtonType.OK);
            Optional<ButtonType> buttonType = alert.showAndWait();

            if (buttonType.get() == ButtonType.OK) {
                Stage currentStage = (Stage) btnSend.getScene().getWindow();
                currentStage.close();
                Parent load = FXMLLoader.load(getClass().getResource("/View/ResetPassword.fxml"));
                Scene scene = new Scene(load);
                Stage stage = new Stage();
                stage.setScene(scene);
                stage.show();
            }


        } catch (MessagingException | IOException e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Failed to send email.").show();
        }
      }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

}
