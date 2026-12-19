import java.util.Scanner;

public class ParkingLot
{
    // returns slot index, -1 if full, -2 if already parked
    static int park(String[] slots, String number)
    {
        for (int i = 0; i < 5; i++)
        {
            if (slots[i] != null && slots[i].equals(number))
            {
                return -2;
            }
        }

        for (int i = 0; i < 5; i++)
        {
            if (slots[i] == null)
            {
                slots[i] = number;
                return i;
            }
        }

        return -1;
    }

    // returns freed slot index, -1 if not found
    static int leave(String[] slots, String number)
    {
        for (int i = 0; i < 5; i++)
        {
            if (slots[i] != null && slots[i].equals(number))
            {
                slots[i] = null;
                return i;
            }
        }

        return -1;
    }

    static void show(String[] slots)
    {
        String line = "";

        for (int i = 0; i < 5; i++)
        {
            if (slots[i] == null)
            {
                line = line + (i + 1) + ":- ";
            }
            else
            {
                line = line + (i + 1) + ":" + slots[i] + " ";
            }
        }

        System.out.println(line.trim());
    }

    public static void main(String[] args)
    {
        String[] slots = new String[5];
        Scanner sc = new Scanner(System.in);
        int index;

        while (true)
        {
            String[] parts = sc.nextLine().split(" ");
            String command = parts[0];

            if (command.equals("EXIT"))
            {
                break;
            }

            switch (command)
            {
                case "IN":
                    index = park(slots, parts[1]);

                    if (index == -2)
                    {
                        System.out.println("ALREADY PARKED");
                    }
                    else if (index == -1)
                    {
                        System.out.println("FULL");
                    }
                    else
                    {
                        System.out.println("slot " + (index + 1));
                    }
                    break;

                case "OUT":
                    index = leave(slots, parts[1]);

                    if (index == -1)
                    {
                        System.out.println("NOT FOUND");
                    }
                    else
                    {
                        System.out.println("freed slot " + (index + 1));
                    }
                    break;

                case "SHOW":
                    show(slots);
                    break;
            }
        }
        sc.close();
    }
}