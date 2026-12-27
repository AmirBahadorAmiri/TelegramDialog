package com.amirbahadoramiri.telegramdialog

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.github.amirbahadoramiri.telegramdialog.TelegramAlertDialog
import com.github.amirbahadoramiri.telegramdialog.TelegramConfirmDialog
import com.github.amirbahadoramiri.telegramdialog.TelegramCustomDialog
import com.github.amirbahadoramiri.telegramdialog.TelegramInputConfirmDialog
import com.github.amirbahadoramiri.telegramdialog.TelegramInputDialog
import com.github.amirbahadoramiri.telegramdialog.TelegramLoadingDialog
import com.github.amirbahadoramiri.telegramdialog.TelegramPercentageProgressDialog
import com.github.amirbahadoramiri.telegramdialog.TelegramPopupMenu
import com.github.amirbahadoramiri.telegramdialog.TelegramProgressDialog
import com.github.amirbahadoramiri.telegramdialog.direction.DialogDirection
import com.github.amirbahadoramiri.telegramdialog.listeners.OnAlertListener
import com.github.amirbahadoramiri.telegramdialog.listeners.OnConfirmListener
import com.github.amirbahadoramiri.telegramdialog.listeners.OnCustomDialogListener
import com.github.amirbahadoramiri.telegramdialog.listeners.OnInputConfirmListener
import com.github.amirbahadoramiri.telegramdialog.listeners.OnInputListener
import com.github.amirbahadoramiri.telegramdialog.listeners.OnMenuListener

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val container = findViewById<LinearLayout>(R.id.container)

        addButton(container, "Alert Dialog") {
            val dialog = TelegramAlertDialog(this)
                .setTitle("Delete message")
                .setMessage("Are you sure you want to delete this message?")
                .setPositiveButtonText("Delete")
            dialog.setOnClickListener(object : OnAlertListener {
                override fun onPositiveButtonClicked() {
                    dialog.dismiss()
                }

                override fun onCanceled() {}
            })
            dialog.show()
        }

        addButton(container, "Alert Dialog (RTL)") {
            val dialog = TelegramAlertDialog(this)
                .setTitle("حذف پیام")
                .setMessage("آیا از حذف این پیام اطمینان دارید؟")
                .setDirection(DialogDirection.RTL)
                .setPositiveButtonText("حذف")
            dialog.setOnClickListener(object : OnAlertListener {
                override fun onPositiveButtonClicked() {
                    dialog.dismiss()
                }

                override fun onCanceled() {}
            })
            dialog.show()
        }

        addButton(container, "Confirm Dialog") {
            val dialog = TelegramConfirmDialog(this, DialogDirection.LTR)
                .setTitle("Delete message")
                .setMessage("Are you sure you want to delete this message?")
                .setNegativeButtonText("Cancel")
                .setPositiveButtonText("Delete")
            dialog.setOnClickListener(object : OnConfirmListener {
                override fun onNegativeButtonClicked() {
                    dialog.dismiss()
                }

                override fun onPositiveButtonClicked() {
                    dialog.dismiss()
                }

                override fun onCanceled() {}
            })
            dialog.show()
        }

        addButton(container, "Confirm Dialog (RTL)") {
            val dialog = TelegramConfirmDialog(this, DialogDirection.RTL)
                .setTitle("حذف پیام")
                .setMessage("آیا از حذف این پیام اطمینان دارید؟")
                .setNegativeButtonText("لغو")
                .setPositiveButtonText("حذف")
            dialog.setOnClickListener(object : OnConfirmListener {
                override fun onNegativeButtonClicked() {
                    dialog.dismiss()
                }

                override fun onPositiveButtonClicked() {
                    dialog.dismiss()
                }

                override fun onCanceled() {}
            })
            dialog.show()
        }

        addButton(container, "Input Dialog") {
            val dialog = TelegramInputDialog(this)
                .setTitle("Rename")
                .setMessage("Enter a new name")
                .setEditTextHint("Typing...")
                .setPositiveButtonText("Save")
            dialog.setOnClickListener(object : OnInputListener {
                override fun onPositiveButtonClicked(text: String) {
                    Toast.makeText(this@MainActivity, text, Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                }

                override fun onCanceled() {}
            })
            dialog.show()
        }

        addButton(container, "Input Confirm Dialog") {
            val dialog = TelegramInputConfirmDialog(this, DialogDirection.LTR)
                .setTitle("Delete message")
                .setMessage("Type the reason for deleting this message")
                .setEditTextHint("Typing...")
                .setNegativeButtonText("Cancel")
                .setPositiveButtonText("Delete")
            dialog.setOnClickListener(object : OnInputConfirmListener {
                override fun onNegativeButtonClicked(text: String) {
                    dialog.dismiss()
                }

                override fun onPositiveButtonClicked(text: String) {
                    Toast.makeText(this@MainActivity, text, Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                }

                override fun onCanceled() {}
            })
            dialog.show()
        }

        addButton(container, "Input Confirm Dialog (RTL)") {
            val dialog = TelegramInputConfirmDialog(this, DialogDirection.RTL)
                .setTitle("حذف پیام")
                .setMessage("دلیل حذف این پیام را بنویسید")
                .setEditTextHint("بنویسید...")
                .setNegativeButtonText("لغو")
                .setPositiveButtonText("حذف")
            dialog.setOnClickListener(object : OnInputConfirmListener {
                override fun onNegativeButtonClicked(text: String) {
                    dialog.dismiss()
                }

                override fun onPositiveButtonClicked(text: String) {
                    Toast.makeText(this@MainActivity, text, Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                }

                override fun onCanceled() {}
            })
            dialog.show()
        }

        addButton(container, "Custom Dialog") {
            val dialog = TelegramCustomDialog(this)
                .setTitle("Custom Dialog")
                .setMessage("Fill in the fields below")
                .addEditText("Name")
                .addEditText("Email")
                .addButton("Cancel")
                .addButton("Save")
            dialog.setOnClickListener(object : OnCustomDialogListener {
                override fun onButtonClicked(buttonIndex: Int, buttonText: String, editTextValues: List<String>) {
                    if (buttonIndex == 1) {
                        Toast.makeText(this@MainActivity, editTextValues.joinToString(", "), Toast.LENGTH_SHORT).show()
                    }
                    dialog.dismiss()
                }

                override fun onCanceled() {}
            })
            dialog.show()
        }

        addButton(container, "Loading Dialog") {
            TelegramLoadingDialog(this).show()
        }

        addButton(container, "Progress Dialog") {
            TelegramProgressDialog(this)
                .setValue(65)
                .show()
        }

        addButton(container, "Percentage Progress Dialog") {
            TelegramPercentageProgressDialog(this)
                .setTitle("Loading...")
                .setStatus("65%")
                .setValue(65)
                .show()
        }

        addButton(container, "Popup Menu") { anchor ->
            val menu = TelegramPopupMenu(this, anchor)
                .addItem(R.drawable.add_to_favorites, "Add to Favorites")
                .addItem(R.drawable.add_to_folder, "Add to Folder")
                .addDivider()
                .addItem(R.drawable.report, "Report")
                .addItem(R.drawable.clear_history, "Clear History")
                .addItem(R.drawable.leave_group, "Leave Group")
            menu.setOnClickListener(object : OnMenuListener {
                override fun onItemSelected(position: Int, text: String) {
                    Toast.makeText(this@MainActivity, "$position: $text", Toast.LENGTH_SHORT).show()
                }

                override fun onCanceled() {}
            })
            menu.show()
        }
    }

    private fun addButton(container: LinearLayout, text: String, onClick: (Button) -> Unit) {
        val button = Button(this).apply { this.text = text }
        button.setOnClickListener { onClick(button) }
        container.addView(button, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        ).apply {
            bottomMargin = (8 * resources.displayMetrics.density).toInt()
        })
    }
}
