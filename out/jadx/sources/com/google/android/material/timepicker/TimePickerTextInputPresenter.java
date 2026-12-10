package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.internal.ViewUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
class TimePickerTextInputPresenter implements TimePickerView.OnSelectionChange, TimePickerPresenter {

    /* JADX INFO: renamed from: b */
    private final LinearLayout f85102b;

    /* JADX INFO: renamed from: c */
    private final TimeModel f85103c;

    /* JADX INFO: renamed from: d */
    private final TextWatcher f85104d = new TextWatcherAdapter() { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.1
        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    TimePickerTextInputPresenter.this.f85103c.m78609i(0);
                } else {
                    TimePickerTextInputPresenter.this.f85103c.m78609i(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    };

    /* JADX INFO: renamed from: f */
    private final TextWatcher f85105f = new TextWatcherAdapter() { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.2
        @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    TimePickerTextInputPresenter.this.f85103c.m78608h(0);
                } else {
                    TimePickerTextInputPresenter.this.f85103c.m78608h(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    };

    /* JADX INFO: renamed from: g */
    private final ChipTextInputComboView f85106g;

    /* JADX INFO: renamed from: h */
    private final ChipTextInputComboView f85107h;

    /* JADX INFO: renamed from: i */
    private final TimePickerTextInputKeyController f85108i;

    /* JADX INFO: renamed from: j */
    private final EditText f85109j;

    /* JADX INFO: renamed from: k */
    private final EditText f85110k;

    /* JADX INFO: renamed from: l */
    private MaterialButtonToggleGroup f85111l;

    public TimePickerTextInputPresenter(LinearLayout linearLayout, final TimeModel timeModel) {
        this.f85102b = linearLayout;
        this.f85103c = timeModel;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(R.id.f81462v);
        this.f85106g = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(R.id.f81457s);
        this.f85107h = chipTextInputComboView2;
        TextView textView = (TextView) chipTextInputComboView.findViewById(R.id.f81461u);
        TextView textView2 = (TextView) chipTextInputComboView2.findViewById(R.id.f81461u);
        textView.setText(resources.getString(R.string.f81555t));
        textView2.setText(resources.getString(R.string.f81554s));
        chipTextInputComboView.setTag(R.id.f81434g0, 12);
        chipTextInputComboView2.setTag(R.id.f81434g0, 10);
        if (timeModel.f85083d == 0) {
            m78637l();
        }
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TimePickerTextInputPresenter.this.mo78623d(((Integer) view.getTag(R.id.f81434g0)).intValue());
            }
        };
        chipTextInputComboView2.setOnClickListener(onClickListener);
        chipTextInputComboView.setOnClickListener(onClickListener);
        chipTextInputComboView2.m78539c(timeModel.m78606e());
        chipTextInputComboView.m78539c(timeModel.m78607f());
        this.f85109j = chipTextInputComboView2.m78540e().getEditText();
        this.f85110k = chipTextInputComboView.m78540e().getEditText();
        this.f85108i = new TimePickerTextInputKeyController(chipTextInputComboView2, chipTextInputComboView, timeModel);
        chipTextInputComboView2.m78541f(new ClickActionDelegate(linearLayout.getContext(), R.string.f81546k) { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.4
            @Override // com.google.android.material.timepicker.ClickActionDelegate, androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m28390t0(view.getResources().getString(timeModel.m78604c(), String.valueOf(timeModel.m78605d())));
            }
        });
        chipTextInputComboView.m78541f(new ClickActionDelegate(linearLayout.getContext(), R.string.f81548m) { // from class: com.google.android.material.timepicker.TimePickerTextInputPresenter.5
            @Override // com.google.android.material.timepicker.ClickActionDelegate, androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m28390t0(view.getResources().getString(R.string.f81549n, String.valueOf(timeModel.f85085g)));
            }
        });
        m78640g();
    }

    /* JADX INFO: renamed from: e */
    private void m78633e() {
        this.f85109j.addTextChangedListener(this.f85105f);
        this.f85110k.addTextChangedListener(this.f85104d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void m78634h(MaterialButtonToggleGroup materialButtonToggleGroup, int i3, boolean z2) {
        if (z2) {
            this.f85103c.m78610j(i3 == R.id.f81453q ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m78635i() {
        this.f85109j.removeTextChangedListener(this.f85105f);
        this.f85110k.removeTextChangedListener(this.f85104d);
    }

    /* JADX INFO: renamed from: k */
    private void m78636k(TimeModel timeModel) {
        m78635i();
        Locale locale = this.f85102b.getResources().getConfiguration().locale;
        String str = String.format(locale, "%02d", Integer.valueOf(timeModel.f85085g));
        String str2 = String.format(locale, "%02d", Integer.valueOf(timeModel.m78605d()));
        this.f85106g.m78542g(str);
        this.f85107h.m78542g(str2);
        m78633e();
        m78638m();
    }

    /* JADX INFO: renamed from: l */
    private void m78637l() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.f85102b.findViewById(R.id.f81455r);
        this.f85111l = materialButtonToggleGroup;
        materialButtonToggleGroup.m75354b(new MaterialButtonToggleGroup.OnButtonCheckedListener() { // from class: com.google.android.material.timepicker.e
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.OnButtonCheckedListener
            /* JADX INFO: renamed from: a */
            public final void mo75367a(MaterialButtonToggleGroup materialButtonToggleGroup2, int i3, boolean z2) {
                this.f85135a.m78634h(materialButtonToggleGroup2, i3, z2);
            }
        });
        this.f85111l.setVisibility(0);
        m78638m();
    }

    /* JADX INFO: renamed from: m */
    private void m78638m() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.f85111l;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.m75355e(this.f85103c.f85087i == 0 ? R.id.f81451p : R.id.f81453q);
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    /* JADX INFO: renamed from: a */
    public void mo78621a() {
        View focusedChild = this.f85102b.getFocusedChild();
        if (focusedChild != null) {
            ViewUtils.m77049n(focusedChild, false);
        }
        this.f85102b.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OnSelectionChange
    /* JADX INFO: renamed from: d */
    public void mo78623d(int i3) {
        this.f85103c.f85086h = i3;
        this.f85106g.setChecked(i3 == 12);
        this.f85107h.setChecked(i3 == 10);
        m78638m();
    }

    /* JADX INFO: renamed from: f */
    public void m78639f() {
        this.f85106g.setChecked(false);
        this.f85107h.setChecked(false);
    }

    /* JADX INFO: renamed from: g */
    public void m78640g() {
        m78633e();
        m78636k(this.f85103c);
        this.f85108i.m78630a();
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void invalidate() {
        m78636k(this.f85103c);
    }

    /* JADX INFO: renamed from: j */
    public void m78641j() {
        this.f85106g.setChecked(this.f85103c.f85086h == 12);
        this.f85107h.setChecked(this.f85103c.f85086h == 10);
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void show() {
        this.f85102b.setVisibility(0);
        mo78623d(this.f85103c.f85086h);
    }
}
