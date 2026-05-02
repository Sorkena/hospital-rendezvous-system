package aproje;
import java.util.*;
import java.io.*;

public class Schedule implements Serializable {
    private final LinkedList<Rendezvous> sessions = new LinkedList<>();
    private final int maxPatientPerDay;

    public Schedule(int maxPatientPerDay) {
        this.maxPatientPerDay = maxPatientPerDay;
    }

    public void addSession(Rendezvous rendezvous){
        sessions.add(rendezvous);
    }

    public boolean addRendezvous(Patient patient, Date desiredDate) {
        long count = sessions.stream().filter(r -> isSameDay(r.getDateTime(), desiredDate)).count();
        if (count >= maxPatientPerDay) {
            return false;
        }

        sessions.add(new Rendezvous(desiredDate));
        return true;
    }

    public boolean isSameDay(Date date1, Date date2) {
        Calendar calender1 = Calendar.getInstance();
        Calendar calender2 = Calendar.getInstance();
        calender1.setTime(date1);
        calender2.setTime(date2);
        return calender1.get(Calendar.YEAR) == calender2.get(Calendar.YEAR) && 
        calender1.get(Calendar.DAY_OF_YEAR) == calender2.get(Calendar.DAY_OF_YEAR);
    }


}