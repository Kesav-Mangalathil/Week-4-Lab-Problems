import java.util.*;

class VirtualPet {
    final String petId;
    String petName;
    String species;
    int age;
    int happiness;
    int health;
    String evolutionStage;

    static final String[] EVOLUTION_STAGES = {"Egg", "Baby", "Child", "Teen", "Adult", "Elder"};
    static int totalPetsCreated = 0;

    public VirtualPet() {
        this("Unknown", randomSpecies(), 0, 50, 50, EVOLUTION_STAGES[0]);
    }

    public VirtualPet(String name) {
        this(name, randomSpecies(), 0, 60, 60, EVOLUTION_STAGES[1]);
    }

    public VirtualPet(String name, String species) {
        this(name, species, 1, 70, 70, EVOLUTION_STAGES[2]);
    }

    public VirtualPet(String name, String species, int age, int happiness, int health, String stage) {
        this.petId = generatePetId();
        this.petName = name;
        this.species = species;
        this.age = age;
        this.happiness = happiness;
        this.health = health;
        this.evolutionStage = stage;
        totalPetsCreated++;
    }

    public static String generatePetId() {
        return UUID.randomUUID().toString();
    }

    private static String randomSpecies() {
        String[] s = {"Dragon", "Phoenix", "Unicorn", "Griffin", "Wolf"};
        return s[new Random().nextInt(s.length)];
    }

    public void feedPet() {
        if (isGhost()) return;
        health += 10;
        happiness += 5;
    }

    public void playWithPet() {
        if (isGhost()) return;
        happiness += 15;
        health -= 5;
    }

    public void healPet() {
        if (isGhost()) return;
        health += 20;
    }

    public void simulateDay() {
        if (isGhost()) return;
        age++;
        happiness -= new Random().nextInt(10);
        health -= new Random().nextInt(10);
        evolvePet();
        if (health <= 0) {
            health = 0;
            evolutionStage = "Ghost";
        }
    }

    public void evolvePet() {
        if (isGhost()) return;
        if (age >= 1 && age < 3) evolutionStage = EVOLUTION_STAGES[1];
        else if (age >= 3 && age < 6) evolutionStage = EVOLUTION_STAGES[2];
        else if (age >= 6 && age < 10) evolutionStage = EVOLUTION_STAGES[3];
        else if (age >= 10 && age < 15) evolutionStage = EVOLUTION_STAGES[4];
        else if (age >= 15) evolutionStage = EVOLUTION_STAGES[5];
    }

    public String getPetStatus() {
        return petName + " (" + species + ") | Age: " + age + " | Happy: " + happiness + " | Health: " + health + " | Stage: " + evolutionStage;
    }

    private boolean isGhost() {
        return "Ghost".equals(evolutionStage);
    }
}

public class VirtualPetSimulator {
    public static void main(String[] args) {
        VirtualPet pet1 = new VirtualPet();
        VirtualPet pet2 = new VirtualPet("Fluffy");
        VirtualPet pet3 = new VirtualPet("Blaze", "Dragon");
        VirtualPet pet4 = new VirtualPet("Luna", "Wolf", 5, 80, 90, VirtualPet.EVOLUTION_STAGES[2]);

        for (int day = 1; day <= 5; day++) {
            System.out.println("Day " + day);
            
            pet1.simulateDay();
            pet1.feedPet();
            pet1.playWithPet();
            System.out.println(pet1.getPetStatus());

            pet2.simulateDay();
            pet2.feedPet();
            pet2.playWithPet();
            System.out.println(pet2.getPetStatus());

            pet3.simulateDay();
            pet3.feedPet();
            pet3.playWithPet();
            System.out.println(pet3.getPetStatus());

            pet4.simulateDay();
            pet4.feedPet();
            pet4.playWithPet();
            System.out.println(pet4.getPetStatus());

            System.out.println();
        }

        System.out.println("Total Pets Created: " + VirtualPet.totalPetsCreated);
    }
}
