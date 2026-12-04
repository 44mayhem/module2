package com.example.module2

import org.junit.Assert.assertEquals
import org.junit.Test

class ModuleLogicTest {
    @Test fun streakUsesInclusiveThreshold() {
        assertEquals(0, nextStreak(1499, 4))
        assertEquals(5, nextStreak(1500, 4))
        assertEquals(5, nextStreak(1750, 4))
    }

    @Test fun cartTotalIsCalculatedFromCurrentProducts() {
        val cart = Cart(initialProducts)
        assertEquals(306, cart.totalSum)
        assertEquals(306, cart.totalSum)
        assertEquals(250, Cart(cart.products.dropLast(1)).totalSum)
        assertEquals(0, Cart(emptyList()).totalSum)
        assertEquals(506, Cart(cart.products + Product(3, "Новый товар", 200)).totalSum)
    }
}
