import java.util.ArrayList;

public class Demo {
    public static void main(String[] args) {
        ArrayList<Policy> policies = new ArrayList<>();

        // however you create them now — example:
        PolicyHolder h1 = new PolicyHolder("Amy", "Smith", 46, "non-smoker", 65, 140);
        policies.add(new Policy("3456", "State Farm", h1));

        PolicyHolder h2 = new PolicyHolder("Bob", "Jones", 55, "smoker", 70, 210);
        policies.add(new Policy("7890", "Allstate", h2));

        int smokerCount = 0;
        int nonSmokerCount = 0;

        for (Policy p : policies) {
            System.out.println(p);     // Step 6 implicit toString()
            System.out.println();      // blank line

            // Careful: if your getPolicyHolder() returns a copy, still fine
            if (p.getPolicyHolder().isSmoker()) smokerCount++;
            else nonSmokerCount++;
        }

        System.out.println("There were " + Policy.getPolicyCount() + " Policy objects created.");
        System.out.println("The number of policyholders that are smokers is: " + smokerCount);
        System.out.println("The number of policyholders that are non-smokers is: " + nonSmokerCount);
    }
}