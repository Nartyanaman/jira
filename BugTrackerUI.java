import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class BugTrackerUI extends JFrame {

    private TupleSpace tupleSpace;
    private Bug currentBug;
    private String developerName;
    private static int bugCounter = 1;

    // UI Components
    private JTextField bugTitleField;
    private JTextArea bugDescriptionField;
    private JComboBox<String> priorityCombo;
    private JTextField developerNameField;
    private JTextArea logArea;
    private DefaultTableModel tableModel;
    private JLabel currentBugLabel;

    public BugTrackerUI() {
        tupleSpace = new TupleSpace();

        setTitle("Unified Bug Tracker");
        setSize(1100, 780);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setResizable(true);

        // ===================== LOG AREA ========================
        logArea = new JTextArea(4, 40);
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(245, 245, 245));

        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setBorder(BorderFactory.createTitledBorder("Activity Log"));
        add(logScroll, BorderLayout.NORTH);

        // ===================== TABS ============================
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Arial", Font.BOLD, 13));
        tabs.addTab("Product Owner", createProductOwnerPanel());
        tabs.addTab("Developer", createDeveloperPanel());

        JScrollPane contentScroll = new JScrollPane(tabs);
        add(contentScroll, BorderLayout.CENTER);

        // ===================== BUG TABLE =========================
        String[] cols = {"ID", "Title", "Priority", "Status", "Assigned To", "Description"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable bugTable = new JTable(tableModel);
        bugTable.setRowHeight(28);
        bugTable.setFont(new Font("Arial", Font.PLAIN, 12));
        bugTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        bugTable.setAutoResizeMode(JTable.AUTO_RESIZE_LAST_COLUMN);

        bugTable.getColumnModel().getColumn(0).setPreferredWidth(40);  // ID
        bugTable.getColumnModel().getColumn(1).setPreferredWidth(150); // Title
        bugTable.getColumnModel().getColumn(5).setPreferredWidth(300); // Description

        JScrollPane tableScroll = new JScrollPane(bugTable);
        tableScroll.setBorder(BorderFactory.createTitledBorder("All Bugs"));
        add(tableScroll, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ================= PRODUCT OWNER PANEL =====================
    private JPanel createProductOwnerPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setBorder(BorderFactory.createTitledBorder("Create New Bug"));

        bugTitleField = new JTextField(30);
        bugDescriptionField = new JTextArea(4, 30);
        bugDescriptionField.setLineWrap(true);
        bugDescriptionField.setWrapStyleWord(true);

        priorityCombo = new JComboBox<>(new String[]{"Low", "Medium", "High"});

        form.add(createLabeledField("Bug Title:", bugTitleField));
        form.add(Box.createVerticalStrut(10));

        form.add(new JLabel("Description:"));
        form.add(new JScrollPane(bugDescriptionField));
        form.add(Box.createVerticalStrut(10));

        form.add(createLabeledComponent("Priority:", priorityCombo));
        form.add(Box.createVerticalStrut(15));

        JButton submitBtn = new JButton("Submit Bug");
        submitBtn.setFont(new Font("Arial", Font.BOLD, 13));
        submitBtn.setBackground(new Color(76, 175, 80));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.addActionListener(e -> submitBug());

        JPanel btnWrapper = new JPanel();
        btnWrapper.add(submitBtn);

        form.add(btnWrapper);

        panel.add(form, BorderLayout.NORTH);
        return panel;
    }

    // ===================== DEVELOPER PANEL ======================
    private JPanel createDeveloperPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setBorder(BorderFactory.createTitledBorder("Developer Information"));

        developerNameField = new JTextField(30);
        currentBugLabel = new JLabel("Current Bug: None");
        currentBugLabel.setFont(new Font("Arial", Font.BOLD, 12));
        currentBugLabel.setForeground(new Color(0, 0, 150));

        info.add(createLabeledField("Developer Name:", developerNameField));
        info.add(Box.createVerticalStrut(15));
        info.add(currentBugLabel);

        panel.add(info, BorderLayout.NORTH);

        // -------- BUTTONS (VERTICAL BOX LAYOUT) ----------
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new BoxLayout(btnPanel, BoxLayout.Y_AXIS));
        btnPanel.setBorder(BorderFactory.createTitledBorder("Actions"));

        JButton pickBtn = new JButton("Pick Bug");
        stylizeButton(pickBtn, new Color(33, 150, 243));
        pickBtn.addActionListener(e -> pickBug());

        JButton resolveBtn = new JButton("Resolve Bug");
        stylizeButton(resolveBtn, new Color(76, 175, 80));
        resolveBtn.addActionListener(e -> resolveBug());

        btnPanel.add(pickBtn);
        btnPanel.add(Box.createVerticalStrut(10));
        btnPanel.add(resolveBtn);

        panel.add(btnPanel, BorderLayout.CENTER);

        return panel;
    }

    // Helper UI components
    private JPanel createLabeledField(String label, JTextField field) {
        JPanel p = new JPanel(new BorderLayout(10, 5));
        p.add(new JLabel(label), BorderLayout.WEST);
        p.add(field, BorderLayout.CENTER);
        return p;
    }

    private JPanel createLabeledComponent(String label, JComponent comp) {
        JPanel p = new JPanel(new BorderLayout(10, 5));
        p.add(new JLabel(label), BorderLayout.WEST);
        p.add(comp, BorderLayout.CENTER);
        return p;
    }

    private void stylizeButton(JButton btn, Color color) {
        btn.setPreferredSize(new Dimension(200, 40));
        btn.setMaximumSize(new Dimension(220, 45));
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setForeground(Color.WHITE);
        btn.setBackground(color);
        btn.setFocusPainted(false);
    }

    // ================== SUBMIT BUG ====================
    private void submitBug() {
        String title = bugTitleField.getText().trim();
        String desc = bugDescriptionField.getText().trim();
        String priority = (String) priorityCombo.getSelectedItem();

        if (title.isEmpty() || desc.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        Bug bug = new Bug(bugCounter++, title, priority, "Open", "Unassigned");
        bug.setDescription(desc);

        tupleSpace.addOrUpdate(bug); // prevent duplicate
        log("🟢 Bug submitted: " + title);

        bugTitleField.setText("");
        bugDescriptionField.setText("");
        priorityCombo.setSelectedIndex(0);

        refreshTable();
    }

    // ================== PICK BUG ======================
    private void pickBug() {
        developerName = developerNameField.getText().trim();
        if (developerName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter your name first.");
            return;
        }

        currentBug = tupleSpace.pickUnassignedBug();
        if (currentBug == null) {
            JOptionPane.showMessageDialog(this, "No unassigned bugs available.");
            return;
        }

        currentBug.setStatus("In Progress");
        currentBug.setAssignedTo(developerName);

        tupleSpace.addOrUpdate(currentBug);
        currentBugLabel.setText("Current Bug: [" + currentBug.getId() + "] " + currentBug.getTitle());

        log("🟡 " + developerName + " picked bug: " + currentBug.getTitle());
        refreshTable();
    }

    // ================== RESOLVE ======================
    private void resolveBug() {
        if (currentBug == null) {
            JOptionPane.showMessageDialog(this, "No bug currently picked.");
            return;
        }

        currentBug.setStatus("Resolved");

        tupleSpace.addOrUpdate(currentBug);
        log("✅ Bug resolved: " + currentBug.getTitle());

        currentBug = null;
        currentBugLabel.setText("Current Bug: None");
        refreshTable();
    }

    // ================= TABLE REFRESH ==================
    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Bug b : tupleSpace.getAllBugs()) {
            tableModel.addRow(new Object[]{
                    b.getId(), b.getTitle(), b.getPriority(),
                    b.getStatus(), b.getAssignedTo(), b.getDescription()
            });
        }
    }

    private void log(String msg) {
        logArea.append(msg + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BugTrackerUI::new);
    }
}
