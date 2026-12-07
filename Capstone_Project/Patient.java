public class Patient implements Comparable<Patient> {
    private String patientId;
    private String name;
    private int severity;
    private long arrivalTimeStamp;
    private int ageCount;

    // Constructor
    public Patient(String patientId, String name, int severity, long arrivalTimeStamp) {
        ageCount = 0;
        this.patientId = patientId;
        this.name = name;
        this.severity = severity;
        this.arrivalTimeStamp = arrivalTimeStamp;
    }

    // compareTo method
    public int compareTo(Patient other) {
        if (this.severity != other.severity) return Integer.compare(this.severity, other.severity);
        if (this.arrivalTimeStamp != other.arrivalTimeStamp) return Long.compare(this.arrivalTimeStamp, other.arrivalTimeStamp);
        return Integer.compare(other.ageCount, this.ageCount);
    }

    // toString() method mainly for debugging
    public String toString() {
        return "Patient ID: " + patientId + "\nName: " + name + "\nSeverity: " + severity + "\nArrival: " + arrivalTimeStamp + "\nAgeCount: " + ageCount;
    }

    // Getters
    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getSeverity() {
        return severity;
    }

    public long getArrivalTimeStamp() {
        return arrivalTimeStamp;
    }

    public int getAgeCount() {
        return ageCount;
    }

    //Setters
    public void setSeverity(int severity) {
        this.severity = severity;
    }

    public void setAgeCount(int ageCount) {
        this.ageCount = ageCount;
    }
}
