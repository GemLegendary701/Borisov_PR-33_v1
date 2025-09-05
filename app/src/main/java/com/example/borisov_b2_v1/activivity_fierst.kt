package com.example.borisov_b2_v1
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.appcompat.widget.AppCompatButton
import com.example.borisov_b2_v1.R

class activivity_fierst : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activivity_fierst)
        val buttonReg: AppCompatButton = findViewById(R.id.buttonReg)
        buttonReg.setOnClickListener {
            val intent = Intent(this, activivity_second::class.java)
            startActivity(intent)
        }
    }
}