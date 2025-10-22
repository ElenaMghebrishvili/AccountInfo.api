package com.example.accountinfo

class SavingsAccount(
    accountNumber: String,
    ownerName: String
) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Exceeded limit. Max 500 per transaction.")
        } else {
            super.withdraw(amount)
        }
    }
}
