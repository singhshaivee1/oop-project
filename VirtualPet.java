// --- VIRTUAL PET MODEL CLASS ---
public class VirtualPet {
    private String name;
    private double hunger;
    private int energy;
    private int happiness;
    private boolean isAlive;

    // Constructor: Runs when you create the pet (Instantiation)
    public VirtualPet(String name) {
        this.name = name;
        this.hunger = 5.0;   // Scale 0-10 (10 is starving)
        this.energy = 10;    // Scale 0-10 (0 is exhausted)
        this.happiness = 5;
        this.isAlive = true;
    }

    // --- INTERNAL LOGIC (The Brain/Encapsulation) ---
    private void checkVitals() {
        if (this.hunger >= 10.0) {
            System.out.println("\n[!] 💀 " + name + " has passed away from hunger.");
            this.isAlive = false;
        }
        if (this.energy <= 0) {
            System.out.println("\n[!] 💤 " + name + " is exhausted and passed out!");
            sleep(); // Forces a state change
        }
    }

    public boolean getIsAlive() {
        return this.isAlive;
    }

    // --- ACTION METHODS (The Behaviors/Interface) ---
    public void feed() {
        System.out.println("\n>> You fed " + name + ". Yummy!");
        this.hunger = Math.max(0, this.hunger - 3);
        this.energy = Math.min(10, this.energy + 1);
        checkVitals();
    }

    public void play() {
        if (this.energy < 2) {
            System.out.println("\n>> " + name + " is too tired to play right now.");
        } else {
            System.out.println("\n>> Playing with " + name + "! Happiness increased.");
            this.happiness = Math.min(10, this.happiness + 3);
            this.hunger += 1.5;
            this.energy -= 3;
        }
        checkVitals();
    }

    public void sleep() {
        System.out.println("\n>> " + name + " is sleeping... Zzz...");
        this.energy = 10;
        this.hunger += 1.0;
        System.out.println(">> " + name + " woke up feeling refreshed!");
    }

    public void status() {
        System.out.println("\n========= " + name.toUpperCase() + "'S STATUS =========");
        System.out.printf("Hunger:    %.1f/10\n", this.hunger);
        System.out.println("Energy:    " + this.energy + "/10");
        System.out.println("Happiness: " + this.happiness + "/10");
        System.out.println("==================================");
    }

    public void passTime() {
        // Natural hunger increase every turn
        this.hunger += 0.5;
        checkVitals();
    }
}
