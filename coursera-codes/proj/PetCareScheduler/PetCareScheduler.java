// package proj;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * Simple console Pet Care Scheduler skeleton:
 * - maintains a collection of pets and appointments in memory
 * - provides minimal load/save to CSV files
 * - provides simple console menu for registering pets and scheduling appointments
 */

public class PetCareScheduler {

    private static final String PETS_FILE = "pets.csv";
    private static final String APPTS_FILE = "appointments.csv";
    private static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
 

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<PetData> pets = new ArrayList<>();
        List<Appointment> appointments = new ArrayList<>();
        Map<String, List<Appointment>> apptsByPet = new HashMap<>();

        // Load existing data if present
        loadPets(pets);
        loadAppointments(appointments, apptsByPet);

        boolean running = true;
        while (running) {
            System.out.println("\nPet Care Scheduler - choose an option:");
            System.out.println("1) Register pet");
            System.out.println("2) Schedule appointment");
            System.out.println("3) List pets");
            System.out.println("4) List appointments");
            System.out.println("5) Save data");
            System.out.println("0) Exit");
            System.out.print("> ");
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> registerPet(scanner, pets);
                    case "2" -> scheduleAppointment(scanner, pets, appointments, apptsByPet);
                    case "3" -> listPets(pets);
                    case "4" -> listAppointments(appointments, apptsByPet);
                    case "5" -> {
                        savePets(pets);
                        saveAppointments(appointments, apptsByPet);
                        System.out.println("Data saved.");
                    }
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // auto-save on exit
        savePets(pets);
        saveAppointments(appointments, apptsByPet);
        System.out.println("Exiting.");
    }

    private static void registerPet(Scanner scanner, List<PetData> pets) {
        System.out.print("Pet name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Species: ");
        String species = scanner.nextLine().trim();
        System.out.print("Age (years): ");
        int age = Integer.parseInt(scanner.nextLine().trim());
        String id = UUID.randomUUID().toString();
        PetData pet = new PetData(id, name, species, age);
        pets.add(pet);
        System.out.println("Registered: " + pet);
    }

    private static void scheduleAppointment(Scanner scanner, List<PetData> pets,
                                            List<Appointment> appointments,
                                            Map<String, List<Appointment>> apptsByPet) {
        if (pets.isEmpty()) {
            System.out.println("No pets registered.");
            return;
        }
        System.out.println("Select pet by number:");
        for (int i = 0; i < pets.size(); i++) {
            System.out.println((i + 1) + ") " + pets.get(i));
        }
        int idx = Integer.parseInt(scanner.nextLine().trim()) - 1;
        if (idx < 0 || idx >= pets.size()) {
            System.out.println("Invalid pet selection.");
            return;
        }
        PetData pet = pets.get(idx);
        System.out.print("Appointment type (e.g., vaccination, grooming): ");
        String type = scanner.nextLine().trim();
        System.out.print("Date and time (yyyy-MM-dd HH:mm): ");
        String dtInput = scanner.nextLine().trim();
        LocalDateTime dt = LocalDateTime.parse(dtInput, DTF);
        System.out.print("Notes (optional): ");
        String notes = scanner.nextLine().trim();
        Appointment appt = Appointment.of(type, dt, notes.isEmpty() ? null : notes);
        appointments.add(appt);
        apptsByPet.computeIfAbsent(pet.id, k -> new ArrayList<>()).add(appt);
        System.out.println("Scheduled for " + pet.name + " at " + dt.format(DTF));
    }

    private static void listPets(List<PetData> pets) {
        if (pets.isEmpty()) {
            System.out.println("No pets registered.");
            return;
        }
        for (PetData p : pets) System.out.println(p);
    }

    private static void listAppointments(List<Appointment> appointments, Map<String, List<Appointment>> apptsByPet) {
        if (appointments.isEmpty()) {
            System.out.println("No appointments scheduled.");
            return;
        }
        System.out.println("All appointments:");
        for (Appointment a : appointments) System.out.println(a);
        System.out.println("\nAppointments by pet id:");
        for (Map.Entry<String, List<Appointment>> e : apptsByPet.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue().size() + " appt(s)");
        }
    }

    // Simple CSV load/save for pets (id,name,species,age)
    private static void loadPets(List<PetData> pets) {
        File f = new File(PETS_FILE);
        if (!f.exists()) return;
        try (BufferedReader r = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] cols = line.split(",", -1);
                if (cols.length >= 4) {
                    pets.add(new PetData(cols[0], cols[1], cols[2], Integer.parseInt(cols[3])));
                }
            }
        } catch (IOException ignore) {  }
    }

    private static void savePets(List<PetData> pets) {
        try (PrintWriter w = new PrintWriter(new FileWriter(PETS_FILE))) {
            for (PetData p : pets) {
                w.printf("%s,%s,%s,%d%n", p.id, escapeCsv(p.name), escapeCsv(p.species), p.age);
            }
        } catch (IOException ignore) { /* ignore save errors */ }
    }

    // Simple CSV load/save for appointments (type,datetime,notes,petId)
    private static void loadAppointments(List<Appointment> appointments, Map<String, List<Appointment>> apptsByPet) {
        File f = new File(APPTS_FILE);
        if (!f.exists()) return;
        try (BufferedReader r = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] cols = line.split(",", -1);
                if (cols.length >= 4) {
                    String type = unescapeCsv(cols[0]);
                    LocalDateTime dt = LocalDateTime.parse(cols[1], DTF);
                    String notes = cols[2].isEmpty() ? null : unescapeCsv(cols[2]);
                    String petId = cols[3];
                    Appointment a = Appointment.of(type, dt, notes);
                    appointments.add(a);
                    apptsByPet.computeIfAbsent(petId, k -> new ArrayList<>()).add(a);
                }
            }
        } catch (IOException ignore) { /* ignore load errors */ }
    }

    private static void saveAppointments(List<Appointment> appointments, Map<String, List<Appointment>> apptsByPet) {
        // We save appointments but need to associate petId; this naive save writes each appointment once per pet mapping
        try (PrintWriter w = new PrintWriter(new FileWriter(APPTS_FILE))) {
            for (Map.Entry<String, List<Appointment>> e : apptsByPet.entrySet()) {
                String petId = e.getKey();
                for (Appointment a : e.getValue()) {
                    String notes = a.getNotes() == null ? "" : a.getNotes();
                    w.printf("%s,%s,%s,%s%n",
                            escapeCsv(a.getType()),
                            a.getDateTime().format(DTF),
                            escapeCsv(notes),
                            petId);
                }
            }
        } catch (IOException ignore) { /* ignore save errors */ }
    }

    private static String escapeCsv(String s) {
        if (s == null) return "";
        return s.replace("\"", "\"\"").replace(",", " ");
    }

    private static String unescapeCsv(String s) {
        if (s == null) return "";
        return s.replace("\"\"", "\"");
    }
}