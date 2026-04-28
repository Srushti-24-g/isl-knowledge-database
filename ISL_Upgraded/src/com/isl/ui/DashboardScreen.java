package com.isl.ui;

import com.isl.db.SignDAO;
import com.isl.db.DBConnection;
import com.isl.model.Sign;
import javafx.animation.*;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.effect.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.scene.text.*;
import javafx.stage.*;
import javafx.util.Duration;

import java.awt.Desktop;
import java.io.File;
import java.net.URI;
import java.util.List;

public class DashboardScreen {

    private final int     userId;
    private final String  userName;
    private final SignDAO dao = new SignDAO();

    private TableView<Sign>  table;
    private TextField        searchField;
    private ComboBox<String> categoryFilter;
    private Label            statusLabel;
    private VBox             detailPanel;

    // Color palette (dashboard uses warm-tinted light/soft-dark theme)
    private static final String BG_DARK    = "#0D0D1A";
    private static final String BG_PANEL   = "#13132A";
    private static final String BG_CARD    = "#1A1A30";
    private static final String BG_SURFACE = "#20203A";
    private static final String ACCENT1    = "#7C3AED";
    private static final String ACCENT2    = "#0EA5E9";
    private static final String ACCENT3    = "#10B981";
    private static final String TEXT_MAIN  = "#E2E8F0";
    private static final String TEXT_MUTED = "#94A3B8";
    private static final String BORDER     = "rgba(255,255,255,0.08)";

    public DashboardScreen(int userId, String userName) {
        this.userId   = userId;
        this.userName = userName;
    }

    public void show(Stage stage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + BG_DARK + ";");
        root.setLeft(buildSidebar(stage));
        root.setCenter(buildMainContent());

        Scene scene = new Scene(root, 1400, 860);
        stage.setScene(scene);
        stage.setTitle("ISL Knowledge Database — Dashboard");

