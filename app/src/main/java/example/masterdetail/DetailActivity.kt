package example.masterdetail

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val contact = intent.getSerializableExtra("contact") as Contact

        val name = findViewById<TextView>(R.id.detailName)
        val phone = findViewById<TextView>(R.id.detailPhone)
        val address = findViewById<TextView>(R.id.detailAddress)

        name.text = contact.name
        phone.text = contact.phone
        address.text = contact.address
    }
}