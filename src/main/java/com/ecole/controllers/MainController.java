package com.ecole.controllers;

import com.ecole.models.*;
import com.ecole.utils.DataStore;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.util.List;

/**
 * Contrôleur principal - gère toute l'interface JavaFX
 */
public class MainController {

    private final Stage primaryStage;
    private final DataStore data = DataStore.getInstance();

    private BorderPane root;
    private VBox sidebar;
    private StackPane contentArea;

    // Couleurs thème
    private static final String CSS_FILE = "/com/ecole/css/style.css";

    public MainController(Stage stage) {
        this.primaryStage = stage;
    }

    public void show() {
        root = new BorderPane();
        root.getStyleClass().add("root-pane");

        sidebar     = buildSidebar();
        contentArea = new StackPane();
        contentArea.getStyleClass().add("content-area");

        root.setLeft(sidebar);
        root.setCenter(contentArea);

        showDashboard(); // page par défaut

        Scene scene = new Scene(root, 1200, 750);
        scene.getStylesheets().add(getClass().getResource(CSS_FILE).toExternalForm());

        primaryStage.setTitle("🎓 EcoleManager — Système de Gestion Scolaire");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(600);
        primaryStage.show();
    }

    // ══════════════════════════════════════
    //  SIDEBAR
    // ══════════════════════════════════════

    private VBox buildSidebar() {
        VBox sb = new VBox();
        sb.getStyleClass().add("sidebar");
        sb.setPrefWidth(230);

        // Logo
        VBox logoBox = new VBox(4);
        logoBox.getStyleClass().add("sidebar-logo");
        Label logoIcon = new Label("🎓");
        logoIcon.getStyleClass().add("logo-icon");
        Label logoText = new Label("EcoleManager");
        logoText.getStyleClass().add("logo-text");
        Label logoSub  = new Label("Gestion Scolaire");
        logoSub.getStyleClass().add("logo-sub");
        logoBox.getChildren().addAll(logoIcon, logoText, logoSub);
        logoBox.setAlignment(Pos.CENTER);

        // Séparateur
        Separator sep = new Separator();
        sep.getStyleClass().add("sidebar-sep");

        // Boutons navigation
        Button btnDash     = navButton("📊", "Tableau de Bord");
        Button btnEtu      = navButton("👩‍🎓", "Étudiants");
        Button btnProf     = navButton("👨‍🏫", "Professeurs");
        Button btnMat      = navButton("📚", "Matières");
        Button btnNotes    = navButton("📝", "Notes");
        Button btnBulletin = navButton("📋", "Bulletins");

        btnDash.setOnAction(e     -> showDashboard());
        btnEtu.setOnAction(e      -> showEtudiants());
        btnProf.setOnAction(e     -> showProfesseurs());
        btnMat.setOnAction(e      -> showMatieres());
        btnNotes.setOnAction(e    -> showNotes());
        btnBulletin.setOnAction(e -> showBulletins());

        VBox navBox = new VBox(6, btnDash, btnEtu, btnProf, btnMat, btnNotes, btnBulletin);
        navBox.getStyleClass().add("nav-box");

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        // Footer version
        Label version = new Label("v1.0.0 — 2026");
        version.getStyleClass().add("sidebar-version");

        sb.getChildren().addAll(logoBox, sep, navBox, spacer, version);
        return sb;
    }

    private Button navButton(String icon, String label) {
        Button btn = new Button(icon + "  " + label);
        btn.getStyleClass().add("nav-btn");
        btn.setMaxWidth(Double.MAX_VALUE);
        return btn;
    }

    private void setContent(javafx.scene.Node node) {
        contentArea.getChildren().setAll(node);
    }

    // ══════════════════════════════════════
    //  DASHBOARD
    // ══════════════════════════════════════

