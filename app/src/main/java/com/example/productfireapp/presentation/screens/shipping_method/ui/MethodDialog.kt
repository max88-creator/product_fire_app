package com.example.productfireapp.presentation.screens.shipping_method.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun MethodDialog(
    openDialog: Boolean,
    onDissMiss: () -> Unit,
    onNewAddressClick: () -> Unit,
    onCancelOrderClick: () -> Unit
) {
    if (openDialog) {
        AlertDialog(
            onDismissRequest = {
               onDissMiss()
            },
            title = {
                Column() {
                    Text(
                        text = "You haven't added address yet."
                    )
                    Text(
                        text = "Would you like to add new?"
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                    onNewAddressClick()
                    }
                ) {
                    Text(text = "Add new Address")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        onCancelOrderClick()
                    }
                ) {
                    Text(text = "Cancel order")
                }
            },
            shape = RoundedCornerShape(25.dp),
        )
    }
}