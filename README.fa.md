<p align="center">
  Read in English: <a href="README.md"><b>English</b></a>
</p>

<p align="center">
  <img src="app/src/main/res/drawable/ic_launcher.png" width="300" title="لوگوی دیالوگ تلگرام">
</p>

# دیالوگ تلگرام (TelegramDialog)
### کتابخانهٔ اندرویدی دیالوگ‌های قابل‌تنظیم با ظاهر تلگرام

**دیالوگ تلگرام** یک کتابخانهٔ اندرویدی است که مجموعه‌ای از دیالوگ‌های قابل‌تنظیم با ظاهر تلگرام و یک منوی popup متصل به view را برای برنامه‌های نوشته‌شده با Java یا Kotlin فراهم می‌کند.

---

## App Preview

<p align="center">
  ضبط کوتاهی از دیالوگ‌ها و منوی popup در اپ نمونه.
</p>

<div align="center">

https://github.com/user-attachments/assets/dc3ebfef-7de6-4abc-8028-ae334300ddab

</div>

---

## دانلود

نسخهٔ جاری (۲.۳.۵) از طریق JitPack توزیع می‌شود. ابتدا مخزن JitPack را به `settings.gradle.kts` بیفزایید، سپس وابستگی را در فایل بیلد ماژول اعلام کنید.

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

## نحوه استفاده

مثال‌های زیر به زبان Kotlin نوشته شده‌اند؛ همین API در Java نیز در دسترس است.

### دیالوگ سفارشی

کلاس `TelegramCustomDialog` هر تعداد فیلد ورودی و دکمه را به ترتیب افزودن می‌پذیرد. ایندکس فیلدها و دکمه‌ها از صفر شروع می‌شود.

```kotlin
val dialog = TelegramCustomDialog(this)
    .setTitle("دیالوگ سفارشی")
    .setMessage("فیلدهای زیر را پر کنید")
    .addEditText("نام")
    .addEditText("ایمیل")
    .addButton("لغو")
    .addButton("ذخیره")

dialog.setOnClickListener(object : OnCustomDialogListener {
    override fun onButtonClicked(buttonIndex: Int, buttonText: String, editTextValues: List<String>) {
        if (buttonIndex == 1) {
            // عملیات ذخیره
        }
        dialog.dismiss()
    }

    override fun onCanceled() {}
})

dialog.show()
```

متن فیلدها را می‌توان پیش یا پس از نمایش دیالوگ خواند یا تغییر داد:

```kotlin
val name = dialog.getEditTextValue(0)
dialog.setEditTextValue(0, "نام جدید")
val allValues = dialog.getEditTextValues()
val nameField = dialog.getEditText(0)
```

رنگ، راهنمای متن، نوع ورودی، drawable و انیمیشن هر فیلد با متدهای ایندکس‌دار قابل تنظیم است و رنگ، ripple و شعاع گوشهٔ هر دکمه نیز به همین شکل تنظیم می‌شود. نسخه‌های بدون ایندکسِ متدهای رنگ و استایل، مقدار را روی همهٔ آیتم‌های فعلی و بعدی اعمال می‌کنند.

### دیالوگ هشدار

```kotlin
val alert = TelegramAlertDialog(this)
    .setTitle("حذف پیام")
    .setMessage("آیا از حذف این پیام اطمینان دارید؟")
    .setPositiveButtonText("حذف")
    .setPositiveButtonTextColor(TelegramColors.getMainRed())

alert.setOnClickListener(object : OnAlertListener {
    override fun onPositiveButtonClicked() {
        alert.dismiss()
    }

    override fun onCanceled() {}
})

alert.show()
```

### دیالوگ تأیید

```kotlin
val confirm = TelegramConfirmDialog(this, DialogDirection.RTL)
    .setTitle("حذف پیام")
    .setMessage("آیا از حذف این پیام اطمینان دارید؟")
    .setNegativeButtonText("لغو")
    .setPositiveButtonText("حذف")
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

### دیالوگ ورودی

```kotlin
val input = TelegramInputDialog(this)
    .setTitle("تغییر نام")
    .setMessage("نام جدید را وارد کنید")
    .setEditTextHint("در حال تایپ...")
    .setPositiveButtonText("ذخیره")

input.setOnClickListener(object : OnInputListener {
    override fun onPositiveButtonClicked(text: String) {
        input.dismiss()
    }

    override fun onCanceled() {}
})

input.show()
```

### دیالوگ ورودی و تأیید

```kotlin
val inputConfirm = TelegramInputConfirmDialog(this, DialogDirection.RTL)
    .setTitle("حذف پیام")
    .setMessage("دلیل حذف این پیام را بنویسید")
    .setEditTextHint("بنویسید...")
    .setNegativeButtonText("لغو")
    .setPositiveButtonText("حذف")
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

### دیالوگ‌های پیشرفت

```kotlin
val loading = TelegramLoadingDialog(this)
    .setProgressbarIndeterminateTint(TelegramColors.getMainBlue())
loading.show()

val progress = TelegramProgressDialog(this)
    .setMax(100)
    .setValue(30)
progress.show()

val percentage = TelegramPercentageProgressDialog(this)
    .setTitle("در حال دانلود...")
    .setStatus("۳۰٪")
    .setMax(100)
    .setValue(30)
percentage.show()
```

### منوی Popup

```kotlin
val menu = TelegramPopupMenu(this, findViewById(R.id.myButton))
    .setCardRadius(16)
    .setElevation(2)
    .setWidth(220)
    .addItem(R.drawable.add_to_favorites, "افزودن به علاقه‌مندی‌ها")
    .addItem(R.drawable.report, "گزارش")
    .addDivider()
    .addItem(R.drawable.leave_group, "خروج از گروه")

menu.setOnClickListener(object : OnMenuListener {
    override fun onItemSelected(position: Int, text: String) {
        // پردازش انتخاب
    }

    override fun onCanceled() {}
})

findViewById<View>(R.id.myButton).setOnClickListener {
    menu.show()
}
```

---

## لایسنس

این پروژه تحت لایسنس **Apache License 2.0** منتشر شده است. متن کامل شرایط در فایل `LICENSE` موجود است.
