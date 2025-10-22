package com.example.accountinfo

open class Account(
    val accountNumber: String,
    var ownerName: String
) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposit successful. Current balance: $balance")
        } else {
            println("Invalid deposit amount.")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrawal successful. Remaining balance: $balance")
        } else {
            println("Withdrawal failed. Not enough balance.")
        }
    }

    fun printInfo() {
        println("Account: $accountNumber , Owner: $ownerName , Balance: $balance")
    }
}
