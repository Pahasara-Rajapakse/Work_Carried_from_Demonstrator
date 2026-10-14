public class Main {
    public static void main(String[] args) {
        CustomerList list = new CustomerList(10);

        // Input data records provided in the question grid
        list.insertLast(new Customer("C001", "Kavindi Silva", "Savings", 150000, 80000, 25));
        list.insertLast(new Customer("C002", "Ruwan Fernando", "Current", 280000, 210000, 40));
        list.insertLast(new Customer("C003", "Thilina Jayasuriya", "Premium", 500000, 250000, 65));
        list.insertLast(new Customer("C004", "Nadeesha Herath", "Savings", 120000, 90000, 20));
        list.insertLast(new Customer("C005", "Dinesh Kumara", "Current", 320000, 200000, 45));
        list.insertLast(new Customer("C006", "Kalani Perera", "Premium", 650000, 300000, 80));
        list.insertLast(new Customer("C007", "Shehan Madushanka", "Savings", 180000, 100000, 35));
        list.insertLast(new Customer("C008", "Hashini Weerasinghe", "Premium", 750000, 400000, 95));
        list.insertLast(new Customer("C009", "Pasan Viraj", "Current", 260000, 190000, 38));
        list.insertLast(new Customer("C010", "Ayesha Gunasekara", "Savings", 220000, 110000, 42));

        // a) Display Initial items
        System.out.println("Initial Customer Records:");
        list.displayCustomers();

        // b) Calculate Account Balance
        list.calculateBalance();

        // c) Calculate Interest Amount
        list.calculateInterest();

        // d) Calculate Reward Score and display updated entries
        list.calculateRewardScore();
        System.out.println("\nCalculated Balances, Interest, and Reward Scores:");
        list.displayUpdatedDetails();

        // e) Quick Sort customer records according to Reward Score
        list.quickSort(0, list.ListSize() - 1);
        System.out.println("\nAfter Quick Sort (by Reward Score):");
        list.displayUpdatedDetails();

        // f) Display details of Premium Category with Balance > Rs. 200,000
        list.premiumCustomers("Premium", 200000);

        // g) Find and display Top 20% VIP Banking Members
        list.displayVIPCustomers();

        // h) Update execution steps reflecting the requested lookup/recalculation design architecture
        int idIndex = list.sequentialSearchID("C004");
        list.ReplaceList(idIndex, 60000);
        list.updateCustomer("C004");
    }
}