import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;

public class CricStatzGUI extends Application {
    
    static ArrayList<Match> matchHistory = FileManager.loadMatches();
    static ArrayList<Team> teams = FileManager.loadTeams();
    static HashSet<String> teamNames = new HashSet<>();
    
    private Stage primaryStage;
    private Label statusLabel;
    
    static {
        for (Team t : teams) {
            teamNames.add(t.getName());
        }
    }
    
    @Override
    public void start(Stage stage) throws Exception {
        this.primaryStage = stage;
        primaryStage.setTitle("CricStatz - IPL Manager");
        primaryStage.setWidth(900);
        primaryStage.setHeight(700);
        
        showMainMenu();
        primaryStage.show();
    }
    
    private void showMainMenu() {
        VBox mainBox = new VBox(20);
        mainBox.setPadding(new Insets(40));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("CricStatz - IPL Manager");
        titleLabel.setStyle("-fx-font-size: 32; -fx-font-weight: bold; -fx-text-fill: #1a1a1a;");
        
        Button adminBtn = createStyledButton("Admin Login", 200, 50);
        adminBtn.setOnAction(e -> showAdminLogin());
        
        Button userBtn = createStyledButton("User Dashboard", 200, 50);
        userBtn.setOnAction(e -> showUserDashboard());
        
        Button exitBtn = createStyledButton("Exit", 200, 50);
        exitBtn.setStyle("-fx-font-size: 14; -fx-padding: 15; -fx-background-color: #ff4444; -fx-text-fill: white;");
        exitBtn.setOnAction(e -> primaryStage.close());
        
        statusLabel = new Label("Welcome!");
        statusLabel.setStyle("-fx-font-size: 12; -fx-text-fill: #666;");
        
        VBox buttonBox = new VBox(15);
        buttonBox.setAlignment(javafx.geometry.Pos.CENTER);
        buttonBox.getChildren().addAll(adminBtn, userBtn, exitBtn);
        
        mainBox.setAlignment(javafx.geometry.Pos.CENTER);
        mainBox.getChildren().addAll(titleLabel, new Separator(), buttonBox, statusLabel);
        
        Scene scene = new Scene(mainBox);
        primaryStage.setScene(scene);
    }
    
