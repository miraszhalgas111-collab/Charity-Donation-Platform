public class Main {
    public static void main(String[] args) {

        Donor donor1 = new Donor("Ali", "ali@mail.com");
        Donor donor2 = new Donor("Amina", "amina@mail.com");

        Donation donation1 = new Donation(5000, "14.12.2025");
        Donation donation2 = new Donation(10000, "15.12.2025");

        Charity charity = new Charity("Save Children", 100000);

        donor1.showDonorInfo();
        donation1.showDonationInfo();
        charity.showCharityInfo();

        System.out.println("-----");

        donor2.showDonorInfo();
        donation2.showDonationInfo();

        if (donation1.getAmount() > donation2.getAmount()) {
            System.out.println("Donation 1 is larger");
        } else {
            System.out.println("Donation 2 is larger");
        }
    }
}