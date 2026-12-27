<p align="center">
  Read in Persian: <a href="README.fa.md"><b>فارسی</b></a>
</p>

<p align="center">
  <img src="app/src/main/res/drawable/ic_launcher.png" width="300" title="TelegramDialog Logo">
</p>

# TelegramDialog (دیالوگ تلگرام)
### A customizable Android dialog library with a Telegram look

**TelegramDialog** is an Android library that provides a set of configurable, Telegram-style dialogs and an anchored popup action menu for applications written in Java or Kotlin.

---

## App Preview

<p align="center">
  A short recording of the dialogs and the popup menu in the sample application.
</p>

<div align="center">

https://github.com/user-attachments/assets/dc3ebfef-7de6-4abc-8028-ae334300ddab

</div>

---

## Download

The current version (2.3.5) is distributed through JitPack. Add the JitPack repository to `settings.gradle.kts`, then declare the dependency in the build file of the module.

```kotlin
dependencyResolutionManagement {
    repositories {
        maven { url = uri("https://jitpack.io") }
    }
}
```

```kotlin
dependencies {
    implementation("com.github.AmirBahadorAmiri:TelegramDialog:2.3.5")
}
```

---

## Usage

The following examples are written in Kotlin; the same API is available in Java.

### Custom Dialog

`TelegramCustomDialog` accepts any number of input fields and buttons in insertion order. Fields and buttons are indexed from zero.

```kotlin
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
            // Save action
        }
        dialog.dismiss()
    }

    override fun onCanceled() {}
})

dialog.show()
```

Field values can be read or modified before or after the dialog is shown:

```kotlin
val name = dialog.getEditTextValue(0)
dialog.setEditTextValue(0, "New name")
val allValues = dialog.getEditTextValues()
val nameField = dialog.getEditText(0)
```

Colors, hints, input types, drawables and animations for an individual field can be configured with the indexed methods, and colors, ripple and corner radius for an individual button can be configured in the same way. The color and style overloads without an index apply the value to all current and future items.

### Alert Dialog

```kotlin
val alert = TelegramAlertDialog(this)
    .setTitle("Delete message")
    .setMessage("Are you sure you want to delete this message?")
    .setPositiveButtonText("Delete")
    .setPositiveButtonTextColor(TelegramColors.getMainRed())

alert.setOnClickListener(object : OnAlertListener {
    override fun onPositiveButtonClicked() {
        alert.dismiss()
    }

    override fun onCanceled() {}
})

alert.show()
```

### Confirm Dialog

```kotlin
val confirm = TelegramConfirmDialog(this, DialogDirection.LTR)
    .setTitle("Delete message")
    .setMessage("Are you sure you want to delete this message?")
    .setNegativeButtonText("Cancel")
    .setPositiveButtonText("Delete")
    .setPositiveButtonTextColor(TelegramColors.getMainRed())

confirm.setOnClickListener(object : OnConfirmListener {
    override fun onNegativeButtonClicked() {
        confirm.dismiss()
    }

    override fun onPositiveButtonClicked() {
        confirm.dismiss()
    }

    override fun onCanceled() {}
})

confirm.show()
```

### Input Dialog

```kotlin
val input = TelegramInputDialog(this)
    .setTitle("Rename")
    .setMessage("Enter a new name")
    .setEditTextHint("Typing...")
    .setPositiveButtonText("Save")

input.setOnClickListener(object : OnInputListener {
    override fun onPositiveButtonClicked(text: String) {
        input.dismiss()
    }

    override fun onCanceled() {}
})

input.show()
```

### Input Confirm Dialog

```kotlin
val inputConfirm = TelegramInputConfirmDialog(this, DialogDirection.LTR)
    .setTitle("Delete message")
    .setMessage("Type the reason for deleting this message")
    .setEditTextHint("Typing...")
    .setNegativeButtonText("Cancel")
    .setPositiveButtonText("Delete")
    .setPositiveButtonTextColor(TelegramColors.getMainRed())

inputConfirm.setOnClickListener(object : OnInputConfirmListener {
    override fun onNegativeButtonClicked(text: String) {
        inputConfirm.dismiss()
    }

    override fun onPositiveButtonClicked(text: String) {
        inputConfirm.dismiss()
    }

    override fun onCanceled() {}
})

inputConfirm.show()
```

### Progress Dialogs

```kotlin
val loading = TelegramLoadingDialog(this)
    .setProgressbarIndeterminateTint(TelegramColors.getMainBlue())
loading.show()

val progress = TelegramProgressDialog(this)
    .setMax(100)
    .setValue(30)
progress.show()

val percentage = TelegramPercentageProgressDialog(this)
    .setTitle("Downloading...")
    .setStatus("30%")
    .setMax(100)
    .setValue(30)
percentage.show()
```

### Popup Menu

```kotlin
val menu = TelegramPopupMenu(this, findViewById(R.id.myButton))
    .setCardRadius(16)
    .setElevation(2)
    .setWidth(220)
    .addItem(R.drawable.add_to_favorites, "Add to Favorites")
    .addItem(R.drawable.report, "Report")
    .addDivider()
    .addItem(R.drawable.leave_group, "Leave Group")

menu.setOnClickListener(object : OnMenuListener {
    override fun onItemSelected(position: Int, text: String) {
        // Handle selection
    }

    override fun onCanceled() {}
})

findViewById<View>(R.id.myButton).setOnClickListener {
    menu.show()
}
```

---

## License

This project is released under the **Apache License 2.0** license. See the `LICENSE` file for the full terms.
