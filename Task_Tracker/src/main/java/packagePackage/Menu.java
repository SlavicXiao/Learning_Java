package packagePackage;

import java.io.IOException;

public class Menu
{
    Tasks tasks = new Tasks();

    static void  Print()
    {
        IO.println("\033[2J\033[1;1H");

        IO.println("(0 to quit)Choose action: ");
        IO.println("1. View");
        IO.println("2. Add");
        IO.println("3. Edit");
        IO.println("4. Update");
        IO.println("5. Delete");

        IO.println();
    }

    void Input() throws IOException {
        int n = 1;
        tasks.Load();
        while(n != 0)
        {
            try
            {
                n = Integer.parseInt (IO.readln());

                switch (n)
                {
                    case 1:
                        tasks.Output();
                        IO.println("Type anything to exit. ");
                        tasks.Load();
                        IO.readln();
                        Menu.Print();
                        break;
                    case 2:
                        tasks.Add();
                        tasks.Save();
                        break;
                    case 3:
                        tasks.Edit();
                        tasks.Save();
                        break;
                    case 4:
                        tasks.Update();
                        tasks.Save();
                        break;
                    case 5:
                        tasks.Delete();
                        tasks.Save();
                        break;
                }
            }
            catch(Exception ex)
            {
            }
        }
    }
}
