import java.util.List;
import java.util.ArrayList;

public class Pet {
    private static int nextId = 1;
    private int petId;
    private String petName;
    private String species;
    private int petAge;
    private String ownerName;
    private String ownerContact;
    private String registrationDate;
    private List<Appointment> appointments;

    public Pet(String petName, String species, int petAge, String ownerName, String ownerContact,
            String registrationDate) {
        this.petName = petName;
        this.species = species;
        this.petAge = petAge;
        this.ownerName = ownerName;
        this.ownerContact = ownerContact;
        this.registrationDate = registrationDate;

        this.appointments = new ArrayList<>();
        setPetId(nextId);
        nextId++;
    }

    public int getPetID() {
        return this.petId;
    }

    public String getPetName() {
        return this.petName;
    }

    public String getPetSpecies() {
        return this.species;
    }

    public int getPetAge() {
        return this.petAge;
    }

    public String getPetOwner() {
        return this.ownerName;
    }

    public String getPetOwnerContact() {
        return this.ownerContact;
    }

    public String getPetRegistrationDate() {
        return this.registrationDate;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setPetId(int petID){
        if(petID > 0){
            this.petId = petID;
        }
    }
  
    public void setPetName(String petName){
        this.petName = petName;
    }
    public void setPetSpecies(String petSpecies){
        this.species = petSpecies;
    }
    public void setPetAge(int petAge){
        this.petAge = petAge;
    }
    public void setOwnerName(String petOwner){
        this.ownerName = petOwner;
    }
    public void setOwnerContact(String petOwnerContact){
        this.ownerContact = petOwnerContact;
    }
    public void registrationDate(String regDate){
        this.registrationDate = regDate;
    }

    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    @Override
    public String toString() {
        return "ID: " + petId +
                ", name: " + petName +
                ", species: " + species +
                ", age: " + petAge +
                ", owner: " + ownerName +
                ", contact: " + ownerContact +
                ", registered on: " + registrationDate;
    }

}