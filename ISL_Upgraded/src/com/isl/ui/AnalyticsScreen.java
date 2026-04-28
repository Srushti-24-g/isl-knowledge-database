package com.isl.ui;

import com.isl.db.SignDAO;
import com.isl.model.SearchResult;
import javafx.animation.*;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.effect.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.scene.text.*;
import javafx.stage.*;
import javafx.util.Duration;

import java.util.List;

public class AnalyticsScreen {

    private static final String BG      = "#080818";
    private static final String CARD    = "#10102A";
    private static final String BORDER  = "rgba(255,255,255,0.08)";
    private static final String ACCENT1 = "#7C3AED";
    private static final String ACCENT2 = "#0EA5E9";
    private static final String ACCENT3 = "#10B981";
    private static final String TEXT    = "#E2E8F0";
    private static final String MUTED   = "#94A3B8";

    public static void show(SignDAO dao, Stage owner) {
        Stage modal = new Stage();
        modal.initModality(Modality.WINDOW_MODAL);
        modal.initOwner(owner);
        modal.setTitle("Analytics Dashboard");

        VBox root = new VBox(0);
        root.setStyle("-fx-background-color: " + BG + ";");

        // ── TOP BAR ───────────────────────────────────────────────────────
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(24, 32, 20, 32));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: " + CARD + "; -fx-border-color: " + BORDER + "; -fx-border-width: 0 0 1 0;");

