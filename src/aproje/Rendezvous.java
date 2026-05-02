package aproje;
import java.util.*;
import java.io.*;

public class Rendezvous implements Serializable {
        private final Date dateTime;
    
        public Rendezvous(Date dateTime) {
            this.dateTime = dateTime;
        }
    
        public Date getDateTime() {
            return dateTime;
        }
    }