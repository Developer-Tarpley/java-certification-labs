import java.time.LocalDateTime;

public class Appointment {
    private String appointmentType;
    private LocalDateTime appointmentTime;
    private String notes;

    public Appointment(String appointmentType, LocalDateTime appointmentTime) {
        this.appointmentType = appointmentType;
        this.appointmentTime = appointmentTime;
    }

    public LocalDateTime getAppointmentTime() {
        return appointmentTime;
    }

    public String getAppointmentType() {
        return appointmentType;
    }

    public String getNotes(){
        return notes;
    }

    public void setAppointmentTime(LocalDateTime time){
        this.appointmentTime = time;
    }
    public void setAppointmentType(String type){
        this.appointmentType = type;
    }
    public void setNotes(String note){
        this.notes += note;
    }

    @Override
    public String toString() {
        return appointmentType + "|" + appointmentTime;
    }
}