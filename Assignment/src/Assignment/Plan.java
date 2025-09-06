package Assignment;
import java.util.List;

public class Plan {
    protected int planId;
    protected String name;
    protected double monthlyPrice;
    protected List<String> features;
    protected int trialDays;

    public Plan(int planId, String name, double monthlyPrice, List<String> features, int trialDays) {
        this.planId = planId;
        this.name = name;
        this.monthlyPrice = monthlyPrice;
        this.features = features;
        this.trialDays = trialDays;
    }
    public int getPlanId() { return planId; }
    public String getName() { return name; }
    public double getMonthlyPrice() { return monthlyPrice; }
    public List<String> getFeatures() { return features; }
    public int getTrialDays() { return trialDays; }
    public void setMonthlyPrice(double monthlyPrice) { this.monthlyPrice = monthlyPrice; }
    public void setFeatures(List<String> features) { this.features = features; }
    public double computeAmount() {
        return monthlyPrice;
    }
    public String toString() {
        return name + " (₹" + monthlyPrice + "/mo, trial " + trialDays + " days)";
    }
}