    private void showDashboard() {
        VBox page = new VBox(20);
        page.getStyleClass().add("page");
        page.setPadding(new Insets(30));

        Label title = new Label("📊 Tableau de Bord");
        title.getStyleClass().add("page-title");

        // Cartes stats
        HBox cards = new HBox(15);
        cards.getChildren().addAll(
            statCard("👩‍🎓", "Étudiants",   String.valueOf(data.getEtudiants().size()),   "#4f8ef7"),
            statCard("👨‍🏫", "Professeurs", String.valueOf(data.getProfesseurs().size()), "#e97b5a"),
            statCard("📚", "Matières",    String.valueOf(data.getMatieres().size()),    "#6ac47f"),
            statCard("✅", "Admis",       String.valueOf(data.getNombreAdmis()),        "#a78bfa"),
            statCard("❌", "Échecs",      String.valueOf(data.getNombreEchoues()),      "#f87171")
        );

        // Graphique barres par classe
        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis   yAxis = new NumberAxis(0, 20, 2);
        xAxis.setLabel("Classes");
        yAxis.setLabel("Moyenne");
        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Moyenne par Classe");
        barChart.getStyleClass().add("chart");
        barChart.setPrefHeight(280);
        barChart.setLegendVisible(false);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("Moyenne");
        for (String classe : data.getClasses()) {
            double moy = data.getEtudiantsParClasse(classe).stream()
                .mapToDouble(Etudiant::calculerMoyenne).average().orElse(0);
            series.getData().add(new XYChart.Data<>(classe, Math.round(moy * 100.0) / 100.0));
        }
        barChart.getData().add(series);

        // Graphique camembert admis/échecs
        PieChart pieChart = new PieChart();
        pieChart.setTitle("Résultats Globaux");
        pieChart.getStyleClass().add("chart");
        pieChart.setPrefHeight(280);
        pieChart.getData().addAll(
            new PieChart.Data("Admis ("    + data.getNombreAdmis()   + ")", data.getNombreAdmis()),
            new PieChart.Data("Échecs ("   + data.getNombreEchoues() + ")", data.getNombreEchoues())
        );

        HBox charts = new HBox(20, barChart, pieChart);
        HBox.setHgrow(barChart, Priority.ALWAYS);
        HBox.setHgrow(pieChart, Priority.ALWAYS);

        // Moyenne générale
        Label moyLabel = new Label(String.format("📈 Moyenne Générale de l'établissement : %.2f / 20",
                data.getMoyenneGenerale()));
        moyLabel.getStyleClass().add("moyenne-label");

        page.getChildren().addAll(title, cards, charts, moyLabel);
        setContent(page);
    }

    private VBox statCard(String icon, String label, String value, String color) {
        VBox card = new VBox(6);
        card.getStyleClass().add("stat-card");
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(180);

        Label ico = new Label(icon);
        ico.getStyleClass().add("card-icon");
        Label val = new Label(value);
        val.getStyleClass().add("card-value");
        val.setStyle("-fx-text-fill: " + color + ";");
        Label lbl = new Label(label);
        lbl.getStyleClass().add("card-label");

        card.getChildren().addAll(ico, val, lbl);
        return card;
    }

    // ══════════════════════════════════════
    //  ÉTUDIANTS
    // ══════════════════════════════════════

    private TableView<Etudiant> tableEtudiants;

