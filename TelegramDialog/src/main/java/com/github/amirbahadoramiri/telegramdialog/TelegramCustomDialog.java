package com.github.amirbahadoramiri.telegramdialog;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;

import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;

import com.github.amirbahadoramiri.telegramdialog.direction.DialogDirection;
import com.github.amirbahadoramiri.telegramdialog.listeners.OnCustomDialogListener;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * A Telegram-style dialog with any number of input fields and buttons.
 * Use {@link #setOnClickListener(OnCustomDialogListener)} for button clicks.
 */
public class TelegramCustomDialog {

    private final Context context;
    private final Dialog builder;

    private final View view;
    private final MaterialCardView cardView;
    private final AppCompatTextView titleView, messageView;
    private final LinearLayoutCompat editTextContainer, buttonGroup;

    private final List<AppCompatEditText> editTexts = new ArrayList<>();
    private final List<MaterialButton> buttons = new ArrayList<>();

    private int editTextColor;
    private int editTextHintColor;
    private int editTextBackgroundColor;
    private int buttonTextColor;
    private int buttonRippleColor;
    private int buttonBackgroundColor;
    private int buttonCornerRadius;
    private OnCustomDialogListener listener;

    @SuppressLint("InflateParams")
    public TelegramCustomDialog(Context context) {
        this.context = context;
        builder = new Dialog(context, R.style.LargeDialogStyle);
        Objects.requireNonNull(builder.getWindow()).setBackgroundDrawableResource(android.R.color.transparent);
        view = LayoutInflater.from(context).inflate(R.layout.telegram_custom_dialog, null);
        builder.setContentView(view);

        cardView = view.findViewById(R.id.cardview);
        titleView = view.findViewById(R.id.title);
        messageView = view.findViewById(R.id.message);
        editTextContainer = view.findViewById(R.id.edit_text_container);
        buttonGroup = view.findViewById(R.id.button_group);

        setTitle("Title");
        setMessage("Message");
        setEditTextColor(TelegramColors.getTextColor(context));
        setEditTextHintColor(TelegramColors.getColor(TelegramColors.MAIN_BLUE_LIGHT));
        setEditTextBackgroundColor(TelegramColors.getMainBlueTint(context));
        setButtonTextColor(TelegramColors.getMainBlue());
        setButtonRippleColor(TelegramColors.getMainBlueTint(context));
        setButtonCornerRadius(16);
        setButtonBackgroundColor(TelegramColors.getDialogBackground(context));
        setCardRadius(16);
        setCardBackgroundColor(TelegramColors.getDialogBackground(context));
        setCancelable(true);
        setDirection(DialogDirection.LTR);
    }

    public TelegramCustomDialog setTitle(String title) {
        titleView.setText(title);
        return this;
    }

    public TelegramCustomDialog setTitleTextColor(int color) {
        titleView.setTextColor(color);
        return this;
    }

    public TelegramCustomDialog setMessage(String message) {
        messageView.setText(message);
        return this;
    }

    public TelegramCustomDialog setMessageTextColor(int color) {
        messageView.setTextColor(color);
        return this;
    }

    public TelegramCustomDialog setJustificationMode(int mode) {
        messageView.setJustificationMode(mode);
        return this;
    }

    public TelegramCustomDialog setCancelable(boolean cancelable) {
        builder.setCancelable(cancelable);
        return this;
    }

    public TelegramCustomDialog setDirection(DialogDirection dialogDirection) {
        if (dialogDirection == DialogDirection.LTR)
            buttonGroup.setGravity(Gravity.RIGHT);
        else
            buttonGroup.setGravity(Gravity.LEFT);
        return this;
    }

    public TelegramCustomDialog setOnClickListener(OnCustomDialogListener listener) {
        this.listener = listener;
        builder.setOnCancelListener(dialogInterface -> {
            if (listener != null) listener.onCanceled();
        });
        return this;
    }

    public TelegramCustomDialog setCardBackgroundColor(int color) {
        cardView.setCardBackgroundColor(color);
        view.findViewById(R.id.content).setBackgroundColor(color);
        return this;
    }

    public TelegramCustomDialog setCardRadius(int cardRadius) {
        cardView.setRadius(dp(cardRadius));
        return this;
    }

    public TelegramCustomDialog addEditText() {
        return addEditText(null);
    }

    public TelegramCustomDialog addEditText(String hint) {
        AppCompatEditText editText = createEditText();
        if (hint != null) editText.setHint(hint);
        editTextContainer.addView(editText);
        editTexts.add(editText);
        return this;
    }

    public TelegramCustomDialog addButton(String text) {
        int index = buttons.size();
        MaterialButton button = createButton(text, index);
        button.setOnClickListener(v -> {
            if (listener != null) {
                listener.onButtonClicked(index, String.valueOf(button.getText()), getEditTextValues());
            }
        });
        buttonGroup.addView(button);
        buttons.add(button);
        return this;
    }

    public AppCompatEditText getEditText(int index) {
        return editTexts.get(index);
    }

    public int getEditTextCount() {
        return editTexts.size();
    }

    public String getEditTextValue(int index) {
        return Objects.requireNonNull(editTexts.get(index).getText()).toString();
    }

    public List<String> getEditTextValues() {
        List<String> values = new ArrayList<>(editTexts.size());
        for (AppCompatEditText editText : editTexts) {
            values.add(Objects.requireNonNull(editText.getText()).toString());
        }
        return values;
    }

    public TelegramCustomDialog setEditTextValue(int index, String text) {
        editTexts.get(index).setText(text);
        return this;
    }

    public TelegramCustomDialog setEditTextHint(int index, String hint) {
        editTexts.get(index).setHint(hint);
        return this;
    }

    public TelegramCustomDialog setInputType(int index, int inputType) {
        editTexts.get(index).setInputType(inputType);
        return this;
    }

    public TelegramCustomDialog startEditTextAnimation(int index, Animation animation) {
        editTexts.get(index).startAnimation(animation);
        return this;
    }

    public TelegramCustomDialog setEditTextDrawable(int index, int drawableID, int tintColor) {
        Drawable drawable = ContextCompat.getDrawable(context, drawableID);
        if (drawable != null) {
            drawable = drawable.mutate();
            DrawableCompat.setTint(drawable, tintColor);
            editTexts.get(index).setCompoundDrawablesWithIntrinsicBounds(drawable, null, null, null);
        }
        return this;
    }

    public TelegramCustomDialog setEditTextColor(int color) {
        editTextColor = color;
        for (AppCompatEditText editText : editTexts) editText.setTextColor(color);
        return this;
    }

    public TelegramCustomDialog setEditTextColor(int index, int color) {
        editTexts.get(index).setTextColor(color);
        return this;
    }

    public TelegramCustomDialog setEditTextHintColor(int color) {
        editTextHintColor = color;
        for (AppCompatEditText editText : editTexts) editText.setHintTextColor(color);
        return this;
    }

    public TelegramCustomDialog setEditTextHintColor(int index, int color) {
        editTexts.get(index).setHintTextColor(color);
        return this;
    }

    public TelegramCustomDialog setEditTextBackgroundColor(int color) {
        editTextBackgroundColor = color;
        ColorStateList colorStateList = ColorStateList.valueOf(color);
        for (AppCompatEditText editText : editTexts) ViewCompat.setBackgroundTintList(editText, colorStateList);
        return this;
    }

    public TelegramCustomDialog setEditTextBackgroundColor(int index, int color) {
        ViewCompat.setBackgroundTintList(editTexts.get(index), ColorStateList.valueOf(color));
        return this;
    }

    public int getButtonCount() {
        return buttons.size();
    }

    public TelegramCustomDialog setButtonText(int index, String text) {
        buttons.get(index).setText(text);
        return this;
    }

    public TelegramCustomDialog setButtonTextColor(int color) {
        buttonTextColor = color;
        for (MaterialButton button : buttons) button.setTextColor(color);
        return this;
    }

    public TelegramCustomDialog setButtonTextColor(int index, int color) {
        buttons.get(index).setTextColor(color);
        return this;
    }

    public TelegramCustomDialog setButtonRippleColor(int color) {
        buttonRippleColor = color;
        ColorStateList colorStateList = ColorStateList.valueOf(color);
        for (MaterialButton button : buttons) button.setRippleColor(colorStateList);
        return this;
    }

    public TelegramCustomDialog setButtonRippleColor(int index, int color) {
        buttons.get(index).setRippleColor(ColorStateList.valueOf(color));
        return this;
    }

    public TelegramCustomDialog setButtonCornerRadius(int radius) {
        buttonCornerRadius = radius;
        int cornerRadius = dp(radius);
        for (MaterialButton button : buttons) button.setCornerRadius(cornerRadius);
        return this;
    }

    public TelegramCustomDialog setButtonCornerRadius(int index, int radius) {
        buttons.get(index).setCornerRadius(dp(radius));
        return this;
    }

    public TelegramCustomDialog setButtonBackgroundColor(int color) {
        buttonBackgroundColor = color;
        ColorStateList colorStateList = ColorStateList.valueOf(color);
        for (MaterialButton button : buttons) button.setBackgroundTintList(colorStateList);
        return this;
    }

    public TelegramCustomDialog setButtonBackgroundColor(int index, int color) {
        buttons.get(index).setBackgroundTintList(ColorStateList.valueOf(color));
        return this;
    }

    private AppCompatEditText createEditText() {
        AppCompatEditText editText = new AppCompatEditText(context);
        LinearLayoutCompat.LayoutParams params = new LinearLayoutCompat.LayoutParams(
                LinearLayoutCompat.LayoutParams.MATCH_PARENT, dp(50));
        params.setMargins(dp(16), dp(16), dp(16), 0);
        editText.setLayoutParams(params);
        editText.setBackgroundResource(R.drawable.shape_radius_16);
        editText.setMaxLines(1);
        editText.setPadding(dp(16), 0, dp(16), 0);
        editText.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        editText.setCompoundDrawablePadding(dp(8));
        editText.setTextColor(editTextColor);
        editText.setHintTextColor(editTextHintColor);
        ViewCompat.setBackgroundTintList(editText, ColorStateList.valueOf(editTextBackgroundColor));
        return editText;
    }

    private MaterialButton createButton(String text, int index) {
        MaterialButton button = new MaterialButton(context);
        LinearLayoutCompat.LayoutParams params = new LinearLayoutCompat.LayoutParams(
                LinearLayoutCompat.LayoutParams.WRAP_CONTENT, dp(50));
        if (index > 0) params.leftMargin = dp(8);
        button.setLayoutParams(params);
        button.setMinWidth(dp(40));
        button.setText(text);
        button.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        button.setTypeface(null, Typeface.BOLD);
        button.setCornerRadius(dp(buttonCornerRadius));
        button.setTextColor(buttonTextColor);
        button.setRippleColor(ColorStateList.valueOf(buttonRippleColor));
        button.setBackgroundTintList(ColorStateList.valueOf(buttonBackgroundColor));
        return button;
    }

    private int dp(int value) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, value,
                context.getResources().getDisplayMetrics());
    }

    public void show() {
        builder.show();
    }

    public void dismiss() {
        builder.dismiss();
    }

}
