package service;

import java.util.ArrayList;
import java.util.List;
import model.Bed;
import model.Inpatient;

public class BedService {

    private static final int TOTAL_BEDS = 20;

    private final List<Bed> beds;

    public BedService() {

        beds = new ArrayList<>();

        for (int i = 1; i <= TOTAL_BEDS; i++) {

            beds.add(
                    new Bed(
                            String.format("B%02d", i)
                    )
            );
        }
    }

    public boolean allocateBed(
            Inpatient patient,
            String bedNumber) {

        if (patient == null) {

            throw new IllegalArgumentException(
                    "Patient cannot be null."
            );
        }

        if (patient.getPatientCategory()
                != model.PatientCategory.INPATIENT) {

            throw new IllegalArgumentException(
                    "Only Inpatients may be allocated a bed."
            );
        }

        if (patient.getBedNumber() != null
                && !patient.getBedNumber().isEmpty()) {

            throw new IllegalStateException(
                    "Patient already has a bed."
            );
        }

        Bed bed = findBed(bedNumber);

        if (bed == null) {

            throw new IllegalArgumentException(
                    "Invalid bed number."
            );
        }

        if (bed.isOccupied()) {

            throw new IllegalStateException(
                    "Bed is already occupied."
            );
        }

        if (getAvailableBedCount() == 0) {

            throw new IllegalStateException(
                    "No beds are available."
            );
        }

        bed.assignPatient(patient);

        patient.setWardNumber("Ward 1");
        patient.setBedNumber(
                bed.getBedNumber()
        );

        return true;
    }

    public boolean releaseBed(String bedNumber) {

        Bed bed = findBed(bedNumber);

        if (bed == null || !bed.isOccupied()) {
            return false;
        }

        Inpatient patient = bed.getPatient();

        if (patient != null) {

            patient.setWardNumber("");
            patient.setBedNumber("");
        }

        bed.releaseBed();

        return true;
    }

    private Bed findBed(String bedNumber) {

        for (Bed bed : beds) {

            if (bed.getBedNumber()
                    .equalsIgnoreCase(bedNumber)) {

                return bed;
            }
        }

        return null;
    }

    public int getAvailableBedCount() {

        int count = 0;

        for (Bed bed : beds) {

            if (!bed.isOccupied()) {
                count++;
            }
        }

        return count;
    }

    public int getOccupiedBedCount() {

        int count = 0;

        for (Bed bed : beds) {

            if (bed.isOccupied()) {
                count++;
            }
        }

        return count;
    }

    public boolean areAllBedsOccupied() {

        return getOccupiedBedCount() == TOTAL_BEDS;
    }

    public double getOccupancyPercentage() {

        return (
                (double) getOccupiedBedCount()
                / TOTAL_BEDS
        ) * 100.0;
    }

    public List<Bed> getAllBeds() {
        return beds;
    }

    public void displayWardLayout() {

        System.out.println();
        System.out.println(
                "============== WARD LAYOUT =============="
        );

        for (int i = 0; i < beds.size(); i++) {

            Bed bed = beds.get(i);

            String status =
                    bed.isOccupied()
                    ? "OCCUPIED"
                    : "AVAILABLE";

            System.out.printf(
                    "%-5s %-10s",
                    bed.getBedNumber(),
                    status
            );

            if ((i + 1) % 5 == 0) {
                System.out.println();
            }
        }

        System.out.println(
                "=========================================="
        );
    }

    public void displayAvailableBeds() {

        System.out.println();
        System.out.println("Available Beds:");

        boolean found = false;

        for (Bed bed : beds) {

            if (!bed.isOccupied()) {

                System.out.print(
                        bed.getBedNumber() + " "
                );

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No beds available."
            );

        } else {

            System.out.println();
        }
    }

    public void displayOccupiedBeds() {

        System.out.println();
        System.out.println("Occupied Beds:");

        boolean found = false;

        for (Bed bed : beds) {

            if (bed.isOccupied()) {

                Inpatient patient =
                        bed.getPatient();

                System.out.println(
                        bed.getBedNumber()
                        + " - "
                        + patient.getFirstName()
                        + " "
                        + patient.getLastName()
                        + " ("
                        + patient.getPatientId()
                        + ")"
                );

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No occupied beds."
            );
        }
    }
}