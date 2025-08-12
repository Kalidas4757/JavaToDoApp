
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.*;
import java.util.List;


public class Main {

    private static final String DATA_FILE = "tasks.txt";

    private JFrame frame;
    private DefaultListModel<String> listModel;
    private JList<String> taskList;
    private JTextField inputField;
    private JButton addButton;
    private JButton deleteButton;
    private JLabel statusLabel;

    public Main() {
        initUI();
        loadTasks();
    }

    private void initUI() {
        frame = new JFrame("To-Do List — Java Swing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 420);
        frame.setLocationRelativeTo(null); // center on screen

        // Top panel: input + add button
        JPanel topPanel = new JPanel(new BorderLayout(8, 8));
        inputField = new JTextField();
        addButton = new JButton("Add Task");
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        topPanel.add(inputField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        // Center: tasks in a scrollable JList
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(taskList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Tasks"));

        // Bottom: delete button + status
        JPanel bottomPanel = new JPanel(new BorderLayout(8,8));
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        deleteButton = new JButton("Delete Selected");
        buttonPanel.add(deleteButton);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0,10,10,10));
        bottomPanel.add(buttonPanel, BorderLayout.WEST);

        statusLabel = new JLabel(" ");
        bottomPanel.add(statusLabel, BorderLayout.CENTER);

        // Main layout
        frame.getContentPane().setLayout(new BorderLayout());
        frame.getContentPane().add(topPanel, BorderLayout.NORTH);
        frame.getContentPane().add(scrollPane, BorderLayout.CENTER);
        frame.getContentPane().add(bottomPanel, BorderLayout.SOUTH);

        // Event handling
        addButton.addActionListener(e -> addTask());
        deleteButton.addActionListener(e -> deleteSelectedTask());

        // Pressing Enter in the inputField also adds the task
        inputField.addActionListener(e -> addTask());

        // Double-click task to toggle strike-through (simple visual feedback)
        taskList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int idx = taskList.locationToIndex(e.getPoint());
                    if (idx >= 0) {
                        String item = listModel.getElementAt(idx);
                        // Toggle done status by prefixing "[Done] "
                        if (item.startsWith("[Done] ")) {
                            listModel.set(idx, item.substring(7));
                        } else {
                            listModel.set(idx, "[Done] " + item);
                        }
                    }
                }
            }
        });

        // Save tasks when window closes
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                saveTasks();
            }
        });

        // Accessibility: keyboard shortcut for delete (Delete key)
        frame.getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0), "deleteTask");
        frame.getRootPane().getActionMap().put("deleteTask", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSelectedTask();
            }
        });

        frame.setVisible(true);
    }

    private void addTask() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) {
            setStatus("Please enter a task.", true);
            return;
        }
        listModel.addElement(text);
        inputField.setText("");
        setStatus("Task added.", false);
    }

    private void deleteSelectedTask() {
        int idx = taskList.getSelectedIndex();
        if (idx >= 0) {
            String removed = listModel.getElementAt(idx);
            listModel.remove(idx);
            setStatus("Removed: " + removed, false);
        } else {
            setStatus("Select a task to delete.", true);
        }
    }

    private void setStatus(String msg, boolean isError) {
        statusLabel.setText(msg);
        if (isError) {
            statusLabel.setForeground(Color.RED);
        } else {
            statusLabel.setForeground(new Color(0, 128, 0));
        }
    }

    private void loadTasks() {
        Path p = Paths.get(DATA_FILE);
        if (!Files.exists(p)) return;
        try {
            List<String> lines = Files.readAllLines(p);
            for (String line : lines) {
                if (!line.trim().isEmpty()) listModel.addElement(line);
            }
            setStatus("Loaded " + listModel.size() + " tasks.", false);
        } catch (IOException e) {
            setStatus("Failed to load tasks: " + e.getMessage(), true);
        }
    }

    private void saveTasks() {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(DATA_FILE))) {
            for (int i = 0; i < listModel.size(); i++) {
                writer.write(listModel.get(i));
                writer.newLine();
            }
        } catch (IOException e) {
            // Can't show dialog while closing reliably; print stacktrace for debug.
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Start UI on Event Dispatch Thread
        SwingUtilities.invokeLater(Main::new);
    }
}
