package ge.tsu.cartapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {

    private lateinit var btnAddToCart: Button
    private lateinit var ivProductImage: ImageView
    private lateinit var tvProductName: TextView
    private lateinit var tvProductDescription: TextView

    // Product data
    private val product = Product(
        id = 1,
        name = "Oil",
        description = "Discusses the factors that make a logo successful by analyzing the research, brainstorming, sketching, and stylistic experiments that led to its development",
        price = 120.0,
        imageResId = R.drawable.oil
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        btnAddToCart = findViewById(R.id.btnAddToCart)
        ivProductImage = findViewById(R.id.ivProductImage)
        tvProductName = findViewById(R.id.tvProductName)
        tvProductDescription = findViewById(R.id.tvProductDescription)

        ivProductImage.setImageResource(product.imageResId)
        tvProductName.text = product.name
        tvProductDescription.text = product.description

        btnAddToCart.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra(MyCartActivity.EXTRA_PRODUCT, product)
            startActivity(intent)
            Toast.makeText(this, "Product added to cart!", Toast.LENGTH_SHORT).show()
        }
    }
}