    private void showAdminLogin() {
        VBox loginBox = new VBox(15);
        loginBox.setPadding(new Insets(40));
        loginBox.setStyle("-fx-background-color: #f0f0f0;");
        loginBox.setAlignment(javafx.geometry.Pos.CENTER);
        
        Label loginLabel = new Label("Admin Login");
        loginLabel.setStyle("-fx-font-size: 24; -fx-font-weight: bold;");
        
        Label passLabel = new Label("Password:");
        PasswordField passField = new PasswordField();
        passField.setStyle("-fx-font-size: 14; -fx-padding: 10;");
        
        Button loginBtn = createStyledButton("Login", 150, 40);
        loginBtn.setOnAction(e -> {
            if (passField.getText().equals("admin123")) {
                showAdminDashboard();
            } else {
                showAlert("Error", "Incorrect password!");
            }
        });
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setOnAction(e -> showMainMenu());
        
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(javafx.geometry.Pos.CENTER);
        buttonBox.getChildren().addAll(loginBtn, backBtn);
        
        loginBox.getChildren().addAll(loginLabel, new Separator(), passLabel, passField, buttonBox);
        
        Scene scene = new Scene(loginBox, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showAdminDashboard() {
        VBox dashboardBox = new VBox(15);
        dashboardBox.setPadding(new Insets(20));
        dashboardBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("Admin Dashboard");
        titleLabel.setStyle("-fx-font-size: 24; -fx-font-weight: bold;");
        
        HBox buttonBox = new HBox(10);
        buttonBox.setWrapText(true);
        
        Button simulateBtn = createStyledButton("Simulate Match", 150, 40);
        simulateBtn.setOnAction(e -> showSimulateMatch());
        
        Button addTeamBtn = createStyledButton("Add Team", 150, 40);
        addTeamBtn.setOnAction(e -> showAddTeam());
        
        Button viewTeamsBtn = createStyledButton("View Teams", 150, 40);
        viewTeamsBtn.setOnAction(e -> showViewTeams());
        
        Button deleteTeamBtn = createStyledButton("Delete Team", 150, 40);
        deleteTeamBtn.setOnAction(e -> showDeleteTeam());
        
        Button backBtn = createStyledButton("Back to Menu", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showMainMenu());
        
        buttonBox.getChildren().addAll(simulateBtn, addTeamBtn, viewTeamsBtn, deleteTeamBtn, backBtn);
        
        dashboardBox.getChildren().addAll(titleLabel, new Separator(), buttonBox);
        
        Scene scene = new Scene(dashboardBox, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showSimulateMatch() {
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.setStyle("-fx-background-color: #f0f0f0;");
        
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("Simulate Match");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        // Team 1 selection
        Label team1Label = new Label("Team 1:");
        ComboBox<String> team1ComboBox = new ComboBox<>();
        team1ComboBox.getItems().addAll(teamNames);
        
        // Team 2 selection
        Label team2Label = new Label("Team 2:");
        ComboBox<String> team2ComboBox = new ComboBox<>();
        team2ComboBox.getItems().addAll(teamNames);
        
        // Toss winner
        Label tossLabel = new Label("Toss Winner:");
        ComboBox<String> tossComboBox = new ComboBox<>();
        tossComboBox.getItems().addAll(teamNames);
        
        // Choice
        Label choiceLabel = new Label("Choice (Bat/Bowl):");
        ComboBox<String> choiceComboBox = new ComboBox<>();
        choiceComboBox.getItems().addAll("Bat", "Bowl");
        
        // Scores
        Label score1Label = new Label("Team 1 Score:");
        TextField score1Field = new TextField();
        
        Label score2Label = new Label("Team 2 Score:");
        TextField score2Field = new TextField();
        
        // Wickets
        Label wickets1Label = new Label("Team 1 Wickets:");
        Spinner<Integer> wickets1Spinner = new Spinner<>(0, 10, 0);
        
        Label wickets2Label = new Label("Team 2 Wickets:");
        Spinner<Integer> wickets2Spinner = new Spinner<>(0, 10, 0);
        
        // Overs
        Label overs1Label = new Label("Team 1 Overs:");
        TextField overs1Field = new TextField();
        
        Label overs2Label = new Label("Team 2 Overs:");
        TextField overs2Field = new TextField();
        
        Button submitBtn = createStyledButton("Simulate Match", 150, 40);
        submitBtn.setOnAction(e -> {
            try {
                String team1 = team1ComboBox.getValue();
                String team2 = team2ComboBox.getValue();
                
                if (team1 == null || team2 == null || team1.equals(team2)) {
                    showAlert("Error", "Please select different teams!");
                    return;
                }
                
                int score1 = Integer.parseInt(score1Field.getText());
                int score2 = Integer.parseInt(score2Field.getText());
                double overs1 = Double.parseDouble(overs1Field.getText());
                double overs2 = Double.parseDouble(overs2Field.getText());
                
                if (overs1 > 20 || overs2 > 20) {
                    showAlert("Error", "Overs cannot exceed 20!");
                    return;
                }
                
                Team t1 = null, t2 = null;
                for (Team t : teams) {
                    if (t.getName().equals(team1)) t1 = t;
                    if (t.getName().equals(team2)) t2 = t;
                }
                
                t1.incrementMatchesPlayed();
                t2.incrementMatchesPlayed();
                
                if (score1 == score2) {
                    t1.incrementdraws();
                    t2.incrementdraws();
                } else if (score1 > score2) {
                    t1.incrementWins();
                    t2.incrementLosses();
                } else {
                    t2.incrementWins();
                    t1.incrementLosses();
                }
                
                t1.updateStats(score1, overs1, score2, overs2);
                t2.updateStats(score2, overs2, score1, overs1);
                
                HashMap<String, Integer> team1Batting = new HashMap<>();
                HashMap<String, Integer> team2Batting = new HashMap<>();
                
                Match match = new Match(team1, team2, String.valueOf(score1), String.valueOf(score2),
                        wickets1Spinner.getValue(), wickets2Spinner.getValue(), overs1, overs2,
                        team1Batting, team2Batting);
                
                matchHistory.add(match);
                FileManager.saveMatches(matchHistory);
                FileManager.saveTeams(teams);
                
                showAlert("Success", "Match simulated successfully!");
                showAdminDashboard();
            } catch (NumberFormatException ex) {
                showAlert("Error", "Please enter valid numbers!");
            }
        });
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showAdminDashboard());
        
        HBox form1 = createFormRow(team1Label, team1ComboBox);
        HBox form2 = createFormRow(team2Label, team2ComboBox);
        HBox form3 = createFormRow(tossLabel, tossComboBox);
        HBox form4 = createFormRow(choiceLabel, choiceComboBox);
        HBox form5 = createFormRow(score1Label, score1Field);
        HBox form6 = createFormRow(score2Label, score2Field);
        HBox form7 = createFormRow(wickets1Label, wickets1Spinner);
        HBox form8 = createFormRow(wickets2Label, wickets2Spinner);
        HBox form9 = createFormRow(overs1Label, overs1Field);
        HBox form10 = createFormRow(overs2Label, overs2Field);
        
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(javafx.geometry.Pos.CENTER);
        buttonBox.getChildren().addAll(submitBtn, backBtn);
        
        mainBox.getChildren().addAll(titleLabel, new Separator(),
                form1, form2, form3, form4, form5, form6, form7, form8, form9, form10, buttonBox);
        
        scrollPane.setContent(mainBox);
        scrollPane.setFitToWidth(true);
        
        Scene scene = new Scene(scrollPane, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showAddTeam() {
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("Add New Team");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        Label teamNameLabel = new Label("Team Name:");
        TextField teamNameField = new TextField();
        teamNameField.setPromptText("Enter team name");
        
        VBox playersBox = new VBox(10);
        playersBox.setStyle("-fx-border-color: #ccc; -fx-border-radius: 5; -fx-padding: 10;");
        Label playersLabel = new Label("Players (11 required):");
        playersBox.getChildren().add(playersLabel);
        
        ArrayList<TextField> playerFields = new ArrayList<>();
        for (int i = 0; i < 11; i++) {
            HBox playerRow = new HBox(10);
            Label playerNum = new Label("Player " + (i + 1) + ":");
            playerNum.setMinWidth(80);
            TextField playerField = new TextField();
            playerField.setPromptText("Player name");
            playerField.setPrefWidth(200);
            playerFields.add(playerField);
            playerRow.getChildren().addAll(playerNum, playerField);
            playersBox.getChildren().add(playerRow);
        }
        
        ScrollPane scrollPane = new ScrollPane(playersBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(300);
        
        Button submitBtn = createStyledButton("Add Team", 150, 40);
        submitBtn.setOnAction(e -> {
            String teamName = teamNameField.getText();
            
            if (teamName.isEmpty()) {
                showAlert("Error", "Team name cannot be empty!");
                return;
            }
            
            if (teamNames.contains(teamName)) {
                showAlert("Error", "Team already exists!");
                return;
            }
            
            Team team = new Team(teamName);
            for (int i = 0; i < 11; i++) {
                String playerName = playerFields.get(i).getText();
                if (playerName.isEmpty()) {
                    showAlert("Error", "All player names are required!");
                    return;
                }
                team.players[i] = new Player(playerName, teamName);
            }
            
            teams.add(team);
            teamNames.add(teamName);
            FileManager.saveTeams(teams);
            
            showAlert("Success", "Team added successfully!");
            showAdminDashboard();
        });
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showAdminDashboard());
        
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(javafx.geometry.Pos.CENTER);
        buttonBox.getChildren().addAll(submitBtn, backBtn);
        
        HBox teamNameRow = createFormRow(teamNameLabel, teamNameField);
        
        mainBox.getChildren().addAll(titleLabel, new Separator(), teamNameRow, 
                new Label("Players:"), scrollPane, buttonBox);
        
        Scene scene = new Scene(mainBox, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showViewTeams() {
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("Teams");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        if (teams.isEmpty()) {
            mainBox.getChildren().addAll(titleLabel, new Separator(), 
                    new Label("No teams available!"));
        } else {
            for (Team team : teams) {
                VBox teamBox = createTeamCard(team);
                mainBox.getChildren().add(teamBox);
            }
        }
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showAdminDashboard());
        
        mainBox.getChildren().add(backBtn);
        
        ScrollPane scrollPane = new ScrollPane(mainBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: #f0f0f0;");
        
        Scene scene = new Scene(scrollPane, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showDeleteTeam() {
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(40));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        mainBox.setAlignment(javafx.geometry.Pos.CENTER);
        
        Label titleLabel = new Label("Delete Team");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        Label selectLabel = new Label("Select Team to Delete:");
        ComboBox<String> teamComboBox = new ComboBox<>();
        teamComboBox.getItems().addAll(teamNames);
        teamComboBox.setPrefWidth(300);
        
        Button deleteBtn = createStyledButton("Delete", 150, 40);
        deleteBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #ff4444; -fx-text-fill: white;");
        deleteBtn.setOnAction(e -> {
            String teamName = teamComboBox.getValue();
            if (teamName == null) {
                showAlert("Error", "Please select a team!");
                return;
            }
            
            Team teamToDelete = null;
            for (Team t : teams) {
                if (t.getName().equals(teamName)) {
                    teamToDelete = t;
                    break;
                }
            }
            
            if (teamToDelete != null) {
                teams.remove(teamToDelete);
                teamNames.remove(teamName);
                FileManager.saveTeams(teams);
                showAlert("Success", "Team deleted successfully!");
                showAdminDashboard();
            }
        });
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showAdminDashboard());
        
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(javafx.geometry.Pos.CENTER);
        buttonBox.getChildren().addAll(deleteBtn, backBtn);
        
        mainBox.getChildren().addAll(titleLabel, new Separator(), selectLabel, teamComboBox, buttonBox);
        
        Scene scene = new Scene(mainBox, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showUserDashboard() {
        VBox dashboardBox = new VBox(15);
        dashboardBox.setPadding(new Insets(20));
        dashboardBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("User Dashboard");
        titleLabel.setStyle("-fx-font-size: 24; -fx-font-weight: bold;");
        
        HBox buttonBox = new HBox(10);
        buttonBox.setWrapText(true);
        
        Button teamsBtn = createStyledButton("Teams", 120, 40);
        teamsBtn.setOnAction(e -> showViewTeams());
        
        Button pointsBtn = createStyledButton("Points Table", 120, 40);
        pointsBtn.setOnAction(e -> showPointsTable());
        
        Button historyBtn = createStyledButton("Match History", 120, 40);
        historyBtn.setOnAction(e -> showMatchHistoryView());
        
        Button statsBtn = createStyledButton("Statistics", 120, 40);
        statsBtn.setOnAction(e -> showStatistics());
        
        Button backBtn = createStyledButton("Back to Menu", 120, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showMainMenu());
        
        buttonBox.getChildren().addAll(teamsBtn, pointsBtn, historyBtn, statsBtn, backBtn);
        
        dashboardBox.getChildren().addAll(titleLabel, new Separator(), buttonBox);
        
        Scene scene = new Scene(dashboardBox, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showPointsTable() {
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("Points Table");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        // Create table
        TableView<Team> table = new TableView<>();
        
        TableColumn<Team, String> teamCol = new TableColumn<>("Team");
        teamCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        
        TableColumn<Team, Integer> matchesCol = new TableColumn<>("Matches");
        matchesCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getMatchesPlayed()));
        
        TableColumn<Team, Integer> winsCol = new TableColumn<>("Wins");
        winsCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getWins()));
        
        TableColumn<Team, Integer> lossesCol = new TableColumn<>("Losses");
        lossesCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getLosses()));
        
        TableColumn<Team, Integer> drawsCol = new TableColumn<>("Draws");
        drawsCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getdraws()));
        
        TableColumn<Team, Integer> pointsCol = new TableColumn<>("Points");
        pointsCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getPoints()));
        
        TableColumn<Team, Double> nrrCol = new TableColumn<>("NRR");
        nrrCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getNRR()));
        
