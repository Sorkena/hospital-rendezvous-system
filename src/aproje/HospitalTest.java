package aproje;

import org.junit.Test;
import static org.junit.Assert.*;

public class HospitalTest {
    private Hospital hospital;
    private Section section;
    @Test
    public void testAddSection() {
        hospital = new Hospital(11, "Cerrahpasa");
        section = new Section(2, "Cardiology");

        hospital.addSection(section);
        assertTrue(hospital.getSections().contains(section));
    }

}

