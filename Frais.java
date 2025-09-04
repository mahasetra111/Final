import java.time.LocalDate;

class Frais {
    public Frais(int id, double montant, LocalDate deadLine) {
        this.id = id;
        this.montant = montant;
        this.deadLine = deadLine;
    }

    private int  id ;
    private double montant;
    private LocalDate deadLine;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public double getMontant() {
        return montant;
    }
    public void setMontant(double montant) {
        this.montant = montant;
    }
    public LocalDate getDeadLine() {
        return deadLine;
    }
    public void setDeadLine(LocalDate deadLine) {
        this.deadLine = deadLine;
    }
    
}
