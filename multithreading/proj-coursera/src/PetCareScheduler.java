import java.io.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PetCareScheduler {

    private static Scanner scanner = new Scanner(System.in);
    private static Map<String, Pet> pets = new HashMap<>();

    public static void main(String[] args) {
        loadPetsFromFile();

        boolean running = true;
        while (running) {
            System.out.println("\n=== Pet Care Scheduler ===");
            System.out.println("1. Register Pet");
            System.out.println("2. Schedule Appointment");
            System.out.println("3. Display All Pets");
            System.out.println("4. Display Appointments for a Pet");
            System.out.println("5. Display Upcoming Appointments");
            System.out.println("6. Display Past Appointment History");
            System.out.println("7. Generate Reports");
            System.out.println("8. Save and Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    registerPet();
                    break;
                case "2":
                    scheduleAppointment();
                    break;
                case "3":
                    displayPets();
                    break;
                case "4":
                    displayPetAppointments();
                    break;
                case "5":
                    displayUpcomingAppointments();
                    break;
                case "6":
                    displayPastAppointments();
                    break;
                case "7":
                    generateReports();
                    break;
                case "8":
                    savePetsToFile();
                    running = false;
                    System.out.println("Data saved. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1–8.");
            }
        }
    }

    private static void registerPet() {
        System.out.print("Enter Pet ID: ");
        String id = scanner.nextLine().trim();

        if (pets.containsKey(id)) {
            System.out.println("Error: Pet ID already exists.");
            return;
        }

        try {
            System.out.print("Enter Pet Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Species/Breed: ");
            String species = scanner.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Owner Name: ");
            String owner = scanner.nextLine();

            System.out.print("Enter Contact Info: ");
            String contact = scanner.nextLine();

            Pet pet = new Pet(id, name, species, age, owner, contact);
            pets.put(id, pet);

            System.out.println("Pet registered successfully on " +
                    pet.getRegistrationDate());

        } catch (Exception e) {
            System.out.println("Invalid input. Registration failed.");
        }
    }

    private static void scheduleAppointment() {
        System.out.print("Enter Pet ID: ");
        String id = scanner.nextLine().trim();

        Pet pet = pets.get(id);
        if (pet == null) {
            System.out.println("Error: Pet not found.");
            return;
        }

        try {
            System.out.print("Appointment Type (Vet Visit / Vaccination / Grooming): ");
            String type = scanner.nextLine();

            System.out.print("Date & Time (yyyy-MM-ddTHH:mm): ");
            LocalDateTime dateTime = LocalDateTime.parse(scanner.nextLine());

            System.out.print("Notes (optional): ");
            String notes = scanner.nextLine();

            pet.addAppointment(new Appointment(type, dateTime, notes));
            System.out.println("Appointment scheduled successfully.");

        } catch (Exception e) {
            System.out.println("Invalid appointment input.");
        }
    }

    private static void displayPets() {
        if (pets.isEmpty()) {
            System.out.println("No pets registered.");
            return;
        }

        System.out.println("\nRegistered Pets:");
        for (Pet pet : pets.values()) {
            System.out.println(pet);
        }
    }

    private static void displayPetAppointments() {
        System.out.print("Enter Pet ID: ");
        String id = scanner.nextLine().trim();

        Pet pet = pets.get(id);
        if (pet == null) {
            System.out.println("Pet not found.");
            return;
        }

        System.out.println("\nAppointments for " + pet.getName() + ":");

        if (pet.getAppointments().isEmpty()) {
            System.out.println("No appointments scheduled.");
        } else {
            for (Appointment a : pet.getAppointments()) {
                System.out.println(a);
            }
            System.out.println("Total Appointments: " +
                    pet.getTotalAppointments());
        }
    }

    private static void displayUpcomingAppointments() {
        LocalDateTime now = LocalDateTime.now();
        boolean found = false;

        System.out.println("\n--- Upcoming Appointments ---");

        for (Pet pet : pets.values()) {
            for (Appointment appt : pet.getAppointments()) {
                if (appt.getDateTime().isAfter(now)) {
                    System.out.println("Pet ID: " + pet.getPetId()
                            + ", Name: " + pet.getName()
                            + ", Appointment: " + appt);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No upcoming appointments found.");
        }
    }

    private static void displayPastAppointments() {
        LocalDateTime now = LocalDateTime.now();
        boolean foundAny = false;

        System.out.println("\n--- Past Appointment History ---");

        for (Pet pet : pets.values()) {
            boolean hasPast = false;

            for (Appointment appt : pet.getAppointments()) {
                if (appt.getDateTime().isBefore(now)) {
                    if (!hasPast) {
                        System.out.println("\nPet: " + pet.getName());
                        hasPast = true;
                    }
                    System.out.println("  " + appt);
                    foundAny = true;
                }
            }
        }

        if (!foundAny) {
            System.out.println("No past appointments found.");
        }
    }

    private static void generateReports() {

        if (pets.isEmpty()) {
            System.out.println("No pets registered.");
            return;
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nextWeek = now.plusWeeks(1);
        LocalDateTime sixMonthsAgo = now.minusMonths(6);

        System.out.println("\n--- Pets with Upcoming Appointments (Next Week) ---");

        boolean foundUpcoming = false;

        for (Pet pet : pets.values()) {
            for (Appointment appt : pet.getAppointments()) {
                if (appt.getDateTime().isAfter(now)
                        && appt.getDateTime().isBefore(nextWeek)) {
                    System.out.println("Pet ID: " + pet.getPetId()
                            + ", Name: " + pet.getName()
                            + ", Appointment: " + appt);
                    foundUpcoming = true;
                }
            }
        }

        if (!foundUpcoming) {
            System.out.println("No upcoming appointments in the next week.");
        }

        System.out.println("\n--- Pets Overdue for Vet Visit (Last 6 Months) ---");

        boolean foundOverdue = false;

        for (Pet pet : pets.values()) {
            boolean hasRecentVetVisit = false;

            for (Appointment appt : pet.getAppointments()) {
                if (appt.getType().equalsIgnoreCase("Vet Visit")
                        && appt.getDateTime().isAfter(sixMonthsAgo)) {
                    hasRecentVetVisit = true;
                    break;
                }
            }

            if (!hasRecentVetVisit) {
                System.out.println("Pet ID: " + pet.getPetId()
                        + ", Name: " + pet.getName());
                foundOverdue = true;
            }
        }

        if (!foundOverdue) {
            System.out.println("No pets are overdue for a vet visit.");
        }
    }

    // ---------------- FILE I/O ----------------
    private static void savePetsToFile() {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream("pets.ser"))) {
            out.writeObject(pets);
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadPetsFromFile() {
        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream("pets.ser"))) {
            pets = (Map<String, Pet>) in.readObject();
            System.out.println("Pet data loaded.");
        } catch (FileNotFoundException e) {
            System.out.println("No saved data found. Starting fresh.");
        } catch (Exception e) {
            System.out.println("Error loading data.");
        }
    }
}
