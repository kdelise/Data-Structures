// Author: Kadie Jenkins
// Date: July 14, 2025
// Description: Turn Tracker Simulation using array-based list

import java.util.Scanner;

class Person {
    private String name;
    private int joinOrder; // For determining when the person joined

    public Person(String name, int joinOrder) {
        this.name = name;
        this.joinOrder = joinOrder;
    }

    public String getName() {
        return name;
    }

    public int getJoinOrder() {
        return joinOrder;
    }

    @Override
    public String toString() {
        return name;
    }
}

class TurnTracker {
    private Person[] people;
    private int size;
    private int capacity;
    private int currentIndex;
    private int nextJoinOrder;

    public TurnTracker(int capacity) {
        this.capacity = capacity;
        people = new Person[capacity];
        size = 0;
        currentIndex = 0;
        nextJoinOrder = 0;
    }

    public void addPerson(String name) {
        if (size >= capacity) {
            System.out.println("Cannot add more participants. List is full.");
            return;
        }

        Person newPerson = new Person(name, nextJoinOrder++);
        // Add person at the end of the logical array
        people[size++] = newPerson;
        System.out.println(name + " added.");
    }

    public void removePerson(String name) {
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (people[i].getName().equalsIgnoreCase(name)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println(name + " not found.");
            return;
        }

        // Shift elements to remove person
        for (int i = index; i < size - 1; i++) {
            people[i] = people[i + 1];
        }
        size--;

        // Adjust currentIndex if needed
        if (index < currentIndex || currentIndex >= size) {
            currentIndex--;
        }
        if (currentIndex < 0) {
            currentIndex = 0;
        }

        System.out.println(name + " removed.");
    }

    public void listParticipants() {
        if (size == 0) {
            System.out.println("No participants.");
            return;
        }

        System.out.println("Participants (starting with next):");
        for (int i = 0; i < size; i++) {
            int idx = (currentIndex + i) % size;
            System.out.println(" - " + people[idx].getName());
        }
    }

    public void startNextTurn() {
        if (size == 0) {
            System.out.println("No participants to take a turn.");
            return;
        }

        System.out.println("It's " + people[currentIndex].getName() + "'s turn.");
        currentIndex = (currentIndex + 1) % size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}

public class Client {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TurnTracker tracker = new TurnTracker(100); // max 100 participants

        // Initialize with sample people
        tracker.addPerson("Alice");
        tracker.addPerson("Bob");
        tracker.addPerson("Carol");

        System.out.println("\n--- Turn Tracker System ---");
        char choice;

        do {
            System.out.println("\nChoose an action:");
            System.out.println("A - Add participant");
            System.out.println("D - Drop participant");
            System.out.println("L - List participants");
            System.out.println("S - Start next turn");
            System.out.println("E - End simulation");
            System.out.print("Your choice: ");
            choice = scanner.nextLine().trim().toUpperCase().charAt(0);

            switch (choice) {
                case 'A':
                    System.out.print("Enter participant name to add: ");
                    String nameToAdd = scanner.nextLine().trim();
                    tracker.addPerson(nameToAdd);
                    break;
                case 'D':
                    System.out.print("Enter participant name to remove: ");
                    String nameToRemove = scanner.nextLine().trim();
                    tracker.removePerson(nameToRemove);
                    break;
                case 'L':
                    tracker.listParticipants();
                    break;
                case 'S':
                    tracker.startNextTurn();
                    break;
                case 'E':
                    System.out.println("Simulation ended.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 'E');

        scanner.close();
    }
}
