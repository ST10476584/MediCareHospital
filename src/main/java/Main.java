import java.util.Scanner;
import model.Inpatient;
import model.Patient;
import model.PatientCategory;
import service.BedService;
import service.PatientService;

public class Main {

    private static final Scanner scanner =
            new Scanner(System.in);

    private static final PatientService patientService =
            new PatientService();

    private static final BedService bedService =
            new BedService();

    public static void main(String[] args) {

        int choice;

        do {

            displayMenu();

            choice = readInt(
                    "Enter your choice: "
            );

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    searchPatient();
                    break;

                case 3:
                    updatePatient();
                    break;

                case 4:
                    deletePatient();
                    break;

                case 5:
                    displayAllPatients();
                    break;

                case 6:
                    allocateBed();
                    break;

                case 7:
                    releaseBed();
                    break;

                case 8:
                    bedService.displayWardLayout();
                    break;

                case 9:
                    bedService.displayAvailableBeds();
                    break;

                case 10:
                    bedService.displayOccupiedBeds();
                    break;

                case 11:
                    displayReports();
                    break;

                case 12:
                    sortPatients();
                    break;

                case 0:
                    System.out.println(
                            "\nThank you for using "
                            + "MediCare Hospital System."
                    );
                    break;

                default:
                    System.out.println(
                            "Invalid choice. Please try again."
                    );
            }

        } while (choice != 0);
    }

    private static void displayMenu() {

        System.out.println();
        System.out.println(
                "=========================================="
        );
        System.out.println(
                "       MEDICARE HOSPITAL SYSTEM"
        );
        System.out.println(
                "=========================================="
        );
        System.out.println(
                "1. Register Patient"
        );
        System.out.println(
                "2. Search Patient"
        );
        System.out.println(
                "3. Update Patient"
        );
        System.out.println(
                "4. Delete Patient"
        );
        System.out.println(
                "5. Display All Patients"
        );
        System.out.println(
                "6. Allocate Bed"
        );
        System.out.println(
                "7. Release Bed"
        );
        System.out.println(
                "8. Display Ward Layout"
        );
        System.out.println(
                "9. Display Available Beds"
        );
        System.out.println(
                "10. Display Occupied Beds"
        );
        System.out.println(
                "11. Display Reports"
        );
        System.out.println(
                "12. Sort Patients"
        );
        System.out.println(
                "0. Exit"
        );
        System.out.println(
                "=========================================="
        );
    }

    private static void registerPatient() {

        System.out.println();
        System.out.println(
                "========== REGISTER PATIENT =========="
        );

        String patientId =
                readString("Patient ID: ");

        if (patientService.searchPatient(patientId)
                != null) {

            System.out.println(
                    "Patient ID already exists."
            );

            return;
        }

        String firstName =
                readString("First Name: ");

        String lastName =
                readString("Last Name: ");

        int age = readInt("Age: ");

        String gender =
                readString("Gender: ");

        String condition =
                readString("Medical Condition: ");

        PatientCategory category =
                readCategory();

        Patient patient;

        if (category == PatientCategory.INPATIENT) {

            patient = new Inpatient(
                    patientId,
                    firstName,
                    lastName,
                    age,
                    gender,
                    condition,
                    category,
                    "Ward 1",
                    ""
            );

        } else {

            patient = new Patient(
                    patientId,
                    firstName,
                    lastName,
                    age,
                    gender,
                    condition,
                    category
            );
        }

        try {

            patientService.registerPatient(
                    patient
            );

            System.out.println(
                    "Patient registered successfully."
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    private static PatientCategory readCategory() {

        while (true) {

            System.out.println();
            System.out.println("1. Inpatient");
            System.out.println("2. Outpatient");
            System.out.println("3. Emergency");

            int choice =
                    readInt("Select category: ");

            switch (choice) {

                case 1:
                    return PatientCategory.INPATIENT;

                case 2:
                    return PatientCategory.OUTPATIENT;

                case 3:
                    return PatientCategory.EMERGENCY;

                default:
                    System.out.println(
                            "Invalid category."
                    );
            }
        }
    }

    private static void searchPatient() {

        String patientId =
                readString(
                        "Enter Patient ID: "
                );

        Patient patient =
                patientService.searchPatient(
                        patientId
                );

        if (patient == null) {

            System.out.println(
                    "Patient not found."
            );

        } else {

            System.out.println();
            patient.displayDetails();
        }
    }

    private static void updatePatient() {

        String patientId =
                readString(
                        "Enter Patient ID: "
                );

        Patient patient =
                patientService.searchPatient(
                        patientId
                );

        if (patient == null) {

            System.out.println(
                    "Patient not found."
            );

            return;
        }

        String firstName =
                readString(
                        "New First Name: "
                );

        String lastName =
                readString(
                        "New Last Name: "
                );

        int age =
                readInt("New Age: ");

        String gender =
                readString(
                        "New Gender: "
                );

        String condition =
                readString(
                        "New Medical Condition: "
                );

        boolean updated =
                patientService.updatePatient(
                        patientId,
                        firstName,
                        lastName,
                        age,
                        gender,
                        condition
                );

        if (updated) {

            System.out.println(
                    "Patient updated successfully."
            );

        } else {

            System.out.println(
                    "Patient update failed."
            );
        }
    }

    private static void deletePatient() {

        String patientId =
                readString(
                        "Enter Patient ID: "
                );

        boolean deleted =
                patientService.deletePatient(
                        patientId
                );

        if (deleted) {

            System.out.println(
                    "Patient deleted successfully."
            );

        } else {

            System.out.println(
                    "Patient not found."
            );
        }
    }

    private static void displayAllPatients() {

        patientService.displayAllPatients();
    }

    private static void allocateBed() {

        String patientId =
                readString(
                        "Enter inpatient Patient ID: "
                );

        Patient patient =
                patientService.searchPatient(
                        patientId
                );

        if (patient == null) {

            System.out.println(
                    "Patient not found."
            );

            return;
        }

        if (!(patient instanceof Inpatient)) {

            System.out.println(
                    "Only Inpatients may be "
                    + "allocated a bed."
            );

            return;
        }

        Inpatient inpatient =
                (Inpatient) patient;

        String bedNumber =
                readString(
                        "Enter bed number (B01-B20): "
                );

        try {

            bedService.allocateBed(
                    inpatient,
                    bedNumber
            );

            System.out.println(
                    "Bed allocated successfully."
            );

        } catch (IllegalArgumentException
                | IllegalStateException e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }

    private static void releaseBed() {

        String bedNumber =
                readString(
                        "Enter bed number: "
                );

        boolean released =
                bedService.releaseBed(
                        bedNumber
                );

        if (released) {

            System.out.println(
                    "Bed released successfully."
            );

        } else {

            System.out.println(
                    "Bed not found or is already available."
            );
        }
    }

    private static void displayReports() {

        int totalPatients =
                patientService.getPatientCount();

        int occupiedBeds =
                bedService.getOccupiedBedCount();

        int availableBeds =
                bedService.getAvailableBedCount();

        double occupancy =
                bedService.getOccupancyPercentage();

        System.out.println();
        System.out.println(
                "========== WARD REPORT =========="
        );

        System.out.println(
                "Total Registered Patients: "
                + totalPatients
        );

        System.out.println(
                "Total Available Beds: "
                + availableBeds
        );

        System.out.println(
                "Total Occupied Beds: "
                + occupiedBeds
        );

        System.out.printf(
                "Ward Occupancy: %.2f%%%n",
                occupancy
        );

        System.out.println(
                "================================="
        );
    }

    private static void sortPatients() {

        System.out.println();
        System.out.println(
                "1. Sort by Surname"
        );

        System.out.println(
                "2. Sort by Patient ID"
        );

        int choice =
                readInt(
                        "Choose sorting method: "
                );

        if (choice == 1) {

            patientService.sortBySurname();

            System.out.println(
                    "Patients sorted by surname."
            );

        } else if (choice == 2) {

            patientService.sortByPatientId();

            System.out.println(
                    "Patients sorted by Patient ID."
            );

        } else {

            System.out.println(
                    "Invalid choice."
            );
        }
    }

    private static String readString(
            String message) {

        System.out.print(message);

        return scanner.nextLine().trim();
    }

    private static int readInt(
            String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(
                        scanner.nextLine().trim()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }
}