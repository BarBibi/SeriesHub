package com.example.serieshub.data.local.provider

import android.content.Context
import android.provider.ContactsContract
import com.example.serieshub.ui.model.Contact
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ContactProvider @Inject constructor(
    @ApplicationContext private val context: Context
) {
    /**
     * Fetches the contacts from the device's database.
     * Runs on the IO dispatcher since it performs database I/O operations.
     */
    suspend fun getContacts(): List<Contact> = withContext(Dispatchers.IO) {
        val contactsList = mutableListOf<Contact>()

        val uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI
        val projection = arrayOf(
            ContactsContract.CommonDataKinds.Phone.CONTACT_ID,
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
            ContactsContract.CommonDataKinds.Phone.NUMBER
        )
        val sortOrder = "${ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME} ASC"

        context.contentResolver.query(uri, projection, null, null, sortOrder)?.use { cursor ->
            val idIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.CONTACT_ID)
            val nameIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME)
            val phoneIndex = cursor.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)

            while (cursor.moveToNext()) {
                val id = cursor.getString(idIndex)
                val name = cursor.getString(nameIndex)
                val phone = cursor.getString(phoneIndex)

                if (!name.isNullOrBlank() && !phone.isNullOrBlank()) {
                    contactsList.add(Contact(id, name, phone))
                }
            }
        }

        // Remove duplicate entries with the exact same phone number
        contactsList.distinctBy { it.phoneNumber.replace("\\s|-".toRegex(), "") }
    }
}