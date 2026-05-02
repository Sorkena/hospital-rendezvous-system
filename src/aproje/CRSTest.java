package aproje;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Date;

public class CRSTest {
    private CRS crs;
    private Hospital hospital;
    private Section section;
    private Doctor doctor;
    private Patient patient;
    private Date date;
    private boolean result;

    @Test
    public void testAddPatient() {
        crs = new CRS();
        patient = new Patient("Alper Dogusan", 123456);

        crs.addPatient(patient, patient.getNational_id());

    
        assertEquals(patient, crs.getPatientById(123456));
    }

    @Test
    public void testMakeRendezvous() {
        crs = new CRS();
        hospital = new Hospital(1, "Hacettepe");
        section = new Section(1, "Cardiology");
        doctor = new Doctor("Dr. Guler", 123456, 123, 5);
        patient = new Patient("Mert Kirgin", 9);
        date = java.sql.Date.valueOf("2022-01-10");

        section.addDoctor(doctor);
        hospital.addSection(section);
        crs.addHospital(hospital, hospital.getId());
        crs.addPatient(patient, patient.getNational_id());

        result = crs.makeRendezvous(patient.getNational_id(), hospital.getId(), section.getId(), doctor.getDiploma_id(), date);

        assertTrue(result);
    }
}
