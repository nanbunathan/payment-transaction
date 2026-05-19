import java.util.*;

class AccountManager {
  Map<Integer, Account> accounts = new HashMap<>();
  List<Transaction> transactions = new ArrayList<>();

  void addAccount(Account account) {
    accounts.put(account.accountId, account);
  }

  void addTransaction(Transaction tx) {
    // Assume input transactions always refer to valid accounts for this question.
    transactions.add(tx);
  }

  // Returns the current balance for the given accountId.
  double getBalance(int accountId) {
    double balance = 0.0;
    for (Transaction tx : transactions) {
      if (tx.accountId == accountId) {
        if (tx.type == TransactionType.CREDIT) {
          balance += tx.amount;
        } else {
          balance -= tx.amount;
        }
      }
    }
    return balance;
  }

  // Returns the average transaction amount for each account.
  // Accounts with no transactions are not included in the result.
  Map<Integer, Double> getAverageTransactionAmountByAccount() {
    Map<Integer, Double> totalAmounts = new HashMap<>();
    Map<Integer, Integer> counts = new HashMap<>();
    for (Transaction tx : transactions) {
      totalAmounts.put(tx.accountId, totalAmounts.getOrDefault(tx.accountId, 0.0) + Math.abs(tx.amount));
      counts.put(tx.accountId, counts.getOrDefault(tx.accountId, 0) + 1);
    }
    Map<Integer, Double> averages = new HashMap<>();
    for (int accountId : totalAmounts.keySet()) {
      averages.put(accountId, totalAmounts.get(accountId) / counts.get(accountId));
    }
    return averages;
  }
}