        Text title = new Text("📊  Analytics Dashboard");
        title.setStyle("-fx-font-family: 'Trebuchet MS'; -fx-font-size: 24px; -fx-font-weight: 700;");
        title.setFill(new LinearGradient(0,0,1,0,true,CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#A78BFA")), new Stop(1, Color.web("#60A5FA"))));

        Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);

        Label subtitle = new Label("ISL Knowledge Base · Live Stats");
        subtitle.setStyle("-fx-font-size: 12px; -fx-text-fill: " + MUTED + "; -fx-font-family: 'Trebuchet MS';");

        topBar.getChildren().addAll(title, spacer, subtitle);

        // ── STAT CARDS ROW ────────────────────────────────────────────────
        List<SearchResult> topSearches = dao.getTopSearches();
        List<SearchResult> catStats    = dao.getSignsPerCategory();
        int totalSigns = catStats.stream().mapToInt(SearchResult::getCount).sum();
        int topCount   = topSearches.isEmpty() ? 0 : topSearches.get(0).getCount();

        HBox statCards = new HBox(16);
        statCards.setPadding(new Insets(24, 32, 0, 32));
        statCards.getChildren().addAll(
            statCard("🤟", "Total Signs",     String.valueOf(totalSigns), ACCENT1),
            statCard("📂", "Categories",      String.valueOf(catStats.size()), ACCENT2),
            statCard("🔥", "Top Searches",    topSearches.isEmpty() ? "—" : topSearches.get(0).getSearchWord(), ACCENT3),
            statCard("📈", "Peak Count",      String.valueOf(topCount), "#F59E0B")
        );

        // ── CONTENT ───────────────────────────────────────────────────────
        HBox content = new HBox(20);
        content.setPadding(new Insets(20, 32, 28, 32));
        content.setPrefHeight(340);

        VBox leftSection = new VBox(12);
        HBox.setHgrow(leftSection, Priority.ALWAYS);
        Label t1 = sectionLabel("🔥  Top Searched Signs", ACCENT1);
        TableView<SearchResult> topTable = buildTable(topSearches, "Search Word", "Count", ACCENT1);
        VBox.setVgrow(topTable, Priority.ALWAYS);
        leftSection.getChildren().addAll(t1, topTable);

        VBox rightSection = new VBox(12);
        HBox.setHgrow(rightSection, Priority.ALWAYS);
        Label t2 = sectionLabel("📂  Signs per Category", ACCENT2);
        TableView<SearchResult> catTable = buildTable(catStats, "Category", "Count", ACCENT2);
        VBox.setVgrow(catTable, Priority.ALWAYS);
        rightSection.getChildren().addAll(t2, catTable);

        content.getChildren().addAll(leftSection, rightSection);

        // ── FOOTER ────────────────────────────────────────────────────────
        HBox footer = new HBox();
        footer.setPadding(new Insets(16, 32, 20, 32));
        footer.setAlignment(Pos.CENTER_RIGHT);
        footer.setStyle("-fx-border-color: " + BORDER + "; -fx-border-width: 1 0 0 0;");

        Button closeBtn = new Button("✕  Close Analytics");
        closeBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, " + ACCENT1 + ", " + ACCENT2 + ");" +
            "-fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: 700;" +
            "-fx-padding: 11 30; -fx-background-radius: 9; -fx-cursor: hand;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );
        closeBtn.setOnMouseEntered(e -> closeBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, " + ACCENT2 + ", " + ACCENT1 + ");" +
            "-fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: 700;" +
            "-fx-padding: 11 30; -fx-background-radius: 9; -fx-cursor: hand;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"));
        closeBtn.setOnMouseExited(e -> closeBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, " + ACCENT1 + ", " + ACCENT2 + ");" +
            "-fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: 700;" +
            "-fx-padding: 11 30; -fx-background-radius: 9; -fx-cursor: hand;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"));
        closeBtn.setOnAction(e -> modal.close());
        footer.getChildren().add(closeBtn);

        root.getChildren().addAll(topBar, statCards, content, footer);

        // Entry fade
        root.setOpacity(0);
        FadeTransition ft = new FadeTransition(Duration.millis(300), root);
        ft.setToValue(1); ft.play();

        modal.setScene(new Scene(root, 780, 640));
        modal.show();
    }

    private static VBox statCard(String icon, String label, String value, String color) {
        VBox card = new VBox(6);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(18, 20, 18, 20));
        HBox.setHgrow(card, Priority.ALWAYS);
        card.setStyle(
            "-fx-background-color: " + color + "12;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: " + color + "25; -fx-border-width: 1.5; -fx-border-radius: 12;"
        );
        Label iconLbl = new Label(icon);
        iconLbl.setStyle("-fx-font-size: 22px;");
        Label valueLbl = new Label(value);
        valueLbl.setStyle(
            "-fx-font-size: 22px; -fx-font-weight: 700; -fx-text-fill: " + color + ";" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );
        Label labelLbl = new Label(label);
        labelLbl.setStyle("-fx-font-size: 11px; -fx-text-fill: " + MUTED + "; -fx-font-family: 'Trebuchet MS';");
        card.getChildren().addAll(iconLbl, valueLbl, labelLbl);

        ScaleTransition st = new ScaleTransition(Duration.millis(200), card);
        card.setOnMouseEntered(e -> { st.setToX(1.03); st.setToY(1.03); st.play(); });
        card.setOnMouseExited(e  -> { st.setToX(1.00); st.setToY(1.00); st.play(); });
        return card;
    }

    private static TableView<SearchResult> buildTable(
            List<SearchResult> data, String col1, String col2, String accentColor) {
        TableView<SearchResult> tv = new TableView<>();
        tv.setStyle(
            "-fx-background-color: " + CARD + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 10; -fx-background-radius: 10;" +
            "-fx-border-width: 1.5;"
        );
        tv.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<SearchResult, String>  c1 = new TableColumn<>(col1);
        c1.setCellValueFactory(new PropertyValueFactory<>("searchWord"));
        c1.setStyle("-fx-text-fill: " + TEXT + ";");

        TableColumn<SearchResult, Integer> c2 = new TableColumn<>(col2);
        c2.setCellValueFactory(new PropertyValueFactory<>("count"));
        c2.setPrefWidth(80);

        // Color-code count column with bars
        c2.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Integer item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) { setGraphic(null); setText(null); return; }
                HBox bar = new HBox(8);
                bar.setAlignment(Pos.CENTER_LEFT);
                int maxVal = data.stream().mapToInt(SearchResult::getCount).max().orElse(1);
                double pct = (double) item / maxVal;
                Region fill = new Region();
                fill.setPrefWidth(70 * pct);
                fill.setPrefHeight(6);
                fill.setStyle("-fx-background-color: " + accentColor + "; -fx-background-radius: 3;");
                Label numLbl = new Label(String.valueOf(item));
                numLbl.setStyle("-fx-font-size: 12px; -fx-text-fill: " + TEXT + "; -fx-font-family: 'Trebuchet MS'; -fx-font-weight: 700;");
                bar.getChildren().addAll(fill, numLbl);
                setGraphic(bar); setText(null);
            }
        });

        tv.getColumns().addAll(c1, c2);
        tv.setItems(FXCollections.observableArrayList(data));
        return tv;
    }

    private static Label sectionLabel(String text, String color) {
        Label l = new Label(text);
        l.setStyle(
            "-fx-font-size: 14px; -fx-font-weight: 700; -fx-text-fill: " + color + ";" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );
        return l;
    }
}
