import java.util.Scanner;

// --- MAIN CONTROLLER (Game Loop) ---
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to the Java Virtual Pet!");
        System.out.print("What would you like to name your pet? ");
        String petName = input.nextLine();

        // Create the Object (Instantiation)
        VirtualPet myPet = new VirtualPet(petName);

        // Interaction Loop
        while (myPet.getIsAlive()) {
            myPet.status();
            System.out.println("Select an action:");
            System.out.println("1. Feed\n2. Play\n3. Sleep\n4. Quit");
            System.out.print("Choice: ");

            String choice = input.nextLine();

            if (choice.equals("1")) {
                myPet.feed();
            } else if (choice.equals("2")) {
                myPet.play();
            } else if (choice.equals("3")) {
                myPet.sleep();
            } else if (choice.equals("4")) {
                System.out.println("Goodbye! " + petName + " will miss you.");
                break;
            } else {
                System.out.println("Invalid input. Please try again.");
            }

            // Automatic state update
            if (myPet.getIsAlive()) {
                myPet.passTime();
            }
        }

        if (!myPet.getIsAlive()) {
            System.out.println("GAME OVER.");
        }

        input.close();
    }
}