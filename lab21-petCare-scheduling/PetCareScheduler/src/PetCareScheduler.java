import java.util.Map;
import java.util.HashMap;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.TemporalAdjusters;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

import java.util.Scanner;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PetCareScheduler {
    private static Scanner scanner = new Scanner(System.in);
    private static Map<Integer, Pet> pets = new HashMap<>();
    private static String filename = null;

    public static void main(String[] args) {
        loadPetData();
        while (true) {
            System.out.println("\nChoose an option...");
            System.out.println(
                    "\n1 - Register a pet" +
                            "\n2 - Schedule an appointment" +
                            "\n3 - Store pet data" +
                            "\n4 - Display records" +
                            "\n5 - Generate a report" +
                            "\n0 - Save & Exit");
            try {

                int userChoice = scanner.nextInt();
                scanner.nextLine();

                switch (userChoice) {
                    case 1:
                        registerPet();
                        break;
                    case 2:
                        addAppointment();
                        break;
                    case 3:
                        storePetData(false);
                        break;
                    case 4:
                        System.out.println("\nWhat would you like to view?");
                        System.out.println(
                                "\n1 View registered pets" +
                                        "\n2 View specific pet appointments" +
                                        "\n3 View all upcoming appointments" +
                                        "\n4 View all appointment history");
                        int choice = scanner.nextInt();
                        scanner.nextLine();
                        displayRecords(choice);
                        break;
                    case 5:
                        System.out.println("\nWhich report would you like?");
                        System.out.println(
                                "\n1 View today's appointments" +
                                        "\n2 View this weeks appointments" +
                                        "\n3 View appointments for next 7 days" +
                                        "\n4 View overdue vet visit(more than 6-months)");
                        int reportChoice = scanner.nextInt();
                        scanner.nextLine();
                        generateReport(reportChoice);
                        break;
                    case 0:
                        storePetData(false);
                        System.out.println("Exiting....");
                        System.out.println("Goodbye!");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid option, Please try again.");

                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void textFormat() {
        File file = new File(filename);
        if (file.exists()) {
            try {
                FileReader reader = new FileReader(file);
                BufferedReader bufferedReader = new BufferedReader(reader);
                String line;

                int petId = 0;
                String petName = "";
                String species = "";
                int petAge = 0;
                String ownerName = "";
                String ownerContact = "";
                String registrationDate = "";
                String[] appointments = {};

                while ((line = bufferedReader.readLine()) != null) {
                    if (line.startsWith(("ID"))) {
                        petId = Integer.parseInt(line.substring(3).trim());
                    } else if (line.startsWith(("name"))) {
                        petName = line.substring(5).trim();
                    } else if (line.startsWith(("age"))) {
                        petAge = Integer.parseInt(line.substring(4).trim());
                    } else if (line.startsWith(("species"))) {
                        species = line.substring(8).trim();
                    } else if (line.startsWith(("owner"))) {
                        ownerName = line.substring(6).trim();
                    } else if (line.startsWith(("contact"))) {
                        ownerContact = line.substring(8).trim();
                    } else if (line.startsWith(("registrationDate"))) {
                        registrationDate = line.substring(18).trim();
                    } else if (line.startsWith(("appointments"))) {
                        appointments = line.substring(13).trim().split(",");
                    } else if (line.startsWith("----------")) {
                        Pet newPet = new Pet(petName, species, petAge, ownerName, ownerContact, registrationDate);
                        for (String appointment : appointments) {
                            appointment = appointment.replace("[", "").replace("]", "").trim();
                            if (appointment.isEmpty()) {
                                continue;
                            }
                            String type = appointment.substring(0, appointment.indexOf("|"));
                            LocalDateTime dateTime = LocalDateTime
                                    .parse(appointment.substring(appointment.indexOf("|") + 1).trim());
                            Appointment newAppointment = new Appointment(type, dateTime);
                            newPet.addAppointment(newAppointment);
                        }

                        pets.put(petId, newPet);

                        petId = 0;
                        petName = "";
                        species = "";
                        petAge = 0;
                        ownerName = "";
                        ownerContact = "";
                        registrationDate = "";
                        appointments = new String[0];
                    }
                }

                bufferedReader.close();
                System.out.println("Data loaded successfully!");

            }catch (NumberFormatException nfe){
                System.out.println("petId and petAge must be in number format.");
            } catch(DateTimeParseException dtpe){
                System.out.println("date must follow this format (yyyy-MM-ddTHH:mm)");
            }
            catch (IOException ioe) {
                System.out.println("An error occured: " + ioe.getMessage());
            } catch (Exception e) {
                System.out.println("Error loading pets!");
                e.printStackTrace();
            }

        } else {
            System.out.println("No Pets");
        }
    }

    private static void loadPetData() {
        try {
            FileReader reader = new FileReader("filename.txt");
            filename = reader.readAllAsString();
            File petsData = new File(filename);
            if (petsData.exists() && filename.endsWith(".txt")) {
                textFormat();
            }
            reader.close();
        } catch (IOException ioe) {
            System.out.println("Error: " + ioe.getMessage());
        }
    }

    public static String validateContact(String contact) {
        if (contact.matches("\\d+{10}")) {
            return formatContact(contact, true);
        } else {
            throw new IllegalArgumentException("Invalid contact number, contact must be 10 digits.");
        }
    }

    public static String formatContact(String contact, boolean isvalid) {
        String formatted = null;
        if (isvalid) {
            Pattern pattern = Pattern.compile("(\\d{3})(\\d{3})(\\d{4})");
            Matcher matcher = pattern.matcher(contact);
            if (matcher.find()) {
                formatted = matcher.group(1) + "-" + matcher.group(2) + "-" + matcher.group(3);
            }
        }
        return formatted;
    }

    public static void registerPet() {
        System.out.println("Enter pet name:");
        String name = scanner.nextLine();
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Pet name cannot be empty.");
        }

        System.out.println("Enter pet species:");
        String species = scanner.nextLine();
        if (species == null || species.trim().isEmpty()) {
            throw new IllegalArgumentException("Pet species cannot be empty.");
        }

        System.out.println("Enter pet age:");
        int age = scanner.nextInt();
        scanner.nextLine();
        if (age <= 0 || age > 50) {
            throw new IllegalArgumentException("Pet age must be between 0 and 50.");
        }

        System.out.println("Enter your name:");
        String owner = scanner.nextLine();
        if (owner == null || owner.trim().isEmpty()) {
            throw new IllegalArgumentException("Pet owner name cannot be empty.");
        }

        System.out.println("Enter contact #:");
        String contactInput = scanner.nextLine();
        String validContact = validateContact(contactInput);
        String contact = "";
        contact = validContact;
        System.out.println(contact);
        System.out.println(validContact);

        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = date.format(formatter);
        String registerDate = formattedDate;

        try {
            boolean newPet = false;
            Pet registerPet = new Pet(name, species, age, owner, contact, registerDate);
            pets.put(registerPet.getPetID(), registerPet);
            storePetData(!newPet);
            System.out.println("Registered successfully:");
            System.out.println(registerPet);
        } catch (Exception e) {
            System.out.println("Error occurred, " + e.getMessage());
        }

    }

    public static void addAppointment() {
        System.out.println("Enter pet ID: ");
        int searchId = scanner.nextInt();
        scanner.nextLine();

        if (pets.containsKey(searchId)) {
            try {

                System.out.println("Enter appointment type - 1 vet visit, 2 vaccination, 3 grooming");
                int typeInput = scanner.nextInt();
                scanner.nextLine();

                String type = null;
                switch (typeInput) {
                    case 1:
                        type = "vet visit";
                        break;
                    case 2:
                        type = "vaccination";
                        break;
                    case 3:
                        type = "grooming";
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid option, Please try again");
                }

                System.out.println("Enter a date to check availabilty - MM-dd");
                String dateInput = scanner.nextLine();

                System.out.println("These are the availble times");
                LocalTime open = LocalTime.of(8, 30);
                LocalTime close = LocalTime.of(17, 30);

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h:mm a");
                int option = 1;
                while (open.isBefore(close)) {

                    System.out.println(option++ + " - " + open.format(formatter));

                    open = open.plusHours(1);
                }

                System.out.println("Choose a time for appointment");
                String timeOption = scanner.nextLine();
                String timeChoice = "";
                switch (timeOption) {
                    case "1":
                        timeChoice = "8:30";
                        break;
                    case "2":
                        timeChoice = "9:30";
                        break;
                    case "3":
                        timeChoice = "10:30";
                        break;
                    case "4":
                        timeChoice = "11:30";
                        break;
                    case "5":
                        timeChoice = "12:30";
                        break;
                    case "6":
                        timeChoice = "1:30";
                        break;
                    case "7":
                        timeChoice = "2:30";
                        break;
                    case "8":
                        timeChoice = "3:30";
                        break;
                    case "9":
                        timeChoice = "4:30";
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid option, Please try again");
                }

                LocalDate date = LocalDate.parse(LocalDate.now().getYear() + "-" + dateInput,
                        DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                LocalTime time = LocalTime.parse(timeChoice);

                LocalDateTime appointmentDateTime = LocalDateTime.of(date, time);
                System.out.println("appt. date time: " + appointmentDateTime);
                if (appointmentDateTime.isAfter(LocalDateTime.now())) {

                    System.out.println("Accepted");
                    Appointment newAppointment = new Appointment(type, appointmentDateTime);

                    try {
                        boolean goodAppointment = false;
                        Pet pet = pets.get(searchId);
                        System.out.println("Pet search: " + pet);
                        pet.addAppointment(newAppointment);
                        storePetData(!goodAppointment);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }

                } else {
                    System.out.println("Appointment must be in the future.");
                    return;
                }

            } catch (DateTimeParseException dtpe) {
                System.out.println(
                        "Invalid date/time format. Please use yyyy-MM-ddTHH:mm.");
                return;
            }

        }

    }

    public static void storeByTxt(String file) {
        try {
            FileWriter writer = new FileWriter(file);
            BufferedWriter bufferedWriter = new BufferedWriter(writer);
            bufferedWriter.write("***** All Pets Data *****");
            for (Pet pet : pets.values()) {
                bufferedWriter.write("\nID: " + pet.getPetID());
                bufferedWriter.write("\nname: " + pet.getPetName());
                bufferedWriter.write("\nage: " + pet.getPetAge());
                bufferedWriter.write("\nspecies: " + pet.getPetSpecies());
                bufferedWriter.write("\nowner: " + pet.getPetOwner());
                bufferedWriter.write("\ncontact: " + pet.getPetOwnerContact());
                bufferedWriter.write("\nregistrationDate: " + pet.getPetRegistrationDate());
                for (Appointment appt : pet.getAppointments()) {
                    bufferedWriter.write("\nAppointment:");
                    bufferedWriter.write("\nType: "
                            + appt.getAppointmentType());
                    bufferedWriter.write("\nTime: "
                            + appt.getAppointmentTime());
                }
                bufferedWriter.write("\n----------");
            }
            System.out.println("Data written successfully!");
            bufferedWriter.close();

            FileReader reader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(reader);
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
            bufferedReader.close();

        } catch (SecurityException se) {
            System.out.println("Permission denied.");
        } catch (IOException ioe) {
            System.out.println("File error: " + ioe.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }

    public static void storePetData(boolean newPet) {
        if (pets.isEmpty()) {
            System.out.println("No pets available to save.");
            return;
        }
        if (!newPet) {

            System.out.println("Enter a name for file");
            String nameForFile = scanner.nextLine();

            try {
                FileWriter writer = new FileWriter("filename.txt");
                storeByTxt(nameForFile + ".txt");
                writer.write(nameForFile + ".txt");
                writer.close();
            } catch (IOException ioe) {
                System.out.println("Error ocurred: " + ioe.getMessage());
            }

        } else {
            storeByTxt("backup.txt");
        }
    }

    public static void displayRecords(int choice) {
        switch (choice) {
            case 1:
                // * All registered pets
                for (Pet pet : pets.values()) {
                    System.out.println(pet);
                }
                break;
            case 2:
                // * All appointments for a specific pet
                System.out.println("Enter pet ID:");
                int petId = scanner.nextInt();
                scanner.nextLine();
                Pet pet = pets.get(petId);
                if (pet == null) {
                    System.out.println("Pet not found.");
                    break;
                }
                System.out.println("ID: " + pet.getPetID() + "\nappointments: " + pet.getAppointments());
                break;
            case 3:
                LocalDateTime now = LocalDateTime.now();
                System.out.println("***** All upcoming appointments *****");
                for (Pet entry : pets.values()) {
                    if (entry.getAppointments().isEmpty()) {
                        continue;
                    }

                    System.out.println("ID: " + entry.getPetID());
                    for (Appointment appt : entry.getAppointments()) {
                        if (appt.getAppointmentTime().isAfter(now))
                            System.out.println(appt + ",");
                    }
                    System.out.println("----------");
                }
                break;
            case 4:
                System.out.println("***** All appointmnents history *****");
                for (Pet p : pets.values()) {

                    if (p.getAppointments().isEmpty())
                        continue;
                    System.out.println("ID: " + p.getPetID());
                    for (Appointment before : p.getAppointments()) {
                        if (before.getAppointmentTime().isBefore(LocalDateTime.now())) {
                            System.out.println(before);
                        }
                    }
                    System.out.println("----------");
                }
                break;
            default:
                System.out.print("Sorry, an error occurred. Please try again later.");
        }
    }

    public static void generateReport(int userChoice) {
        switch (userChoice) {
            case 1:
                // * Pets with upcoming appointments today
                LocalDate today = LocalDate.now();
                for (Pet pet : pets.values()) {

                    for (Appointment appt : pet.getAppointments()) {
                        LocalDateTime appointmentsToday = appt.getAppointmentTime();

                        if (appointmentsToday.toLocalDate().isEqual(today)) {
                            System.out.println("ID:" + pet.getPetID());
                            System.out.println("name:" + pet.getPetName());
                            System.out.println("species:" + pet.getPetSpecies());
                            System.out.println("Type: " + appt.getAppointmentType() + " | " + appointmentsToday);
                            System.out.println("\n----------\n");
                        } else {
                            System.out.println("No Appointments found");
                        }
                    }
                }
                break;
            case 2:
                // * Pets with upcoming appointments this week
                LocalDate istoday = LocalDate.now();

                LocalDate start = istoday.with(
                        TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));

                LocalDate end = istoday.with(
                        TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY));
                for (Pet pet : pets.values()) {

                    for (Appointment appt : pet.getAppointments()) {
                        LocalDate thisWeeksAppointment = appt.getAppointmentTime().toLocalDate();
                        if (!thisWeeksAppointment.isBefore(start) &&
                                !thisWeeksAppointment.isAfter(end)) {
                            System.out.println(start + "\n" + end);
                            System.out.println("ID:" + pet.getPetID());
                            System.out.println("name:" + pet.getPetName());
                            System.out.println("species:" + pet.getPetSpecies());
                            System.out
                                    .println("Type: " + appt.getAppointmentType() + " | " + appt.getAppointmentTime());
                            System.out.println("\n----------\n");
                        }

                    }
                }
                break;
            case 3:
                // * Pets with upcoming appointments in the next week
                LocalDate now = LocalDate.now();
                LocalDate next = LocalDate.now().with(DayOfWeek.SATURDAY).plusDays(7);
                for (Pet pet : pets.values()) {

                    for (Appointment appt : pet.getAppointments()) {
                        LocalDate thisWeeksAppointment = appt.getAppointmentTime().toLocalDate();
                        if (!thisWeeksAppointment.isBefore(now) &&
                                !thisWeeksAppointment.isAfter(next)) {
                            System.out.println("ID:" + pet.getPetID());
                            System.out.println("name:" + pet.getPetName());
                            System.out.println("species:" + pet.getPetSpecies());
                            System.out
                                    .println("Type: " + appt.getAppointmentType() + " | " + appt.getAppointmentTime());
                            System.out.println("\n----------\n");
                        }

                    }
                }
                break;
            case 4:
                // * Pets overdue for a vet visit (such as, no vet visit in the last 6 months)
                for (Pet pet : pets.values()) {
                    LocalDateTime lastVetVisit = null;

                    for (Appointment appt : pet.getAppointments()) {

                        if (appt.getAppointmentType().equalsIgnoreCase("vet visit")) {

                            if (lastVetVisit == null ||
                                    appt.getAppointmentTime().isAfter(lastVetVisit)) {

                                lastVetVisit = appt.getAppointmentTime();
                            }
                        }
                    }

                    if (lastVetVisit == null ||
                            lastVetVisit.isBefore(LocalDateTime.now().minusMonths(6))) {
                        System.out.println("ID:" + pet.getPetID());
                        System.out.println("name:" + pet.getPetName());
                        System.out.println("species:" + pet.getPetSpecies());
                        System.out.println("Pet is overdue for a vet visit.");
                        System.out.println("\n----------\n");
                    }
                }
                break;
            default:
                System.out.println("invalid option");
                break;
        }
    }
}