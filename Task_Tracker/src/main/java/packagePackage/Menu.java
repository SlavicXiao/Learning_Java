package packagePackage;

public class Menu
{
    Tasks tasks = new Tasks();

    static void  Print()
    {
        IO.println();

        IO.println("(0 to quit)Choose action: ");
        IO.println("1. View");
        IO.println("2. Add");
        IO.println("3. Update");
        IO.println("4. Delete");

        IO.println();
    }

    void Input()
    {
        int n;

        do
        {
            n = Integer.parseInt (IO.readln());

            switch (n)
            {
                case 1:
                    tasks.Output();
                    Menu.Print();
                    break;
                case 2:
                    tasks.Add();
                    break;
                case 3:
                    //to do
                    break;
                case 4:
                    tasks.Delete();
                    break;
            }

        } while(n != 0);
    }
}
