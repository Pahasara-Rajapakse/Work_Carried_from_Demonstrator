public class CustomerList {
    private int maxSize;
    private Customer customers[];
    private int position;

    public CustomerList(int size) {
        maxSize = size;
        customers = new Customer[maxSize];
        position = -1;
    }

    boolean IsListFull() {
        return (position == maxSize - 1);
    }

    boolean IsListEmpty() {
        return (position == -1);
    }

    int ListSize() {
        return position + 1;
    }

    // Insert Last
    void insertLast(Customer data) {
        if (IsListFull()) {
            System.out.println("List Full");
        } else {
            customers[++position] = data;
        }
    }

    // Replace List (Updates the array at the given index position)
    void ReplaceList(int p, int monthlyWithdrawal) {
        if (IsListEmpty())
            System.out.println("Attempt to replace an entry of an empty list");
        else if (p < 0 || p >= ListSize())
            System.out.println("attempt to replace an entry at a position not in the list");
        else
            customers[p].Monthly_Withdrawal = monthlyWithdrawal;
    }

    // a) Display Initial Details
    void displayCustomers() {
        System.out.println("---------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-15s %-20s %-15s %-18s %-20s %-15s%n",
                "Customer ID", "Customer Name", "Account Type", "Monthly Deposit", "Monthly Withdraw", "Txn Count");
        System.out.println("---------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i <= position; i++) {
            System.out.printf("%-15s %-20s %-15s, %-18d, %-20d %-15d%n",
                    customers[i].Customer_ID,
                    customers[i].Customer_Name,
                    customers[i].Account_Type,
                    customers[i].Monthly_Deposit,
                    customers[i].Monthly_Withdrawal,
                    customers[i].Transaction_Count);
        }
    }

    // b) Calculate Balance
    void calculateBalance() {
        for (int i = 0; i <= position; i++) {
            customers[i].Account_Balance = customers[i].Monthly_Deposit - customers[i].Monthly_Withdrawal;
        }
    }

    // c) Calculate Interest
    void calculateInterest() {
        for (int i = 0; i <= position; i++) {
            double rate = 0;
            if (customers[i].Account_Type.equalsIgnoreCase("Savings"))
                rate = 0.05;
            else if (customers[i].Account_Type.equalsIgnoreCase("Current"))
                rate = 0.02;
            else if (customers[i].Account_Type.equalsIgnoreCase("Premium"))
                rate = 0.08;

            customers[i].Interest_Amount = customers[i].Account_Balance * rate;
        }
    }

    // d) Calculate Reward Score
    void calculateRewardScore() {
        for (int i = 0; i <= position; i++) {
            customers[i].Reward_Score = (customers[i].Transaction_Count * 10)
                    + (customers[i].Interest_Amount / 1000);
        }
    }

    // Display Updated Details (Balance, Interest, Reward Score)
    void displayUpdatedDetails() {
        System.out.println("---------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-15s %-20s %-15s%n",
                "Balance", "Interest", "Reward Score");
        System.out.println("---------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i <= position; i++) {
            System.out.printf("%-15.2f %-20.2f %-15.2f%n",
                    customers[i].Account_Balance,
                    customers[i].Interest_Amount,
                    customers[i].Reward_Score);
        }
    }

    // e) Quick Sort by Reward Score
    void quickSort(int low, int high) {
        if (low < high) {
            int pi = partition(low, high);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    int partition(int low, int high) {
        double pivot = customers[high].Reward_Score;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (customers[j].Reward_Score < pivot) {
                i++;
                Customer temp = customers[i];
                customers[i] = customers[j];
                customers[j] = temp;
            }
        }
        Customer temp = customers[i + 1];
        customers[i + 1] = customers[high];
        customers[high] = temp;

        return i + 1;
    }

    // f) Sequential Search for Premium Customers (Matches 1st format blueprint logic)
    int sequentialSearch(String type, double balanceLimit) {
        System.out.println("\nPremium Customers meeting conditions:");
        System.out.println("---------------------------------------------------------------------------------------------------------------");

        for (int i = 0; i <= position; i++) {
            if (customers[i].Account_Type.equalsIgnoreCase(type) && customers[i].Account_Balance > balanceLimit) {
                return i;
            }
        }
        return -1;
    }

    void premiumCustomers(String type, double balanceLimit) {
        int index = sequentialSearch(type, balanceLimit);

        if (index == -1) {
            System.out.println("No entry found with the above details ----- Account Type: " + type + " Balance Limit: " + balanceLimit);
            return;
        }

        int i = index;

        // Trace to the first match sequence
        while (i >= 0 && customers[i].Account_Type.equalsIgnoreCase(type) && customers[i].Account_Balance > balanceLimit) {
            i--;
        }
        i++;

        // Print matching sequential entries
        while (i <= position && customers[i].Account_Type.equalsIgnoreCase(type) && customers[i].Account_Balance > balanceLimit) {
            System.out.printf("%-15s %-20s %-15.2f%n",
                    customers[i].Customer_ID,
                    customers[i].Customer_Name,
                    customers[i].Account_Balance);
            i++;
        }
    }

    // g) Top 20% VIP Customers
    void displayVIPCustomers() {
        quickSort(0, position);
        int vip = (ListSize() * 20) / 100;

        System.out.println("\nVIP Customers (Top 20%):");
        System.out.println("---------------------------------------------------------------------------------------------------------------");
        for (int i = position; i > position - vip; i--) {
            System.out.printf("%-15s %-20s %-15.2f%n",
                    customers[i].Customer_ID,
                    customers[i].Customer_Name,
                    customers[i].Reward_Score);
        }
    }

    // h) Update Steps Sequential ID Lookup
    int sequentialSearchID(String id) {
        for (int i = 0; i <= position; i++) {
            if (customers[i].Customer_ID.equals(id)) {
                return i;
            }
        }
        return -1;
    }

    void updateCustomer(String id) {
        for (int i = 0; i <= position; i++) {
            if (customers[i].Customer_ID.equals(id)) {

                // Recalculate Balance
                customers[i].Account_Balance = customers[i].Monthly_Deposit - customers[i].Monthly_Withdrawal;

                // Recalculate Interest Rate
                double rate = 0;
                if (customers[i].Account_Type.equalsIgnoreCase("Savings"))
                    rate = 0.05;
                else if (customers[i].Account_Type.equalsIgnoreCase("Current"))
                    rate = 0.02;
                else
                    rate = 0.08;

                customers[i].Interest_Amount = customers[i].Account_Balance * rate;

                // Recalculate Reward Score
                customers[i].Reward_Score = (customers[i].Transaction_Count * 10) + (customers[i].Interest_Amount / 1000);

                System.out.println("\nUpdated Customer Record:");
                System.out.printf("%-15s %-20s Balance: %-15.2f, Interest: %-18.2f, Reward Score: %-20.2f%n",
                        customers[i].Customer_ID,
                        customers[i].Customer_Name,
                        customers[i].Account_Balance,
                        customers[i].Interest_Amount,
                        customers[i].Reward_Score);
                return;
            }
        }
        System.out.println("Customer Not Found.");
    }
}