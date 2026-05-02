package aproje;
import java.util.*;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean result;
        System.out.println("Activate GUI?(Y/N):  ");
        String choice = scanner.nextLine();
        if(choice.equalsIgnoreCase("Y")){
            System.out.println("GUI mode activated.");
            new GUIMode1();
        }
        
        else {
            System.out.println("Proceding with console mode.\n");
            CRS crs = null;
        try {
            crs = CRS.loadTablesFromDisk("reservations.txt");
            System.out.println("Data loaded successfully.");
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
            e.printStackTrace();
            crs = new CRS(); 
        }
            try {
                Hospital bagcilar = new Hospital(11, "Bagcilar");
                Hospital capa = new Hospital(12, "Capa");
                Hospital selectedHospital;
                Section selectedSection = null;
                Doctor selectedDoctor = null;
                Patient patient;
                Section dermatology = new Section(1, "Dermatology");
                Section neurology = new Section(2, "Neurology");
                Section cardiology = new Section(3, "Cardiology");
                Section psychiatry = new Section(4, "Psychiatry");
                Doctor profsmith = new Doctor("Prof. Smith", 234078, 117, 7);
                Doctor drkoctepe = new Doctor("Dr. Koctepe", 321942, 238, 5);
                Doctor docdrarslan = new Doctor("Doc. Dr. Arslan", 117565, 311, 6);
                Doctor drkirmaz = new Doctor("Dr. Kirmaz", 112245, 341, 6);
                Doctor profayturk= new Doctor("Prof. Ayturk", 825211, 923, 8);
                psychiatry.addDoctor(drkirmaz);
                neurology.addDoctor(drkoctepe);
                dermatology.addDoctor(profayturk);
                cardiology.addDoctor(docdrarslan);
                dermatology.addDoctor(profsmith);
        
                bagcilar.addSection(dermatology);
                bagcilar.addSection(cardiology);
                capa.addSection(neurology);
                capa.addSection(psychiatry);
        
                crs.addHospital(bagcilar, 11);
                crs.addHospital(capa, 12);

                System.out.println("Welcome to the Patient Reservation System.\nEnter hospital("+bagcilar.getName()+","+capa.getName()+"):");
                String choice2 = scanner.nextLine();
                if(choice2.equalsIgnoreCase(bagcilar.getName())){
                    selectedHospital = bagcilar;
                }
                else if(choice2.equalsIgnoreCase(capa.getName())){
                    selectedHospital = capa;
                }
                else{
                    scanner.close();
                    throw new IDException("Invalid Hospital");
                }
                System.out.println("Sections available in " + selectedHospital.getName() + ":");
                for (Section section : selectedHospital.getSections()) {
                    System.out.println("- " + section.getName());
                }
                System.out.println("Enter section name from the above list:");
                String sectionChoice = scanner.nextLine();
                for (Section section : selectedHospital.getSections()) {
                    if (section.getName().equalsIgnoreCase(sectionChoice)) {
                        selectedSection = section;
                    }
                }
                if (selectedSection == null) {
                    scanner.close();
                    throw new IDException("Invalid Section.");
                }
                
                System.out.println("Doctors available in the " + selectedSection.getName() + " section:");
                for (Doctor doctor : selectedSection.listDoctors()) {
                    System.out.println("- " + doctor.getName());
                }
                System.out.println("Enter doctor name from the above list:");
                String doctorChoice = scanner.nextLine();
                for (Doctor doctor : selectedSection.listDoctors()) {
                    if (doctor.getName().equalsIgnoreCase(doctorChoice)) {
                        selectedDoctor = doctor;
                    }
                }
                if (selectedDoctor == null) {
                    scanner.close();
                    throw new IDException("Invalid Doctor.");
                }
                System.out.println("Enter your name:");
                String name = scanner.nextLine();
                System.out.println("Enter your National ID:");
                long national_id = scanner.nextLong();
                scanner.nextLine();
                System.out.println("Enter the desired date (YYYY-MM-DD):");
                String dateInput = scanner.nextLine();
                Date desiredDate = java.sql.Date.valueOf(dateInput);

                patient = new Patient(name, national_id);
                crs.addPatient(patient, national_id);

                result = crs.makeRendezvous(national_id, selectedHospital.getId(), selectedSection.getId(), selectedDoctor.getDiploma_id(), desiredDate);

                if (result) {
                    System.out.println("Reservation successful!");
                    System.out.println("Name: " + name);
                    System.out.println("National ID: " + national_id);
                    System.out.println("Doctor: " + selectedDoctor.getName());
                    System.out.println("Date: " + desiredDate);
                    crs.saveTablesToDisk("reservations.txt");
                } else {
                    System.out.println("Reservation failed. Please try again.");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        scanner.close();
    }
}
