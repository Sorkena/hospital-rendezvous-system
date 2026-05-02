package aproje;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Date;

public class ScheduleTest {
    private Patient patient1 = new Patient("patient1", 1);
    private Patient patient2 = new Patient("patient2", 2);
    private Patient patient3 = new Patient("patient3", 3);
    private Schedule schedule;
    private Date date;
    private boolean result;

    @Test
    public void testAddRendezvous() {
        schedule = new Schedule(5);
        date = java.sql.Date.valueOf("2025-01-13");
        result = schedule.addRendezvous(patient1, date);
        assertTrue(result);
    
    }

    @Test
    public void testRendezvousLimit() {
        schedule = new Schedule(2); 
        date = java.sql.Date.valueOf("2025-01-13");
        assertTrue(schedule.addRendezvous(patient1, date));
        assertTrue(schedule.addRendezvous(patient2, date));
        assertFalse(schedule.addRendezvous(patient3, date));
    }
}

