public class PolicyHolder {
    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus; // "smoker" or "non-smoker"
    private double height; // inches
    private double weight; // pounds

    public PolicyHolder() {
        firstName = "Unknown";
        lastName = "Unknown";
        age = 0;
        smokingStatus = "non-smoker";
        height = 0.0;
        weight = 0.0;
    }

    public PolicyHolder(String firstName, String lastName, int age,
                        String smokingStatus, double height, double weight) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }

    // getters/setters...

    public boolean isSmoker() {
        return smokingStatus != null && smokingStatus.equalsIgnoreCase("smoker");
    }

    @Override
    public String toString() {
        return "Policyholder First Name: " + firstName + "\n"
             + "Policyholder Last Name: " + lastName + "\n"
             + "Policyholder Age: " + age + "\n"
             + "Policyholder Smoking Status: " + smokingStatus + "\n"
             + "Policyholder Height: " + height + "\n"
             + "Policyholder Weight: " + weight;
    }
}