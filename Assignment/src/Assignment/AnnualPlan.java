package Assignment;
import java.util.List;

public class AnnualPlan extends Plan {
    public AnnualPlan(int planId, String name, double monthlyPrice, List<String> features, int trialDays) {
        super(planId, name, monthlyPrice, features, trialDays);
    }
    public double computeAmount() {
        return (monthlyPrice * 12) * 0.90; 
    }
}


