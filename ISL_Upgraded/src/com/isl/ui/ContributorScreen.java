package com.isl.ui;

import com.isl.db.DBConnection;
import javafx.animation.*;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.scene.text.*;
import javafx.stage.*;
import javafx.util.Duration;

import java.sql.*;

public class ContributorScreen {

    private static final String BG      = "#080818";
    private static final String CARD    = "#10102A";
    private static final String BORDER  = "rgba(255,255,255,0.08)";
    private static final String ACCENT1 = "#10B981";
    private static final String ACCENT2 = "#0EA5E9";
    private static final String TEXT    = "#E2E8F0";
    private static final String MUTED   = "#94A3B8";

    public static void show(Stage owner) {
        Stage modal = new Stage();
        modal.initModality(Modality.WINDOW_MODAL);
        modal.initOwner(owner);
        modal.setTitle("Dataset Contributors");

        VBox root = new VBox(0);
        root.setStyle("-fx-background-color: " + BG + ";");

        // ── TOP BAR ───────────────────────────────────────────────────────
        HBox topBar = new HBox(14);
        topBar.setPadding(new Insets(24, 32, 20, 32));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: " + CARD + "; -fx-border-color: " + BORDER + "; -fx-border-width: 0 0 1 0;");

        StackPane iconBadge = new StackPane();
        Circle ic = new Circle(22);
        ic.setFill(new LinearGradient(0,0,1,1,true,CycleMethod.NO_CYCLE,
            new Stop(0, Color.web(ACCENT1)), new Stop(1, Color.web(ACCENT2))));
        DropShadow g = new DropShadow(); g.setRadius(12); g.setColor(Color.web(ACCENT1, 0.5));
        ic.setEffect(g);
        Label iconL = new Label("👥"); iconL.setStyle("-fx-font-size: 20px;");
        iconBadge.getChildren().addAll(ic, iconL);

        VBox titleBox = new VBox(3);
        Text title = new Text("Dataset Contributors");
        title.setStyle("-fx-font-family: 'Trebuchet MS'; -fx-font-size: 22px; -fx-font-weight: 700;");
        title.setFill(new LinearGradient(0,0,1,0,true,CycleMethod.NO_CYCLE,
            new Stop(0, Color.web(ACCENT1)), new Stop(1, Color.web(ACCENT2))));
        Label sub = new Label("People who made this database possible");
        sub.setStyle("-fx-font-size: 12px; -fx-text-fill: " + MUTED + "; -fx-font-family: 'Trebuchet MS';");
        titleBox.getChildren().addAll(title, sub);

        topBar.getChildren().addAll(iconBadge, titleBox);

        // ── TABLE ─────────────────────────────────────────────────────────
        VBox tableWrapper = new VBox(0);
        tableWrapper.setPadding(new Insets(24, 32, 0, 32));
        VBox.setVgrow(tableWrapper, Priority.ALWAYS);

        TableView<ObservableList<String>> tv = new TableView<>();
        tv.setStyle(
            "-fx-background-color: " + CARD + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 12; -fx-background-radius: 12;" +
            "-fx-border-width: 1.5;"
        );
        tv.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        VBox.setVgrow(tv, Priority.ALWAYS);

        String[] colNames = {"Name", "Organization", "Country"};
        String[] colIcons = {"👤", "🏢", "🌍"};
        for (int i = 0; i < colNames.length; i++) {
            final int idx = i;
            TableColumn<ObservableList<String>, String> col = new TableColumn<>(colIcons[i] + "  " + colNames[i]);
            col.setCellValueFactory(p ->
                new javafx.beans.property.SimpleStringProperty(p.getValue().get(idx)));
            col.setCellFactory(c -> new TableCell<>() {
                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) { setText(null); return; }
                    setText(item);
                    setStyle("-fx-text-fill: " + TEXT + "; -fx-font-size: 13px; -fx-font-family: 'Trebuchet MS';");
                }
            });
            tv.getColumns().add(col);
        }

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT contributor_name, organization, country FROM Contributor")) {
            while (rs.next()) {
                tv.getItems().add(FXCollections.observableArrayList(
                    rs.getString(1), rs.getString(2), rs.getString(3)));
            }
        } catch (Exception e) {
            Label err = new Label("⚠  Could not load contributors: " + e.getMessage());
            err.setStyle("-fx-text-fill: #FB7185; -fx-font-size: 13px; -fx-font-family: 'Trebuchet MS';");
            tv.setPlaceholder(err);
        }

        tableWrapper.getChildren().add(tv);

        // ── FOOTER ────────────────────────────────────────────────────────
        HBox footer = new HBox();
        footer.setPadding(new Insets(18, 32, 22, 32));
        footer.setAlignment(Pos.CENTER_RIGHT);
        footer.setStyle("-fx-border-color: " + BORDER + "; -fx-border-width: 1 0 0 0;");

        Button closeBtn = new Button("✕  Close");
        closeBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, " + ACCENT1 + ", " + ACCENT2 + ");" +
            "-fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: 700;" +
            "-fx-padding: 11 30; -fx-background-radius: 9; -fx-cursor: hand;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );
        closeBtn.setOnAction(e -> modal.close());
        footer.getChildren().add(closeBtn);

        root.getChildren().addAll(topBar, tableWrapper, footer);

        root.setOpacity(0);
        FadeTransition ft = new FadeTransition(Duration.millis(280), root);
        ft.setToValue(1); ft.play();

        modal.setScene(new Scene(root, 680, 520));
        modal.show();
    }
}
