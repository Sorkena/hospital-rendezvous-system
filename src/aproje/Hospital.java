package aproje;
import java.util.*;
import java.io.*;

public class Hospital implements Serializable {
    final int id;
    private String name;
    private LinkedList<Section> sections = new LinkedList<>();

    public Hospital(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public LinkedList<Section> getSections() {
        return sections;
    }

    public String getName() {
        return name;
    }

    public void addSection(Section section) {
        sections.add(section);
    }

    public Section getSection(int id) {
        return sections.stream().filter(s -> s.id == id).findFirst().orElse(null);
    }

    public Section getSection(String name) {
        return sections.stream().filter(s -> s.name.equals(name)).findFirst().orElse(null);
    }

}
