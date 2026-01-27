import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Deque;
import java.util.ArrayDeque;

public class CricStatzDarkGUI extends JFrame {
    
    static ArrayList<Match> matchHistory = FileManager.loadMatches();
    static ArrayList<Team> teams = FileManager.loadTeams();
    static HashSet<String> teamNames = new HashSet<>();
    
    private JPanel mainPanel;
    private JLabel statusLabel;
    private Deque<Runnable> navStack = new ArrayDeque<>();
    private Runnable currentScreen = null;
    private JButton globalBackBtn;
    
    // Dark Theme Colors
    private static final Color DARK_BG = new Color(30, 30, 30);
    private static final Color PANEL_BG = new Color(45, 45, 45);
    private static final Color INPUT_BG = new Color(60, 60, 60);
    private static final Color TEXT_COLOR = Color.WHITE;
    private static final Color TEXT_SECONDARY = new Color(200, 200, 200);
    private static final Color ACCENT = new Color(76, 175, 80);
    private static final Color ACCENT_DARK = new Color(56, 155, 60);
    private static final Color ERROR = new Color(255, 100, 100);
    
    static {
        for (Team t : teams) {
            teamNames.add(t.getName());
        }
    }
    
    public CricStatzDarkGUI() {
        setTitle("CricStatz - IPL Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);
        setBackground(DARK_BG);
        // persistent menu bar with Back button
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(DARK_BG);
        globalBackBtn = new JButton("Back");
        globalBackBtn.setBackground(new Color(20,20,20));
        globalBackBtn.setForeground(TEXT_COLOR);
        globalBackBtn.setOpaque(true);
        globalBackBtn.setBorderPainted(true);
        globalBackBtn.setEnabled(false);
        globalBackBtn.addActionListener(e -> {
            if (!navStack.isEmpty()) {
                Runnable prev = navStack.pop();
                prev.run();
            }
            globalBackBtn.setEnabled(!navStack.isEmpty());
        });
        menuBar.add(Box.createHorizontalGlue());
        menuBar.add(globalBackBtn);
        setJMenuBar(menuBar);

        showMainMenu();
        setVisible(true);
    }
    
    private void showMainMenu() {
        currentScreen = () -> showMainMenu();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(60, 40, 60, 40));
        
        JLabel titleLabel = new JLabel("CricStatz - IPL Manager");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 40));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Cricket Analytics Dashboard");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setForeground(TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton adminBtn = createButton("Admin Login", ACCENT);
        adminBtn.addActionListener(e -> {
            if (currentScreen != null) { navStack.push(currentScreen); if (globalBackBtn!=null) globalBackBtn.setEnabled(true); }
            showAdminLogin();
        });
        
        JButton userBtn = createButton("User Dashboard", ACCENT);
        userBtn.addActionListener(e -> {
            if (currentScreen != null) { navStack.push(currentScreen); if (globalBackBtn!=null) globalBackBtn.setEnabled(true); }
            showUserDashboard();
        });
        
        JButton exitBtn = createButton("Exit", ERROR);
        exitBtn.addActionListener(e -> System.exit(0));
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(DARK_BG);
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.add(adminBtn);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(userBtn);
        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(exitBtn);
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(subtitleLabel);
        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(buttonPanel);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showAdminLogin() {
        currentScreen = () -> showAdminLogin();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        JLabel titleLabel = new JLabel("Admin Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel passLabel = new JLabel("Enter Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passLabel.setForeground(TEXT_SECONDARY);
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPasswordField passField = new JPasswordField(20);
        passField.setMaximumSize(new Dimension(300, 40));
        passField.setBackground(INPUT_BG);
        passField.setForeground(TEXT_COLOR);
        passField.setCaretColor(TEXT_COLOR);
        passField.setFont(new Font("Arial", Font.PLAIN, 14));
        passField.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton loginBtn = createButton("Login", ACCENT);
        loginBtn.addActionListener(e -> {
            if (new String(passField.getPassword()).equals("admin123")) {
                if (currentScreen != null) { navStack.push(currentScreen); if (globalBackBtn!=null) globalBackBtn.setEnabled(true); }
                showAdminDashboard();
            } else {
                showAlert("Error", "Incorrect password!", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton backBtn = createButton("Back", new Color(100, 100, 100));
        backBtn.addActionListener(e -> showMainMenu());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(DARK_BG);
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.add(loginBtn);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(backBtn);
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(passLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(passField);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(buttonPanel);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showAdminDashboard() {
        currentScreen = () -> showAdminDashboard();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(DARK_BG);
        buttonPanel.setLayout(new GridLayout(3, 2, 15, 15));
        
        buttonPanel.add(createDashButton("Simulate Match", e -> showSimulateMatch()));
        buttonPanel.add(createDashButton("Add Team", e -> showAddTeam()));
        buttonPanel.add(createDashButton("View Teams", e -> showViewTeams()));
        buttonPanel.add(createDashButton("Delete Team", e -> showDeleteTeam()));
        buttonPanel.add(createDashButton("Points Table", e -> showPointsTable()));
        buttonPanel.add(createDashButton("Back", e -> showMainMenu()));
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(buttonPanel);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showUserDashboard() {
        currentScreen = () -> showUserDashboard();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("User Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(DARK_BG);
        buttonPanel.setLayout(new GridLayout(2, 3, 15, 15));
        
        buttonPanel.add(createDashButton("Teams", e -> showViewTeams()));
        buttonPanel.add(createDashButton("Points Table", e -> showPointsTable()));
        buttonPanel.add(createDashButton("Match History", e -> showMatchHistoryView()));
        buttonPanel.add(createDashButton("Statistics", e -> showStatistics()));
        buttonPanel.add(createDashButton("Back", e -> showMainMenu()));
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(buttonPanel);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showSimulateMatch() {
        currentScreen = () -> showSimulateMatch();
        JDialog dialog = new JDialog(this, "Simulate Match", true);
        dialog.setSize(700, 600);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(DARK_BG);
        
        JPanel panel = new JPanel();
        panel.setBackground(DARK_BG);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Simulate Match");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JComboBox<String> team1Combo = createComboBox(teamNames.toArray(new String[0]));
        JComboBox<String> team2Combo = createComboBox(teamNames.toArray(new String[0]));
        JTextField score1Field = createTextField();
        JTextField score2Field = createTextField();
        JSpinner wickets1Spinner = createSpinner();
        JSpinner wickets2Spinner = createSpinner();
        JTextField overs1Field = createTextField();
        JTextField overs2Field = createTextField();
        
        JPanel formPanel = new JPanel();
        formPanel.setBackground(DARK_BG);
        formPanel.setLayout(new GridLayout(8, 2, 10, 15));
        
        JLabel l1 = new JLabel("Team 1:");
        l1.setForeground(TEXT_SECONDARY);
        formPanel.add(l1);
        formPanel.add(team1Combo);
        
        JLabel l2 = new JLabel("Team 2:");
        l2.setForeground(TEXT_SECONDARY);
        formPanel.add(l2);
        formPanel.add(team2Combo);
        
        JLabel l3 = new JLabel("Team 1 Score:");
        l3.setForeground(TEXT_SECONDARY);
        formPanel.add(l3);
        formPanel.add(score1Field);
        
        JLabel l4 = new JLabel("Team 2 Score:");
        l4.setForeground(TEXT_SECONDARY);
        formPanel.add(l4);
        formPanel.add(score2Field);
        
        JLabel l5 = new JLabel("Team 1 Wickets:");
        l5.setForeground(TEXT_SECONDARY);
        formPanel.add(l5);
        formPanel.add(wickets1Spinner);
        
        JLabel l6 = new JLabel("Team 2 Wickets:");
        l6.setForeground(TEXT_SECONDARY);
        formPanel.add(l6);
        formPanel.add(wickets2Spinner);
        
        JLabel l7 = new JLabel("Team 1 Overs:");
        l7.setForeground(TEXT_SECONDARY);
        formPanel.add(l7);
        formPanel.add(overs1Field);
        
        JLabel l8 = new JLabel("Team 2 Overs:");
        l8.setForeground(TEXT_SECONDARY);
        formPanel.add(l8);
        formPanel.add(overs2Field);
        
        JButton submitBtn = createButton("Simulate", ACCENT);
        submitBtn.addActionListener(e -> {
            try {
                String team1 = (String) team1Combo.getSelectedItem();
                String team2 = (String) team2Combo.getSelectedItem();
                
                if (team1 == null || team2 == null || team1.equals(team2)) {
                    showAlert("Error", "Select different teams!", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                int score1 = Integer.parseInt(score1Field.getText());
                int score2 = Integer.parseInt(score2Field.getText());
                double overs1 = Double.parseDouble(overs1Field.getText());
                double overs2 = Double.parseDouble(overs2Field.getText());
                
                if (overs1 > 20 || overs2 > 20) {
                    showAlert("Error", "Overs cannot exceed 20!", JOptionPane.ERROR_MESSAGE);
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
                
                showAlert("Success", "Match simulated successfully!", JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
                showAdminDashboard();
            } catch (NumberFormatException ex) {
                showAlert("Error", "Enter valid numbers!", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        JButton cancelBtn = createButton("Cancel", new Color(100, 100, 100));
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(DARK_BG);
        buttonPanel.add(submitBtn);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(cancelBtn);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(formPanel);
        panel.add(Box.createVerticalStrut(20));
        panel.add(buttonPanel);
        
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.getViewport().setBackground(DARK_BG);
        scrollPane.setBackground(DARK_BG);
        dialog.setContentPane(scrollPane);
        dialog.setVisible(true);
    }
    
    private void showAddTeam() {
        currentScreen = () -> showAddTeam();
        JDialog dialog = new JDialog(this, "Add New Team", true);
        dialog.setSize(600, 500);
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(DARK_BG);
        
        JPanel panel = new JPanel();
        panel.setBackground(DARK_BG);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Add New Team");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel teamNameLabel = createLabel("Team Name:");
        JTextField teamNameField = createTextField();
        
        JLabel playersLabel = new JLabel("Players (11 required):");
        playersLabel.setFont(new Font("Arial", Font.BOLD, 12));
        playersLabel.setForeground(TEXT_COLOR);
        
        JPanel playersPanel = new JPanel();
        playersPanel.setBackground(DARK_BG);
        playersPanel.setLayout(new GridLayout(11, 2, 10, 8));
        
        ArrayList<JTextField> playerFields = new ArrayList<>();
        for (int i = 0; i < 11; i++) {
            JLabel playerLabel = new JLabel("Player " + (i + 1) + ":");
            playerLabel.setForeground(TEXT_SECONDARY);
            playersPanel.add(playerLabel);
            JTextField playerField = createTextField();
            playerFields.add(playerField);
            playersPanel.add(playerField);
        }
        
        JButton submitBtn = createButton("Add Team", ACCENT);
        submitBtn.addActionListener(e -> {
            String teamName = teamNameField.getText();
            
            if (teamName.isEmpty()) {
                showAlert("Error", "Team name cannot be empty!", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (teamNames.contains(teamName)) {
                showAlert("Error", "Team already exists!", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Team team = new Team(teamName);
            for (int i = 0; i < 11; i++) {
                String playerName = playerFields.get(i).getText();
                if (playerName.isEmpty()) {
                    showAlert("Error", "All player names required!", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                team.players[i] = new Player(playerName, teamName);
            }
            
            teams.add(team);
            teamNames.add(teamName);
            FileManager.saveTeams(teams);
            
            showAlert("Success", "Team added successfully!", JOptionPane.INFORMATION_MESSAGE);
            dialog.dispose();
            showAdminDashboard();
        });
        
        JButton cancelBtn = createButton("Cancel", new Color(100, 100, 100));
        cancelBtn.addActionListener(e -> dialog.dispose());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(DARK_BG);
        buttonPanel.add(submitBtn);
        buttonPanel.add(Box.createHorizontalStrut(10));
        buttonPanel.add(cancelBtn);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(15));
        panel.add(teamNameLabel);
        panel.add(teamNameField);
        panel.add(Box.createVerticalStrut(15));
        panel.add(playersLabel);
        
        JScrollPane playersScroll = new JScrollPane(playersPanel);
        playersScroll.setBackground(DARK_BG);
        playersScroll.getViewport().setBackground(DARK_BG);
        playersScroll.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 1));
        panel.add(playersScroll);
        
        panel.add(Box.createVerticalStrut(15));
        panel.add(buttonPanel);
        
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }
    
    private void showViewTeams() {
        currentScreen = () -> showViewTeams();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Teams");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        
        JPanel teamsPanel = new JPanel();
        teamsPanel.setBackground(DARK_BG);
        teamsPanel.setLayout(new BoxLayout(teamsPanel, BoxLayout.Y_AXIS));
        
        if (teams.isEmpty()) {
            JLabel emptyLabel = new JLabel("No teams available!");
            emptyLabel.setForeground(TEXT_SECONDARY);
            teamsPanel.add(emptyLabel);
        } else {
            for (Team team : teams) {
                teamsPanel.add(createTeamCard(team));
                teamsPanel.add(Box.createVerticalStrut(10));
            }
        }
        
        JButton backBtn = createButton("Back", new Color(100, 100, 100));
        backBtn.addActionListener(e -> showAdminDashboard());
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(DARK_BG);
        bottomPanel.add(backBtn);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        JScrollPane scrollPane = new JScrollPane(teamsPanel);
        scrollPane.setBackground(DARK_BG);
        scrollPane.getViewport().setBackground(DARK_BG);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showDeleteTeam() {
        currentScreen = () -> showDeleteTeam();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        JLabel titleLabel = new JLabel("Delete Team");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel selectLabel = new JLabel("Select Team to Delete:");
        selectLabel.setForeground(TEXT_SECONDARY);
        selectLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JComboBox<String> teamCombo = createComboBox(teamNames.toArray(new String[0]));
        teamCombo.setMaximumSize(new Dimension(300, 40));
        teamCombo.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton deleteBtn = createButton("Delete", ERROR);
        deleteBtn.addActionListener(e -> {
            String teamName = (String) teamCombo.getSelectedItem();
            if (teamName == null) {
                showAlert("Error", "Select a team!", JOptionPane.ERROR_MESSAGE);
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
                showAlert("Success", "Team deleted successfully!", JOptionPane.INFORMATION_MESSAGE);
                showAdminDashboard();
            }
        });
        
        JButton backBtn = createButton("Back", new Color(100, 100, 100));
        backBtn.addActionListener(e -> showAdminDashboard());
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(DARK_BG);
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(Box.createHorizontalStrut(15));
        buttonPanel.add(backBtn);
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(selectLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(teamCombo);
        mainPanel.add(Box.createVerticalStrut(30));
        mainPanel.add(buttonPanel);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showPointsTable() {
        currentScreen = () -> showPointsTable();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Points Table");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        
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
        table.setBackground(PANEL_BG);
        table.setForeground(TEXT_COLOR);
        table.getTableHeader().setBackground(new Color(40, 40, 40));
        table.getTableHeader().setForeground(TEXT_COLOR);
        table.setRowHeight(25);
        table.setSelectionBackground(ACCENT_DARK);
        
        JButton backBtn = createButton("Back", new Color(100, 100, 100));
        backBtn.addActionListener(e -> showAdminDashboard());
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(DARK_BG);
        bottomPanel.add(backBtn);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBackground(DARK_BG);
        scrollPane.getViewport().setBackground(DARK_BG);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 1));
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showMatchHistoryView() {
        currentScreen = () -> showMatchHistoryView();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Match History");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        
        JPanel matchesPanel = new JPanel();
        matchesPanel.setBackground(DARK_BG);
        matchesPanel.setLayout(new BoxLayout(matchesPanel, BoxLayout.Y_AXIS));
        
        if (matchHistory.isEmpty()) {
            JLabel emptyLabel = new JLabel("No matches played yet!");
            emptyLabel.setForeground(TEXT_SECONDARY);
            matchesPanel.add(emptyLabel);
        } else {
            for (int i = 0; i < matchHistory.size(); i++) {
                Match match = matchHistory.get(i);
                matchesPanel.add(createMatchCard(match, i));
                matchesPanel.add(Box.createVerticalStrut(8));
            }
        }
        
        JButton backBtn = createButton("Back", new Color(100, 100, 100));
        backBtn.addActionListener(e -> showUserDashboard());
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(DARK_BG);
        bottomPanel.add(backBtn);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        JScrollPane scrollPane = new JScrollPane(matchesPanel);
        scrollPane.setBackground(DARK_BG);
        scrollPane.getViewport().setBackground(DARK_BG);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 1));
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showStatistics() {
        currentScreen = () -> showStatistics();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Statistics");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(DARK_BG);
        buttonPanel.setLayout(new GridLayout(2, 3, 15, 15));
        
        buttonPanel.add(createDashButton("Player Stats", e -> showPlayerStats()));
        buttonPanel.add(createDashButton("Orange Cap", e -> showOrangeCap()));
        buttonPanel.add(createDashButton("Purple Cap", e -> showPurpleCap()));
        buttonPanel.add(createDashButton("Highest Total", e -> showHighestTotal()));
        buttonPanel.add(createDashButton("Back", e -> showUserDashboard()));
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(buttonPanel);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showPlayerStats() {
        JDialog dialog = new JDialog(this, "Player Statistics", true);
        dialog.setSize(500, 350);
        currentScreen = () -> showPlayerStats();
        dialog.setLocationRelativeTo(this);
        dialog.getContentPane().setBackground(DARK_BG);
        
        JPanel panel = new JPanel();
        panel.setBackground(DARK_BG);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Player Statistics");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setForeground(TEXT_COLOR);
        
        JLabel playerLabel = new JLabel("Enter Player Name:");
        playerLabel.setForeground(TEXT_SECONDARY);
        JTextField playerField = createTextField();
        playerField.setMaximumSize(new Dimension(400, 35));
        
        JTextArea resultArea = new JTextArea(10, 40);
        resultArea.setEditable(false);
        resultArea.setBackground(PANEL_BG);
        resultArea.setForeground(TEXT_COLOR);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        resultArea.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80)));
        
        JButton searchBtn = createButton("Search", ACCENT);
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
        
        JButton closeBtn = createButton("Close", new Color(100, 100, 100));
        closeBtn.addActionListener(e -> dialog.dispose());
        
        JPanel searchPanel = new JPanel();
        searchPanel.setBackground(DARK_BG);
        searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.X_AXIS));
        searchPanel.add(playerField);
        searchPanel.add(Box.createHorizontalStrut(10));
        searchPanel.add(searchBtn);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(DARK_BG);
        buttonPanel.add(closeBtn);
        
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(searchPanel);
        panel.add(Box.createVerticalStrut(15));
        panel.add(new JScrollPane(resultArea));
        panel.add(Box.createVerticalStrut(10));
        panel.add(buttonPanel);
        
        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }
    
    private void showOrangeCap() {
        currentScreen = () -> showOrangeCap();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Orange Cap - Top Run Scorers");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        
        ArrayList<Player> allPlayers = new ArrayList<>();
        for (Team t : teams) {
            for (Player p : t.getPlayers()) {
                if (p != null) allPlayers.add(p);
            }
        }
        
        allPlayers.sort((a, b) -> Integer.compare(b.getRuns(), a.getRuns()));
        
        JPanel playersPanel = new JPanel();
        playersPanel.setBackground(DARK_BG);
        playersPanel.setLayout(new BoxLayout(playersPanel, BoxLayout.Y_AXIS));
        
        for (int i = 0; i < Math.min(5, allPlayers.size()); i++) {
            Player p = allPlayers.get(i);
            playersPanel.add(createPlayerCard((i + 1) + ". " + p.getName() + " (" + p.getTeamName() + ")", "Runs: " + p.getRuns()));
            playersPanel.add(Box.createVerticalStrut(8));
        }
        
        JButton backBtn = createButton("Back", new Color(100, 100, 100));
        backBtn.addActionListener(e -> showStatistics());
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(DARK_BG);
        bottomPanel.add(backBtn);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        JScrollPane scrollPane = new JScrollPane(playersPanel);
        scrollPane.setBackground(DARK_BG);
        scrollPane.getViewport().setBackground(DARK_BG);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 1));
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showPurpleCap() {
        currentScreen = () -> showPurpleCap();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Purple Cap - Top Wicket Takers");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(TEXT_COLOR);
        
        ArrayList<Player> allPlayers = new ArrayList<>();
        for (Team t : teams) {
            for (Player p : t.getPlayers()) {
                if (p != null) allPlayers.add(p);
            }
        }
        
        allPlayers.sort((a, b) -> Integer.compare(b.getWickets(), a.getWickets()));
        
        JPanel playersPanel = new JPanel();
        playersPanel.setBackground(DARK_BG);
        playersPanel.setLayout(new BoxLayout(playersPanel, BoxLayout.Y_AXIS));
        
        for (int i = 0; i < Math.min(5, allPlayers.size()); i++) {
            Player p = allPlayers.get(i);
            playersPanel.add(createPlayerCard((i + 1) + ". " + p.getName() + " (" + p.getTeamName() + ")", "Wickets: " + p.getWickets()));
            playersPanel.add(Box.createVerticalStrut(8));
        }
        
        JButton backBtn = createButton("Back", new Color(100, 100, 100));
        backBtn.addActionListener(e -> showStatistics());
        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(DARK_BG);
        bottomPanel.add(backBtn);
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        JScrollPane scrollPane = new JScrollPane(playersPanel);
        scrollPane.setBackground(DARK_BG);
        scrollPane.getViewport().setBackground(DARK_BG);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 1));
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    private void showHighestTotal() {
        currentScreen = () -> showHighestTotal();
        mainPanel = new JPanel();
        mainPanel.setBackground(DARK_BG);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(60, 40, 60, 40));
        mainPanel.setAlignmentY(Component.CENTER_ALIGNMENT);
        
        JLabel titleLabel = new JLabel("Highest Team Total");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(TEXT_COLOR);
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
        resultLabel.setFont(new Font("Arial", Font.BOLD, 24));
        resultLabel.setForeground(ACCENT);
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton backBtn = createButton("Back", new Color(100, 100, 100));
        backBtn.addActionListener(e -> showStatistics());
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(40));
        mainPanel.add(resultLabel);
        mainPanel.add(Box.createVerticalStrut(50));
        mainPanel.add(backBtn);
        
        setContentPane(mainPanel);
        revalidate();
        repaint();
    }
    
    // Helper Methods
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(150, 45));
        button.setBackground(new Color(20, 20, 20));
        button.setForeground(TEXT_COLOR);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(true);
        button.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 2));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    private JButton createDashButton(String text, java.awt.event.ActionListener listener) {
        JButton button = new JButton(text);
        button.setBackground(new Color(20, 20, 20));
        button.setForeground(TEXT_COLOR);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setBorderPainted(true);
        button.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 2));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (text.equals("Back")) {
            button.setBackground(new Color(40, 40, 40));
        }
        // Wrap listener: push current screen to navigation stack before navigating
        button.addActionListener(e -> {
            if (currentScreen != null) {
                navStack.push(currentScreen);
                if (globalBackBtn != null) globalBackBtn.setEnabled(true);
            }
            listener.actionPerformed(e);
        });
        return button;
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 13));
        label.setForeground(TEXT_SECONDARY);
        label.setBackground(DARK_BG);
        label.setOpaque(true);
        return label;
    }
    
    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setBackground(INPUT_BG);
        field.setForeground(TEXT_COLOR);
        field.setCaretColor(TEXT_COLOR);
        field.setFont(new Font("Arial", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 1));
        return field;
    }
    
    private JComboBox<String> createComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setBackground(INPUT_BG);
        combo.setForeground(TEXT_COLOR);
        combo.setFont(new Font("Arial", Font.PLAIN, 13));
        return combo;
    }
    
    private JSpinner createSpinner() {
        JSpinner spinner = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));
        spinner.setBackground(INPUT_BG);
        JComponent editor = spinner.getEditor();
        if (editor instanceof JSpinner.DefaultEditor) {
            JTextField textField = ((JSpinner.DefaultEditor) editor).getTextField();
            textField.setBackground(INPUT_BG);
            textField.setForeground(TEXT_COLOR);
            textField.setCaretColor(TEXT_COLOR);
        }
        return spinner;
    }
    
    private JPanel createTeamCard(Team team) {
        JPanel card = new JPanel();
        card.setBackground(PANEL_BG);
        card.setBorder(BorderFactory.createLineBorder(ACCENT, 2));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel nameLabel = new JLabel("Team: " + team.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        nameLabel.setForeground(ACCENT);
        
        JLabel statsLabel = new JLabel(
                "Matches: " + team.getMatchesPlayed() + " | Wins: " + team.getWins() +
                " | Losses: " + team.getLosses() + " | Draws: " + team.getdraws() + " | Points: " + team.getPoints()
        );
        statsLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        statsLabel.setForeground(TEXT_SECONDARY);
        
        JLabel playersLabel = new JLabel("Players:");
        playersLabel.setFont(new Font("Arial", Font.BOLD, 11));
        playersLabel.setForeground(TEXT_COLOR);
        
        StringBuilder playersList = new StringBuilder();
        for (Player p : team.getPlayers()) {
            if (p != null) {
                playersList.append("  • ").append(p.getName()).append("\n");
            }
        }
        
        JLabel playersTextLabel = new JLabel("<html>" + playersList.toString().replaceAll("\n", "<br>") + "</html>");
        playersTextLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        playersTextLabel.setForeground(TEXT_SECONDARY);
        
        card.add(nameLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(statsLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(playersLabel);
        card.add(playersTextLabel);
        return card;
    }
    
    private JPanel createMatchCard(Match match, int index) {
        JPanel card = new JPanel();
        card.setBackground(PANEL_BG);
        card.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 1));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        
        JLabel matchLabel = new JLabel("Match " + (index + 1));
        matchLabel.setFont(new Font("Arial", Font.BOLD, 12));
        matchLabel.setForeground(ACCENT);
        
        JLabel resultLabel = new JLabel(
                match.getTeam1() + " (" + match.getTeam1Score() + "/" + match.getTeam1Wickets() + ") vs " +
                match.getTeam2() + " (" + match.getTeam2Score() + "/" + match.getTeam2Wickets() + ")"
        );
        resultLabel.setForeground(TEXT_SECONDARY);
        
        card.add(matchLabel);
        card.add(resultLabel);
        return card;
    }
    
    private JPanel createPlayerCard(String name, String stat) {
        JPanel card = new JPanel();
        card.setBackground(PANEL_BG);
        card.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 80), 1));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        
        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 12));
        nameLabel.setForeground(ACCENT);
        
        JLabel statLabel = new JLabel(stat);
        statLabel.setForeground(TEXT_SECONDARY);
        
        card.add(nameLabel);
        card.add(statLabel);
        return card;
    }
    
    private void showAlert(String title, String message, int type) {
        JOptionPane.showMessageDialog(this, message, title, type);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CricStatzDarkGUI());
    }
}
