package aproje;
import java.util.*;
import java.io.*;

public class CRS implements Serializable {
    private HashMap<Long, Patient> patients = new HashMap<>();
    private LinkedList<Rendezvous> rendezvous = new LinkedList<>();
    private HashMap<Integer, Hospital> hospitals = new HashMap<>();
    private Patient patient;
    private Hospital hospital;
    private Section section;
    private Doctor doctor;
    private boolean result;
    

    public void addHospital(Hospital hospital, int hospital_id){
        hospitals.put(hospital_id, hospital);
    }

    public void addRendezvous(Rendezvous rendezvou){
        rendezvous.add(rendezvou);
    }

    public void addPatient(Patient patient, long national_id) {
        if (patients.containsKey(national_id)) {
            throw new DuplicateInfoException("A patient with this ID already exists.");
        }
        patients.put(national_id, patient);
    }
    
    public Patient getPatientById(long national_id){
        return patients.get(national_id);
    }
    
    public boolean isSameId(long national_id1, long national_id2){
        if(national_id1==national_id2){
            return true;
        }
        else{
            return false;
        }
    }

    public boolean makeRendezvous(long patientID, int hospitalID, int sectionID, int diplomaID, Date desiredDate) throws IDException {
        patient = patients.get(patientID);
        hospital = hospitals.get(hospitalID);
        if (patient == null || hospital == null) {
            throw new IDException("Invalid ID for patient or hospital.");
        }
        section = hospital.getSection(sectionID);
        if (section == null) {
            throw new IDException("Invalid Section ID.");
        }
        doctor = section.getDoctor(diplomaID);
        if (doctor == null) {
            throw new IDException("Invalid Doctor ID.");
        }
        for(Patient patient2 : patients.values()){
           if(isSameId(patient2.getNational_id(), patient.getNational_id()) && patient2.getNational_id() != patient.getNational_id()){
             throw new IDException("Patient with this ID already exists.");
           }
        }
        
     
        result = doctor.getSchedule().addRendezvous(patient, desiredDate);
        if (result) {
            rendezvous.add(new Rendezvous(desiredDate));
        }
        return result;
    }

    public void saveTablesToDisk(String fullPath) {
        try{
            ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(fullPath));
            output.writeObject(patients);
            output.writeObject(rendezvous);
            output.close();
        }
        catch(IOException e){
            System.out.println("Tables couldn't be saved.");
            e.printStackTrace();
        }
    }

    public static CRS loadTablesFromDisk(String fullPath) throws IOException, ClassNotFoundException {
        CRS crs = new CRS();
    
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(fullPath))) {
            HashMap<Long, Patient> patients = (HashMap<Long, Patient>) input.readObject();
            for (HashMap.Entry<Long, Patient> entry : patients.entrySet()) {
                crs.addPatient(entry.getValue(), entry.getKey());
            }
    
            LinkedList<Rendezvous> rendezvousList = (LinkedList<Rendezvous>) input.readObject();
            for (Rendezvous rendezvous : rendezvousList) {
                crs.addRendezvous(rendezvous);
            }
    
            System.out.println("Patients and rendezvous successfully loaded.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error while loading data from disk: " + e.getMessage());
            throw e;
        }
    
        return crs; 
    }
    
}

class DuplicateInfoException extends RuntimeException {
    public DuplicateInfoException(String message) {
        super(message);
    }
}

class IDException extends RuntimeException {
    public IDException(String message) {
        super(message);
    }
}
