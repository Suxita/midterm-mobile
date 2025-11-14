package ge.tsu.cartapp

import java.io.Serializable

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val imageResId: Int = R.drawable.oil
) : Serializable