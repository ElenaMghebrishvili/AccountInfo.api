package com.example.accountinfo

class VIPAccount(
    accountNumber: String,
    ownerName: String,
    private val transactionFee: Double = 2.0
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount) {
            println("VIP withdrawal: $amount + fee $transactionFee = $totalAmount")
            super.withdraw(totalAmount)
        } else {
            println("VIP withdrawal failed. Insufficient funds.")
        }
    }
}
