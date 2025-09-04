import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public   class Etat  {
    private int id;
    private String label;
    private double montant;
    private LocalDate deadline;
    private Student student;
    private List<Payment> payments;

    public Etat(int id, String label, double montant, LocalDate deadline, Student student) {
        this.id = id;
        this.label = label;
        this.montant = montant;
        this.deadline = deadline;
        this.student = student;
        this.payments = new ArrayList<>();
        
    }
        public int getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public double getMontant() {
        return montant;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public Student getStudent() {
        return student;
    }

    public List<Payment> getPayments() {
        return new ArrayList<>(payments);
    }

    public void AjoutPayment(Payment payment) {
        payments.add(payment);
    }

    public EtatFrais getStatus(Instant currentTime) {
        double totalPaid = 
        payments.stream()
        .mapToDouble(Payment::getAmount)
        .sum();
        
        if (totalPaid == 0) {
            return EtatFrais.NULL;
        }
        
        if (totalPaid > montant) {
            return EtatFrais.OVERPAID;
        }
        
        if (totalPaid == montant) {
            return EtatFrais.PAID;
    
        }
        // on va comparer le temps de payement  et le deadline
        Instant deadlineInstant = deadline.atStartOfDay().atZone(java.time.ZoneId.systemDefault()).toInstant();
        
        if (currentTime.isAfter(deadlineInstant)) {
            return EtatFrais.LATE;
        }
        
        return EtatFrais.IN_PROGRESS;
    }


}
    

