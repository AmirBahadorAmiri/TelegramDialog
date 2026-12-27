package com.github.amirbahadoramiri.telegramdialog.listeners;

import java.util.List;

public interface OnCustomDialogListener {
    void onButtonClicked(int buttonIndex, String buttonText, List<String> editTextValues);
    default void onCanceled() {}
}
