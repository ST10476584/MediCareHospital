package service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.Patient;

public class PatientService {

    private final List<Patient> patients;

    public PatientService() {
        patients = new ArrayList<>();
    }

    public void registerPatient(Patient patient) {

        if (patient == null) {
            throw new IllegalArgumentException(
                    "Patient cannot be null."
            );
        }

        if (searchPatient(patient.getPatientId()) != null) {
            throw new IllegalArgumentException(
                    "Patient ID already exists."
            );
        }

        patients.add(patient);
    }

    public Patient searchPatient(String patientId) {

        for (Patient patient : patients) {

            if (patient.getPatientId()
                    .equalsIgnoreCase(patientId)) {

                return patient;
            }
        }

        return null;
    }

    public boolean updatePatient(
            String patientId,
            String firstName,
            String lastName,
            int age,
            String gender,
            String medicalCondition) {

        Patient patient = searchPatient(patientId);

        if (patient == null) {
            return false;
        }

        patient.setFirstName(firstName);
        patient.setLastName(lastName);
        patient.setAge(age);
        patient.setGender(gender);
        patient.setMedicalCondition(medicalCondition);

        return true;
    }

    public boolean deletePatient(String patientId) {

        Patient patient = searchPatient(patientId);

        if (patient == null) {
            return false;
        }

        patients.remove(patient);
        return true;
    }

    public List<Patient> getAllPatients() {
        return patients;
    }

    public int getPatientCount() {
        return patients.size();
    }

    public void sortBySurname() {

        patients.sort(
                Comparator.comparing(
                        Patient::getLastName,
                        String.CASE_INSENSITIVE_ORDER
                )
        );
    }

    public void sortByPatientId() {

        patients.sort(
                Comparator.comparing(
                        Patient::getPatientId,
                        String.CASE_INSENSITIVE_ORDER
                )
        );
    }

    public void displayAllPatients() {

        if (patients.isEmpty()) {

            System.out.println(
                    "No patients registered."
            );

            return;
        }

        for (Patient patient : patients) {

            System.out.println("--------------------------------");
            patient.displayDetails();
        }

        System.out.println("--------------------------------");
    }
}