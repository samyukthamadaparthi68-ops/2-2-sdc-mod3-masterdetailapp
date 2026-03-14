package example.masterdetail

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    lateinit var recyclerView: RecyclerView
    lateinit var contactList: List<Contact>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        contactList = listOf(
            Contact("Gowthami","7032030069","Gudimella padu ,Ongole"),
            Contact("Sowjanya","9866586125","Santhapeta ,Ongole"),
            Contact("Naga Jyothi","9182559336","kantamvaripalli, kanigiri"),
            Contact("Tejaswini","9391879252","Sujathanagar,Ongole"),
            Contact("Likitha","7032237353","Gopalnagar, Ongole"),
            Contact("Karishma","7989294568","islampeta, Ongole"),
            Contact("Panyavi","6300206096","Ramnagar, Ongole")
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ContactAdapter(contactList){ contact ->

            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("contact", contact)
            startActivity(intent)

        }
    }
}