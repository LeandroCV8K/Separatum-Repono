package com.cow.projeto01

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private lateinit var fabAdd: FloatingActionButton
    private var popupMenuOpen = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Botão de configurações
        findViewById<MaterialButton>(R.id.btnSettings).setOnClickListener {
            // TODO: abrir configurações
        }

        // Botão "+" com menu popup
        fabAdd = findViewById(R.id.fabAdd)
        fabAdd.setOnClickListener { view -> showPopupMenu(view) }
    }

    private fun showPopupMenu(view: View) {
        if (popupMenuOpen) {
            // Se já tem um menu aberto, fecha-o
            finish()
            return
        }

        val popupMenu = android.widget.PopupMenu(this, view)
        popupMenu.menuInflater.inflate(R.menu.popup_menu, popupMenu.menu)

        popupMenu.setOnMenuItemClickListener { menuItem: MenuItem ->
            when (menuItem.itemId) {
                R.id.action_create_folder -> {
                    // TODO: criar pasta
                    Toast.makeText(this, R.string.create_folder, Toast.LENGTH_SHORT).show()
                }
                R.id.action_compress -> {
                    // TODO: compactação
                    Toast.makeText(this, R.string.compress, Toast.LENGTH_SHORT).show()
                }
                R.id.action_open_file -> {
                    // TODO: abrir arquivo
                    Toast.makeText(this, R.string.open_file, Toast.LENGTH_SHORT).show()
                }
            }
            true
        }

        popupMenu.setOnDismissListener {
            popupMenuOpen = false
            // Volta o FAB para o ícone normal
            fabAdd.setImageResource(android.R.drawable.ic_input_add)
        }

        // Rotaciona o FAB para indicar que o menu está aberto
        fabAdd.setImageResource(android.R.drawable.ic_menu_close_clear_cancel)
        popupMenuOpen = true
        popupMenu.show()
    }
}
