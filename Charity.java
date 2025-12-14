public class Charity {
    private String charityName;
    private double goalAmount;

    public Charity(String charityName, double goalAmount) {
        this.charityName = charityName;
        this.goalAmount = goalAmount;
    }

    public String getCharityName() {
        return charityName;
    }

    public void setCharityName(String charityName) {
        this.charityName = charityName;
    }

    public double getGoalAmount() {
        return goalAmount;
    }

    public void setGoalAmount(double goalAmount) {
        this.goalAmount = goalAmount;
    }

    public void showCharityInfo() {
        System.out.println("Charity: " + charityName);
        System.out.println("Goal: " + goalAmount);
    }
}
