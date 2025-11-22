package com.bookingcinema.controller;

import com.bookingcinema.App;
import com.bookingcinema.utils.UserSession;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;

import java.io.IOException;

public class ManagerDashboardController {

    @FXML private Label lblWelcome;
    @FXML private BorderPane contentPane;

    @FXML
    public void initialize() {
        if (UserSession.getInstance().getCurrentUser() != null) {
            lblWelcome.setText("Xin chào, " + UserSession.getInstance().getCurrentUser().getHoTen());
        }

        try {
            loadPhimShowtimeView();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadContent(String fxmlFile) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/bookingcinema/view/" + fxmlFile + ".fxml"));
        Parent root = loader.load();
        contentPane.setCenter(root);
    }

    private void loadPhimShowtimeView() throws IOException {
        loadContent("movie_showtime_management");
    }

    // Đã đổi tên hàm load Report View để tải ReportDetailView.fxml
    private void loadReportView() throws IOException {
        loadContent("ReportView");
    }

    @FXML
    private void switchView(ActionEvent event) throws IOException {
        Button source = (Button) event.getSource();

        if (source.getId().equals("btnQLPhim")) {
            loadPhimShowtimeView();
        } else if (source.getId().equals("btnQLNhanVien")) {
            contentPane.setCenter(new Label("Chức năng Quản lý Nhân viên đang được phát triển..."));
        } else if (source.getId().equals("btnBaoCao")) {
            loadReportView();
        }
    }

    @FXML
    public void handleLogout() throws IOException {
        UserSession.getInstance().clearSession();
        App.setRoot("login");
    }
}