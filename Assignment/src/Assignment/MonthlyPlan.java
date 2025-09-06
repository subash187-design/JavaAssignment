package Assignment;
import java.util.List;

public class MonthlyPlan extends Plan {
    public MonthlyPlan(int planId, String name, double monthlyPrice, List<String> features, int trialDays) {
        super(planId, name, monthlyPrice, features, trialDays);
    }

    @Override
    public double computeAmount() {
        return monthlyPrice; 
    }
}

