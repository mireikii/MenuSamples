package com.example.menusamples

import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.ImageButton
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. POPUP MENU: find the button and show the menu when it is clicked
        val popupButton = findViewById<ImageButton>(R.id.btnPopup)
        popupButton.setOnClickListener { view ->
            showPopupMenu(view)
        }

        val orderButton = findViewById<Button>(R.id.btnOrder)
        orderButton.setOnClickListener {
            showMessage("Order placed!")
        }

        // 2. CONTEXT MENU: find the text and register it.
        // The menu appears when the user touches and holds the text.
        val contextText = findViewById<TextView>(R.id.tvContext)
        registerForContextMenu(contextText)
    }

    // ---------------- OPTIONS MENU (top bar) ----------------

    // Loads options_menu.xml into the top bar
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.options_menu, menu)
        return true
    }

    // Runs when an options menu item is clicked
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.about -> showMessage("About Selected")
            R.id.settings -> showMessage("Settings Selected")
            R.id.exit -> showMessage("Exit Selected")
        }
        return true
    }

    // ---------------- POPUP MENU ----------------

    private fun showPopupMenu(anchorView: View) {
        // Create the popup menu attached to the button
        val popup = PopupMenu(this, anchorView)

        // Load popup_menu.xml into it
        popup.menuInflater.inflate(R.menu.popup_menu, popup.menu)

        // Decide what happens when an item is clicked
        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.popup_new -> showMessage("New Selected")
                R.id.popup_open -> showMessage("Open Selected")
                R.id.popup_share -> showMessage("Share Selected")
            }
            true
        }

        // Show it on the screen
        popup.show()
    }

    // ---------------- CONTEXT MENU ----------------

    // Runs when the user touches and holds the registered view
    override fun onCreateContextMenu(
        menu: ContextMenu,
        view: View,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, view, menuInfo)
        menu.setHeaderTitle("Choose an action")
        menuInflater.inflate(R.menu.context_menu, menu)
    }

    // Runs when a context menu item is clicked
    override fun onContextItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.context_copy -> showMessage("Copy Selected")
            R.id.context_edit -> showMessage("Edit Selected")
            R.id.context_delete -> showMessage("Delete Selected")
        }
        return true
    }

    // ---------------- HELPER ----------------

    // Shows a short pop-up message at the bottom of the screen
    private fun showMessage(text: String) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
    }
    // ----------------Order Button------------------------


}

