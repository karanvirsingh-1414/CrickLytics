import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;

public class CricStatzSwingGUI extends JFrame {
    
    static ArrayList<Match> matchHistory = FileManager.loadMatches();
    static ArrayList<Team> teams = FileManager.loadTeams();
    static HashSet<String> teamNames = new HashSet<>();
    
    private JPanel mainPanel;
    private JLabel statusLabel;
    
    static {
        for (Team t : teams) {
            teamNames.add(t.getName());
        }
    }
    
    public CricStatzSwingGUI() {
        setTitle("CricStatz - IPL Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        
        showMainMenu();
        setVisible(true);
    }
    
    private void showMainMenu() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(30, 30, 30));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        JLabel titleLabel = new JLabel("CricStatz - IPL Manager");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton adminBtn = createStyledButton("Admin Login", 200, 50);
        adminBtn.addActionListener(e -> showAdminLogin());
        
        JButton userBtn = createStyledButton("User Dashboard", 200, 50);
        userBtn.addActionListener(e -> showUserDashboard());
        
        JButton exitBtn = createStyledButton("Exit", 200, 50);
        exitBtn.setBackground(new Color(255, 68, 68));
        exitBtn.addActionListener(e -> System.exit(0));
        
        statusLabel = new JLabel("Welcome!");
        statusLabel.setFont(new Font("Arial",80, 180, 180 12));
        statusLabel.setForeground(new Color(102, 102, 102));
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(createButtonPanel(adminBtn, userBtn, exitBtn));
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(statusLabel);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showAdminLogin() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(30, 30, 30));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        JLabel titleLabel = new JLabel("Admin Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passLabel.setForeground(Color.WHITE);
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPasswordField passField = new JPasswordField(20);
        passField.setMaximumSize(new Dimension(250, 40));
        passField.setBackground(new Color(50, 50, 50));
        passField.setForeground(Color.WHITE);
        passField.setCaretColor(Color.WHITE);
        passField.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton loginBtn = createStyledButton("Login", 150, 40);
        loginBtn.addActionListener(e -> {
            if (new String(passField.getPassword()).equals("admin123")) {
                showAdminDashboard();
            } else {
                showAlert("Error", "Incorrect password!");
            }
        });
        
        JButton backBtn = createStyledButton("Back", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showMainMenu());
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(passLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(passField);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(createButtonPanel(loginBtn, backBtn));
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showAdminDashboard() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(30, 30, 30));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton simulateBtn = createStyledButton("Simulate Match", 150, 40);
        simulateBtn.addActionListener(e -> showSimulateMatch());
        
        JButton addTeamBtn = createStyledButton("Add Team", 150, 40);
        addTeamBtn.addActionListener(e -> showAddTeam());
        
        JButton viewTeamsBtn = createStyledButton("View Teams", 150, 40);
        viewTeamsBtn.addActionListener(e -> showViewTeams());
        
        JButton deleteTeamBtn = createStyledButton("Delete Team", 150, 40);
        deleteTeamBtn.addActionListener(e -> showDeleteTeam());
        
        JButton pointsBtn = createStyledButton("Points Table", 150, 40);
        pointsBtn.addActionListener(e -> showPointsTable());
        
        JButton backBtn = createStyledButton("Back to Menu", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showMainMenu());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(30, 30, 30));
        buttonPanel.setLayout(new GridLayout(3, 2, 10, 10));
        buttonPanel.add(simulateBtn);
        buttonPanel.add(addTeamBtn);
        buttonPanel.add(viewTeamsBtn);
        buttonPanel.add(deleteTeamBtn);
        buttonPanel.add(pointsBtn);
        buttonPanel.add(backBtn);
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(buttonPanel);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showSimulateMatch() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(30, 30, 30));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel formPanel = new JPanel();
        formPanel.setBackground(new Color(30, 30, 30));
        formPanel.setLayout(new GridLayout(10, 2, 10, 10));
        
        JComboBox<String> team1Combo = new JComboBox<>(teamNames.toArray(new String[0]));
        team1Combo.setBackground(new Color(50, 50, 50));
        team1Combo.setForeground(Color.WHITE);
        JComboBox<String> team2Combo = new JComboBox<>(teamNames.toArray(new String[0]));
        team2Combo.setBackground(new Color(50, 50, 50));
        team2Combo.setForeground(Color.WHITE);
        JTextField score1Field = new JTextField();
        score1Field.setBackground(new Color(50, 50, 50));
        score1Field.setForeground(Color.WHITE);
        score1Field.setCaretColor(Color.WHITE);
        JTextField score2Field = new JTextField();
        score2Field.setBackground(new Color(50, 50, 50));
        score2Field.setForeground(Color.WHITE);
        score2Field.setCaretColor(Color.WHITE);
        JSpinner wickets1Spinner = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));
        wickets1Spinner.setBackground(new Color(50, 50, 50));
        JComponent editor1 = wickets1Spinner.getEditor();
        if (editor1 instanceof JSpinner.DefaultEditor) {
            ((JSpinner.DefaultEditor) editor1).getTextField().setBackground(new Color(50, 50, 50));
            ((JSpinner.DefaultEditor) editor1).getTextField().setForeground(Color.WHITE);
        }
        JSpinner wickets2Spinner = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));
        wickets2Spinner.setBackground(new Color(50, 50, 50));
        JComponent editor2 = wickets2Spinner.getEditor();
        if (editor2 instanceof JSpinner.DefaultEditor) {
            ((JSpinner.DefaultEditor) editor2).getTextField().setBackground(new Color(50, 50, 50));
            ((JSpinner.DefaultEditor) editor2).getTextField().setForeground(Color.WHITE);
        }
        JTextField overs1Field = new JTextField();
        overs1Field.setBackground(new Color(50, 50, 50));
        overs1Field.setForeground(Color.WHITE);
        overs1Field.setCaretColor(Color.WHITE);
        JTextField overs2Field = new JTextField();
        overs2Field.setBackground(new Color(50, 50, 50));
        overs2Field.setForeground(Color.WHITE);
        overs2Field.setCaretColor(Color.WHITE);
        
        JLabel label1 = new JLabel("Team 1:");
        label1.setForeground(Color.WHITE);
        formPanel.add(label1);
        formPanel.add(team1Combo);
        JLabel label2 = new JLabel("Team 2:");
        label2.setForeground(Color.WHITE);
        formPanel.add(label2);
        formPanel.add(team2Combo);
        JLabel label3 = new JLabel("Team 1 Score:");
        label3.setForeground(Color.WHITE);
        formPanel.add(label3);
        formPanel.add(score1Field);
        JLabel label4 = new JLabel("Team 2 Score:");
        label4.setForeground(Color.WHITE);
        formPanel.add(label4);
        formPanel.add(score2Field);
        JLabel label5 = new JLabel("Team 1 Wickets:");
        label5.setForeground(Color.WHITE);
        formPanel.add(label5);
        formPanel.add(wickets1Spinner);
        JLabel label6 = new JLabel("Team 2 Wickets:");
        label6.setForeground(Color.WHITE);
        formPanel.add(label6);
        formPanel.add(wickets2Spinner);
        JLabel label7 = new JLabel("Team 1 Overs:");
        label7.setForeground(Color.WHITE);
        formPanel.add(label7);
        formPanel.add(overs1Field);
        JLabel label8 = new JLabel("Team 2 Overs:");
        label8.setForeground(Color.WHITE);
        formPanel.add(label8);
        formPanel.add(overs2Field);
        
        JButton submitBtn = createStyledButton("Simulate", 150, 40);
        submitBtn.addActionListener(e -> {
            try {
                String team1 = (String) team1Combo.getSelectedItem();
                String team2 = (String) team2Combo.getSelectedItem();
                
                if (team1 == null || team2 == null || team1.equals(team2)) {
                    showAlert("Error", "Select different teams!");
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
                
                Match match = new Match(team1, team2, String.valueOf(score1), String.valueOf(score2),
                        (int) wickets1Spinner.getValue(), (int) wickets2Spinner.getValue(), overs1, overs2,
                        new HashMap<>(), new HashMap<>());
                
                matchHistory.add(match);
                FileManager.saveMatches(matchHistory);
                FileManager.saveTeams(teams);
                
                showAlert("Success", "Match simulated successfully!");
                showAdminDashboard();
            } catch (NumberFormatException ex) {
                showAlert("Error", "Enter valid numbers!");
            }
        });
        
        JButton backBtn = createStyledButton("Back", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showAdminDashboard());
        
        mainPanel.setLayout(new BorderLayout());
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(240, 240, 240));
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.add(new JLabel("Simulate Match"));
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(formPanel);
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(240, 240, 240));
        bottomPanel.add(submitBtn);
        bottomPanel.add(backBtn);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showAddTeam() {
        JDialog dialog = new JDialog(this, "Add New Team", true);
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel();
        panel.setBackground(new Color(240, 240, 240));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Add New Team");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel teamNameLabel = new JLabel("Team Name:");
        JTextField teamNameField = new JTextField();
        teamNameField.setMaximumSize(new Dimension(300, 30));
        
        JLabel playersLabel = new JLabel("Players (11 required):");
        playersLabel.setFont(new Font("Arial", Font.BOLD, 12));
        
        JPanel playersPanel = new JPanel();
        playersPanel.setBackground(new Color(240, 240, 240));
        playersPanel.setLayout(new GridLayout(11, 2, 10, 5));
        
        ArrayList<JTextField> playerFields = new ArrayList<>();
        for (int i = 0; i < 11; i++) {
            playersPanel.add(new JLabel("Player " + (i + 1) + ":"));
            JTextField playerField = new JTextField();
            playerFields.add(playerField);
            playersPanel.add(playerField);
        }
        
        JButton submitBtn = createStyledButton("Add Team", 150, 40);
        submitBtn.addActionListener(e -> {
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
                    showAlert("Error", "All player names required!");
                    return;
                }
                team.players[i] = new Player(playerName, teamName);
            }
            
            teams.add(team);
            teamNames.add(teamName);
            FileManager.saveTeams(teams);
            
            showAlert("Success", "Team added!");
            dialog.dispose();
            showAdminDashboard();
        });
        
        JButton cancelBtn = createStyledButton("Cancel", 150, 40);
        cancelBtn.setBackground(new Color(136, 136, 136));
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.add(submitBtn);
        buttonPanel.add(cancelBtn);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(teamNameLabel);
        panel.add(teamNameField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(playersLabel);
        panel.add(new JScrollPane(playersPanel));
        panel.add(buttonPanel);
        
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }
    
    private void showViewTeams() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(30, 30, 30));
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Teams");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        
        JPanel teamsPanel = new JPanel();
        teamsPanel.setBackground(new Color(30, 30, 30));
        teamsPanel.setLayout(new BoxLayout(teamsPanel, BoxLayout.Y_AXIS));
        
        if (teams.isEmpty()) {
            teamsPanel.add(new JLabel("No teams available!"));
        } else {
            for (Team team : teams) {
                JPanel teamCard = createTeamCard(team);
                teamsPanel.add(teamCard);
                teamsPanel.add(Box.createVerticalStrut(10));
            }
        }
        
        JButton backBtn = createStyledButton("Back", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showAdminDashboard());
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(240, 240, 240));
        bottomPanel.add(backBtn);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(teamsPanel), BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showDeleteTeam() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        JLabel titleLabel = new JLabel("Delete Team");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel selectLabel = new JLabel("Select Team:");
        selectLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JComboBox<String> teamCombo = new JComboBox<>(teamNames.toArray(new String[0]));
        teamCombo.setMaximumSize(new Dimension(300, 30));
        teamCombo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton deleteBtn = createStyledButton("Delete", 150, 40);
        deleteBtn.setBackground(new Color(255, 68, 68));
        deleteBtn.addActionListener(e -> {
            String teamName = (String) teamCombo.getSelectedItem();
            if (teamName == null) {
                showAlert("Error", "Select a team!");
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
                showAlert("Success", "Team deleted!");
                showAdminDashboard();
            }
        });
        
        JButton backBtn = createStyledButton("Back", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showAdminDashboard());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.add(deleteBtn);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(backBtn);
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(selectLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(teamCombo);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(buttonPanel);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showPointsTable() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Points Table");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        
        String[] columns = {"Team", "Matches", "Wins", "Losses", "Draws", "Points", "NRR"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        
        ArrayList<Team> sortedTeams = new ArrayList<>(teams);
        sortedTeams.sort((t1, t2) -> {
            if (t2.getPoints() != t1.getPoints())
                return t2.getPoints() - t1.getPoints();
            else if (t2.getWins() != t1.getWins())
                return t2.getWins() - t1.getWins();
            else
                return Double.compare(t2.getNRR(), t1.getNRR());
        });
        
        for (Team team : sortedTeams) {
            model.addRow(new Object[]{
                    team.getName(),
                    team.getMatchesPlayed(),
                    team.getWins(),
                    team.getLosses(),
                    team.getdraws(),
                    team.getPoints(),
                    String.format("%.2f", team.getNRR())
            });
        }
        
        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        JButton backBtn = createStyledButton("Back", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showAdminDashboard());
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(240, 240, 240));
        bottomPanel.add(backBtn);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showUserDashboard() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("User Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton teamsBtn = createStyledButton("Teams", 150, 40);
        teamsBtn.addActionListener(e -> showViewTeams());
        
        JButton pointsBtn = createStyledButton("Points Table", 150, 40);
        pointsBtn.addActionListener(e -> showPointsTable());
        
        JButton historyBtn = createStyledButton("Match History", 150, 40);
        historyBtn.addActionListener(e -> showMatchHistoryView());
        
        JButton statsBtn = createStyledButton("Statistics", 150, 40);
        statsBtn.addActionListener(e -> showStatistics());
        
        JButton backBtn = createStyledButton("Back to Menu", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showMainMenu());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.setLayout(new GridLayout(2, 3, 10, 10));
        buttonPanel.add(teamsBtn);
        buttonPanel.add(pointsBtn);
        buttonPanel.add(historyBtn);
        buttonPanel.add(statsBtn);
        buttonPanel.add(backBtn);
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(buttonPanel);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showMatchHistoryView() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Match History");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        
        JPanel matchesPanel = new JPanel();
        matchesPanel.setBackground(new Color(240, 240, 240));
        matchesPanel.setLayout(new BoxLayout(matchesPanel, BoxLayout.Y_AXIS));
        
        if (matchHistory.isEmpty()) {
            matchesPanel.add(new JLabel("No matches played yet!"));
        } else {
            for (int i = 0; i < matchHistory.size(); i++) {
                Match match = matchHistory.get(i);
                JPanel matchCard = new JPanel();
                matchCard.setBackground(new Color(255, 255, 255));
                matchCard.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
                matchCard.setLayout(new BoxLayout(matchCard, BoxLayout.Y_AXIS));
                matchCard.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                
                JLabel matchLabel = new JLabel("Match " + (i + 1));
                matchLabel.setFont(new Font("Arial", Font.BOLD, 12));
                
                JLabel resultLabel = new JLabel(
                        match.getTeam1() + " (" + match.getTeam1Score() + "/" + match.getTeam1Wickets() + ") vs " +
                        match.getTeam2() + " (" + match.getTeam2Score() + "/" + match.getTeam2Wickets() + ")"
                );
                
                matchCard.add(matchLabel);
                matchCard.add(resultLabel);
                matchesPanel.add(matchCard);
                matchesPanel.add(Box.createVerticalStrut(5));
            }
        }
        
        JButton backBtn = createStyledButton("Back", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showUserDashboard());
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(240, 240, 240));
        bottomPanel.add(backBtn);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(matchesPanel), BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showStatistics() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Statistics");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton playerBtn = createStyledButton("Player Stats", 150, 40);
        playerBtn.addActionListener(e -> showPlayerStats());
        
        JButton orangeBtn = createStyledButton("Orange Cap", 150, 40);
        orangeBtn.addActionListener(e -> showOrangeCap());
        
        JButton purpleBtn = createStyledButton("Purple Cap", 150, 40);
        purpleBtn.addActionListener(e -> showPurpleCap());
        
        JButton highestBtn = createStyledButton("Highest Total", 150, 40);
        highestBtn.addActionListener(e -> showHighestTotal());
        
        JButton backBtn = createStyledButton("Back", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showUserDashboard());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.setLayout(new GridLayout(2, 3, 10, 10));
        buttonPanel.add(playerBtn);
        buttonPanel.add(orangeBtn);
        buttonPanel.add(purpleBtn);
        buttonPanel.add(highestBtn);
        buttonPanel.add(backBtn);
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(buttonPanel);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showPlayerStats() {
        JDialog dialog = new JDialog(this, "Player Statistics", true);
        dialog.setSize(500, 300);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel();
        panel.setBackground(new Color(240, 240, 240));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Player Statistics");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        JLabel playerLabel = new JLabel("Enter Player Name:");
        JTextField playerField = new JTextField();
        playerField.setMaximumSize(new Dimension(300, 30));
        
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setBackground(new Color(255, 255, 255));
        resultArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JButton searchBtn = createStyledButton("Search", 100, 40);
        searchBtn.addActionListener(e -> {
            String playerName = playerField.getText();
            boolean playerFound = false;
            
            for (Team team : teams) {
                for (Player player : team.getPlayers()) {
                    if (player != null && player.getName().equalsIgnoreCase(playerName)) {
                        resultArea.setText(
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
                resultArea.setText("Player not found!");
            }
        });
        
        JButton closeBtn = createStyledButton("Close", 100, 40);
        closeBtn.setBackground(new Color(136, 136, 136));
        closeBtn.addActionListener(e -> dialog.dispose());
        
        JPanel searchPanel = new JPanel();
        searchPanel.setBackground(new Color(240, 240, 240));
        searchPanel.add(playerField);
        searchPanel.add(searchBtn);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.add(closeBtn);
        
        panel.add(titleLabel);
        panel.add(playerLabel);
        panel.add(searchPanel);
        panel.add(new JScrollPane(resultArea));
        panel.add(buttonPanel);
        
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }
    
    private void showOrangeCap() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Orange Cap - Top Run Scorers");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        
        ArrayList<Player> allPlayers = new ArrayList<>();
        for (Team t : teams) {
            for (Player p : t.getPlayers()) {
                if (p != null) allPlayers.add(p);
            }
        }
        
        allPlayers.sort((a, b) -> Integer.compare(b.getRuns(), a.getRuns()));
        
        JPanel playersPanel = new JPanel();
        playersPanel.setBackground(new Color(240, 240, 240));
        playersPanel.setLayout(new BoxLayout(playersPanel, BoxLayout.Y_AXIS));
        
        for (int i = 0; i < Math.min(5, allPlayers.size()); i++) {
            Player p = allPlayers.get(i);
            JPanel playerCard = new JPanel();
            playerCard.setBackground(new Color(255, 255, 255));
            playerCard.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            playerCard.setLayout(new BoxLayout(playerCard, BoxLayout.Y_AXIS));
            playerCard.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            JLabel nameLabel = new JLabel((i + 1) + ". " + p.getName() + " (" + p.getTeamName() + ")");
            nameLabel.setFont(new Font("Arial", Font.BOLD, 12));
            
            JLabel runsLabel = new JLabel("Runs: " + p.getRuns());
            
            playerCard.add(nameLabel);
            playerCard.add(runsLabel);
            playersPanel.add(playerCard);
            playersPanel.add(Box.createVerticalStrut(5));
        }
        
        JButton backBtn = createStyledButton("Back", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showStatistics());
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(240, 240, 240));
        bottomPanel.add(backBtn);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(playersPanel), BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showPurpleCap() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Purple Cap - Top Wicket Takers");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        
        ArrayList<Player> allPlayers = new ArrayList<>();
        for (Team t : teams) {
            for (Player p : t.getPlayers()) {
                if (p != null) allPlayers.add(p);
            }
        }
        
        allPlayers.sort((a, b) -> Integer.compare(b.getWickets(), a.getWickets()));
        
        JPanel playersPanel = new JPanel();
        playersPanel.setBackground(new Color(240, 240, 240));
        playersPanel.setLayout(new BoxLayout(playersPanel, BoxLayout.Y_AXIS));
        
        for (int i = 0; i < Math.min(5, allPlayers.size()); i++) {
            Player p = allPlayers.get(i);
            JPanel playerCard = new JPanel();
            playerCard.setBackground(new Color(255, 255, 255));
            playerCard.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
            playerCard.setLayout(new BoxLayout(playerCard, BoxLayout.Y_AXIS));
            playerCard.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            
            JLabel nameLabel = new JLabel((i + 1) + ". " + p.getName() + " (" + p.getTeamName() + ")");
            nameLabel.setFont(new Font("Arial", Font.BOLD, 12));
            
            JLabel wicketsLabel = new JLabel("Wickets: " + p.getWickets());
            
            playerCard.add(nameLabel);
            playerCard.add(wicketsLabel);
            playersPanel.add(playerCard);
            playersPanel.add(Box.createVerticalStrut(5));
        }
        
        JButton backBtn = createStyledButton("Back", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showStatistics());
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(240, 240, 240));
        bottomPanel.add(backBtn);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(playersPanel), BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showHighestTotal() {
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        mainPanel.setAlignmentY(Component.CENTER_ALIGNMENT);
        
        JLabel titleLabel = new JLabel("Highest Team Total");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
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
        
        JLabel resultLabel = new JLabel(
                highestTeam.isEmpty() ? "No matches played yet!" :
                highestTeam + " - " + highestScore + " runs"
        );
        resultLabel.setFont(new Font("Arial", Font.BOLD, 18));
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton backBtn = createStyledButton("Back", 150, 40);
        backBtn.setBackground(new Color(136, 136, 136));
        backBtn.addActionListener(e -> showStatistics());
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(resultLabel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(backBtn);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    // Helper methods
    private JButton createStyledButton(String text, int width, int height) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(width, height));
        button.setBackground(new Color(76, 175, 80));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        return button;
    }
    
    private JPanel createButtonPanel(JButton... buttons) {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(240, 240, 240));
        panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
        panel.setAlignmentX(Component.CENTER_ALIGNMENT);
        for (int i = 0; i < buttons.length; i++) {
            panel.add(buttons[i]);
            if (i < buttons.length - 1) panel.add(Box.createHorizontalStrut(15));
        }
        return panel;
    }
    
    private JPanel createTeamCard(Team team) {
        JPanel card = new JPanel();
        card.setBackground(new Color(255, 255, 255));
        card.setBorder(BorderFactory.createLineBorder(new Color(76, 175, 80), 2));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel nameLabel = new JLabel("Team: " + team.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        JLabel statsLabel = new JLabel(
                "Matches: " + team.getMatchesPlayed() + " | Wins: " + team.getWins() +
                " | Losses: " + team.getLosses() + " | Draws: " + team.getdraws() + " | Points: " + team.getPoints()
        );
        statsLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        
        JLabel playersLabel = new JLabel("Players:");
        playersLabel.setFont(new Font("Arial", Font.BOLD, 11));
        
        StringBuilder playersList = new StringBuilder();
        for (Player p : team.getPlayers()) {
            if (p != null) {
                playersList.append("  • ").append(p.getName()).append("\n");
            }
        }
        
        JLabel playersTextLabel = new JLabel("<html>" + playersList.toString().replaceAll("\n", "<br>") + "</html>");
        playersTextLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        
        card.add(nameLabel);
        card.add(statsLabel);
        card.add(playersLabel);
        card.add(playersTextLabel);
        return card;
    }
    
    private void showAlert(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CricStatzSwingGUI());
    }
}
