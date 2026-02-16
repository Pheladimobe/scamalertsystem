package com.pheladi.scamalert;

import java.util.*;

public class ScamService {

    private final List<Scam> scams = new ArrayList<>();


    // Report new scam
    public void reportScam(Scanner scanner) {

        System.out.print("Enter scam title: ");
        String title = scanner.nextLine();

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.print("Enter location: ");
        String location = scanner.nextLine();

        Scam scam = new Scam(title, description, location);
        scams.add(scam);

        System.out.println("Scam reported successfully!");
    }


    // View all scams
    public void viewScams() {

        if (scams.isEmpty()) {
            System.out.println("No scams reported yet.");
            return;
        }

        System.out.println("\n--- All Reported Scams ---");

        for (Scam scam : scams) {
            System.out.println(scam);
        }
    }


    // Search scams by title
    public void searchScam(Scanner scanner) {

        if (scams.isEmpty()) {
            System.out.println("No scams available to search.");
            return;
        }

        System.out.print("Enter keyword to search: ");
        String keyword = scanner.nextLine().toLowerCase();

        boolean found = false;

        for (Scam scam : scams) {

            if (scam.getTitle().toLowerCase().contains(keyword)) {
                System.out.println(scam);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No scams found.");
        }
    }


    // View trending scams (Top 3)
    public void viewTrendingScams() {

        if (scams.isEmpty()) {
            System.out.println("No scams reported yet.");
            return;
        }

        Map<String, Integer> countMap = new HashMap<>();

        // Count scam titles
        for (Scam scam : scams) {

            countMap.put(
                    scam.getTitle(),
                    countMap.getOrDefault(scam.getTitle(), 0) + 1
            );
        }

        // Sort by frequency
        List<Map.Entry<String, Integer>> sortedList =
                new ArrayList<>(countMap.entrySet());

        sortedList.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("\n--- Trending Scams ---");

        int limit = Math.min(3, sortedList.size());

        for (int i = 0; i < limit; i++) {

            System.out.println(
                    (i + 1) + ". " +
                            sortedList.get(i).getKey() +
                            " (Reported " +
                            sortedList.get(i).getValue() +
                            " times)"
            );
        }
    }
    // Check scams by location
    public void checkLocation(Scanner scanner) {

        if (scams.isEmpty()) {
            System.out.println("No scam data available.");
            return;
        }

        System.out.print("Enter your current location: ");
        String userLocation = scanner.nextLine().toLowerCase();

        int count = 0;

        for (Scam scam : scams) {

            if (scam.getLocation().toLowerCase().contains(userLocation)) {
                count++;
            }
        }

        if (count > 0) {
            System.out.println("⚠️ WARNING: " + count +
                    " scams reported in this area!");
        } else {
            System.out.println("No scams reported in this location.");
        }
    }
    // Simple link safety checker
    public void checkLink(Scanner scanner) {
        System.out.print("Enter URL to check: ");
        String url = scanner.nextLine().toLowerCase();

        // List of known scam links (you can expand later)
        List<String> riskyLinks = List.of(
                "bit.ly",
                "tinyurl.com",
                "free-money",
                "scam-site",
                "phishing"
        );

        boolean isRisky = false;

        for (String risky : riskyLinks) {
            if (url.contains(risky)) {
                isRisky = true;
                break;
            }
        }

        if (isRisky) {
            System.out.println("⚠️ WARNING: This link is risky! Do NOT click.");
        } else {
            System.out.println("✅ This link looks safe (according to our database).");
        }
    }
}

