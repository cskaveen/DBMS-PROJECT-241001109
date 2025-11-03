package hospital;

import java.sql.Date;
import java.sql.Time;

public class Appointment {
    private int appointmentId;
    private int doctorId;
    private int patientId;
    private Date date;
    private Time time;

    public Appointment(int doctorId, int patientId, Date date, Time time) {
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.date = date;
        this.time = time;
    }

    public Appointment(int appointmentId, int doctorId, int patientId, Date date, Time time) {
        this(doctorId, patientId, date, time);
        this.appointmentId = appointmentId;
    }

    // Getters and setters
    public int getAppointmentId() { return appointmentId; }
    public int getDoctorId() { return doctorId; }
    public int getPatientId() { return patientId; }
    public Date getDate() { return date; }
    public Time getTime() { return time; }

    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }

    @Override
    public String toString() {
        return "Appointment ID: " + appointmentId +
                ", Doctor ID: " + doctorId +
                ", Patient ID: " + patientId +
                ", Date: " + date +
                ", Time: "+time;
    }
}