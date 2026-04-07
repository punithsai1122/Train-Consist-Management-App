package org.example;

import java.util.*;

public class TrainConsistManagementApp {

    static List<String> consist = new ArrayList<>();

    public static void main(String[] args) {

        initializeTrain();                // UC1
        displayConsist();

        addPassengerBogie("P1");          // UC2
        addPassengerBogie("P2");

        removeLastBogie();                // UC3
        searchBogie("P1");                // UC4
        countBogies();                    // UC5

        reverseConsist();                 // UC6
        sortBogies();                     // UC7
        insertAtPosition("P3", 1);        // UC8
        removeSpecificBogie("P2");        // UC9

        checkEmpty();                     // UC10
        getFirstAndLast();                // UC11
        cloneConsist();                   // UC12
        clearConsist();                   // UC13

        initializeTrain();                // Reinitialize
        addPassengerBogie("P1");
        addPassengerBogie("P2");

        convertToArray();                 // UC14
        findIndex("P1");                  // UC15
        replaceBogie("P1", "VIP");        // UC16
        shuffleConsist();                 // UC17
        subListExample();                 // UC18
        frequencyCheck("VIP");            // UC19
        maxMinBogie();                    // UC20
    }

    // UC1
    static void initializeTrain() {
        consist.clear();
        consist.add("Engine");
        consist.add("Guard");
        System.out.println("\nTrain initialized");
    }

    static void displayConsist() {
        System.out.println("Consist: " + consist);
    }

    // UC2
    static void addPassengerBogie(String b) {
        consist.add(consist.size() - 1, b);
    }

    // UC3
    static void removeLastBogie() {
        if (consist.size() > 2)
            consist.remove(consist.size() - 2);
    }

    // UC4
    static void searchBogie(String b) {
        System.out.println("Search " + b + ": " + consist.contains(b));
    }

    // UC5
    static void countBogies() {
        System.out.println("Total bogies: " + (consist.size() - 2));
    }

    // UC6
    static void reverseConsist() {
        Collections.reverse(consist);
        System.out.println("Reversed: " + consist);
    }

    // UC7
    static void sortBogies() {
        Collections.sort(consist);
        System.out.println("Sorted: " + consist);
    }

    // UC8
    static void insertAtPosition(String b, int pos) {
        consist.add(pos, b);
        System.out.println("Inserted: " + consist);
    }

    // UC9
    static void removeSpecificBogie(String b) {
        consist.remove(b);
        System.out.println("Removed " + b + ": " + consist);
    }

    // UC10
    static void checkEmpty() {
        System.out.println("Is Empty: " + consist.isEmpty());
    }

    // UC11
    static void getFirstAndLast() {
        System.out.println("First: " + consist.get(0));
        System.out.println("Last: " + consist.get(consist.size() - 1));
    }

    // UC12
    static void cloneConsist() {
        List<String> clone = new ArrayList<>(consist);
        System.out.println("Clone: " + clone);
    }

    // UC13
    static void clearConsist() {
        consist.clear();
        System.out.println("Cleared: " + consist);
    }

    // UC14
    static void convertToArray() {
        String[] arr = consist.toArray(new String[0]);
        System.out.println("Array: " + Arrays.toString(arr));
    }

    // UC15
    static void findIndex(String b) {
        System.out.println("Index of " + b + ": " + consist.indexOf(b));
    }

    // UC16
    static void replaceBogie(String oldB, String newB) {
        int i = consist.indexOf(oldB);
        if (i != -1) consist.set(i, newB);
        System.out.println("Replaced: " + consist);
    }

    // UC17
    static void shuffleConsist() {
        Collections.shuffle(consist);
        System.out.println("Shuffled: " + consist);
    }

    // UC18
    static void subListExample() {
        if (consist.size() >= 2) {
            System.out.println("SubList: " + consist.subList(0, 2));
        }
    }

    // UC19
    static void frequencyCheck(String b) {
        int freq = Collections.frequency(consist, b);
        System.out.println("Frequency of " + b + ": " + freq);
    }

    // UC20
    static void maxMinBogie() {
        if (!consist.isEmpty()) {
            System.out.println("Max: " + Collections.max(consist));
            System.out.println("Min: " + Collections.min(consist));
        }
    }
}