public class Main {
    public static void main(String[] args) {
        int currentYear = 2026;

        Patient validPt = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(validPt.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n%n", validPt.getBMI());

        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0, "XYZ", "");
        System.out.println(invalidPt.getDetails(currentYear));
        System.out.println();

        Patient partialPt = new Patient(1003, "Jane Smith", 2000, 165.0, 55.0);
        System.out.println(partialPt.getDetails(currentYear));
        System.out.println();

        currentYear = 1026;
        System.out.println(validPt.getDetails(currentYear));
    }
}
