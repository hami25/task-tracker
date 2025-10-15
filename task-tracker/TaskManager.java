import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private final String fileName = "tasks.csv";

    public void addTask(Task task) {
        tasks.add(task);
        saveTasks();
    }

    public void removeTask(int index) {
        if(index >=0 && index < tasks.size()) {
            tasks.remove(index);
            saveTasks();
        }
    }

    public void markCompleted(int index) {
        if(index >=0 && index < tasks.size()) {
            tasks.get(index).setCompleted(true);
            saveTasks();
        }
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void saveTasks() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Task t : tasks) {
                pw.println(t.getTitle() + "," + t.getDescription() + "," + t.isCompleted());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadTasks() {
        tasks.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if(parts.length == 3) {
                    Task t = new Task(parts[0], parts[1]);
                    t.setCompleted(Boolean.parseBoolean(parts[2]));
                    tasks.add(t);
                }
            }
        } catch (IOException e) {
            // Datei evtl. noch nicht vorhanden
        }
    }
}