    private void showEtudiants() {
        VBox page = new VBox(15);
        page.getStyleClass().add("page");
        page.setPadding(new Insets(30));

        Label title = new Label("👩‍🎓 Gestion des Étudiants");
        title.getStyleClass().add("page-title");

        // Barre d'outils
        TextField search = new TextField();
        search.setPromptText("🔍 Rechercher par nom, classe, matricule...");
        search.getStyleClass().add("search-field");
        search.setPrefWidth(320);

        Button btnAjouter = new Button("➕ Ajouter");
        btnAjouter.getStyleClass().addAll("btn", "btn-primary");
        Button btnModifier = new Button("✏️ Modifier");
        btnModifier.getStyleClass().addAll("btn", "btn-warning");
        Button btnSupprimer = new Button("🗑️ Supprimer");
        btnSupprimer.getStyleClass().addAll("btn", "btn-danger");

        HBox toolbar = new HBox(10, search, new Region(), btnAjouter, btnModifier, btnSupprimer);
        HBox.setHgrow(new Region(), Priority.ALWAYS);
        toolbar.setAlignment(Pos.CENTER_LEFT);
        // fix spacer
        toolbar.getChildren().set(1, createSpacer());

        // Table
        tableEtudiants = new TableView<>();
        tableEtudiants.getStyleClass().add("data-table");
        tableEtudiants.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        VBox.setVgrow(tableEtudiants, Priority.ALWAYS);

        tableEtudiants.getColumns().addAll(
            col("Matricule",  "matricule"),
            col("Prénom",     "prenom"),
            col("Nom",        "nom"),
            col("Email",      "email"),
            col("Téléphone",  "telephone"),
            col("Classe",     "classe")
        );

        // Colonne moyenne calculée
        TableColumn<Etudiant, String> colMoy = new TableColumn<>("Moyenne");
        colMoy.setCellValueFactory(cell -> {
            double m = cell.getValue().calculerMoyenne();
            return new javafx.beans.property.SimpleStringProperty(
                String.format("%.2f", m));
        });
        colMoy.setCellFactory(col2 -> new TableCell<>() {
            @Override protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) { setText(null); setStyle(""); return; }
                setText(item);
                double v = Double.parseDouble(item);
                String color = v >= 14 ? "#6ac47f" : v >= 10 ? "#4f8ef7" : "#f87171";
                setStyle("-fx-text-fill: " + color + "; -fx-font-weight: bold;");
            }
        });

        TableColumn<Etudiant, String> colMention = new TableColumn<>("Mention");
        colMention.setCellValueFactory(cell ->
            new javafx.beans.property.SimpleStringProperty(cell.getValue().getMention()));

        tableEtudiants.getColumns().addAll(colMoy, colMention);

        ObservableList<Etudiant> items = FXCollections.observableArrayList(data.getEtudiants());
        tableEtudiants.setItems(items);

        // Recherche dynamique
        search.textProperty().addListener((obs, old, val) -> {
            if (val.isBlank()) tableEtudiants.setItems(FXCollections.observableArrayList(data.getEtudiants()));
            else tableEtudiants.setItems(FXCollections.observableArrayList(data.rechercherEtudiants(val)));
        });

        // Actions
        btnAjouter.setOnAction(e -> {
            dialogAjouterEtudiant();
            tableEtudiants.setItems(FXCollections.observableArrayList(data.getEtudiants()));
        });
        btnModifier.setOnAction(e -> {
            Etudiant sel = tableEtudiants.getSelectionModel().getSelectedItem();
            if (sel != null) dialogModifierEtudiant(sel);
            tableEtudiants.refresh();
        });
        btnSupprimer.setOnAction(e -> {
            Etudiant sel = tableEtudiants.getSelectionModel().getSelectedItem();
            if (sel != null && confirmer("Supprimer l'étudiant " + sel.getNomComplet() + " ?")) {
                data.supprimerEtudiant(sel.getId());
                tableEtudiants.setItems(FXCollections.observableArrayList(data.getEtudiants()));
            }
        });

        page.getChildren().addAll(title, toolbar, tableEtudiants);
        setContent(page);
    }

    private void dialogAjouterEtudiant() {
        Stage dialog = dialog("Ajouter un Étudiant");
        GridPane form = formGrid();

        TextField tNom      = field("Nom");
        TextField tPrenom   = field("Prénom");
        TextField tEmail    = field("Email");
        TextField tTel      = field("Téléphone");
        ComboBox<String> cbClasse = new ComboBox<>();
        cbClasse.getItems().addAll("1ère Année", "2ème Année", "3ème Année");
        cbClasse.setValue("1ère Année");
        cbClasse.getStyleClass().add("combo-box");
        DatePicker dp = new DatePicker(LocalDate.of(2002, 1, 1));
        dp.getStyleClass().add("date-picker");

        addRow(form, 0, "Nom :",         tNom);
        addRow(form, 1, "Prénom :",      tPrenom);
        addRow(form, 2, "Email :",       tEmail);
        addRow(form, 3, "Téléphone :",   tTel);
        addRow(form, 4, "Classe :",      cbClasse);
        addRow(form, 5, "Date naissance:", dp);

        Button btnOk = new Button("✅ Enregistrer");
        btnOk.getStyleClass().addAll("btn", "btn-primary");
        btnOk.setOnAction(e -> {
            if (tNom.getText().isBlank() || tPrenom.getText().isBlank()) {
                alerte("Le nom et le prénom sont obligatoires.");
                return;
            }
            data.ajouterEtudiant(new Etudiant(
                tNom.getText().trim(), tPrenom.getText().trim(),
                tEmail.getText().trim(), tTel.getText().trim(),
                cbClasse.getValue(), dp.getValue()
            ));
            dialog.close();
        });

        VBox layout = new VBox(20, form, btnOk);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.CENTER);
        layout.getStyleClass().add("dialog-box");
        dialog.setScene(styledScene(layout, 450, 420));
        dialog.showAndWait();
    }

    private void dialogModifierEtudiant(Etudiant e) {
        Stage dialog = dialog("Modifier l'Étudiant");
        GridPane form = formGrid();

        TextField tNom    = field(e.getNom());
        TextField tPrenom = field(e.getPrenom());
        TextField tEmail  = field(e.getEmail());
        TextField tTel    = field(e.getTelephone());
        ComboBox<String> cbClasse = new ComboBox<>();
        cbClasse.getItems().addAll("1ère Année", "2ème Année", "3ème Année");
        cbClasse.setValue(e.getClasse());
        cbClasse.getStyleClass().add("combo-box");

        addRow(form, 0, "Nom :",       tNom);
        addRow(form, 1, "Prénom :",    tPrenom);
        addRow(form, 2, "Email :",     tEmail);
        addRow(form, 3, "Téléphone :", tTel);
        addRow(form, 4, "Classe :",    cbClasse);

        Button btnOk = new Button("💾 Sauvegarder");
        btnOk.getStyleClass().addAll("btn", "btn-primary");
        btnOk.setOnAction(ev -> {
            e.setNom(tNom.getText().trim());
            e.setPrenom(tPrenom.getText().trim());
            e.setEmail(tEmail.getText().trim());
            e.setTelephone(tTel.getText().trim());
            e.setClasse(cbClasse.getValue());
            dialog.close();
        });

        VBox layout = new VBox(20, form, btnOk);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.CENTER);
        layout.getStyleClass().add("dialog-box");
        dialog.setScene(styledScene(layout, 430, 370));
        dialog.showAndWait();
    }

    // ══════════════════════════════════════
    //  PROFESSEURS
    // ══════════════════════════════════════

    private void showProfesseurs() {
        VBox page = new VBox(15);
        page.getStyleClass().add("page");
        page.setPadding(new Insets(30));

        Label title = new Label("👨‍🏫 Gestion des Professeurs");
        title.getStyleClass().add("page-title");

        TextField search = new TextField();
        search.setPromptText("🔍 Rechercher...");
        search.getStyleClass().add("search-field");
        search.setPrefWidth(280);

        Button btnAjouter  = new Button("➕ Ajouter");  btnAjouter.getStyleClass().addAll("btn","btn-primary");
        Button btnSupprimer= new Button("🗑️ Supprimer");btnSupprimer.getStyleClass().addAll("btn","btn-danger");

        HBox toolbar = new HBox(10, search, createSpacer(), btnAjouter, btnSupprimer);
        toolbar.setAlignment(Pos.CENTER_LEFT);

        TableView<Professeur> table = new TableView<>();
        table.getStyleClass().add("data-table");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        VBox.setVgrow(table, Priority.ALWAYS);

        table.getColumns().addAll(
            col("ID",          "id"),
            col("Prénom",      "prenom"),
            col("Nom",         "nom"),
            col("Email",       "email"),
            col("Téléphone",   "telephone"),
            col("Spécialité",  "specialite"),
            col("Grade",       "grade")
        );

        ObservableList<Professeur> items = FXCollections.observableArrayList(data.getProfesseurs());
        table.setItems(items);

        search.textProperty().addListener((obs, old, val) -> {
            if (val.isBlank()) table.setItems(FXCollections.observableArrayList(data.getProfesseurs()));
            else table.setItems(FXCollections.observableArrayList(data.rechercherProfesseurs(val)));
        });

        btnAjouter.setOnAction(e -> {
            dialogAjouterProfesseur();
            table.setItems(FXCollections.observableArrayList(data.getProfesseurs()));
        });
        btnSupprimer.setOnAction(e -> {
            Professeur sel = table.getSelectionModel().getSelectedItem();
            if (sel != null && confirmer("Supprimer le professeur " + sel.getNomComplet() + " ?")) {
                data.supprimerProfesseur(sel.getId());
                table.setItems(FXCollections.observableArrayList(data.getProfesseurs()));
            }
        });

        page.getChildren().addAll(title, toolbar, table);
        setContent(page);
    }

    private void dialogAjouterProfesseur() {
        Stage dialog = dialog("Ajouter un Professeur");
        GridPane form = formGrid();

        TextField tNom   = field("Nom");
        TextField tPren  = field("Prénom");
        TextField tEmail = field("Email");
        TextField tTel   = field("Téléphone");
        TextField tSpec  = field("Spécialité");
        ComboBox<String> cbGrade = new ComboBox<>();
        cbGrade.getItems().addAll("Professeur", "Maître de Conférences", "Professeur Principal", "Vacataire");
        cbGrade.setValue("Professeur");
        cbGrade.getStyleClass().add("combo-box");

        addRow(form, 0, "Nom :",        tNom);
        addRow(form, 1, "Prénom :",     tPren);
        addRow(form, 2, "Email :",      tEmail);
        addRow(form, 3, "Téléphone :",  tTel);
        addRow(form, 4, "Spécialité :", tSpec);
        addRow(form, 5, "Grade :",      cbGrade);

        Button btnOk = new Button("✅ Enregistrer");
        btnOk.getStyleClass().addAll("btn", "btn-primary");
        btnOk.setOnAction(e -> {
            data.ajouterProfesseur(new Professeur(
                tNom.getText().trim(), tPren.getText().trim(),
                tEmail.getText().trim(), tTel.getText().trim(),
                tSpec.getText().trim(), cbGrade.getValue()
            ));
            dialog.close();
        });

        VBox layout = new VBox(20, form, btnOk);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.CENTER);
        layout.getStyleClass().add("dialog-box");
        dialog.setScene(styledScene(layout, 440, 430));
        dialog.showAndWait();
    }

    // ══════════════════════════════════════
    //  MATIÈRES
    // ══════════════════════════════════════

    private void showMatieres() {
        VBox page = new VBox(15);
        page.getStyleClass().add("page");
        page.setPadding(new Insets(30));

        Label title = new Label("📚 Gestion des Matières");
        title.getStyleClass().add("page-title");

        Button btnAjouter  = new Button("➕ Ajouter");  btnAjouter.getStyleClass().addAll("btn","btn-primary");
        Button btnSupprimer= new Button("🗑️ Supprimer");btnSupprimer.getStyleClass().addAll("btn","btn-danger");
        HBox toolbar = new HBox(10, createSpacer(), btnAjouter, btnSupprimer);
        toolbar.setAlignment(Pos.CENTER_RIGHT);

        TableView<Matiere> table = new TableView<>();
        table.getStyleClass().add("data-table");
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        VBox.setVgrow(table, Priority.ALWAYS);
        table.getColumns().addAll(
            col("ID",           "id"),
            col("Matière",      "nom"),
            col("Coefficient",  "coefficient"),
            col("Classe",       "classe")
        );

        // Colonne professeur nom
        TableColumn<Matiere, String> colProf = new TableColumn<>("Professeur");
        colProf.setCellValueFactory(cell -> {
            Professeur p = data.trouverProfesseur(cell.getValue().getProfesseurId());
            return new javafx.beans.property.SimpleStringProperty(p != null ? p.getNomComplet() : "—");
        });
        table.getColumns().add(colProf);

        table.setItems(FXCollections.observableArrayList(data.getMatieres()));

        btnAjouter.setOnAction(e -> {
            dialogAjouterMatiere();
            table.setItems(FXCollections.observableArrayList(data.getMatieres()));
        });
        btnSupprimer.setOnAction(e -> {
            Matiere sel = table.getSelectionModel().getSelectedItem();
            if (sel != null && confirmer("Supprimer la matière " + sel.getNom() + " ?")) {
                data.supprimerMatiere(sel.getId());
                table.setItems(FXCollections.observableArrayList(data.getMatieres()));
            }
        });

        page.getChildren().addAll(title, toolbar, table);
        setContent(page);
    }

    private void dialogAjouterMatiere() {
        Stage dialog = dialog("Ajouter une Matière");
        GridPane form = formGrid();

        TextField tNom  = field("Nom de la matière");
        TextField tCoef = field("Coefficient (ex: 3)");
        ComboBox<String> cbClasse = new ComboBox<>();
        cbClasse.getItems().addAll("1ère Année", "2ème Année", "3ème Année");
        cbClasse.setValue("1ère Année");
        cbClasse.getStyleClass().add("combo-box");
        ComboBox<Professeur> cbProf = new ComboBox<>(FXCollections.observableArrayList(data.getProfesseurs()));
        cbProf.getStyleClass().add("combo-box");
        if (!data.getProfesseurs().isEmpty()) cbProf.setValue(data.getProfesseurs().get(0));

        addRow(form, 0, "Nom :",        tNom);
        addRow(form, 1, "Coefficient :", tCoef);
        addRow(form, 2, "Classe :",     cbClasse);
        addRow(form, 3, "Professeur :", cbProf);

        Button btnOk = new Button("✅ Enregistrer");
        btnOk.getStyleClass().addAll("btn", "btn-primary");
        btnOk.setOnAction(e -> {
            try {
                int coef = Integer.parseInt(tCoef.getText().trim());
                String profId = cbProf.getValue() != null ? cbProf.getValue().getId() : "";
                data.ajouterMatiere(new Matiere(tNom.getText().trim(), coef, profId, cbClasse.getValue()));
                dialog.close();
            } catch (NumberFormatException ex) {
                alerte("Le coefficient doit être un nombre entier.");
            }
        });

        VBox layout = new VBox(20, form, btnOk);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.CENTER);
        layout.getStyleClass().add("dialog-box");
        dialog.setScene(styledScene(layout, 420, 340));
        dialog.showAndWait();
    }

    // ══════════════════════════════════════
    //  NOTES
    // ══════════════════════════════════════

    private void showNotes() {
        VBox page = new VBox(15);
        page.getStyleClass().add("page");
        page.setPadding(new Insets(30));

        Label title = new Label("📝 Saisie des Notes");
        title.getStyleClass().add("page-title");

        // Sélecteur étudiant
        Label lblSelect = new Label("Sélectionner un étudiant :");
        lblSelect.getStyleClass().add("form-label");
        ComboBox<Etudiant> cbEtu = new ComboBox<>(FXCollections.observableArrayList(data.getEtudiants()));
        cbEtu.setPromptText("Choisir un étudiant...");
        cbEtu.getStyleClass().add("combo-box");
        cbEtu.setPrefWidth(300);

        // Table notes
        TableView<Note> tableNotes = new TableView<>();
        tableNotes.getStyleClass().add("data-table");
        tableNotes.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableNotes.setPrefHeight(300);

        TableColumn<Note, String> colMat   = new TableColumn<>("Matière");
        colMat.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getMatiere()));
        TableColumn<Note, String> colNote  = new TableColumn<>("Note /20");
        colNote.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(String.valueOf(c.getValue().getValeur())));
        TableColumn<Note, String> colCoef  = new TableColumn<>("Coefficient");
        colCoef.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(String.valueOf(c.getValue().getCoefficient())));
        TableColumn<Note, String> colType  = new TableColumn<>("Type");
        colType.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getType()));
        tableNotes.getColumns().addAll(colMat, colNote, colCoef, colType);

        Label lblMoy = new Label("");
        lblMoy.getStyleClass().add("moyenne-label");

        Button btnAjNote  = new Button("➕ Ajouter une Note");
        btnAjNote.getStyleClass().addAll("btn", "btn-primary");
        btnAjNote.setDisable(true);

        cbEtu.setOnAction(e -> {
            Etudiant sel = cbEtu.getValue();
            if (sel != null) {
                tableNotes.setItems(FXCollections.observableArrayList(sel.getNotes()));
                lblMoy.setText(String.format("📊 Moyenne : %.2f/20   |   Mention : %s   |   Résultat : %s",
                    sel.calculerMoyenne(), sel.getMention(), sel.getResultat()));
                btnAjNote.setDisable(false);
            }
        });

        btnAjNote.setOnAction(e -> {
            Etudiant sel = cbEtu.getValue();
            if (sel == null) return;
            dialogAjouterNote(sel);
            tableNotes.setItems(FXCollections.observableArrayList(sel.getNotes()));
            lblMoy.setText(String.format("📊 Moyenne : %.2f/20   |   Mention : %s   |   Résultat : %s",
                sel.calculerMoyenne(), sel.getMention(), sel.getResultat()));
        });

        HBox topRow = new HBox(10, lblSelect, cbEtu, createSpacer(), btnAjNote);
        topRow.setAlignment(Pos.CENTER_LEFT);

        page.getChildren().addAll(title, topRow, tableNotes, lblMoy);
        setContent(page);
    }

    private void dialogAjouterNote(Etudiant etudiant) {
        Stage dialog = dialog("Ajouter une Note — " + etudiant.getNomComplet());
        GridPane form = formGrid();

        List<Matiere> matieres = data.getMatieres();
        ComboBox<Matiere> cbMat = new ComboBox<>(FXCollections.observableArrayList(matieres));
        cbMat.getStyleClass().add("combo-box");
        if (!matieres.isEmpty()) cbMat.setValue(matieres.get(0));

        TextField tNote = field("Ex : 14.5");
        ComboBox<String> cbType = new ComboBox<>();
        cbType.getItems().addAll("Examen", "Contrôle", "TP", "Projet", "Oral");
        cbType.setValue("Examen");
        cbType.getStyleClass().add("combo-box");

        addRow(form, 0, "Matière :", cbMat);
        addRow(form, 1, "Note /20 :", tNote);
        addRow(form, 2, "Type :", cbType);

        Button btnOk = new Button("✅ Enregistrer");
        btnOk.getStyleClass().addAll("btn", "btn-primary");
        btnOk.setOnAction(e -> {
            try {
                double v = Double.parseDouble(tNote.getText().trim());
                if (v < 0 || v > 20) { alerte("La note doit être entre 0 et 20."); return; }
                Matiere mat = cbMat.getValue();
                if (mat == null) { alerte("Choisissez une matière."); return; }
                etudiant.ajouterNote(new Note(mat.getId(), mat.getNom(), v, mat.getCoefficient(),
                    etudiant.getId(), cbType.getValue()));
                dialog.close();
            } catch (NumberFormatException ex) {
                alerte("Veuillez entrer une valeur numérique valide.");
            }
        });

        VBox layout = new VBox(20, form, btnOk);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.CENTER);
        layout.getStyleClass().add("dialog-box");
        dialog.setScene(styledScene(layout, 400, 290));
        dialog.showAndWait();
    }

    // ══════════════════════════════════════
    //  BULLETINS
    // ══════════════════════════════════════

    private void showBulletins() {
        VBox page = new VBox(15);
        page.getStyleClass().add("page");
        page.setPadding(new Insets(30));

        Label title = new Label("📋 Bulletins de Notes");
        title.getStyleClass().add("page-title");

        ComboBox<Etudiant> cbEtu = new ComboBox<>(FXCollections.observableArrayList(data.getEtudiants()));
        cbEtu.setPromptText("Choisir un étudiant...");
        cbEtu.getStyleClass().add("combo-box");
        cbEtu.setPrefWidth(280);

        Button btnAfficher = new Button("👁️ Afficher le Bulletin");
        btnAfficher.getStyleClass().addAll("btn", "btn-primary");

        TextArea txtBulletin = new TextArea();
        txtBulletin.getStyleClass().add("bulletin-area");
        txtBulletin.setEditable(false);
        txtBulletin.setPrefHeight(400);
        txtBulletin.setFont(javafx.scene.text.Font.font("Courier New", 13));

        btnAfficher.setOnAction(e -> {
            Etudiant sel = cbEtu.getValue();
            if (sel != null) txtBulletin.setText(sel.afficherBulletinString());
        });

        Button btnExportCSV = new Button("📥 Exporter CSV");
        btnExportCSV.getStyleClass().addAll("btn", "btn-success");
        btnExportCSV.setOnAction(e -> {
            Etudiant sel = cbEtu.getValue();
            if (sel != null) {
                String csv = sel.exporterCSV();
                Alert a = new Alert(Alert.AlertType.INFORMATION);
                a.setTitle("Export CSV");
                a.setHeaderText("Contenu CSV pour " + sel.getNomComplet());
                a.setContentText(csv);
                a.getDialogPane().getStylesheets().add(getClass().getResource(CSS_FILE).toExternalForm());
                a.showAndWait();
            }
        });

        HBox topRow = new HBox(10, new Label("Étudiant :"), cbEtu, btnAfficher, createSpacer(), btnExportCSV);
        topRow.setAlignment(Pos.CENTER_LEFT);

        page.getChildren().addAll(title, topRow, txtBulletin);
        setContent(page);
    }

    // ══════════════════════════════════════
    //  UTILITAIRES
    // ══════════════════════════════════════

    private <T> TableColumn<T, String> col(String label, String prop) {
        TableColumn<T, String> c = new TableColumn<>(label);
        c.setCellValueFactory(new PropertyValueFactory<>(prop));
        return c;
    }

    private Stage dialog(String titre) {
        Stage s = new Stage();
        s.initModality(Modality.APPLICATION_MODAL);
        s.initOwner(primaryStage);
        s.setTitle(titre);
        s.setResizable(false);
        return s;
    }

    private Scene styledScene(javafx.scene.Parent root, double w, double h) {
        Scene s = new Scene(root, w, h);
        s.getStylesheets().add(getClass().getResource(CSS_FILE).toExternalForm());
        return s;
    }

    private GridPane formGrid() {
        GridPane g = new GridPane();
        g.setHgap(12);
        g.setVgap(12);
        g.getStyleClass().add("form-grid");
        ColumnConstraints c1 = new ColumnConstraints(130);
        ColumnConstraints c2 = new ColumnConstraints(250);
        g.getColumnConstraints().addAll(c1, c2);
        return g;
    }

    private void addRow(GridPane grid, int row, String lbl, javafx.scene.Node field) {
        Label l = new Label(lbl);
        l.getStyleClass().add("form-label");
        grid.add(l, 0, row);
        grid.add(field, 1, row);
    }

    private TextField field(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.getStyleClass().add("form-field");
        return tf;
    }

    private Region createSpacer() {
        Region r = new Region();
        HBox.setHgrow(r, Priority.ALWAYS);
        return r;
    }

    private boolean confirmer(String msg) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, msg, ButtonType.YES, ButtonType.NO);
        a.setTitle("Confirmation");
        a.setHeaderText(null);
        a.getDialogPane().getStylesheets().add(getClass().getResource(CSS_FILE).toExternalForm());
        return a.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
    }

    private void alerte(String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK);
        a.setTitle("Attention");
        a.setHeaderText(null);
        a.getDialogPane().getStylesheets().add(getClass().getResource(CSS_FILE).toExternalForm());
        a.showAndWait();
    }
}
