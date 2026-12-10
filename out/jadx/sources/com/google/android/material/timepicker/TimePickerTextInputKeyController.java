package com.google.android.material.timepicker;

import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes4.dex */
class TimePickerTextInputKeyController implements TextView.OnEditorActionListener, View.OnKeyListener {

    /* JADX INFO: renamed from: b */
    private final ChipTextInputComboView f85098b;

    /* JADX INFO: renamed from: c */
    private final ChipTextInputComboView f85099c;

    /* JADX INFO: renamed from: d */
    private final TimeModel f85100d;

    /* JADX INFO: renamed from: f */
    private boolean f85101f = false;

    TimePickerTextInputKeyController(ChipTextInputComboView chipTextInputComboView, ChipTextInputComboView chipTextInputComboView2, TimeModel timeModel) {
        this.f85098b = chipTextInputComboView;
        this.f85099c = chipTextInputComboView2;
        this.f85100d = timeModel;
    }

    /* JADX INFO: renamed from: b */
    private void m78626b(EditText editText) {
        if (editText.getSelectionStart() == 0 && editText.length() == 2) {
            editText.getText().clear();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m78627c(int i3) {
        this.f85099c.setChecked(i3 == 12);
        this.f85098b.setChecked(i3 == 10);
        this.f85100d.f85086h = i3;
    }

    /* JADX INFO: renamed from: d */
    private boolean m78628d(int i3, KeyEvent keyEvent, EditText editText) {
        Editable text = editText.getText();
        if (text == null) {
            return false;
        }
        if (i3 >= 7 && i3 <= 16 && keyEvent.getAction() == 1 && editText.getSelectionStart() == 2 && text.length() == 2) {
            m78627c(12);
            return true;
        }
        m78626b(editText);
        return false;
    }

    /* JADX INFO: renamed from: e */
    private boolean m78629e(int i3, KeyEvent keyEvent, EditText editText) {
        if (i3 == 67 && keyEvent.getAction() == 0 && TextUtils.isEmpty(editText.getText())) {
            m78627c(10);
            return true;
        }
        m78626b(editText);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m78630a() {
        TextInputLayout textInputLayoutM78540e = this.f85098b.m78540e();
        TextInputLayout textInputLayoutM78540e2 = this.f85099c.m78540e();
        EditText editText = textInputLayoutM78540e.getEditText();
        EditText editText2 = textInputLayoutM78540e2.getEditText();
        editText.setImeOptions(268435461);
        editText2.setImeOptions(268435462);
        editText.setOnEditorActionListener(this);
        editText.setOnKeyListener(this);
        editText2.setOnKeyListener(this);
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
        boolean z2 = i3 == 5;
        if (z2) {
            m78627c(12);
        }
        return z2;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i3, KeyEvent keyEvent) {
        if (this.f85101f) {
            return false;
        }
        this.f85101f = true;
        EditText editText = (EditText) view;
        boolean zM78629e = this.f85100d.f85086h == 12 ? m78629e(i3, keyEvent, editText) : m78628d(i3, keyEvent, editText);
        this.f85101f = false;
        return zM78629e;
    }
}
