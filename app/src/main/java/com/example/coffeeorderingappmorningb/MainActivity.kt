package com.example.coffeeorderingappmorningb

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    var quantity: Int = 1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }

    fun decrement(view: View?) {
        if(quantity == 1) {
            val toast = Toast.makeText(applicationContext,
                "You cannot order less than 1 cup of cofee!",
                Toast.LENGTH_LONG)
            toast.show()
            return
        }

        quantity = quantity - 1
        displayQuantity(quantity)
    }



    fun increment(view: View?) {
        if(quantity == 50) {
            val toast = Toast.makeText(applicationContext,
                "You cannot order more than 50 cup of coffee!",
                Toast.LENGTH_LONG)
            toast.show()
        }
        quantity = quantity + 1
        displayQuantity(quantity)
    }

    fun submitOrder(view: View?) {
        
        val nameField = findViewById<EditText>(R.id.name_field)
        val addressField = findViewById<EditText>(R.id.address_field)
        val name = nameField.getText().toString()
        val address = addressField.getText().toString()
        val whippiedCreamCheckBox = findViewById<CheckBox>(R.id.whipped_cream_checkbox)
        val chocolateCheckBox = findViewById<CheckBox>(R.id.chocolate_checkbox)
        val isWhippedCreamChecked = whippiedCreamCheckBox.isChecked()
        val isChocolateChecked = chocolateCheckBox.isChecked()
        
         var price = calculatePrice(isWhippedCreamChecked, isChocolateChecked)
        
        val orderSummary = createOrderSummary(name, address, isWhippedCreamChecked, isChocolateChecked, price)

        displayOrderSummary(orderSummary)

        val intent = Intent(Intent.ACTION_SENDTO)
        intent.setData(Uri.parse("mailto:"))
        intent.putExtra(Intent.EXTRA_SUBJECT, "Coffee Order for: " + name)
        intent.putExtra(Intent.EXTRA_TEXT, orderSummary)

        startActivity(intent)

    }

    private fun displayOrderSummary(orderSummary: String) {

        val summaryTextView = findViewById<TextView>(R.id.summary_text_view)
        summaryTextView.setText(orderSummary)
    }

    private fun createOrderSummary(
        name: String,
        address: String,
        whippedCreamChecked: Boolean,
        chocolateChecked: Boolean,
        price: Int
    ): String {
        val summary = "Name: " + name + "\n" +
                "Address: " + address + "\n" +
                "Is Whipped Cream Checked! " + whippedCreamChecked + "\n" +
                "Is Chocolate Checked! " + chocolateChecked + "\n" +
                "Total Price = " + price
        return summary
    }

    private fun calculatePrice(whippedCreamChecked: Boolean, chocolateChecked: Boolean): Int {

        var initialPrice = 25
        if(whippedCreamChecked) {
            initialPrice = initialPrice + 2
        }

        if(chocolateChecked) {
            initialPrice = initialPrice + 2
        }

        var finalPrice = initialPrice * quantity
        return finalPrice



    }

    private fun displayQuantity(quantity: Int) {

        val displayQuantityTextView = findViewById<TextView>(R.id.quantity_text_view)
        displayQuantityTextView.setText(quantity.toString())
    }
}