import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<String>();
        String choice = "";
        String fileName = "";
        boolean quit = false;
        boolean needsToBeSaved = false;

        SafeInput.prettyHeader("List Maker");

        while (quit == false)
        {
            displayMenu();
            displayList(list);

            choice = SafeInput.getRegExString(in, "Enter your selection", "[AaDdIiMmOoSsCcVvQq]");

            try
            {
                switch (choice.toUpperCase())
                {
                    case "A":
                        addItem(in, list);
                        needsToBeSaved = true;
                        break;

                    case "D":
                        deleteItem(in, list);
                        needsToBeSaved = true;
                        break;

                    case "I":
                        insertItem(in, list);
                        needsToBeSaved = true;
                        break;

                    case "M":
                        moveItem(in, list);
                        needsToBeSaved = true;
                        break;

                    case "O":
                        if (needsToBeSaved == true)
                        {
                            if (SafeInput.getYNConfirm(in, "Save current list before opening another file?"))
                            {
                                if (fileName.equals(""))
                                {
                                    fileName = getFileName(in);
                                }

                                saveFile(list, fileName);
                                needsToBeSaved = false;
                            }
                        }

                        fileName = getFileName(in);
                        list = openFile(fileName);
                        needsToBeSaved = false;

                        System.out.println("File opened.");
                        System.out.println();
                        break;

                    case "S":
                        if (fileName.equals(""))
                        {
                            fileName = getFileName(in);
                        }

                        saveFile(list, fileName);
                        needsToBeSaved = false;

                        System.out.println("File saved.");
                        System.out.println();
                        break;

                    case "C":
                        clearList(in, list);
                        needsToBeSaved = true;
                        break;

                    case "V":
                        printList(list);
                        break;

                    case "Q":
                        if (needsToBeSaved == true)
                        {
                            if (SafeInput.getYNConfirm(in, "Save current list before quitting?"))
                            {
                                if (fileName.equals(""))
                                {
                                    fileName = getFileName(in);
                                }

                                saveFile(list, fileName);
                                needsToBeSaved = false;
                            }
                        }

                        quit = SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
                        break;
                }
            }
            catch (IOException e)
            {
                System.out.println("There was a file error.");
                System.out.println();
            }
        }

        SafeInput.prettyHeader("Goodbye");
    }

    public static void displayMenu()
    {
        System.out.println();
        System.out.println("Menu");
        System.out.println("A - Add an item to the list");
        System.out.println("D - Delete an item from the list");
        System.out.println("I - Insert an item into the list");
        System.out.println("M - Move an item");
        System.out.println("O - Open a list file from disk");
        System.out.println("S - Save the current list file to disk");
        System.out.println("C - Clear the list");
        System.out.println("V - View the list");
        System.out.println("Q - Quit");
        System.out.println();
    }

    public static void displayList(ArrayList<String> list)
    {
        int i;

        System.out.println("Current List:");

        if (list.size() == 0)
        {
            System.out.println("[The list is empty]");
        }
        else
        {
            for (i = 0; i < list.size(); i++)
            {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }

        System.out.println();
    }

    public static void printList(ArrayList<String> list)
    {
        int i;

        System.out.println();

        if (list.size() == 0)
        {
            System.out.println("[The list is empty]");
        }
        else
        {
            System.out.println("List Contents:");
            for (i = 0; i < list.size(); i++)
            {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }

        System.out.println();
    }

    public static void addItem(Scanner in, ArrayList<String> list)
    {
        String newItem;

        newItem = SafeInput.getNonZeroLenString(in, "Enter the item to add");
        list.add(newItem);

        System.out.println("Item added.");
        System.out.println();
    }

    public static void deleteItem(Scanner in, ArrayList<String> list)
    {
        int itemNumber;

        if (list.size() == 0)
        {
            System.out.println("There is nothing to delete.");
            System.out.println();
        }
        else
        {
            printList(list);
            itemNumber = SafeInput.getRangedInt(in, "Enter the item number to delete", 1, list.size());
            list.remove(itemNumber - 1);

            System.out.println("Item deleted.");
            System.out.println();
        }
    }

    public static void insertItem(Scanner in, ArrayList<String> list)
    {
        int itemNumber;
        String newItem;

        if (list.size() == 0)
        {
            newItem = SafeInput.getNonZeroLenString(in, "The list is empty, enter the first item");
            list.add(newItem);

            System.out.println("Item inserted.");
            System.out.println();
        }
        else
        {
            printList(list);
            itemNumber = SafeInput.getRangedInt(in, "Enter the position to insert the new item", 1, list.size() + 1);
            newItem = SafeInput.getNonZeroLenString(in, "Enter the item to insert");
            list.add(itemNumber - 1, newItem);

            System.out.println("Item inserted.");
            System.out.println();
        }
    }

    public static void moveItem(Scanner in, ArrayList<String> list)
    {
        int itemNumber;
        int newPosition;
        String item;

        if (list.size() < 2)
        {
            System.out.println("There are not enough items to move.");
            System.out.println();
        }
        else
        {
            printList(list);
            itemNumber = SafeInput.getRangedInt(in, "Enter the item number to move", 1, list.size());
            item = list.remove(itemNumber - 1);

            newPosition = SafeInput.getRangedInt(in, "Enter the new position", 1, list.size() + 1);
            list.add(newPosition - 1, item);

            System.out.println("Item moved.");
            System.out.println();
        }
    }

    public static void clearList(Scanner in, ArrayList<String> list)
    {
        if (list.size() == 0)
        {
            System.out.println("The list is already empty.");
            System.out.println();
        }
        else
        {
            if (SafeInput.getYNConfirm(in, "Are you sure you want to clear the list?"))
            {
                list.clear();

                System.out.println("List cleared.");
                System.out.println();
            }
        }
    }

    public static String getFileName(Scanner in)
    {
        String fileName;

        fileName = SafeInput.getNonZeroLenString(in, "Enter the file name");

        if (!fileName.endsWith(".txt"))
        {
            fileName = fileName + ".txt";
        }

        return fileName;
    }

    public static ArrayList<String> openFile(String fileName) throws IOException
    {
        ArrayList<String> list = new ArrayList<String>();
        Scanner fileReader = new Scanner(new File(fileName));

        while (fileReader.hasNextLine())
        {
            list.add(fileReader.nextLine());
        }

        fileReader.close();

        return list;
    }

    public static void saveFile(ArrayList<String> list, String fileName) throws IOException
    {
        int i;
        PrintWriter writer = new PrintWriter(new File(fileName));

        for (i = 0; i < list.size(); i++)
        {
            writer.println(list.get(i));
        }

        writer.close();
    }
}