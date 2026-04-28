package com.isl.ui;

import com.isl.db.SignDAO;
import com.isl.db.DBConnection;
import javafx.animation.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.util.Duration;

public class LoginScreen {

    private TextField userField;
    private TextField emailField;

    public void show(Stage stage) {

        // ── ROOT: Deep-space aurora background ──────────────────────────────
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #050510;");

        // Layered radial glows
        String[] glowColors = { "#1a0533", "#0a1f4d", "#001a33" };
        double[] glowSizes  = { 700, 600, 500 };
        double[] glowTX     = { -350, 350, 0 };
        double[] glowTY     = { -200, 200, 100 };
        for (int i = 0; i < 3; i++) {
            Region glow = new Region();
            RadialGradient rg = new RadialGradient(0, 0, 0.5, 0.5, 0.5, true,
                CycleMethod.NO_CYCLE,
                new Stop(0, Color.web(glowColors[i], 0.9)),
                new Stop(1, Color.TRANSPARENT)
            );
            glow.setBackground(new Background(new BackgroundFill(rg, CornerRadii.EMPTY, Insets.EMPTY)));
            glow.setPrefSize(glowSizes[i], glowSizes[i]);
            glow.setTranslateX(glowTX[i]);
            glow.setTranslateY(glowTY[i]);
            root.getChildren().add(glow);
        }

        // Animated floating orbs
        root.getChildren().addAll(
            makeOrb(120, "#7C3AED", 0.15, -480, -220, 6000),
            makeOrb(80,  "#0EA5E9", 0.12,  420, -180, 7500),
            makeOrb(60,  "#10B981", 0.10,  300,  280, 5000),
            makeOrb(45,  "#F59E0B", 0.09, -300,  250, 8000),
            makeOrb(35,  "#EC4899", 0.10,  150, -300, 6500)
        );

        // Star particles
        java.util.Random rng = new java.util.Random(42);
        for (int i = 0; i < 50; i++) {
            Circle dot = new Circle(1 + rng.nextDouble(), Color.web("#FFFFFF", 0.1 + rng.nextDouble() * 0.25));
            dot.setTranslateX(-600 + rng.nextDouble() * 1200);
            dot.setTranslateY(-400 + rng.nextDouble() * 800);
            FadeTransition ft = new FadeTransition(Duration.millis(2000 + (long)(rng.nextDouble() * 3000)), dot);
            ft.setFromValue(0.05); ft.setToValue(0.5);
            ft.setCycleCount(Animation.INDEFINITE); ft.setAutoReverse(true);
            ft.setDelay(Duration.millis((long)(rng.nextDouble() * 3000)));
            ft.play();
            root.getChildren().add(dot);
        }

        // ── CARD: Glassmorphism ─────────────────────────────────────────────
        VBox card = new VBox(26);
        card.setAlignment(Pos.TOP_CENTER);
        card.setPadding(new Insets(52, 68, 52, 68));
        card.setMaxWidth(520);
        card.setStyle(
            "-fx-background-color: rgba(10,8,28,0.78);" +
            "-fx-background-radius: 32;" +
            "-fx-border-color: rgba(140,100,255,0.35) rgba(80,160,255,0.25) rgba(20,200,150,0.15) rgba(140,100,255,0.35);" +
            "-fx-border-width: 1.5;" +
            "-fx-border-radius: 32;"
        );
        DropShadow cardGlow = new DropShadow();
        cardGlow.setRadius(80); cardGlow.setOffsetY(20);
        cardGlow.setColor(Color.color(0.3, 0.1, 0.6, 0.45));
        card.setEffect(cardGlow);

        // ── HEADER ──────────────────────────────────────────────────────────
        VBox headerBox = new VBox(12);
        headerBox.setAlignment(Pos.CENTER);

        // Hex badge
        StackPane iconBadge = new StackPane();
        Polygon hex = new Polygon(30.0,0.0, 58.0,15.0, 58.0,45.0, 30.0,60.0, 2.0,45.0, 2.0,15.0);
        hex.setFill(new LinearGradient(0,0,1,1,true,CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#7C3AED")), new Stop(1, Color.web("#2563EB"))));
        DropShadow hexGlow = new DropShadow();
        hexGlow.setRadius(22); hexGlow.setColor(Color.web("#7C3AED", 0.7));
        hex.setEffect(hexGlow);
        Label iconEmoji = new Label("🤟");
        iconEmoji.setStyle("-fx-font-size: 28px;");
        iconBadge.getChildren().addAll(hex, iconEmoji);

        ScaleTransition pulse = new ScaleTransition(Duration.millis(2200), iconBadge);
        pulse.setFromX(1.0); pulse.setToX(1.07);
        pulse.setFromY(1.0); pulse.setToY(1.07);
        pulse.setCycleCount(Animation.INDEFINITE); pulse.setAutoReverse(true);
        pulse.play();

        Text appTitle = new Text("ISL Knowledge Base");
        appTitle.setStyle(
            "-fx-font-family: 'Trebuchet MS', sans-serif;" +
            "-fx-font-size: 32px;" +
            "-fx-font-weight: 700;"
        );
        appTitle.setFill(new LinearGradient(0,0,1,0,true,CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#A78BFA")),
            new Stop(0.5, Color.web("#60A5FA")),
            new Stop(1, Color.web("#34D399"))
        ));

        Label subtitle = new Label("🇮🇳  Indian Sign Language · 330+ Signs");
        subtitle.setStyle("-fx-font-size: 13px; -fx-text-fill: #94A3B8; -fx-font-weight: 500;");

        HBox badges = new HBox(10);
        badges.setAlignment(Pos.CENTER);
        badges.getChildren().addAll(
            pill("🎥 Videos",   "#7C3AED"),
            pill("🖼 Images",   "#0EA5E9"),
            pill("🔗 Links",    "#10B981"),
            pill("📚 DB",       "#F59E0B")
        );

        headerBox.getChildren().addAll(iconBadge, appTitle, subtitle, badges);

        // Neon divider
        Region neonDiv = new Region();
        neonDiv.setPrefHeight(2); neonDiv.setMaxWidth(300);
        neonDiv.setBackground(new Background(new BackgroundFill(
            new LinearGradient(0,0,1,0,true,CycleMethod.NO_CYCLE,
                new Stop(0, Color.TRANSPARENT),
                new Stop(0.35, Color.web("#7C3AED")),
                new Stop(0.65, Color.web("#0EA5E9")),
                new Stop(1, Color.TRANSPARENT)
            ), CornerRadii.EMPTY, Insets.EMPTY)));
        DropShadow divGlow = new DropShadow();
        divGlow.setRadius(8); divGlow.setColor(Color.web("#7C3AED", 0.8));
        neonDiv.setEffect(divGlow);

        // ── FIELDS ──────────────────────────────────────────────────────────
        userField  = buildField("👤  Username",     "Enter your username",        "#A78BFA");
        emailField = buildField("📧  Email Address", "your.email@example.com",    "#60A5FA");
        userField.setOnAction(e  -> emailField.requestFocus());

        VBox formBox = new VBox(16);
        formBox.getChildren().addAll(
            fieldGroup("USERNAME",      userField,  "#A78BFA"),
            fieldGroup("EMAIL ADDRESS", emailField, "#60A5FA")
        );

        Label errorLabel = new Label("");
        errorLabel.setStyle("-fx-text-fill: #FB7185; -fx-font-size: 13px; -fx-font-weight: 600;");
        errorLabel.setMinHeight(20);

        // ── BUTTONS ─────────────────────────────────────────────────────────
        Button signInBtn = new Button("  🚀  Sign In to Dashboard");
        signInBtn.setPrefHeight(52);
        signInBtn.setMaxWidth(Double.MAX_VALUE);
        applyPrimaryBtn(signInBtn);

        Button guestBtn = new Button("  👁  Explore as Guest");
        guestBtn.setPrefHeight(46);
        guestBtn.setMaxWidth(Double.MAX_VALUE);
        applyGhostBtn(guestBtn);

        signInBtn.setOnAction(e  -> handleLogin(stage, errorLabel));
        emailField.setOnAction(e -> signInBtn.fire());
        guestBtn.setOnAction(e   -> new DashboardScreen(0, "Guest").show(stage));

        VBox buttons = new VBox(12);
        buttons.getChildren().addAll(signInBtn, guestBtn);

        card.getChildren().addAll(headerBox, neonDiv, formBox, errorLabel, buttons);

        // Entry animation
        card.setOpacity(0); card.setTranslateY(45);
        FadeTransition ft = new FadeTransition(Duration.millis(850), card);
        ft.setToValue(1);
        TranslateTransition tt = new TranslateTransition(Duration.millis(850), card);
        tt.setToY(0);
        ParallelTransition entryAnim = new ParallelTransition(ft, tt);
        entryAnim.setInterpolator(Interpolator.EASE_OUT);
        entryAnim.play();

        root.getChildren().add(card);

        Scene scene = new Scene(root, 1200, 800);
        stage.setTitle("ISL Knowledge Database — Sign In");
        stage.setScene(scene);
        stage.setMinWidth(1000); stage.setMinHeight(700);
        stage.show();
    }

    // ── FIELD HELPERS ──────────────────────────────────────────────────────────

    private TextField buildField(String label, String placeholder, String accent) {
        TextField field = new TextField();
        field.setPromptText(placeholder);
        styleFieldNormal(field);
        field.focusedProperty().addListener((obs, old, focused) -> {
            if (focused) {
                field.setStyle(
                    "-fx-background-color: rgba(124,58,237,0.08);" +
                    "-fx-text-fill: #F1F5F9;" +
                    "-fx-prompt-text-fill: rgba(148,163,184,0.5);" +
                    "-fx-font-size: 14px;" +
                    "-fx-padding: 13 16;" +
                    "-fx-border-color: " + accent + ";" +
                    "-fx-border-width: 2;" +
                    "-fx-border-radius: 10;" +
                    "-fx-background-radius: 10;" +
                    "-fx-font-family: 'Trebuchet MS', sans-serif;"
                );
                DropShadow glow = new DropShadow();
                glow.setRadius(10); glow.setColor(Color.web(accent, 0.35));
                field.setEffect(glow);
            } else {
                styleFieldNormal(field);
                field.setEffect(null);
            }
        });
        return field;
    }

    private void styleFieldNormal(TextField f) {
        f.setStyle(
            "-fx-background-color: rgba(255,255,255,0.04);" +
            "-fx-text-fill: #E2E8F0;" +
            "-fx-prompt-text-fill: rgba(148,163,184,0.55);" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 13 16;" +
            "-fx-border-color: rgba(255,255,255,0.1);" +
            "-fx-border-width: 1.5;" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );
        f.setPrefHeight(50);
    }

    private VBox fieldGroup(String labelText, TextField field, String accentColor) {
        VBox grp = new VBox(7);
        Label lbl = new Label(labelText);
        lbl.setStyle(
            "-fx-font-size: 10px;" +
            "-fx-font-weight: 700;" +
            "-fx-text-fill: " + accentColor + ";" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );
        grp.getChildren().addAll(lbl, field);
        return grp;
    }

    private Label pill(String text, String color) {
        Label l = new Label(text);
        l.setStyle(
            "-fx-background-color: " + color + "22;" +
            "-fx-text-fill: " + color + ";" +
            "-fx-font-size: 11px;" +
            "-fx-font-weight: 700;" +
            "-fx-padding: 3 10;" +
            "-fx-background-radius: 20;" +
            "-fx-border-color: " + color + "44;" +
            "-fx-border-width: 1;" +
            "-fx-border-radius: 20;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;"
        );
        return l;
    }

    private Circle makeOrb(double r, String color, double opacity, double tx, double ty, int dur) {
        Circle c = new Circle(r, Color.web(color, opacity));
        c.setEffect(new GaussianBlur(r * 0.65));
        c.setTranslateX(tx); c.setTranslateY(ty);
        TranslateTransition tt = new TranslateTransition(Duration.millis(dur), c);
        tt.setByY(25); tt.setCycleCount(Animation.INDEFINITE); tt.setAutoReverse(true);
        tt.play();
        return c;
    }

    private void applyPrimaryBtn(Button btn) {
        String base =
            "-fx-text-fill: #FFFFFF; -fx-font-size: 15px; -fx-font-weight: 700;" +
            "-fx-background-radius: 12; -fx-border-radius: 12; -fx-cursor: hand;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;";
        btn.setStyle(base + "-fx-background-color: linear-gradient(to right, #7C3AED, #2563EB);");
        DropShadow glow = new DropShadow();
        glow.setRadius(16); glow.setColor(Color.web("#7C3AED", 0.55));
        btn.setEffect(glow);
        btn.setOnMouseEntered(e -> {
            btn.setStyle(base + "-fx-background-color: linear-gradient(to right, #9333EA, #3B82F6);");
            ScaleTransition st = new ScaleTransition(Duration.millis(150), btn);
            st.setToX(1.02); st.setToY(1.02); st.play();
        });
        btn.setOnMouseExited(e -> {
            btn.setStyle(base + "-fx-background-color: linear-gradient(to right, #7C3AED, #2563EB);");
            ScaleTransition st = new ScaleTransition(Duration.millis(150), btn);
            st.setToX(1.0); st.setToY(1.0); st.play();
        });
    }

    private void applyGhostBtn(Button btn) {
        String base =
            "-fx-font-size: 13px; -fx-font-weight: 600;" +
            "-fx-background-radius: 12; -fx-border-radius: 12; -fx-cursor: hand;" +
            "-fx-font-family: 'Trebuchet MS', sans-serif;";
        btn.setStyle(base +
            "-fx-background-color: transparent; -fx-text-fill: #94A3B8;" +
            "-fx-border-color: rgba(148,163,184,0.2); -fx-border-width: 1.5;");
        btn.setOnMouseEntered(e -> btn.setStyle(base +
            "-fx-background-color: rgba(148,163,184,0.07); -fx-text-fill: #CBD5E1;" +
            "-fx-border-color: rgba(148,163,184,0.45); -fx-border-width: 1.5;"));
        btn.setOnMouseExited(e -> btn.setStyle(base +
            "-fx-background-color: transparent; -fx-text-fill: #94A3B8;" +
            "-fx-border-color: rgba(148,163,184,0.2); -fx-border-width: 1.5;"));
    }

    private void handleLogin(Stage stage, Label errorLabel) {
        String user  = userField.getText().trim();
        String email = emailField.getText().trim();
        if (user.isEmpty() || email.isEmpty()) {
            errorLabel.setText("⚠  Please fill in both fields to continue");
            shake(errorLabel); return;
        }
        if (!DBConnection.testConnection()) {
            errorLabel.setText("⚠  Database connection failed — check MySQL"); return;
        }
        int uid = new SignDAO().validateUser(user, email);
        if (uid == -1) {
            errorLabel.setText("✗  Invalid credentials — please try again");
            shake(userField);
        } else {
            new DashboardScreen(uid, user).show(stage);
        }
    }

    private void shake(javafx.scene.Node node) {
        TranslateTransition sh = new TranslateTransition(Duration.millis(55), node);
        sh.setCycleCount(6); sh.setAutoReverse(true); sh.setByX(9);
        sh.play();
    }
}
