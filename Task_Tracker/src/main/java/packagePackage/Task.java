package packagePackage;

public class Task {
    private String task;
    private String state;

    public Task(String task, String state) {
        this.task = task;
        this.state = state;
    }

    public Task() {
    }

    public void setTask(String task) {
        this.task = task;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getTask() {
        return task;
    }

    public String getState() {
        return state;
    }

    public void Print() {
        IO.println(task + " " + state);
    }
}
