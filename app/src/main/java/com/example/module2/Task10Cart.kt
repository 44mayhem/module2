package com.example.module2

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.random.Random

data class Product(val id: Int, val name: String, val price: Int)
data class Cart(val products: List<Product>) {
    val totalSum: Int get() = products.sumOf { it.price }
}
val initialProducts = listOf(Product(0, "Товар #1", 100), Product(1, "Товар #2", 150), Product(2, "Товар #3", 56))

private val CartSaver = listSaver<Cart, Any>(
    save = { cart -> cart.products.flatMap { listOf(it.id, it.name, it.price) } },
    restore = { values -> Cart(values.chunked(3).map { Product(it[0] as Int, it[1] as String, it[2] as Int) }) }
)

@Composable
fun ShoppingCartScreen(initialCart: Cart = Cart(initialProducts), priceProvider: () -> Int = { Random.nextInt(0, 100) }) {
    var cart by rememberSaveable(stateSaver = CartSaver) { mutableStateOf(initialCart) }
    val context = LocalContext.current
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Корзина магазина", style = MaterialTheme.typography.headlineSmall)
        if (cart.products.isEmpty()) Text("Корзина пуста")
        cart.products.forEach { Text("${it.name} — ${it.price} рублей") }
        HorizontalDivider()
        Text("Товаров: ${cart.products.size}")
        Text("Товаров на сумму: ${cart.totalSum} рублей", modifier = Modifier.testTag("cartTotal"))
        AddProductSection {
            val nextId = (cart.products.maxOfOrNull { it.id } ?: -1) + 1
            val updated = Cart(cart.products + Product(nextId, "Товар #${nextId + 1}", priceProvider()))
            cart = updated
            // Побочный эффект вызывается только в обработчике добавления, а не при рекомпозиции.
            if (updated.totalSum > 500) Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
        }
        RemoveProductSection(cart.products.isNotEmpty()) { cart = Cart(cart.products.dropLast(1)) }
    }
}

@Composable
fun AddProductSection(onAdd: () -> Unit) {
    Button(onClick = onAdd) { Text("Добавить товар") }
}

@Composable
fun RemoveProductSection(hasProducts: Boolean, onRemove: () -> Unit) {
    if (hasProducts) OutlinedButton(onClick = onRemove) { Text("Удалить товар") }
}

@Preview(name = "Начальная сумма 306 рублей", showBackground = true, widthDp = 380, heightDp = 440, apiLevel = 36)
@Composable
fun CartPreview() = PreviewPage { ShoppingCartScreen() }

@Preview(name = "Пустая корзина", showBackground = true, widthDp = 380, heightDp = 320, apiLevel = 36)
@Composable
fun EmptyCartPreview() = PreviewPage { ShoppingCartScreen(Cart(emptyList())) }
