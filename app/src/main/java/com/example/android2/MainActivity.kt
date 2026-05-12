package com.example.android2

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Демонстрація роботи програми "Фінансовий облік"
        val manager = TransactionManager()

        val t1 = Transaction(Category.Income, 15000.0, "2023-10-01")
        val t2 = Transaction(Category.Expense, 500.0, "2023-10-02")
        val t3 = Transaction(Category.Expense, 1200.0, "2023-10-03")

        manager.addTransaction(t1)
        manager.addTransaction(t2)
        manager.addTransaction(t3)

        // Демонстрація removeTransaction
        manager.removeTransaction(t3)

        // Робота у фоновому потоці (Coroutines)
        CoroutineScope(Dispatchers.Main).launch {
            // Отримуємо згруповані дані
            val grouped = manager.groupTransactionsByCategory()
            
            // Отримуємо результат з фонового потоку
            val balanceMsg = manager.processTransactionsInBackground()
            
            // Формуємо єдине повідомлення
            val finalLog = """
                |Результат виконання:
                |Згруповані транзакції: $grouped
                |$balanceMsg
            """.trimMargin()
            
            // Виводимо все одним повідомленням у Logcat
            Log.d("FinanceApp", finalLog)
        }
    }
}