package aproje;

public class Person implements java.io.Serializable {
    private String name;
    final long national_id;
    
    public Person(String name, long national_id){
        this.name=name;
        this.national_id=national_id;
    }
    
    public String getName() {
        return name;
    }

    public long getNational_id() {
        return national_id;
    }


    public String toString() {
        return "Person{name='" + name + '\'' + ", national_id=" + national_id + '}';
    }
}