        if (DBConnection.testConnection()) {
            loadSigns(dao.getAllSigns());
        } else {
            statusLabel.setText("⚠  Database connection failed");
        }
    }

    // ── SIDEBAR ────────────────────────────────────────────────────────────────
    private VBox buildSidebar(Stage stage) {
        VBox sidebar = new VBox(0);
        sidebar.setPrefWidth(265);
        sidebar.setStyle(
            "-fx-background-color: " + BG_PANEL + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-width: 0 1 0 0;"
        );

        // Logo area
        VBox logoArea = new VBox(6);
        logoArea.setPadding(new Insets(30, 22, 26, 22));

        StackPane logoBadge = new StackPane();
        Circle logoBg = new Circle(26);
        logoBg.setFill(new LinearGradient(0,0,1,1,true,CycleMethod.NO_CYCLE,
            new Stop(0, Color.web(ACCENT1)), new Stop(1, Color.web(ACCENT2))));
        DropShadow logoGlow = new DropShadow();
        logoGlow.setRadius(14); logoGlow.setColor(Color.web(ACCENT1, 0.6));
        logoBg.setEffect(logoGlow);
        Label logoEmoji = new Label("🤟");
        logoEmoji.setStyle("-fx-font-size: 22px;");
        logoBadge.getChildren().addAll(logoBg, logoEmoji);

        Label brand = new Label("ISL Knowledge");
        brand.setStyle(
            "-fx-font-family: 'Trebuchet MS', sans-serif;" +
            "-fx-font-size: 18px; -fx-font-weight: 700;" +
            "-fx-text-fill: " + TEXT_MAIN + ";"
        );
        Label ver = new Label("Database v1.0");
        ver.setStyle("-fx-font-size: 11px; -fx-text-fill: " + TEXT_MUTED + "; -fx-font-family: 'Trebuchet MS';");

        logoArea.getChildren().addAll(logoBadge, brand, ver);

        // User badge
        HBox userBadge = new HBox(12);
        userBadge.setPadding(new Insets(12, 20, 12, 20));
        userBadge.setAlignment(Pos.CENTER_LEFT);
        userBadge.setStyle(
            "-fx-background-color: rgba(124,58,237,0.12);" +
            "-fx-border-color: rgba(124,58,237,0.2);" +
            "-fx-border-width: 0 0 0 3;"
        );
        StackPane avatar = new StackPane();
        Circle avCircle = new Circle(18, Color.web(ACCENT1));
        Label avText = new Label(userName.substring(0, Math.min(1, userName.length())).toUpperCase());
        avText.setStyle("-fx-font-size: 14px; -fx-font-weight: 700; -fx-text-fill: white;");
        avatar.getChildren().addAll(avCircle, avText);

        VBox userInfo = new VBox(2);
        Label uname = new Label(userName);
        uname.setStyle("-fx-font-size: 13px; -fx-font-weight: 700; -fx-text-fill: " + TEXT_MAIN + "; -fx-font-family: 'Trebuchet MS';");
        Label urole = new Label(userId > 0 ? "✅ Authenticated" : "👁 Guest Mode");
        urole.setStyle("-fx-font-size: 11px; -fx-text-fill: " + ACCENT3 + "; -fx-font-family: 'Trebuchet MS';");
        userInfo.getChildren().addAll(uname, urole);
        userBadge.getChildren().addAll(avatar, userInfo);

        // Navigation
        VBox nav = new VBox(4);
        nav.setPadding(new Insets(18, 14, 18, 14));
        Label navHeader = new Label("NAVIGATION");
        navHeader.setStyle("-fx-font-size: 10px; -fx-font-weight: 700; -fx-text-fill: " + TEXT_MUTED + "; -fx-padding: 0 6 8 6; -fx-font-family: 'Trebuchet MS';");

        Button btnSearch    = navBtn("🔍  Search Signs",   true);
        Button btnBrowse    = navBtn("📋  Browse All",     false);
        Button btnAnalytics = navBtn("📊  Analytics",      false);
        Button btnContribs  = navBtn("👥  Contributors",   false);

        btnSearch.setOnAction(e -> {
            activateNav(btnSearch, btnBrowse, btnAnalytics, btnContribs);
            if (searchField != null) searchField.requestFocus();
        });
        btnBrowse.setOnAction(e -> {
            activateNav(btnBrowse, btnSearch, btnAnalytics, btnContribs);
            loadSigns(dao.getAllSigns());
        });
        btnAnalytics.setOnAction(e -> {
            activateNav(btnAnalytics, btnSearch, btnBrowse, btnContribs);
            AnalyticsScreen.show(dao, stage);
        });
        btnContribs.setOnAction(e -> {
            activateNav(btnContribs, btnSearch, btnBrowse, btnAnalytics);
            ContributorScreen.show(stage);
        });

        nav.getChildren().addAll(navHeader, btnSearch, btnBrowse, btnAnalytics, btnContribs);

        // Stats mini panel
        VBox statsPanel = new VBox(10);
        statsPanel.setPadding(new Insets(16, 16, 16, 16));
        statsPanel.setStyle(
            "-fx-background-color: rgba(14,165,233,0.07);" +
            "-fx-border-color: rgba(14,165,233,0.15);" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;"
        );
        VBox.setMargin(statsPanel, new Insets(0, 14, 0, 14));
        Label statsTitle = new Label("📈  Quick Stats");
        statsTitle.setStyle("-fx-font-size: 11px; -fx-font-weight: 700; -fx-text-fill: " + ACCENT2 + "; -fx-font-family: 'Trebuchet MS';");
        Label statSigns  = statRow("🤟 Total Signs",      "330+");
        Label statCats   = statRow("📂 Categories",       "12");
        Label statMedia  = statRow("🎥 Media Entries",    "280+");
        statsPanel.getChildren().addAll(statsTitle, statSigns, statCats, statMedia);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button logoutBtn = new Button("🚪  Logout");
        logoutBtn.setMaxWidth(Double.MAX_VALUE);
        logoutBtn.setStyle(
            "-fx-background-color: rgba(239,68,68,0.1);" +
            "-fx-text-fill: #FC8181;" +
            "-fx-font-size: 13px; -fx-font-weight: 700;" +
            "-fx-padding: 12 16;" +
            "-fx-cursor: hand;" +
            "-fx-border-color: rgba(239,68,68,0.2);" +
            "-fx-border-radius: 8; -fx-background-radius: 8;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );
        logoutBtn.setOnMouseEntered(e -> logoutBtn.setStyle(
            "-fx-background-color: rgba(239,68,68,0.18); -fx-text-fill: #FCA5A5;" +
            "-fx-font-size: 13px; -fx-font-weight: 700; -fx-padding: 12 16;" +
            "-fx-cursor: hand; -fx-border-color: rgba(239,68,68,0.35);" +
            "-fx-border-radius: 8; -fx-background-radius: 8; -fx-font-family: 'Trebuchet MS', sans-serif;"));
        logoutBtn.setOnMouseExited(e -> logoutBtn.setStyle(
            "-fx-background-color: rgba(239,68,68,0.1); -fx-text-fill: #FC8181;" +
            "-fx-font-size: 13px; -fx-font-weight: 700; -fx-padding: 12 16;" +
            "-fx-cursor: hand; -fx-border-color: rgba(239,68,68,0.2);" +
            "-fx-border-radius: 8; -fx-background-radius: 8; -fx-font-family: 'Trebuchet MS', sans-serif;"));
        logoutBtn.setOnAction(e -> new LoginScreen().show(stage));
        VBox.setMargin(logoutBtn, new Insets(0, 14, 22, 14));

        sidebar.getChildren().addAll(logoArea, darkSep(), userBadge, darkSep(), nav, statsPanel, spacer, logoutBtn);
        return sidebar;
    }

    private Label statRow(String key, String val) {
        Label l = new Label(key + "  " + val);
        l.setStyle(
            "-fx-font-size: 11px; -fx-text-fill: " + TEXT_MUTED + ";" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );
        return l;
    }

    // ── MAIN CONTENT ────────────────────────────────────────────────────────────
    private VBox buildMainContent() {
        VBox panel = new VBox(20);
        panel.setPadding(new Insets(32, 36, 32, 36));
        panel.setStyle("-fx-background-color: " + BG_DARK + ";");

        // Header
        HBox headerRow = new HBox();
        headerRow.setAlignment(Pos.CENTER_LEFT);
        VBox headerText = new VBox(5);
        Text pageTitle = new Text("Sign Language Database");
        pageTitle.setStyle("-fx-font-family: 'Trebuchet MS'; -fx-font-size: 28px; -fx-font-weight: 700;");
        pageTitle.setFill(new LinearGradient(0,0,1,0,true,CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#E2E8F0")), new Stop(1, Color.web("#94A3B8"))));
        Label pageSub = new Label("🔍  Search and explore Indian Sign Language gestures — click any result to preview media");
        pageSub.setStyle("-fx-font-size: 13px; -fx-text-fill: " + TEXT_MUTED + "; -fx-font-family: 'Trebuchet MS';");
        headerText.getChildren().addAll(pageTitle, pageSub);
        headerRow.getChildren().add(headerText);

        // ── SEARCH BAR ────────────────────────────────────────────────────
        HBox searchBar = new HBox(12);
        searchBar.setAlignment(Pos.CENTER_LEFT);
        searchBar.setPadding(new Insets(20, 22, 20, 22));
        searchBar.setStyle(
            "-fx-background-color: " + BG_CARD + ";" +
            "-fx-background-radius: 14;" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 14;" +
            "-fx-border-width: 1.5;"
        );

        Label searchIcon = new Label("🔍");
        searchIcon.setStyle("-fx-font-size: 18px;");

        searchField = new TextField();
        searchField.setPromptText("Type a sign word — e.g. Hello, Thank You, A...");
        HBox.setHgrow(searchField, Priority.ALWAYS);
        searchField.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: " + TEXT_MAIN + ";" +
            "-fx-prompt-text-fill: rgba(148,163,184,0.5);" +
            "-fx-font-size: 15px;" +
            "-fx-padding: 8 0;" +
            "-fx-border-width: 0;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );
        searchField.setPrefHeight(42);

        Region searchSpacer = new Region();
        HBox.setHgrow(searchSpacer, Priority.ALWAYS);

        categoryFilter = new ComboBox<>();
        categoryFilter.setPromptText("All Categories");
        categoryFilter.setPrefWidth(180);
        categoryFilter.getItems().add("All");
        categoryFilter.getItems().addAll(dao.getAllCategories());
        categoryFilter.setValue("All");
        categoryFilter.setStyle(
            "-fx-background-color: " + BG_SURFACE + ";" +
            "-fx-text-fill: " + TEXT_MAIN + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 8; -fx-background-radius: 8;" +
            "-fx-font-size: 13px; -fx-font-family: 'Trebuchet MS';"
        );

        Button searchBtn = gradBtn("🔍  Search", ACCENT1, "#9333EA");
        Button clearBtn  = ghostSmallBtn("✕  Clear");

        searchBar.getChildren().addAll(searchIcon, searchField, categoryFilter, searchBtn, clearBtn);

        // ── STATUS ────────────────────────────────────────────────────────
        statusLabel = new Label("Loading signs...");
        statusLabel.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12px; -fx-font-family: 'Trebuchet MS';");

        // ── TABLE ─────────────────────────────────────────────────────────
        table = new TableView<>();
        table.setStyle(
            "-fx-background-color: " + BG_CARD + ";" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 12; -fx-background-radius: 12;" +
            "-fx-border-width: 1.5;"
        );
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        VBox.setVgrow(table, Priority.ALWAYS);
        table.setPlaceholder(new Label("No results — try a different search"));

        table.getColumns().addAll(
            styledCol("Sign Word",   "signWord",    180),
            styledCol("Category",    "categoryName",130),
            styledCol("Description", "description", 320),
            mediaTypeCol(),
            styledCol("Media Path",  "mediaPath",   220)
        );

        // ── DETAIL PANEL ──────────────────────────────────────────────────
        detailPanel = new VBox(14);
        detailPanel.setPadding(new Insets(20, 22, 20, 22));
        detailPanel.setMinHeight(110);
        detailPanel.setStyle(
            "-fx-background-color: " + BG_CARD + ";" +
            "-fx-background-radius: 14;" +
            "-fx-border-color: " + BORDER + ";" +
            "-fx-border-radius: 14;" +
            "-fx-border-width: 1.5;"
        );
        Label hint = new Label("💡  Select a row to preview sign details · click the Media Type badge to open media");
        hint.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 13px; -fx-font-family: 'Trebuchet MS';");
        detailPanel.getChildren().add(hint);

        // Row selection → update detail panel
        table.getSelectionModel().selectedItemProperty().addListener((obs, old, sign) -> {
            if (sign == null) return;
            updateDetailPanel(sign);
        });

        // Search / clear actions
        searchBtn.setOnAction(e -> doSearch());
        searchField.setOnAction(e -> doSearch());
        clearBtn.setOnAction(e -> {
            searchField.clear();
            categoryFilter.setValue("All");
            loadSigns(dao.getAllSigns());
            statusLabel.setText("Showing all signs");
        });

        panel.getChildren().addAll(headerRow, searchBar, statusLabel, table, detailPanel);
        return panel;
    }

    // ── DETAIL PANEL CONTENT ───────────────────────────────────────────────────
    private void updateDetailPanel(Sign sign) {
        detailPanel.getChildren().clear();

        HBox topRow = new HBox(16);
        topRow.setAlignment(Pos.CENTER_LEFT);

        // Sign word badge
        Label wordBadge = new Label("🤟  " + sign.getSignWord().toUpperCase());
        wordBadge.setStyle(
            "-fx-font-size: 20px; -fx-font-weight: 700;" +
            "-fx-text-fill: white;" +
            "-fx-background-color: linear-gradient(to right, " + ACCENT1 + ", " + ACCENT2 + ");" +
            "-fx-background-radius: 10;" +
            "-fx-padding: 8 18;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );

        // Category pill
        Label catPill = new Label("📂  " + sign.getCategoryName());
        catPill.setStyle(
            "-fx-font-size: 12px; -fx-font-weight: 600;" +
            "-fx-text-fill: " + ACCENT3 + ";" +
            "-fx-background-color: rgba(16,185,129,0.12);" +
            "-fx-border-color: rgba(16,185,129,0.25);" +
            "-fx-border-width: 1; -fx-border-radius: 8; -fx-background-radius: 8;" +
            "-fx-padding: 5 12; -fx-font-family: 'Trebuchet MS', sans-serif;"
        );

        topRow.getChildren().addAll(wordBadge, catPill);

        // Description
        Label desc = new Label(sign.getDescription() != null && !sign.getDescription().isEmpty()
            ? sign.getDescription() : "No description available.");
        desc.setStyle("-fx-font-size: 13px; -fx-text-fill: " + TEXT_MAIN + "; -fx-font-family: 'Trebuchet MS', sans-serif;");
        desc.setWrapText(true);

        // Media button row
        HBox mediaRow = new HBox(12);
        mediaRow.setAlignment(Pos.CENTER_LEFT);

        if (sign.getMediaType() != null && sign.getMediaPath() != null
                && !sign.getMediaType().isEmpty() && !sign.getMediaPath().isEmpty()) {

            String mediaType = sign.getMediaType().toLowerCase();
            String mediaPath = sign.getMediaPath();

            // Determine media icon + color
            String[] iconColor = mediaIconColor(mediaType);
            String   icon      = iconColor[0];
            String   color     = iconColor[1];

            Button mediaBtn = new Button(icon + "  " + sign.getMediaType().toUpperCase() + "  →  " + mediaPath);
            mediaBtn.setStyle(
                "-fx-background-color: " + color + "18;" +
                "-fx-text-fill: " + color + ";" +
                "-fx-font-size: 12px; -fx-font-weight: 700;" +
                "-fx-padding: 8 16;" +
                "-fx-background-radius: 8; -fx-border-radius: 8;" +
                "-fx-border-color: " + color + "35; -fx-border-width: 1.5;" +
                "-fx-cursor: hand; -fx-font-family: 'Trebuchet MS', sans-serif;"
            );
            mediaBtn.setOnMouseEntered(e -> mediaBtn.setStyle(
                "-fx-background-color: " + color + "30; -fx-text-fill: " + color + ";" +
                "-fx-font-size: 12px; -fx-font-weight: 700;" +
                "-fx-padding: 8 16;" +
                "-fx-background-radius: 8; -fx-border-radius: 8;" +
                "-fx-border-color: " + color + "60; -fx-border-width: 1.5;" +
                "-fx-cursor: hand; -fx-font-family: 'Trebuchet MS', sans-serif;"));
            mediaBtn.setOnMouseExited(e -> mediaBtn.setStyle(
                "-fx-background-color: " + color + "18; -fx-text-fill: " + color + ";" +
                "-fx-font-size: 12px; -fx-font-weight: 700;" +
                "-fx-padding: 8 16;" +
                "-fx-background-radius: 8; -fx-border-radius: 8;" +
                "-fx-border-color: " + color + "35; -fx-border-width: 1.5;" +
                "-fx-cursor: hand; -fx-font-family: 'Trebuchet MS', sans-serif;"));

            // *** THE BIG FEATURE: click to pop media ***
            mediaBtn.setOnAction(e -> openMedia(sign.getMediaType(), mediaPath));

            Label clickHint = new Label("👆  Click to open");
            clickHint.setStyle("-fx-font-size: 11px; -fx-text-fill: " + TEXT_MUTED + "; -fx-font-family: 'Trebuchet MS';");
            mediaRow.getChildren().addAll(mediaBtn, clickHint);

        } else {
            Label noMedia = new Label("🚫  No media linked for this sign");
            noMedia.setStyle("-fx-font-size: 12px; -fx-text-fill: " + TEXT_MUTED + "; -fx-font-family: 'Trebuchet MS';");
            mediaRow.getChildren().add(noMedia);
        }

        detailPanel.getChildren().addAll(topRow, desc, mediaRow);

        // Slide-in animation
        detailPanel.setTranslateY(10); detailPanel.setOpacity(0);
        ParallelTransition anim = new ParallelTransition(
            new FadeTransition(Duration.millis(300), detailPanel) {{ setToValue(1); }},
            new TranslateTransition(Duration.millis(300), detailPanel) {{ setToY(0); }}
        );
        anim.play();
    }

    // ── MEDIA POPUP ────────────────────────────────────────────────────────────
    private void openMedia(String mediaType, String mediaPath) {
        String type = mediaType.toLowerCase();

        // Is it a URL / link?
        boolean isUrl = mediaPath.startsWith("http://") || mediaPath.startsWith("https://")
                     || mediaPath.startsWith("www.") || mediaPath.startsWith("ftp://");

        if (isUrl || type.contains("link") || type.contains("url") || type.contains("web")) {
            openLink(mediaPath.startsWith("http") ? mediaPath : "https://" + mediaPath);
            return;
        }

        // Is it an image?
        if (type.contains("image") || type.contains("img") || type.contains("photo") ||
            type.contains("jpg")   || type.contains("png") || type.contains("gif") || type.contains("jpeg")) {
            showImagePopup(mediaPath);
            return;
        }

        // Video / GIF
        if (type.contains("video") || type.contains("mp4") || type.contains("gif") || type.contains("avi")) {
            showVideoPopup(mediaPath);
            return;
        }

        // Fallback: open as file or URL
        try {
            File f = new File(mediaPath);
            if (f.exists()) {
                Desktop.getDesktop().open(f);
            } else if (mediaPath.contains(".")) {
                openLink("https://" + mediaPath);
            } else {
                showGenericPopup(mediaType, mediaPath);
            }
        } catch (Exception ex) {
            showGenericPopup(mediaType, mediaPath);
        }
    }

    private void openLink(String url) {
        // Show animated "opening link" popup then open browser
        Stage popup = new Stage();
        popup.initModality(Modality.NONE);
        popup.initStyle(StageStyle.TRANSPARENT);

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: transparent;");

        VBox card = new VBox(16);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(32, 44, 32, 44));
        card.setStyle(
            "-fx-background-color: #0F0F28;" +
            "-fx-background-radius: 20;" +
            "-fx-border-color: rgba(14,165,233,0.5);" +
            "-fx-border-radius: 20; -fx-border-width: 2;"
        );
        DropShadow glow = new DropShadow();
        glow.setRadius(30); glow.setColor(Color.web(ACCENT2, 0.5));
        card.setEffect(glow);

        Label icon  = new Label("🔗");
        icon.setStyle("-fx-font-size: 40px;");
        Label title = new Label("Opening Link");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: 700; -fx-text-fill: " + ACCENT2 + "; -fx-font-family: 'Trebuchet MS';");
        Label urlLabel = new Label(url.length() > 60 ? url.substring(0, 57) + "..." : url);
        urlLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: " + TEXT_MUTED + "; -fx-font-family: 'Trebuchet MS';");
        urlLabel.setWrapText(true); urlLabel.setMaxWidth(360);

        Button openBtn = new Button("🌐  Open in Browser");
        openBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, " + ACCENT2 + ", #0284C7);" +
            "-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: 700;" +
            "-fx-padding: 12 28; -fx-background-radius: 10; -fx-cursor: hand;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );
        openBtn.setOnAction(e2 -> {
            try { Desktop.getDesktop().browse(new URI(url)); } catch (Exception ex) { ex.printStackTrace(); }
            popup.close();
        });

        Button closeBtn = new Button("Cancel");
        closeBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12px; -fx-cursor: hand; -fx-font-family: 'Trebuchet MS'; -fx-border-width: 0;");
        closeBtn.setOnAction(e2 -> popup.close());

        card.getChildren().addAll(icon, title, urlLabel, openBtn, closeBtn);
        root.getChildren().add(card);

        fadeIn(card);
        popup.setScene(new Scene(root, 500, 280));
        popup.getScene().setFill(Color.TRANSPARENT);
        popup.show();
    }

    private void showImagePopup(String mediaPath) {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Image Preview — " + mediaPath);

        VBox root = new VBox(16);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(24));
        root.setStyle("-fx-background-color: #0A0A1E;");

        Label title = new Label("🖼  Image Preview");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: 700; -fx-text-fill: " + ACCENT2 + "; -fx-font-family: 'Trebuchet MS';");

        StackPane imgHolder = new StackPane();
        imgHolder.setStyle("-fx-background-color: " + BG_CARD + "; -fx-background-radius: 12; -fx-padding: 12;");
        imgHolder.setMinSize(400, 300);

        try {
            String imgUri = new File(mediaPath).exists()
                ? new File(mediaPath).toURI().toString()
                : mediaPath;
            Image img = new Image(imgUri, 500, 400, true, true);
            ImageView iv = new ImageView(img);
            iv.setPreserveRatio(true);
            iv.setFitWidth(500);
            imgHolder.getChildren().add(iv);
        } catch (Exception ex) {
            Label err = new Label("⚠  Could not load image:\n" + mediaPath);
            err.setStyle("-fx-text-fill: #FB7185; -fx-font-size: 13px; -fx-font-family: 'Trebuchet MS'; -fx-text-alignment: center;");
            imgHolder.getChildren().add(err);
        }

        Label pathLabel = new Label("📁  " + mediaPath);
        pathLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: " + TEXT_MUTED + "; -fx-font-family: 'Trebuchet MS';");

        Button closeBtn = gradBtn("✕  Close", "#EF4444", "#DC2626");
        closeBtn.setOnAction(e -> popup.close());

        root.getChildren().addAll(title, imgHolder, pathLabel, closeBtn);
        fadeIn(root);

        popup.setScene(new Scene(root, 580, 520));
        popup.show();
    }

    private void showVideoPopup(String mediaPath) {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Media — " + mediaPath);

        VBox root = new VBox(18);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #0A0A1E;");

        Label icon  = new Label("🎬");
        icon.setStyle("-fx-font-size: 52px;");

        ScaleTransition pulse = new ScaleTransition(Duration.millis(1200), icon);
        pulse.setFromX(1); pulse.setToX(1.12);
        pulse.setFromY(1); pulse.setToY(1.12);
        pulse.setCycleCount(Animation.INDEFINITE); pulse.setAutoReverse(true);
        pulse.play();

        Label title = new Label("Video / Animated Media");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: 700; -fx-text-fill: " + ACCENT1 + "; -fx-font-family: 'Trebuchet MS';");

        Label pathLabel = new Label("📁  " + mediaPath);
        pathLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: " + TEXT_MUTED + "; -fx-font-family: 'Trebuchet MS';");

        Button openBtn = gradBtn("▶  Open with System Player", ACCENT1, "#9333EA");
        openBtn.setOnAction(e -> {
            try {
                File f = new File(mediaPath);
                if (f.exists()) Desktop.getDesktop().open(f);
            } catch (Exception ex) { ex.printStackTrace(); }
            popup.close();
        });

        Button closeBtn = ghostSmallBtn("Cancel");
        closeBtn.setOnAction(e -> popup.close());

        root.getChildren().addAll(icon, title, pathLabel, openBtn, closeBtn);
        fadeIn(root);

        popup.setScene(new Scene(root, 500, 340));
        popup.show();
    }

    private void showGenericPopup(String mediaType, String mediaPath) {
        Stage popup = new Stage();
        popup.initModality(Modality.APPLICATION_MODAL);
        popup.setTitle("Media Info");

        VBox root = new VBox(16);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(36, 44, 36, 44));
        root.setStyle("-fx-background-color: #0A0A1E;");

        Label icon = new Label("📎");
        icon.setStyle("-fx-font-size: 48px;");

        Label t = new Label("Media Reference");
        t.setStyle("-fx-font-size: 18px; -fx-font-weight: 700; -fx-text-fill: " + TEXT_MAIN + "; -fx-font-family: 'Trebuchet MS';");

        Label typeLabel = new Label("Type: " + mediaType);
        typeLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: " + ACCENT3 + "; -fx-font-family: 'Trebuchet MS';");

        Label pathLabel = new Label("Path: " + mediaPath);
        pathLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: " + TEXT_MUTED + "; -fx-font-family: 'Trebuchet MS';");
        pathLabel.setWrapText(true); pathLabel.setMaxWidth(340);

        Button closeBtn = gradBtn("Close", ACCENT1, ACCENT2);
        closeBtn.setOnAction(e -> popup.close());

        root.getChildren().addAll(icon, t, typeLabel, pathLabel, closeBtn);
        fadeIn(root);
        popup.setScene(new Scene(root, 460, 300));
        popup.show();
    }

    // ── MEDIA TYPE BADGE COLUMN ─────────────────────────────────────────────────
    private TableColumn<Sign, String> mediaTypeCol() {
        TableColumn<Sign, String> col = new TableColumn<>("Media Type");
        col.setPrefWidth(120);
        col.setCellValueFactory(new PropertyValueFactory<>("mediaType"));
        col.setCellFactory(c -> new TableCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null || item.isBlank()) {
                    setGraphic(null); setText(null); return;
                }
                String[] ic = mediaIconColor(item.toLowerCase());
                Label badge = new Label(ic[0] + "  " + item.toUpperCase());
                badge.setStyle(
                    "-fx-background-color: " + ic[1] + "20;" +
                    "-fx-text-fill: " + ic[1] + ";" +
                    "-fx-font-size: 11px; -fx-font-weight: 700;" +
                    "-fx-padding: 4 10;" +
                    "-fx-background-radius: 8;" +
                    "-fx-border-color: " + ic[1] + "40; -fx-border-width: 1; -fx-border-radius: 8;" +
                    "-fx-cursor: hand; -fx-font-family: 'Trebuchet MS', sans-serif;"
                );

                // Clicking the badge directly also pops the media
                Sign sign = getTableView().getItems().get(getIndex());
                badge.setOnMouseClicked(e -> {
                    if (sign.getMediaPath() != null && !sign.getMediaPath().isEmpty())
                        openMedia(sign.getMediaType(), sign.getMediaPath());
                });
                badge.setOnMouseEntered(e -> badge.setStyle(badge.getStyle().replace("20;", "35;")));
                badge.setOnMouseExited(e  -> badge.setStyle(badge.getStyle().replace("35;", "20;")));

                setGraphic(badge); setText(null);
            }
        });
        return col;
    }

    // ── HELPERS ────────────────────────────────────────────────────────────────
    private String[] mediaIconColor(String type) {
        if (type.contains("image") || type.contains("img") || type.contains("jpg") || type.contains("png"))
            return new String[]{ "🖼", "#0EA5E9" };
        if (type.contains("video") || type.contains("mp4") || type.contains("avi"))
            return new String[]{ "🎬", "#7C3AED" };
        if (type.contains("gif"))
            return new String[]{ "✨", "#EC4899" };
        if (type.contains("link") || type.contains("url") || type.contains("web") || type.contains("http"))
            return new String[]{ "🔗", "#10B981" };
        if (type.contains("audio") || type.contains("mp3"))
            return new String[]{ "🎵", "#F59E0B" };
        return new String[]{ "📎", "#94A3B8" };
    }

    private void doSearch() {
        String keyword  = searchField.getText().trim();
        String category = categoryFilter.getValue();
        List<Sign> results = keyword.isEmpty() ? dao.getAllSigns() : dao.searchSigns(keyword);
        if (category != null && !category.equals("All"))
            results = results.stream()
                .filter(s -> s.getCategoryName().equalsIgnoreCase(category))
                .toList();
        if (!keyword.isEmpty() && userId > 0)
            dao.saveSearchHistory(userId, keyword);
        loadSigns(results);
        statusLabel.setText("✅  Found " + results.size() + " result(s)" + (keyword.isEmpty() ? "" : " for \"" + keyword + "\""));
    }

    private void loadSigns(List<Sign> signs) {
        table.setItems(FXCollections.observableArrayList(signs));
        if (statusLabel != null)
            statusLabel.setText("Showing " + signs.size() + " sign(s)");
    }

    private TableColumn<Sign, String> styledCol(String title, String prop, int width) {
        TableColumn<Sign, String> c = new TableColumn<>(title);
        c.setCellValueFactory(new PropertyValueFactory<>(prop));
        c.setPrefWidth(width);
        return c;
    }

    private Button navBtn(String text, boolean active) {
        Button b = new Button(text);
        b.setMaxWidth(Double.MAX_VALUE);
        b.setAlignment(Pos.CENTER_LEFT);
        applyNavStyle(b, active);
        return b;
    }

    private void applyNavStyle(Button b, boolean active) {
        String base = "-fx-background-radius: 8; -fx-border-radius: 8;" +
                      "-fx-font-size: 13px; -fx-padding: 11 14; -fx-cursor: hand; -fx-font-weight: 600;" +
                      "-fx-font-family: 'Trebuchet MS', sans-serif;";
        b.setStyle(active
            ? base + "-fx-background-color: rgba(124,58,237,0.18); -fx-text-fill: #A78BFA; -fx-border-color: rgba(124,58,237,0.25); -fx-border-width: 1;"
            : base + "-fx-background-color: transparent; -fx-text-fill: " + TEXT_MUTED + "; -fx-border-color: transparent; -fx-border-width: 1;");
        b.setOnMouseEntered(e -> {
            if (!b.getStyle().contains("#A78BFA"))
                b.setStyle(base + "-fx-background-color: rgba(255,255,255,0.04); -fx-text-fill: " + TEXT_MAIN + "; -fx-border-color: transparent; -fx-border-width: 1;");
        });
        b.setOnMouseExited(e -> {
            if (!b.getStyle().contains("#A78BFA"))
                b.setStyle(base + "-fx-background-color: transparent; -fx-text-fill: " + TEXT_MUTED + "; -fx-border-color: transparent; -fx-border-width: 1;");
        });
    }

    private void activateNav(Button active, Button... others) {
        applyNavStyle(active, true);
        for (Button b : others) applyNavStyle(b, false);
    }

    private Button gradBtn(String text, String c1, String c2) {
        Button b = new Button(text);
        String base =
            "-fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: 700;" +
            "-fx-padding: 10 22; -fx-background-radius: 9; -fx-cursor: hand;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;";
        b.setStyle(base + "-fx-background-color: linear-gradient(to right, " + c1 + ", " + c2 + ");");
        b.setOnMouseEntered(e -> b.setStyle(base + "-fx-background-color: linear-gradient(to right, " + c2 + ", " + c1 + ");"));
        b.setOnMouseExited(e  -> b.setStyle(base + "-fx-background-color: linear-gradient(to right, " + c1 + ", " + c2 + ");"));
        return b;
    }

    private Button ghostSmallBtn(String text) {
        Button b = new Button(text);
        String base =
            "-fx-font-size: 12px; -fx-font-weight: 600;" +
            "-fx-padding: 10 18; -fx-background-radius: 9; -fx-cursor: hand;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;";
        b.setStyle(base +
            "-fx-background-color: transparent; -fx-text-fill: " + TEXT_MUTED + ";" +
            "-fx-border-color: " + BORDER + "; -fx-border-width: 1.5; -fx-border-radius: 9;");
        b.setOnMouseEntered(e -> b.setStyle(base +
            "-fx-background-color: rgba(255,255,255,0.05); -fx-text-fill: " + TEXT_MAIN + ";" +
            "-fx-border-color: rgba(255,255,255,0.15); -fx-border-width: 1.5; -fx-border-radius: 9;"));
        b.setOnMouseExited(e -> b.setStyle(base +
            "-fx-background-color: transparent; -fx-text-fill: " + TEXT_MUTED + ";" +
            "-fx-border-color: " + BORDER + "; -fx-border-width: 1.5; -fx-border-radius: 9;"));
        return b;
    }

    private Separator darkSep() {
        Separator s = new Separator();
        s.setStyle("-fx-background-color: rgba(255,255,255,0.06);");
        return s;
    }

    private void fadeIn(javafx.scene.Node node) {
        node.setOpacity(0);
        FadeTransition ft = new FadeTransition(Duration.millis(250), node);
        ft.setToValue(1); ft.play();
    }
}