        table.getColumns().addAll(teamCol, matchesCol, winsCol, lossesCol, drawsCol, pointsCol, nrrCol);
        
        ArrayList<Team> sortedTeams = new ArrayList<>(teams);
        sortedTeams.sort(new Comparator<Team>() {
            public int compare(Team t1, Team t2) {
                if (t2.getPoints() != t1.getPoints())
                    return t2.getPoints() - t1.getPoints();
                else if (t2.getWins() != t1.getWins())
                    return t2.getWins() - t1.getWins();
                else
                    return Double.compare(t2.getNRR(), t1.getNRR());
            }
        });
        
        table.getItems().addAll(sortedTeams);
        table.setPrefHeight(400);
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showUserDashboard());
        
        mainBox.getChildren().addAll(titleLabel, new Separator(), table, backBtn);
        
        Scene scene = new Scene(mainBox, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showMatchHistoryView() {
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("Match History");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        if (matchHistory.isEmpty()) {
            mainBox.getChildren().addAll(titleLabel, new Separator(), 
                    new Label("No matches played yet!"));
        } else {
            for (int i = 0; i < matchHistory.size(); i++) {
                Match match = matchHistory.get(i);
                VBox matchBox = new VBox(8);
                matchBox.setStyle("-fx-border-color: #ddd; -fx-border-radius: 5; -fx-padding: 15; -fx-background-color: white;");
                
                Label matchLabel = new Label("Match " + (i + 1));
                matchLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
                
                Label resultLabel = new Label(
                        match.getTeam1() + " (" + match.getTeam1Score() + "/" + match.getTeam1Wickets() + " - " + match.getTeam1Overs() + " overs) vs " +
                        match.getTeam2() + " (" + match.getTeam2Score() + "/" + match.getTeam2Wickets() + " - " + match.getTeam2Overs() + " overs)"
                );
                
                matchBox.getChildren().addAll(matchLabel, resultLabel);
                mainBox.getChildren().add(matchBox);
            }
        }
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showUserDashboard());
        
        mainBox.getChildren().add(backBtn);
        
        ScrollPane scrollPane = new ScrollPane(mainBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: #f0f0f0;");
        
        Scene scene = new Scene(scrollPane, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showStatistics() {
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("Statistics");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        Button playerStatsBtn = createStyledButton("Player Stats", 150, 40);
        playerStatsBtn.setOnAction(e -> showPlayerStats());
        
        Button orangeCapBtn = createStyledButton("Orange Cap", 150, 40);
        orangeCapBtn.setOnAction(e -> showOrangeCap());
        
        Button purpleCapBtn = createStyledButton("Purple Cap", 150, 40);
        purpleCapBtn.setOnAction(e -> showPurpleCap());
        
        Button highestTotalBtn = createStyledButton("Highest Total", 150, 40);
        highestTotalBtn.setOnAction(e -> showHighestTotal());
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showUserDashboard());
        
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(javafx.geometry.Pos.CENTER);
        buttonBox.setWrapText(true);
        buttonBox.getChildren().addAll(playerStatsBtn, orangeCapBtn, purpleCapBtn, highestTotalBtn, backBtn);
        
        mainBox.getChildren().addAll(titleLabel, new Separator(), buttonBox);
        
        Scene scene = new Scene(mainBox, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showPlayerStats() {
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("Player Statistics");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        Label playerLabel = new Label("Enter Player Name:");
        TextField playerField = new TextField();
        playerField.setPromptText("Player name");
        
        Label resultLabel = new Label("");
        resultLabel.setStyle("-fx-border-color: #ddd; -fx-border-radius: 5; -fx-padding: 15; -fx-background-color: white;");
        resultLabel.setWrapText(true);
        resultLabel.setPrefHeight(200);
        
        Button searchBtn = createStyledButton("Search", 100, 40);
        searchBtn.setOnAction(e -> {
            String playerName = playerField.getText();
            boolean playerFound = false;
            
            for (Team team : teams) {
                for (Player player : team.getPlayers()) {
                    if (player != null && player.getName().equalsIgnoreCase(playerName)) {
                        resultLabel.setText(
                                "Player: " + player.getName() + "\n" +
                                "Team: " + team.getName() + "\n" +
                                "Runs: " + player.getRuns() + "\n" +
                                "Wickets: " + player.getWickets() + "\n" +
                                "Runs Conceded: " + player.getRunsConceded()
                        );
                        playerFound = true;
                        break;
                    }
                }
                if (playerFound) break;
            }
            
            if (!playerFound) {
                resultLabel.setText("Player not found!");
            }
        });
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showStatistics());
        
        HBox searchBox = new HBox(10);
        searchBox.getChildren().addAll(playerField, searchBtn);
        
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(javafx.geometry.Pos.CENTER);
        buttonBox.getChildren().add(backBtn);
        
        mainBox.getChildren().addAll(titleLabel, new Separator(), playerLabel, searchBox, resultLabel, buttonBox);
        
        Scene scene = new Scene(mainBox, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showOrangeCap() {
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("Orange Cap - Top Run Scorers");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        ArrayList<Player> allPlayers = new ArrayList<>();
        for (Team t : teams) {
            for (Player p : t.getPlayers()) {
                if (p != null) allPlayers.add(p);
            }
        }
        
        allPlayers.sort((a, b) -> Integer.compare(b.getRuns(), a.getRuns()));
        
        for (int i = 0; i < Math.min(5, allPlayers.size()); i++) {
            Player p = allPlayers.get(i);
            String teamName = "";
            for (Team t : teams) {
                if (t.getName().equals(p.getTeamName())) {
                    teamName = t.getName();
                    break;
                }
            }
            
            VBox playerBox = new VBox(5);
            playerBox.setStyle("-fx-border-color: #ddd; -fx-border-radius: 5; -fx-padding: 10; -fx-background-color: white;");
            playerBox.getChildren().add(new Label((i + 1) + ". " + p.getName() + " (" + teamName + ")"));
            playerBox.getChildren().add(new Label("Runs: " + p.getRuns()));
            mainBox.getChildren().add(playerBox);
        }
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showStatistics());
        
        mainBox.getChildren().add(backBtn);
        
        ScrollPane scrollPane = new ScrollPane(mainBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: #f0f0f0;");
        
        Scene scene = new Scene(scrollPane, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showPurpleCap() {
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(20));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        
        Label titleLabel = new Label("Purple Cap - Top Wicket Takers");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        ArrayList<Player> allPlayers = new ArrayList<>();
        for (Team t : teams) {
            for (Player p : t.getPlayers()) {
                if (p != null) allPlayers.add(p);
            }
        }
        
        allPlayers.sort((a, b) -> Integer.compare(b.getWickets(), a.getWickets()));
        
        for (int i = 0; i < Math.min(5, allPlayers.size()); i++) {
            Player p = allPlayers.get(i);
            String teamName = "";
            for (Team t : teams) {
                if (t.getName().equals(p.getTeamName())) {
                    teamName = t.getName();
                    break;
                }
            }
            
            VBox playerBox = new VBox(5);
            playerBox.setStyle("-fx-border-color: #ddd; -fx-border-radius: 5; -fx-padding: 10; -fx-background-color: white;");
            playerBox.getChildren().add(new Label((i + 1) + ". " + p.getName() + " (" + teamName + ")"));
            playerBox.getChildren().add(new Label("Wickets: " + p.getWickets()));
            mainBox.getChildren().add(playerBox);
        }
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showStatistics());
        
        mainBox.getChildren().add(backBtn);
        
        ScrollPane scrollPane = new ScrollPane(mainBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: #f0f0f0;");
        
        Scene scene = new Scene(scrollPane, 900, 700);
        primaryStage.setScene(scene);
    }
    
    private void showHighestTotal() {
        VBox mainBox = new VBox(15);
        mainBox.setPadding(new Insets(40));
        mainBox.setStyle("-fx-background-color: #f0f0f0;");
        mainBox.setAlignment(javafx.geometry.Pos.CENTER);
        
        Label titleLabel = new Label("Highest Team Total");
        titleLabel.setStyle("-fx-font-size: 20; -fx-font-weight: bold;");
        
        String highestTeam = "";
        int highestScore = 0;
        
        for (Match match : matchHistory) {
            int score1 = Integer.parseInt(match.getTeam1Score());
            int score2 = Integer.parseInt(match.getTeam2Score());
            
            if (score1 > highestScore) {
                highestScore = score1;
                highestTeam = match.getTeam1();
            }
            if (score2 > highestScore) {
                highestScore = score2;
                highestTeam = match.getTeam2();
            }
        }
        
        Label resultLabel = new Label(
                highestTeam.isEmpty() ? "No matches played yet!" :
                highestTeam + " - " + highestScore + " runs"
        );
        resultLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: #333;");
        
        Button backBtn = createStyledButton("Back", 150, 40);
        backBtn.setStyle("-fx-font-size: 12; -fx-padding: 12; -fx-background-color: #888; -fx-text-fill: white;");
        backBtn.setOnAction(e -> showStatistics());
        
        mainBox.getChildren().addAll(titleLabel, new Separator(), resultLabel, backBtn);
        
        Scene scene = new Scene(mainBox, 900, 700);
        primaryStage.setScene(scene);
    }
    
    // Helper methods
    private Button createStyledButton(String text, int width, int height) {
        Button button = new Button(text);
        button.setPrefSize(width, height);
        button.setStyle("-fx-font-size: 14; -fx-padding: 15; -fx-background-color: #4CAF50; -fx-text-fill: white;");
        return button;
    }
    
    private HBox createFormRow(Label label, Control control) {
        HBox box = new HBox(20);
        label.setMinWidth(150);
        control.setPrefWidth(250);
        box.getChildren().addAll(label, control);
        return box;
    }
    
    private VBox createTeamCard(Team team) {
        VBox card = new VBox(8);
        card.setStyle("-fx-border-color: #4CAF50; -fx-border-radius: 5; -fx-padding: 15; -fx-background-color: white;");
        
        Label nameLabel = new Label("Team: " + team.getName());
        nameLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
        
        Label statsLabel = new Label(
                "Matches: " + team.getMatchesPlayed() + " | Wins: " + team.getWins() +
                " | Losses: " + team.getLosses() + " | Draws: " + team.getdraws() + " | Points: " + team.getPoints()
        );
        
        Label playersLabel = new Label("Players:");
        playersLabel.setStyle("-fx-font-weight: bold;");
        
        StringBuilder playersList = new StringBuilder();
        for (Player p : team.getPlayers()) {
            if (p != null) {
                playersList.append("  • ").append(p.getName()).append("\n");
            }
        }
        
        Label playersTextLabel = new Label(playersList.toString());
        playersTextLabel.setWrapText(true);
        
        card.getChildren().addAll(nameLabel, statsLabel, playersLabel, playersTextLabel);
        return card;
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
