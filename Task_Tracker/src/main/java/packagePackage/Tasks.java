package packagePackage;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;


public class Tasks
{
    private List<Task> tasks = new ArrayList<>();

    public void Add()
    {
        IO.println("\033[2J\033[1;1H");
        IO.println("Add Tasks(type 0 as task to exit)");

        String taskStr = " ";
        String state = " ";

        while(!taskStr.equals("0"))
        {
            IO.print("Task: ");
            taskStr = IO.readln();

            if  (taskStr.equals("0")) break;

            IO.print("State: ");
            state = IO.readln();

            Task task = new Task(taskStr, state);
            tasks.add(task);
        }

        Menu.Print();
    }

    public void Delete()
    {
        int i ;
        do
        {
            IO.println("\033[2J\033[1;1H");
            IO.println("Select Task to delete.(0 to Exit)");
            Output();

            IO.print("Task number to delete: ");
            i = Integer.parseInt(IO.readln()) - 1;
            if(i == -1) break;

            tasks.remove(i);

        }while(i != -1);

        Menu.Print();
    }

    public void Edit()
    {
        int i;

        do
        {
            IO.println("\033[2J\033[1;1H");
            Output();

            IO.println("Select a task to edit: ");
            i = Integer.parseInt(IO.readln()) - 1;
            if(i ==-1) break;

            IO.print("Task name: ");
            String taskStr = IO.readln();
            String state = tasks.get(i).getState();

            Task task = new Task(taskStr, state);

            tasks.set(i, task);
             } while(i != -1);

            Menu.Print();
        }

    public void Update()
    {
        int i;
        do
        {
            IO.println("\033[2J\033[1;1H");
            Output();
            IO.println("(0 to exit) Select a task to update: ");
            i = Integer.parseInt(IO.readln()) - 1;
            if(i == -1) break;

            IO.print("Status: ");
            String state = IO.readln();
            String taskStr = tasks .get(i).getTask();

            Task task = new Task(taskStr, state);

            tasks.set(i, task);
        } while(i != -1);

        Menu.Print();
    }

    public void Output()
    {
        IO.println("\033[2J\033[1;1H");
        IO.println("Your Tasks: ");
        int i = 1;
        for(Task t : tasks)
        {
            IO.print(i + ". ");
            t.Print();
            i++;
        }
    }

    public void Save()
    {
        try{
            ObjectMapper mapper = new ObjectMapper();
            File file = new File("tasks.json");
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, tasks);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void Load() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        tasks = mapper.readValue(
                new File("tasks.json"),
                new TypeReference<List<Task>>(){}
        );
    }
}
