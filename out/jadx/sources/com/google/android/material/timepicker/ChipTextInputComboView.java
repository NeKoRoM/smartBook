package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: b */
    private final Chip f85006b;

    /* JADX INFO: renamed from: c */
    private final TextInputLayout f85007c;

    /* JADX INFO: renamed from: d */
    private final EditText f85008d;

    /* JADX INFO: renamed from: f */
    private TextWatcher f85009f;

    /* JADX INFO: renamed from: g */
    private TextView f85010g;

    private class TextFormatter extends TextWatcherAdapter {
        private TextFormatter() {
        }

        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f85006b.setText(ChipTextInputComboView.this.m78537d("00"));
                return;
            }
            String strM78537d = ChipTextInputComboView.this.m78537d(editable);
            Chip chip = ChipTextInputComboView.this.f85006b;
            if (TextUtils.isEmpty(strM78537d)) {
                strM78537d = ChipTextInputComboView.this.m78537d("00");
            }
            chip.setText(strM78537d);
        }
    }

    public ChipTextInputComboView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(R.layout.f81494q, (ViewGroup) this, false);
        this.f85006b = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(R.layout.f81495r, (ViewGroup) this, false);
        this.f85007c = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f85008d = editText;
        editText.setVisibility(4);
        TextFormatter textFormatter = new TextFormatter();
        this.f85009f = textFormatter;
        editText.addTextChangedListener(textFormatter);
        m78538h();
        addView(chip);
        addView(textInputLayout);
        this.f85010g = (TextView) findViewById(R.id.f81461u);
        editText.setId(ViewCompat.m27943p());
        ViewCompat.m27879J0(this.f85010g, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public String m78537d(CharSequence charSequence) {
        return TimeModel.m78601a(getResources(), charSequence);
    }

    /* JADX INFO: renamed from: h */
    private void m78538h() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f85008d.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m78539c(InputFilter inputFilter) {
        InputFilter[] filters = this.f85008d.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.f85008d.setFilters(inputFilterArr);
    }

    /* JADX INFO: renamed from: e */
    public TextInputLayout m78540e() {
        return this.f85007c;
    }

    /* JADX INFO: renamed from: f */
    public void m78541f(AccessibilityDelegateCompat accessibilityDelegateCompat) {
        ViewCompat.m27958w0(this.f85006b, accessibilityDelegateCompat);
    }

    /* JADX INFO: renamed from: g */
    public void m78542g(CharSequence charSequence) {
        String strM78537d = m78537d(charSequence);
        this.f85006b.setText(strM78537d);
        if (TextUtils.isEmpty(strM78537d)) {
            return;
        }
        this.f85008d.removeTextChangedListener(this.f85009f);
        this.f85008d.setText(strM78537d);
        this.f85008d.addTextChangedListener(this.f85009f);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f85006b.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m78538h();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z2) {
        this.f85006b.setChecked(z2);
        this.f85008d.setVisibility(z2 ? 0 : 4);
        this.f85006b.setVisibility(z2 ? 8 : 0);
        if (isChecked()) {
            ViewUtils.m77056u(this.f85008d, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f85006b.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i3, Object obj) {
        this.f85006b.setTag(i3, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f85006b.toggle();
    }
}
