import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;




class Student {
    private int id;
    private String lastName;
    private String firstName;
    private LocalDate dateEntre;
    private List<Group> histoGroupe;

    public Student(int id, String lastName, String firstName, LocalDate dateEntre) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.dateEntre = dateEntre;
        this.histoGroupe = new ArrayList<>();
    }

    public void addGroup(Group group) {
        histoGroupe.add(group);
    }


  

    public List<Group> getGroupHistory() {
        return new ArrayList<>(histoGroupe);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public LocalDate getDateEntre() {
        return dateEntre;
    }

    public void setDateEntre(LocalDate dateEntre) {
        this.dateEntre = dateEntre;
    }

    public List<Group> getHistoGroupe() {
        return histoGroupe;
    }

    public void setHistoGroupe(List<Group> histoGroupe) {
        this.histoGroupe = histoGroupe;
    }
}
