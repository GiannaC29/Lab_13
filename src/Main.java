
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<String> list = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    static boolean needsToBeSaved = false;
    static String currentFileName = "";

    public static void main(String[] args) {

        boolean done = false;

        while (!done) {
            try {
                displayMenu();

                String choice = SafeInput.getRegExString(
                        scanner,
                        "Choose an option",
                        "[AaDdIiMmOoSsCcVvQq]"
                );

                switch (choice.toUpperCase()) {

                    case "A":
                        addItem();
                        break;

                    case "D":
                        deleteItem();
                        break;

                    case "I":
                        insertItem();
                        break;

                    case "M":
                        moveItem();
                        break;

                    case "O":
                        openFile();
                        break;

                    case "S":
                        saveFile();
                        break;

                    case "C":
                        clearList();
                        break;

                    case "V":
                        viewList();
                        break;

                    case "Q":
                        if (quitProgram()) {
                            done = true;
                        }
                        break;
                }

            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Goodbye!");
    }

    public static void displayMenu() {
        System.out.println("\n===== FILE LIST MAKER =====");
        System.out.println("A - Add an item");
        System.out.println("D - Delete an item");
        System.out.println("I - Insert an item");
        System.out.println("M - Move an item");
        System.out.println("O - Open a list file");
        System.out.println("S - Save the current list");
        System.out.println("C - Clear the list");
        System.out.println("V - View the list");
        System.out.println("Q - Quit");
        System.out.println("===========================");
        System.out.println("Current file: " +
                (currentFileName.isEmpty() ? "New List" : currentFileName));
        System.out.println("Unsaved changes: " + needsToBeSaved);
    }

    public static void addItem() {
        String item = SafeInput.getNonZeroLenString(scanner,
                "Enter the item to add");

        list.add(item);
        needsToBeSaved = true;

        System.out.println("Item added!");
    }

    public static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("The list is empty.");
            return;
        }

        viewList();

        int index = SafeInput.getRangedInt(scanner,
                "Enter the item number to delete",
                1, list.size());

        list.remove(index - 1);
        needsToBeSaved = true;

        System.out.println("Item deleted!");
    }

    public static void insertItem() {
        String item = SafeInput.getNonZeroLenString(scanner,
                "Enter the item to insert");

        int position = SafeInput.getRangedInt(scanner,
                "Enter the position to insert the item",
                1, list.size() + 1);

        list.add(position - 1, item);
        needsToBeSaved = true;

        System.out.println("Item inserted!");
    }

    public static void moveItem() {
        if (list.size() < 2) {
            System.out.println("You need at least two items to move.");
            return;
        }

        viewList();

        int oldPosition = SafeInput.getRangedInt(scanner,
                "Enter the item number to move",
                1, list.size());

        int newPosition = SafeInput.getRangedInt(scanner,
                "Enter the new position",
                1, list.size());

        String item = list.remove(oldPosition - 1);
        list.add(newPosition - 1, item);

        needsToBeSaved = true;

        System.out.println("Item moved!");
    }

    public static void openFile() throws IOException {

        if (needsToBeSaved) {
            System.out.println("You have unsaved changes.");
            if (!saveBeforeContinuing()) {
                System.out.println("Opening file canceled.");
                return;
            }
        }

        String fileName = SafeInput.getNonZeroLenString(scanner,
                "Enter the filename to open (without .txt)");

        if (!fileName.endsWith(".txt")) {
            fileName += ".txt";
        }

        Path path = Paths.get(fileName);

        if (!Files.exists(path)) {
            System.out.println("File does not exist.");
            return;
        }

        ArrayList<String> loadedList = new ArrayList<>(
                Files.readAllLines(path)
        );

        list = loadedList;
        currentFileName = fileName;
        needsToBeSaved = false;

        System.out.println("File loaded successfully!");
    }

    public static void saveFile() throws IOException {

        if (currentFileName.isEmpty()) {
            String fileName = SafeInput.getNonZeroLenString(scanner,
                    "Enter a filename (without .txt)");

            if (!fileName.endsWith(".txt")) {
                fileName += ".txt";
            }

            currentFileName = fileName;
        }

        Files.write(
                Paths.get(currentFileName),
                list
        );

        needsToBeSaved = false;

        System.out.println("File saved successfully as " + currentFileName);
    }

    public static void clearList() {

        if (list.isEmpty()) {
            System.out.println("The list is already empty.");
            return;
        }

        list.clear();
        needsToBeSaved = true;

        System.out.println("List cleared!");
    }

    public static void viewList() {

        System.out.println("\n===== YOUR LIST =====");

        if (list.isEmpty()) {
            System.out.println("Your list is empty.");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }

        System.out.println("=====================");
    }

    public static boolean saveBeforeContinuing() throws IOException {

        String answer = SafeInput.getRegExString(scanner,
                "Would you like to save your changes? (Y/N)",
                "[YyNn]");

        if (answer.equalsIgnoreCase("Y")) {
            saveFile();
            return true;
        }

        return false;
    }

    public static boolean quitProgram() throws IOException {

        if (needsToBeSaved) {
            System.out.println("You have unsaved changes.");

            String answer = SafeInput.getRegExString(scanner,
                    "Save before quitting? (Y/N)",
                    "[YyNn]");

            if (answer.equalsIgnoreCase("Y")) {
                saveFile();
            }
        }

        return true;
    }
}

