package com.example.temasestilosdi

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        val jugador = findViewById<Button>(R.id.button1)
        jugador.setOnClickListener { lanzarNewPlayer() }
    }
    private fun lanzarNewPlayer() {
        val i = Intent(this, NewPLayer::class.java)
        startActivity(i)
    }
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_buscar -> {
                Toast.makeText(this, getString(R.string.toast_busqueda), Toast.LENGTH_LONG).show()
                true
            }
            R.id.action_add -> {
                Toast.makeText(this, getString(R.string.toast_add), Toast.LENGTH_LONG).show()
                true
            }
            R.id.action_settings -> {
                Toast.makeText(this, getString(R.string.toast_settings), Toast.LENGTH_LONG).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}

