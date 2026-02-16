package com.pheladi.scamalert;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ScamService service = new ScamService();


        while (true) {

            System.out.println("\n=== SCAM ALERT SYSTEM ===");
            System.out.println("1. Report Scam");
            System.out.println("2. View All Scams");
            System.out.println("3. Search Scam");
            System.out.println("4. View Trending Scams");
            System.out.println("5. Check Location Safety");
            System.out.println("6. Check a URL for Safety");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");



            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer


            switch (choice) {

                case 1:
                    service.reportScam(scanner);
                    break;

                case 2:
                    service.viewScams();
                    break;

                case 3:
                    service.searchScam(scanner);
                    break;

                case 4:
                    service.viewTrendingScams();
                    break;
                case 5:
                    service.checkLocation(scanner);
                    break;
                case 6:
                    service.checkLink(scanner);
                    break;
                case 7:
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;

                    default:
                    System.out.println("Invalid option. Try again");
            }
        }
    }


}

