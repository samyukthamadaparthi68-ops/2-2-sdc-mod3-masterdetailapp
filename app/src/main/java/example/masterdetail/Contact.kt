package example.masterdetail

import java.io.Serializable

data class Contact(
    val name: String,
    val phone: String,
    val address: String
) : Serializable