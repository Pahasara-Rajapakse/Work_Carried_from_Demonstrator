public class Customer {
    String Customer_ID;
    String Customer_Name;
    String Account_Type;
    int Monthly_Deposit;
    int Monthly_Withdrawal;
    int Transaction_Count;

    double Account_Balance;
    double Interest_Amount;
    double Reward_Score;

    public Customer(String customer_ID, String customer_Name, String account_Type, int monthly_Deposit, int monthly_Withdrawal, int transaction_Count) {

        Customer_ID = customer_ID;
        Customer_Name = customer_Name;
        Account_Type = account_Type;
        Monthly_Deposit = monthly_Deposit;
        Monthly_Withdrawal = monthly_Withdrawal;
        Transaction_Count = transaction_Count;
    }
}

