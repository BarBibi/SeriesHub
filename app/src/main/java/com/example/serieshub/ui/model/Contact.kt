package com.example.serieshub.ui.model

/**
 * Data class representing a phone contact.
 *
 * Used in the recommendation flow to display potential recipients for a show recommendation.
 *
 * @property id Unique identifier for the contact.
 * @property name Display name of the contact.
 * @property phoneNumber Primary phone number associated with the contact.
 */
data class Contact(
    val id: String,
    val name: String,
    val phoneNumber: String
)