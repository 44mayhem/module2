package com.example.module2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Учебные данные из образца задания.
data class Contact(val name: String, val patronymic: String, val surname: String, val phone: String, val address: String)
val sampleContacts = listOf(
    Contact("Евгений", "Андреевич", "Лукашин", "+7 495 495 95 95", "г. Москва, 3-я улица Строителей, д. 25, кв. 12"),
    Contact("Василий", "Егорович", "Кузякин", "---", "Ивановская область, дер. Крутово, д. 4"),
    Contact("Людмила", "Прокофьевна", "Калугина", "+7 495 788 78 78", "Москва, Большая Никитская, д. 43, кв. 290")
)

@Composable
fun ContactColumn(contact: Contact, modifier: Modifier = Modifier, centered: Boolean = false) {
    val align = if (centered) TextAlign.Center else TextAlign.Start
    Column(modifier, horizontalAlignment = if (centered) Alignment.CenterHorizontally else Alignment.Start) {
        listOf("Имя: ${contact.name}", "Отчество: ${contact.patronymic}", "Фамилия: ${contact.surname}",
            "Мобильный телефон: ${contact.phone}", "Адрес: ${contact.address}").forEach {
            Text(it, textAlign = align)
        }
    }
}

@Composable
fun ContactsList() {
    Column(Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        sampleContacts.forEach { ContactColumn(it, Modifier.fillMaxWidth().background(Color.LightGray).padding(8.dp), true) }
    }
}

@Composable
fun ContactRow() {
    Row(Modifier.fillMaxWidth().padding(8.dp).background(Color.LightGray).padding(8.dp),
        verticalAlignment = Alignment.CenterVertically) {
        ContactColumn(sampleContacts.first(), Modifier.weight(1f), true)
        Image(painterResource(R.drawable.star), "Избранный контакт", Modifier.padding(start = 8.dp).size(24.dp))
    }
}

@Composable
fun ContactExamples() {
    Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(24.dp)) {
        ContactColumn(sampleContacts.first(), Modifier.padding(8.dp)); ContactsList(); ContactRow()
    }
}

@Preview(name = "Column · контакт", showBackground = true, widthDp = 400, heightDp = 160, apiLevel = 36)
@Composable
fun ContactColumnPreview() = PreviewPage { ContactColumn(sampleContacts.first(), Modifier.padding(8.dp)) }

@Preview(name = "Column · список", showBackground = true, widthDp = 400, heightDp = 560, apiLevel = 36)
@Composable
fun ContactsListPreview() = PreviewPage { ContactsList() }

@Preview(name = "Row · контакт и изображение", showBackground = true, widthDp = 400, heightDp = 190, apiLevel = 36)
@Composable
fun ContactRowPreview() = PreviewPage { ContactRow() }
