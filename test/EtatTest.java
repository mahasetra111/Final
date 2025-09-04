
  // j ai pas fait d importation
public class EtatTest {
    private Etat etat;
    private Student student;
    private LocalDate deadline;
    private Instant currentTime;

    @BeforeEach
    void avant() {
       
        student = new Student(1, "Doe", "John", LocalDate.of(2025, 1, 1));
        deadline = LocalDate.of(2025, 9, 1);
        etat = new Etat(1, "Tuition", 1000.0, deadline, student);
        currentTime = Instant.now();
    }

    @Test
    void testNull() {
        assertEquals(EtatFrais.NULL, etat.getStatus(currentTime));
    }
}

 