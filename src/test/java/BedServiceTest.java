package service;

import model.Inpatient;
import model.PatientCategory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BedServiceTest {

    private BedService bedService;

    @BeforeEach
    public void setUp() {
        bedService = new BedService();
    }

    private Inpatient createInpatient(String id) {

        return new Inpatient(
                id,
                "Test",
                "Patient",
                30,
                "Male",
                "Flu",
                PatientCategory.INPATIENT,
                "Ward 1",
                ""
        );
    }

    @Test
    public void testAllocateBed() {

        Inpatient patient =
                createInpatient("P001");

        boolean result =
                bedService.allocateBed(
                        patient,
                        "B01"
                );

        assertTrue(result);

        assertEquals(
                1,
                bedService.getOccupiedBedCount()
        );

        assertEquals(
                19,
                bedService.getAvailableBedCount()
        );

        assertEquals(
                "B01",
                patient.getBedNumber()
        );
    }

    @Test
    public void testReleaseBed() {

        Inpatient patient =
                createInpatient("P002");

        bedService.allocateBed(
                patient,
                "B01"
        );

        boolean result =
                bedService.releaseBed("B01");

        assertTrue(result);

        assertEquals(
                0,
                bedService.getOccupiedBedCount()
        );

        assertEquals(
                20,
                bedService.getAvailableBedCount()
        );

        assertEquals(
                "",
                patient.getBedNumber()
        );
    }

    @Test
    public void testPreventAllocatingOccupiedBed() {

        Inpatient patient1 =
                createInpatient("P003");

        Inpatient patient2 =
                createInpatient("P004");

        bedService.allocateBed(
                patient1,
                "B01"
        );

        assertThrows(
                IllegalStateException.class,
                () -> bedService.allocateBed(
                        patient2,
                        "B01"
                )
        );
    }

    @Test
    public void testPreventAllocationWhenAllBedsOccupied() {

        for (int i = 1; i <= 20; i++) {

            Inpatient patient =
                    createInpatient(
                            "P" + String.format(
                                    "%03d",
                                    i
                            )
                    );

            bedService.allocateBed(
                    patient,
                    String.format(
                            "B%02d",
                            i
                    )
            );
        }

        assertEquals(
                20,
                bedService.getOccupiedBedCount()
        );

        assertEquals(
                0,
                bedService.getAvailableBedCount()
        );

        Inpatient extraPatient =
                createInpatient("P999");

        assertThrows(
                IllegalStateException.class,
                () -> bedService.allocateBed(
                        extraPatient,
                        "B01"
                )
        );
    }
}