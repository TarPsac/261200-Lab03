// 680610772 Pongsapak Apichai
public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group (A, B, AB, O)
    private String phoneNumber; // patient's contact phone number

    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;
        this.name = (name != null && !name.isBlank()) ? name : "Unknown";

        if (birthYear <= 2026)              // this year is 2026
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;          // assume that default birthYear is 2000

        if (30 <= height && height <= 300)  // Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160;              // average Thai height

        if (0.5 <= weight && weight <= 500) // Thai weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60;               // average Thai weight

        // Validate blood group (A, B, AB, O with optional +/-)
        if (bloodGroup != null && bloodGroup.matches("(?i)^(A|B|AB|O)[+-]?$"))
            this.bloodGroup = bloodGroup.toUpperCase();
        else
            this.bloodGroup = "Unknown";

        // Validate phone number (non-null and non-blank)
        if (phoneNumber != null && !phoneNumber.isBlank())
            this.phoneNumber = phoneNumber;
        else
            this.phoneNumber = "Unknown";
    }

    // 5-parameter constructor chaining to the full constructor
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    // Default constructor chaining to the full constructor
    public Patient() {
        this(999, "Unknown", 2026, 160, 60, "Unknown", "Unknown");
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public int getBirthYear() { return birthYear; }
    public double getHeight() { return height; }
    public double getWeight() { return weight; }
    public String getBloodGroup() { return bloodGroup; }
    public String getPhoneNumber() { return phoneNumber; }

    public int getAge(int currentYear) {
        if (currentYear > 2000 && currentYear >= birthYear)
            return currentYear - birthYear;
        return -1; // invalid currentYear
    }

    public double getBMI() {    // Calculate BMI = weight (kg) / (height (m))^2
        if (height <= 0 || weight <= 0) {
            return 0.0;
        }
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber + "\n" +
                "Patient BMI: " + getBMI();
    }
}


