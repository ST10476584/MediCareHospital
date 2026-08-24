package model;

public class Bed {

    private String bedNumber;
    private boolean occupied;
    private Inpatient patient;

    public Bed(String bedNumber) {

        this.bedNumber = bedNumber;
        this.occupied = false;
        this.patient = null;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public Inpatient getPatient() {
        return patient;
    }

    public void assignPatient(Inpatient patient) {

        this.patient = patient;
        this.occupied = true;
    }

    public void releaseBed() {

        this.patient = null;
        this.occupied = false;
    }
}