package com.example.android2

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

// Sealed class для категорій
sealed class Category {
    object Income : Category()
    object Expense : Category()
}

// Data class для транзакції (категорія, сума, дата)
data class Transaction(
    val category: Category,
    val amount: Double,
    val date: String
)

// TransactionManager для управління операціями
class TransactionManager {
    private val transactions = mutableListOf<Transaction>()

    // addTransaction()
    fun addTransaction(transaction: Transaction) {
        transactions.add(transaction)
    }

    // removeTransaction()
    fun removeTransaction(transaction: Transaction) {
        transactions.remove(transaction)
    }

    // calculateBalance() з використанням map та reduce
    fun calculateBalance(): Double {
        if (transactions.isEmpty()) return 0.0
        return transactions
            .map { transaction ->
                when (transaction.category) {
                    is Category.Income -> transaction.amount
                    is Category.Expense -> -transaction.amount
                }
            }
            .reduce { accumulator, amount -> accumulator + amount }
    }

    // Використання groupBy для групування
    fun groupTransactionsByCategory(): Map<Category, List<Transaction>> {
        return transactions.groupBy { it.category }
    }

    // Coroutines для обробки транзакцій у фоновому потоці
    suspend fun processTransactionsInBackground(): String {
        return withContext(Dispatchers.IO) {
            // Імітація довготривалої роботи
            delay(1500)
            val balance = calculateBalance()
            "Фонова обробка завершена. Ваш баланс: $balance"
        }
    }
}
