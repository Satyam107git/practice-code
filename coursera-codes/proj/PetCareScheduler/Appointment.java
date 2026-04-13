import java.time.LocalDateTime;

class Appointment {

    String appointmentType;
    LocalDateTime dateTime;
    String notes;

    public Appointment(String appointmentType, LocalDateTime dateTime, String notes) {
        this.appointmentType = appointmentType;
        this.dateTime = dateTime;
        this.notes = notes;
    }

    public String getAppointmentType() {
        return appointmentType;
    }

    public void setAppointmentType(String appointmentType) {
        this.appointmentType = appointmentType;
    }

    public static Appointment of(String type, LocalDateTime dateTime) {
        return new Appointment(type, dateTime, null);
    }

    public static Appointment of(String type, LocalDateTime dateTime, String notes) {
        return new Appointment(type, dateTime, notes);
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return appointmentType + " @ " + (dateTime == null ? "null" : dateTime.toString())
                + (notes == null || notes.isEmpty() ? "" : " (" + notes + ")");
    }
} 