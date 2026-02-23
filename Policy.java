public class Policy {
    private String policyNumber;
    private String providerName;

    // Step 4: Policy HAS a PolicyHolder (collaboration)
    private PolicyHolder policyHolder;

    // Step 3: static counter
    private static int policyCount = 0;

    public Policy() {
        policyNumber = "Unknown";
        providerName = "Unknown";
        policyHolder = new PolicyHolder();
        policyCount++;
    }

    public Policy(String policyNumber, String providerName, PolicyHolder holder) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;

        // Step 5: defensive copy (security)
        this.policyHolder = new PolicyHolder(
                holder.getFirstName(),
                holder.getLastName(),
                holder.getAge(),
                holder.getSmokingStatus(),
                holder.getHeight(),
                holder.getWeight()
        );

        policyCount++;
    }

    // getters/setters...

    // Step 5: defensive copy in getter (prevents outside code mutating your internal object)
    public PolicyHolder getPolicyHolder() {
        PolicyHolder h = this.policyHolder;
        return new PolicyHolder(
                h.getFirstName(),
                h.getLastName(),
                h.getAge(),
                h.getSmokingStatus(),
                h.getHeight(),
                h.getWeight()
        );
    }

    // Step 5: defensive copy in setter too
    public void setPolicyHolder(PolicyHolder holder) {
        this.policyHolder = new PolicyHolder(
                holder.getFirstName(),
                holder.getLastName(),
                holder.getAge(),
                holder.getSmokingStatus(),
                holder.getHeight(),
                holder.getWeight()
        );
    }

    public static int getPolicyCount() {
        return policyCount;
    }

    public double calculateBMI() {
        PolicyHolder h = policyHolder;
        if (h.getHeight() <= 0) return 0.0;
        return (h.getWeight() * 703.0) / (h.getHeight() * h.getHeight());
    }

    public double calculatePolicyPrice() {
        double price = 600.0;
        PolicyHolder h = policyHolder;

        if (h.getAge() > 50) price += 75.0;
        if (h.isSmoker()) price += 100.0;

        double bmi = calculateBMI();
        if (bmi > 35) price += (bmi - 35) * 20.0;

        return price;
    }

    @Override
    public String toString() {
        return "Policy Number: " + policyNumber + "\n"
             + "Provider Name: " + providerName + "\n"
             + policyHolder.toString() + "\n"
             + "Policyholder BMI: " + String.format("%.2f", calculateBMI()) + "\n"
             + "Policy Price: $" + String.format("%.2f", calculatePolicyPrice());
    }
}