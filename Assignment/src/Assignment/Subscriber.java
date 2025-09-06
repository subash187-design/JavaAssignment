package Assignment;

public class Subscriber {
    private int id;
    private String name;
    private String email;
    private Plan currentPlan;
    private String status;

    public Subscriber(int id, String name, String email, Plan currentPlan) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.currentPlan = currentPlan;
        this.status = "Active";
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Plan getCurrentPlan() { return currentPlan; }
    public String getStatus() { return status; }
    public void setEmail(String email) { this.email = email; }
    public void subscribe(Plan plan) {
        this.currentPlan = plan;
        this.status = "Active";
    }

    public void changePlan(Plan newPlan) {
        this.currentPlan = newPlan;
    }

    public void cancel() { this.status = "Cancelled"; }
    public void suspend() { this.status = "Suspended"; }
    public void activate() { this.status = "Active"; }
    public String toString() {
        return "Subscriber{id=" + id + ", name='" + name + "', email='" + email
                + "', plan=" + (currentPlan == null ? "None" : currentPlan.getName())
                + ", status=" + status + "}";
    }
}


