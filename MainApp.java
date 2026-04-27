package animesuggestiongenerator;

import java.io.*;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) throws Exception {

        Scanner input = new Scanner(System.in);
        File file = new File("user_data.txt");

        if (!file.exists() || file.length() == 0) {

            System.out.println("--- SIGN UP ---");

            System.out.print("Create username: ");
            String username = input.nextLine().trim();

            System.out.print("Create password: ");
            String password = input.nextLine().trim();

            PrintWriter writer = new PrintWriter(file);
            writer.println(username);
            writer.println(password);
            writer.close();
        }

        System.out.println("\n--- LOGIN ---");

        System.out.print("Username: ");
        String user = input.nextLine().trim();

        System.out.print("Password: ");
        String pass = input.nextLine().trim();

        Scanner reader = new Scanner(file);
        String savedUser = reader.nextLine().trim();
        String savedPass = reader.nextLine().trim();
        reader.close();

        if (user.equals(savedUser) && pass.equals(savedPass)) {

            System.out.println("Login successful!");

            System.out.print("Enter Genre or Type : ");
            String choice = input.nextLine().trim();

            if (choice == null || choice.trim().isEmpty()) {
                System.out.println("Please enter a genre or keyword.");
                input.close();
                return;
            }

            new AnimeEngine().showSuggestions(choice);

        } else {
            System.out.println("Incorrect username or password.");
        }

        input.close();
    }
}