class BankAccount (id : Int, name : String, balance : Double) {
    val id = id;
    var name = name;
    private var balance = balance;

    fun getBalance() : Double {
        return balance
    }

    fun deposit(amount : Double) {
        if (amount > 0) { balance += amount }
    }

    fun withdrawal(amount: Double) {
        if (amount <= balance && amount > 0) { balance -= amount }
    }
}