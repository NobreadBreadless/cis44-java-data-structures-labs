import java.util.HashMap;
import java.util.PriorityQueue;

public class EmergencyRoom {
    private PriorityQueue<Patient> triageQueue;
    private HashMap<String, Patient> patientRegistry;

    // Constructor
    public EmergencyRoom() {
        this.triageQueue = new PriorityQueue<>();
        this.patientRegistry = new HashMap<>();
    }

    // Registers & enqueues
    public void addPatient(Patient p) {
        // Check for duplicates
        if (patientRegistry.containsKey(p.getPatientId())) {
            throw new IllegalArgumentException("Duplicate ID :(");
        }
        patientRegistry.put(p.getPatientId(), p);
        triageQueue.add(p);
    }

    // Dequeues highest-priority patient
    public Patient processNextPatient() {
        if(triageQueue.isEmpty()) {
            return null;
        }
        
        Patient p = triageQueue.poll();

        if (p != null) {
            patientRegistry.remove(p.getPatientId());
        }

        return p;
    }

    // O(1) look up for waiting patient
    public Patient findPatient(String patientId) {
        return patientRegistry.get(patientId);
    }
    
    // Bumps priority for waiting patients
    public void ageRule(long currentTime, long targetWaitThreshold) {
        // Snapshot queue because we modify during iteration
        // The strat is to pull all patients into a temp list, process, then re-add updated ones

        java.util.List<Patient> snapshot = new java.util.ArrayList<>();
        while(!(triageQueue.isEmpty())) {
            snapshot.add(triageQueue.poll());
        }

        for (Patient patient : snapshot) {
            long waitTime = currentTime - patient.getArrivalTimeStamp();
            if (waitTime > targetWaitThreshold) {
                // Bump priority
                int newSeverity = patient.getSeverity() - 1;
                if (newSeverity < 1) newSeverity = 1;
                patient.setSeverity(newSeverity);
                patient.setAgeCount(patient.getAgeCount() + 1);

                // Re-adding part
                triageQueue.add(patient);
            } else {
                triageQueue.add(patient);
            }
        }
    }
}
