import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<String> myList = new ArrayList<>();
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        myList.add("apple");
        myList.add("banana");
        myList.add("soccer");
        myList.add("notebook");
        myList.add("water");
        myList.add("pencil");
        myList.add("gaming");
        myList.add("pizza");
        myList.add("phone");
        myList.add("charger");

        boolean quit = false;

        while (!quit) {
            printList();
            System.out.println("\nOptions:");
            System.out.println("A – Add an item to the list");
            System.out.println("D – Delete an item from the list");
            System.out.println("P – Print the list");
            System.out.println("Q – Quit the program");

            String choice = getMenuChoice("Choose an option: ");

            switch (choice.toUpperCase()) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    quit = quitProgram();
                    break;
            }
        }

        System.out.println("Program ended.");
    }

    public static String getMenuChoice(String prompt) {
        String input = "";
        while (true) {
            System.out.print(prompt);
            input = scan.nextLine();
            if (input.matches("[AaDdPpQq]")) {
                return input;
            }
            System.out.println("Invalid option. Try again.");
        }
    }

    public static void addItem() {
        System.out.print("Enter a string to add: ");
        String item = scan.nextLine();
        while (item.trim().isEmpty()) {
            System.out.println("Error: item cannot be blank.");
            System.out.print("Enter a string to add: ");
            item = scan.nextLine();
        }
        myList.add(item);
        System.out.println("\"" + item + "\" added!\n");
    }

    public static void deleteItem() {
        if (myList.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.\n");
            return;
        }
        System.out.print("Enter the index to delete: ");
        int index = getValidIndex();
        System.out.println("Removed: " + myList.get(index) + "\n");
        myList.remove(index);
    }

    public static int getValidIndex() {
        while (true) {
            String input = scan.nextLine();
            if (!input.matches("\\d+")) {
                System.out.println("Invalid. Enter a number between 0 and " + (myList.size() - 1));
                continue;
            }
            int num = Integer.parseInt(input);
            if (num >= 0 && num < myList.size()) {
                return num;
            }
            System.out.println("Index out of range. Try again.");
        }
    }

    public static void printList() {
        System.out.println("\nCurrent List:");
        for (int i = 0; i < myList.size(); i++) {
            System.out.println(i + " - " + myList.get(i));
        }
    }

    public static boolean quitProgram() {
        System.out.print("Are you sure you want to quit? [Y/N]: ");
        while (true) {
            String input = scan.nextLine();
            if (input.matches("[Yy]")) {
                return true;
            } else if (input.matches("[Nn]")) {
                return false;
            } else {
                System.out.print("Enter Y or N: ");
            }
        }
    }
}

