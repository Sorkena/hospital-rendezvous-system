package aproje;

import java.io.Serializable;
import java.util.*;

public class Section implements Serializable {
    final int id;
    final String name;
    private LinkedList<Doctor> doctors = new LinkedList<>();

    public Section(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void addDoctor(Doctor doctor) throws DuplicateInfoException {
        if (doctors.stream().anyMatch(d -> d.getDiploma_id() == doctor.getDiploma_id())) {
            throw new DuplicateInfoException("Doctor with this diploma ID already exists.");
        }
        doctors.add(doctor);
    }

    public Doctor getDoctor(int diploma_id) {
        return doctors.stream().filter(d -> d.getDiploma_id() == diploma_id).findFirst().orElse(null);
    }

    public LinkedList<Doctor> listDoctors() {
        return doctors;
    }
}
    

