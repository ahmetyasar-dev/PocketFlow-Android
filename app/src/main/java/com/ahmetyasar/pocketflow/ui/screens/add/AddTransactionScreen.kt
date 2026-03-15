package com.ahmetyasar.pocketflow.ui.screens.add

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ahmetyasar.pocketflow.data.local.database.DatabaseProvider
import com.ahmetyasar.pocketflow.data.local.entity.TransactionEntity
import com.ahmetyasar.pocketflow.data.repository.TransactionRepository
import com.ahmetyasar.pocketflow.viewmodel.TransactionViewModel
import com.ahmetyasar.pocketflow.viewmodel.TransactionViewModelFactory

@Composable
fun AddTransactionScreen(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val database = DatabaseProvider.getDatabase(context)
    val repository = TransactionRepository(database.transactionDao())
    val factory = TransactionViewModelFactory(repository)
    val viewModel: TransactionViewModel = viewModel(factory = factory)

    val selectedTypeState = remember { mutableStateOf("Expense") }
    val amountState = remember { mutableStateOf("") }
    val titleState = remember { mutableStateOf("") }
    val categoryState = remember { mutableStateOf("") }
    val noteState = remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Add Transaction",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Create a new income or expense record",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Transaction Type",
                    style = MaterialTheme.typography.titleMedium
                )

                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TransactionTypeButton(
                        text = "Income",
                        isSelected = selectedTypeState.value == "Income",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedTypeState.value = "Income"
                        }
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    TransactionTypeButton(
                        text = "Expense",
                        isSelected = selectedTypeState.value == "Expense",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedTypeState.value = "Expense"
                        }
                    )
                }

                OutlinedTextField(
                    value = amountState.value,
                    onValueChange = { amountState.value = it },
                    label = { Text(text = "Amount") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = titleState.value,
                    onValueChange = { titleState.value = it },
                    label = { Text(text = "Title") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = categoryState.value,
                    onValueChange = { categoryState.value = it },
                    label = { Text(text = "Category") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                OutlinedTextField(
                    value = noteState.value,
                    onValueChange = { noteState.value = it },
                    label = { Text(text = "Note") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )

                Button(
                    onClick = {
                        val amountText = amountState.value.trim()
                        val title = titleState.value.trim()
                        val category = categoryState.value.trim()
                        val note = noteState.value.trim()
                        val selectedType = selectedTypeState.value

                        if (amountText.isEmpty() || title.isEmpty() || category.isEmpty()) {
                            Toast.makeText(
                                context,
                                "Please fill in amount, title and category",
                                Toast.LENGTH_SHORT
                            ).show()
                            return@Button
                        }

                        val amount = amountText.toDoubleOrNull()
                        if (amount == null) {
                            Toast.makeText(
                                context,
                                "Please enter a valid amount",
                                Toast.LENGTH_SHORT
                            ).show()
                            return@Button
                        }

                        val transaction = TransactionEntity(
                            title = title,
                            amount = amount,
                            category = category,
                            note = note,
                            type = selectedType,
                            date = System.currentTimeMillis()
                        )

                        viewModel.insertTransaction(transaction)

                        Toast.makeText(
                            context,
                            "$selectedType transaction saved",
                            Toast.LENGTH_SHORT
                        ).show()

                        amountState.value = ""
                        titleState.value = ""
                        categoryState.value = ""
                        noteState.value = ""
                        selectedTypeState.value = "Expense"
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ){
                    Text(text = "Save Transaction")
                }
            }
        }
    }
}

@Composable
fun TransactionTypeButton(
    text: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val selectedColor = if (text == "Income") {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.error
    }

    if (isSelected) {
        Button(
            onClick = onClick,
            modifier = modifier.height(52.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = selectedColor
            )
        ) {
            Text(text = text)
        }
    } else {
        OutlinedButton(
            onClick = onClick,
            modifier = modifier.height(52.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = text,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}