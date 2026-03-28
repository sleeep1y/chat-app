package uz.pdp.forLesson.for4_6;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TODOAppinAPI {

    public static class Task {
        private static int counter = 1;

        int id;
        String title;
        LocalDateTime deadlineTime;
        boolean done;
        boolean notified;

        public Task(String title, LocalDateTime deadlineTime) {
            this.id = counter++;
            this.title = title;
            this.deadlineTime = deadlineTime;
            this.done = false;
            this.notified = false;
        }

        @Override
        public String toString() {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy  HH:mm");
            String status = done ? "Done" : "pending";
            return String.format("[%d] %s | deadline: %s | %s", id, title, deadlineTime.format(fmt), status);
        }
    }

    private static final List<Task> tasks = new ArrayList<Task>();
    private static final DateTimeFormatter Input_fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy  HH:mm");

    static void main() {

        LocalDateTime time = LocalDateTime.now();

        addTask("Java homework", time.plusSeconds(5));
        addTask("Spring Boot project", time.plusSeconds(10));
        addTask("Read Clean Code book", time.plusMinutes(1));
        addTask("Write unit tests", time.plusDays(1));

        System.out.println("TODO app started");
        System.out.println("-".repeat(55));
        listTasks();
        System.out.println("-".repeat(55));
        System.out.println("Deadline checker running... (Ctrl+C to stop)\n");

        while (true) {
            checkDeadLine();

            boolean allDone = tasks.stream().allMatch(t -> t.done);

            if (allDone) {
                System.out.println("All tasks are done, App finished!!!");
                break;
            }
        }
    }

    private static void addTask(String title, LocalDateTime deadlineTime) {
        System.out.println("[LOG] Task added: " + title + " | deadline: " + deadlineTime);
        tasks.add(new Task(title, deadlineTime));
    }

    private static void listTasks() {
        System.out.println("[LOG] All Tasks: ");
        tasks.forEach(t -> System.out.println(" " + t));
    }

    private static void checkDeadLine() {
        LocalDateTime time = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        for (Task task : tasks) {
            if (!task.done && !task.notified && !time.isBefore(task.deadlineTime)) {
                System.out.println("\n[" + time.format(formatter) + "] Deadline Reached!");
                System.out.println("Task ID: " + task.id + " | Task Title: " + task.title);
                task.done = true;
                task.notified = true;
                System.out.println("Marked is done!!!");
            }
        }
    }
}
