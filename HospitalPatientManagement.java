abstract class Patient {
    protected int patientId;
    protected String patientName;
    protected int age;

    Patient(int patientId, String patientName, int age) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
    }

    abstract double calculateBill();

    void displayDetails() {
        System.out.println("Patient ID   : " + patientId);
        System.out.println("Patient Name : " + patientName);
        System.out.println("Age          : " + age);
        System.out.printf("Bill Amount  : Rs. %.2f%n", calculateBill());
    }
}

class InPatient extends Patient {
    private int daysAdmitted;
    private double roomChargePerDay;
    private double treatmentCharge;

    InPatient(int id, String name, int age, int daysAdmitted,
              double roomChargePerDay, double treatmentCharge) {
        super(id, name, age);
        this.daysAdmitted = daysAdmitted;
        this.roomChargePerDay = roomChargePerDay;
        this.treatmentCharge = treatmentCharge;
    }

    @Override
    double calculateBill() {
        return (daysAdmitted * roomChargePerDay) + treatmentCharge;
    }

    @Override
    void displayDetails() {
        System.out.println("\\n--- INPATIENT DETAILS ---");
        super.displayDetails();
        System.out.println("Days Admitted: " + daysAdmitted);
    }
}

class OutPatient extends Patient {
    private double consultationFee;
    private double medicineCharge;

    OutPatient(int id, String name, int age, double consultationFee, double medicineCharge) {
        super(id, name, age);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    @Override
    double calculateBill() {
        return consultationFee + medicineCharge;
    }

    @Override
    void displayDetails() {
        System.out.println("\\n--- OUTPATIENT DETAILS ---");
        super.displayDetails();
    }
}

public class HospitalPatientManagement {
    public static void main(String[] args) {
        Patient inpatient = new InPatient(101, "Kavin", 45, 3, 1500, 4000);
        Patient outpatient = new OutPatient(102, "Meena", 29, 500, 750);

        inpatient.displayDetails();
        outpatient.displayDetails();
    }
}
