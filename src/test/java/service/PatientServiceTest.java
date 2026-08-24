package service;

import model.Patient;
import model.PatientCategory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PatientServiceTest {

    private PatientService patientService;

    @BeforeEach
    public void setUp() {
        patientService = new PatientService();
    }

    private Patient createPatient(
            String id,
            String firstName,
            String lastName) {

        return new Patient(
                id,
                firstName,
                lastName,
                30,
                "Male",
                "Flu",
                PatientCategory.OUTPATIENT
        );
    }

    @Test
    public void testRegisterPatient() {

        Patient patient = createPatient(
                "P001",
                "John",
                "Smith"
        );

        patientService.registerPatient(patient);

        assertEquals(
                1,
                patientService.getPatientCount()
        );

        Patient found =
                patientService.searchPatient("P001");

        assertNotNull(found);
    }

    @Test
    public void testSearchPatient() {

        Patient patient = createPatient(
                "P002",
                "Jane",
                "Brown"
        );

        patientService.registerPatient(patient);

        Patient result =
                patientService.searchPatient("P002");

        assertNotNull(result);

        assertEquals(
                "Jane",
                result.getFirstName()
        );
    }

    @Test
    public void testUpdatePatient() {

        Patient patient = createPatient(
                "P003",
                "Peter",
                "Jones"
        );

        patientService.registerPatient(patient);

        boolean result =
                patientService.updatePatient(
                        "P003",
                        "Michael",
                        "Williams",
                        45,
                        "Male",
                        "Asthma"
                );

        assertTrue(result);

        Patient updated =
                patientService.searchPatient("P003");

        assertEquals(
                "Michael",
                updated.getFirstName()
        );

        assertEquals(
                "Williams",
                updated.getLastName()
        );

        assertEquals(
                45,
                updated.getAge()
        );

        assertEquals(
                "Asthma",
                updated.getMedicalCondition()
        );
    }

    @Test
    public void testDeletePatient() {

        Patient patient = createPatient(
                "P004",
                "David",
                "Adams"
        );

        patientService.registerPatient(patient);

        boolean result =
                patientService.deletePatient("P004");

        assertTrue(result);

        Patient deleted =
                patientService.searchPatient("P004");

        assertNull(deleted);

        assertEquals(
                0,
                patientService.getPatientCount()
        );
    }

    @Test
    public void testPreventDuplicatePatientIds() {

        Patient first = createPatient(
                "P005",
                "John",
                "Smith"
        );

        Patient second = createPatient(
                "P005",
                "Mary",
                "Smith"
        );

        patientService.registerPatient(first);

        assertThrows(
                IllegalArgumentException.class,
                () -> patientService.registerPatient(second)
        );
    }

    @Test
    public void testSortPatientsBySurname() {

        Patient patient1 = createPatient(
                "P010",
                "John",
                "Zulu"
        );

        Patient patient2 = createPatient(
                "P011",
                "Mary",
                "Adams"
        );

        patientService.registerPatient(patient1);
        patientService.registerPatient(patient2);

        patientService.sortBySurname();

        Patient firstPatient =
                patientService
                        .getAllPatients()
                        .get(0);

        assertEquals(
                "Adams",
                firstPatient.getLastName()
        );
    }

    @Test
    public void testSortPatientsByPatientId() {

        Patient patient1 = createPatient(
                "P020",
                "John",
                "Smith"
        );

        Patient patient2 = createPatient(
                "P010",
                "Mary",
                "Brown"
        );

        patientService.registerPatient(patient1);
        patientService.registerPatient(patient2);

        patientService.sortByPatientId();

        Patient firstPatient =
                (Patient) patientService
                        .getAllPatients()
                        .get(0);

        assertEquals(
                "P010",
                firstPatient.getPatientId()
        );
    }
}