package com.cloudmail.client

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * 首次启动 / 更换服务器时，让用户填写自己部署的 cloud-mail 地址。
 */
class SetupActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_setup)

        val input = findViewById<EditText>(R.id.server_input)
        val confirm = findViewById<Button>(R.id.confirm_button)

        val current = Prefs.getServer(this)
        if (current.isNotEmpty()) {
            input.setText(current)
            input.setSelection(input.text.length)
        }

        confirm.setOnClickListener {
            var url = input.text.toString().trim()
            if (url.isEmpty()) {
                Toast.makeText(this, R.string.setup_empty, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                url = "https://$url"
            }
            val host = try {
                Uri.parse(url).host
            } catch (e: Exception) {
                null
            }
            if (host.isNullOrEmpty() || !host.contains('.')) {
                Toast.makeText(this, R.string.setup_invalid, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Prefs.setServer(this, url)
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
