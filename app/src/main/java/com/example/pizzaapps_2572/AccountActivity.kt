package com.example.pizzaapps_2572

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AccountActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_account)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // set Data
        val txtNama = findViewById<EditText>(R.id.editUsername)
        val txtEmail = findViewById<EditText>(R.id.editEmail)
        val txtPassword = findViewById<EditText>(R.id.editPassword)
        val txtLevel = findViewById<EditText>(R.id.editLevel)

        txtNama.setText(LoginActivity.name)
        txtEmail.setText(LoginActivity.email)
        txtPassword.setText(LoginActivity.password)
        txtLevel.setText(LoginActivity.level)

        val dial = findViewById<CardView>(R.id.cardCall)
        dial.setOnClickListener {
            val waUri = Uri.parse(
                "https://wa.me/6282142095190?text=Assalamualaikum%20Warahmatullahi%20Wabarakatuh%0A%0A%22Silahkan%20kirim%20pesan%20ini%20untuk%20mendapat%20balasan%22"
            )
            val waIntent = Intent(Intent.ACTION_VIEW, waUri)   // ← ACTION_VIEW, bukan ACTION_DIAL
            startActivity(waIntent)
        }

        val website = findViewById<CardView>(R.id.globeIcon)
        website.setOnClickListener {
            val websiteIntent = Uri.parse("https://home.amikom.ac.id").let { website ->
                Intent(Intent.ACTION_VIEW, website)
            }
            startActivity(websiteIntent)
        }

        val maps = findViewById<CardView>(R.id.locationIcon)
        maps.setOnClickListener {
            val mapsIntent = Uri.parse("geo:0,0?q=Universitas+Amikom+Yogyakarta").let { maps ->
                Intent(Intent.ACTION_VIEW, maps)
            }
            mapsIntent.setPackage("com.google.android.apps.maps")
            startActivity(mapsIntent)
        }
    }
}


//        val dial = findViewById<CardView>(R.id.cardCall)
//        dial.setOnClickListener {
//            val dialIntent = Uri.parse("tel:6282142095190").let{
//                number -> Intent(Intent.ACTION_DIAL, number)
//            }
//            startActivity(dialIntent)
//        }


//        val dial = findViewById<CardView>(R.id.cardCall)
//        dial.setOnClickListener {
//            openWhatsApp(
//                phoneE164 = "6282142095190",   // format internasional (tanpa 0 depan)
//                message = "Assalamualaikum"     // pesan awal
//            )
//        }
//    }

//    private fun openWhatsApp(phoneE164: String, message: String) {
//        val encoded = Uri.encode(message)
//        val uri = Uri.parse("https://wa.me/$phoneE164?text=$encoded")
//
//        // Coba buka WhatsApp reguler
//        try {
//            val wa = Intent(Intent.ACTION_VIEW, uri).apply { `package` = "com.whatsapp" }
//            startActivity(wa)
//            return
//        } catch (_: ActivityNotFoundException) { /* lanjut ke WA Business */ }
//
//        // Coba buka WhatsApp Business
//        try {
//            val waBusiness = Intent(Intent.ACTION_VIEW, uri).apply { `package` = "com.whatsapp.w4b" }
//            startActivity(waBusiness)
//            return
//        } catch (_: ActivityNotFoundException) { /* lanjut ke browser */ }
//
//        // Fallback: buka via browser (akan redirect ke WA jika terpasang)
//        startActivity(Intent(Intent.ACTION_VIEW, uri))
//    }
//}

