package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main
{
    static class  Task
    {
        private  String task;
        private  String state;

        Task(String task, String state)
        {
            this.task = task;
            this.state = state;
        }

        void Print()
        {
            IO.println(task + " " + state);
        }
    }
    static void Add(List<Task> tasks)
    {
        IO.print("Task: ");
        String inputTask = IO.readln();

        IO.print("Status: ");
        String InputState = IO.readln();

        Task task = new Task(inputTask, InputState) ;

        tasks .add(task);
    }

    static void Output(List<Task> tasks)
    {
        for(Task t : tasks)
        {
            t.Print();
        }
    }

    static void main()
    {
        List<Task> tasks = new ArrayList<>();
        Task task1 = new Task("Code", "ToDO");
        Task task2 = new Task("Draw", "ToDO");
        tasks.add(task1);
        tasks.add(task2);

        Add(tasks);

        Output(tasks);
    }
}
