import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TaskTrackerGui extends JFrame {
    private TaskManager manager = new TaskManager();
    private DefaultTableModel tableModel;
    private JTable table;

    public TaskTrackerGui() {
        manager.loadTasks();
        setTitle("Personal Task Tracker");
        setSize(600,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Table
        String[] columns = {"Titel","Beschreibung","Erledigt"};
        tableModel = new DefaultTableModel(columns,0){
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        refreshTable();
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons
        JPanel panel = new JPanel();
        JButton addBtn = new JButton("Hinzufügen");
        JButton removeBtn = new JButton("Löschen");
        JButton completeBtn = new JButton("Erledigt");
        panel.add(addBtn); panel.add(removeBtn); panel.add(completeBtn);
        add(panel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            String title = JOptionPane.showInputDialog("Titel:");
            String desc = JOptionPane.showInputDialog("Beschreibung:");
            if(title != null && desc != null) {
                manager.addTask(new Task(title, desc));
                refreshTable();
            }
        });

        removeBtn.addActionListener(e -> {
            int index = table.getSelectedRow();
            if(index != -1) {
                manager.removeTask(index);
                refreshTable();
            }
        });

        completeBtn.addActionListener(e -> {
            int index = table.getSelectedRow();
            if(index != -1) {
                manager.markCompleted(index);
                refreshTable();
            }
        });

        setVisible(true);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for(Task t : manager.getTasks()) {
            tableModel.addRow(new Object[]{t.getTitle(), t.getDescription(), t.isCompleted()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TaskTrackerGui::new);
    }
}
