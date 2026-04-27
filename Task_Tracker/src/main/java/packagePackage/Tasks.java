package packagePackage;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public class Tasks
{
    private List<Task> tasks = new ArrayList<>();

    public void Add()
    {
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
        IO.println("Select Task to delete.(0 to Exit)");
        Output();
        int i  = 1;
        while(i != 0)
        {
            IO.print("Task number: ");
            i = Integer.parseInt(IO.readln()) - 1;
            if(i==-1) break;
            else
            {
                tasks.remove(i);
            }
        }
        Menu.Print();
    }

    public void Edit()
    {
        Output();
        IO.println("Select a task to edit: ");
        int i = Integer.parseInt(IO.readln()) - 1;

        IO.print("Task name: ");
        String taskStr = IO.readln();
        String state =  tasks.get(i).getState();

        Task task = new Task(taskStr, state);

        tasks.set(i, task);
        Menu.Print();
    }

    public void Update()
    {
        Output();
        IO.println("Select a task to update: ");
        int i = Integer.parseInt(IO.readln()) - 1;

        IO.print("Status: ");
        String state = IO.readln();
        String taskStr = tasks .get(i).getTask();

        Task task = new Task(taskStr, state);

        tasks.set(i, task);
        Menu.Print();
    }

    public void Output()
    {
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

    }

    public void Load()
    {

    }
}
