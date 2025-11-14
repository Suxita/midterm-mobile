package ge.tsu.cartapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class MyCartActivity : AppCompatActivity() {
    private lateinit var btnBack: Button
    private lateinit var btnDecrease: Button
    private lateinit var btnIncrease: Button
    private lateinit var tvQuantity: TextView
    private lateinit var tvCartProductName: TextView
    private lateinit var tvCartProductDescription: TextView
    private lateinit var ivCartProductImage: ImageView
    private lateinit var tvOnScreenPrice: TextView
    private lateinit var tvTotalPrice: TextView
    private lateinit var btnPlaceOrder: Button

    private var product: Product? = null
    private var quantity: Int = 1

    private val currencyFormatter = NumberFormat.getCurrencyInstance(Locale("en", "US"))

    companion object {
        const val EXTRA_PRODUCT = "EXTRA_PRODUCT"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)

        initializeViews()
        retrieveProductData()
        setupClickListeners()
    }

    private fun initializeViews() {
        btnBack = findViewById(R.id.btnBack)
        btnDecrease = findViewById(R.id.btnDecrease)
        btnIncrease = findViewById(R.id.btnIncrease)
        tvQuantity = findViewById(R.id.tvQuantity)
        tvCartProductName = findViewById(R.id.tvCartProductName)
        tvCartProductDescription = findViewById(R.id.tvCartProductDescription)
        ivCartProductImage = findViewById(R.id.ivCartProductImage)
        tvOnScreenPrice = findViewById(R.id.tvOnScreenPrice)
        tvTotalPrice = findViewById(R.id.tvTotalPrice)
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder)
    }

    private fun retrieveProductData() {
        product = intent.getSerializableExtra(EXTRA_PRODUCT) as? Product

        if (product == null) {
            Toast.makeText(this, "Error: Product data missing.", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        tvCartProductName.text = product!!.name
        tvCartProductDescription.text = product!!.description

        ivCartProductImage.setImageResource(product!!.imageResId)

        tvOnScreenPrice.text = currencyFormatter.format(product!!.price)

        updatePrices()
    }

    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish()
        }

        btnDecrease.setOnClickListener {
            if (quantity > 1) {
                quantity--
                updatePrices()
            } else {
                Toast.makeText(this, "Minimum quantity is 1", Toast.LENGTH_SHORT).show()
            }
        }

        btnIncrease.setOnClickListener {
            quantity++
            updatePrices()
        }

        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, SuccessActivity::class.java)
            intent.putExtra("TOTAL_AMOUNT", calculateTotal())
            startActivity(intent)
        }
    }

    private fun calculateTotal(): Double {
        return (product?.price ?: 0.0) * quantity
    }

    private fun updatePrices() {
        tvQuantity.text = quantity.toString()
        val total = calculateTotal()
        tvTotalPrice.text = currencyFormatter.format(total)
    }
}
