package ge.tsu.cartapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity

class SuccessActivity : AppCompatActivity() {

    private lateinit var btnDone: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        btnDone = findViewById(R.id.btnDone)

        val totalAmount = intent.getDoubleExtra("TOTAL_AMOUNT", 0.0)

        btnDone.setOnClickListener {
            goToCartStart()
        }

        onBackPressedDispatcher.addCallback(this) {
            goToCartStart()
        }
    }


    private fun goToCartStart() {
        val intent = Intent(this, CartActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}