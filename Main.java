import java.io.*;
import java.util.*;

public class Main {

    static final String FILE = "expenses.txt";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        while (true) {
            System.out.println("\n1.Add  2.List  3.Total  4.Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) addExpense();
            else if (choice == 2) listExpenses();
            else if (choice == 3) totalExpense();
            else break;
        }
    }

    static void addExpense() throws Exception {
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Amount: ");
        int amount = sc.nextInt();

        FileWriter fw = new FileWriter(FILE, true);
        fw.write(name + "," + amount + "\n");
        fw.close();
    }

    static void listExpenses() throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(FILE));
        String line;
        int i = 1;

        while ((line = br.readLine()) != null) {
            System.out.println(i++ + ". " + line);
        }

        br.close();
    }

    static void totalExpense() throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(FILE));
        String line;
        int total = 0;

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            total += Integer.parseInt(parts[1]);
        }

        br.close();

        System.out.println("Total spent: " + total);
    }
}
