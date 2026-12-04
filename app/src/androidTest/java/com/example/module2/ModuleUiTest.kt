package com.example.module2

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class WaterTrackerUiTest {
    @get:Rule val rule = createComposeRule()

    private fun start(water: Int = 0, streak: Int = 0) {
        rule.setContent { PreviewPage { WaterTracker(water, streak) } }
    }

    @Test fun addButtonAdds250OnEveryClick() {
        start()
        rule.onNodeWithText("+250 мл").assertIsDisplayed().performClick()
        rule.onNodeWithTag("waterAmount").assertTextEquals("250 мл")
        rule.onNodeWithTag("addWater").performClick()
        rule.onNodeWithTag("waterAmount").assertTextEquals("500 мл")
    }

    @Test fun finishDayClearsWaterAndIncrementsStreakAtExactly1500() {
        start()
        repeat(6) { rule.onNodeWithTag("addWater").performClick() }
        rule.onNodeWithText("Завершить день").assertIsDisplayed().performClick()
        rule.onNodeWithTag("waterAmount").assertTextEquals("0 мл")
        rule.onNodeWithTag("streak").assertTextEquals("Дней подряд с нормой от 1500 мл: 1")
    }

    @Test fun consecutiveSuccessfulDaysIncreaseStreak() {
        start()
        repeat(2) {
            repeat(6) { rule.onNodeWithTag("addWater").performClick() }
            rule.onNodeWithTag("finishDay").performClick()
        }
        rule.onNodeWithTag("streak").assertTextEquals("Дней подряд с нормой от 1500 мл: 2")
    }

    @Test fun insufficientDayResetsStreak() {
        start(1250, 3)
        rule.onNodeWithTag("finishDay").performClick()
        rule.onNodeWithTag("waterAmount").assertTextEquals("0 мл")
        rule.onNodeWithTag("streak").assertTextEquals("Дней подряд с нормой от 1500 мл: 0")
    }

    @Test fun emptyDayResetsStreak() {
        start(0, 2)
        rule.onNodeWithTag("finishDay").performClick()
        rule.onNodeWithTag("streak").assertTextEquals("Дней подряд с нормой от 1500 мл: 0")
    }

    @Test fun waterAndStreakSurviveStateRestoration() {
        val restoration = StateRestorationTester(rule)
        restoration.setContent { PreviewPage { WaterTracker(initialStreak = 2) } }
        rule.onNodeWithTag("addWater").performClick()
        restoration.emulateSavedInstanceStateRestore()
        rule.onNodeWithTag("waterAmount").assertTextEquals("250 мл")
        rule.onNodeWithTag("streak").assertTextEquals("Дней подряд с нормой от 1500 мл: 2")
    }
}

class ShoppingCartUiTest {
    @get:Rule val rule = createComposeRule()

    @Test fun sumFollowsAddAndRemoveWithoutAccumulation() {
        rule.setContent { PreviewPage { ShoppingCartScreen(priceProvider = { 99 }) } }
        rule.onNodeWithTag("cartTotal").assertTextEquals("Товаров на сумму: 306 рублей")
        rule.onNodeWithText("Добавить товар").performClick()
        rule.onNodeWithTag("cartTotal").assertTextEquals("Товаров на сумму: 405 рублей")
        rule.onNodeWithText("Добавить товар").performClick()
        rule.onNodeWithTag("cartTotal").assertTextEquals("Товаров на сумму: 504 рублей")
        rule.onNodeWithText("Удалить товар").performClick()
        rule.onNodeWithTag("cartTotal").assertTextEquals("Товаров на сумму: 405 рублей")
    }

    @Test fun emptyCartHasNoRemoveButton() {
        rule.setContent { PreviewPage { ShoppingCartScreen() } }
        repeat(3) { rule.onNodeWithText("Удалить товар").performClick() }
        rule.onNodeWithText("Корзина пуста").assertIsDisplayed()
        rule.onNodeWithText("Удалить товар").assertDoesNotExist()
        rule.onNodeWithTag("cartTotal").assertTextEquals("Товаров на сумму: 0 рублей")
        rule.onNodeWithText("Добавить товар").performClick()
        rule.onNodeWithText("Удалить товар").assertIsDisplayed()
    }

    @Test fun unrelatedRecompositionDoesNotChangeTotal() {
        val title = mutableStateOf("До рекомпозиции")
        rule.setContent { PreviewPage {
            androidx.compose.foundation.layout.Column {
                androidx.compose.material3.Text(title.value)
                ShoppingCartScreen()
            }
        } }
        rule.runOnIdle { title.value = "После рекомпозиции" }
        rule.onNodeWithText("После рекомпозиции").assertIsDisplayed()
        rule.onNodeWithTag("cartTotal").assertTextEquals("Товаров на сумму: 306 рублей")
    }

    @Test fun cartSurvivesStateRestoration() {
        val restoration = StateRestorationTester(rule)
        restoration.setContent { PreviewPage { ShoppingCartScreen(priceProvider = { 50 }) } }
        rule.onNodeWithText("Добавить товар").performClick()
        restoration.emulateSavedInstanceStateRestore()
        rule.onNodeWithTag("cartTotal").assertTextEquals("Товаров на сумму: 356 рублей")
    }
}
