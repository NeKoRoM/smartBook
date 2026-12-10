package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.R;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
abstract class DateFormatTextWatcher extends TextWatcherAdapter {

    /* JADX INFO: renamed from: b */
    private final TextInputLayout f83162b;

    /* JADX INFO: renamed from: c */
    private final String f83163c;

    /* JADX INFO: renamed from: d */
    private final DateFormat f83164d;

    /* JADX INFO: renamed from: f */
    private final CalendarConstraints f83165f;

    /* JADX INFO: renamed from: g */
    private final String f83166g;

    /* JADX INFO: renamed from: h */
    private final Runnable f83167h;

    /* JADX INFO: renamed from: i */
    private Runnable f83168i;

    /* JADX INFO: renamed from: j */
    private int f83169j = 0;

    DateFormatTextWatcher(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f83163c = str;
        this.f83164d = dateFormat;
        this.f83162b = textInputLayout;
        this.f83165f = calendarConstraints;
        this.f83166g = textInputLayout.getContext().getString(R.string.f81520P);
        this.f83167h = new Runnable() { // from class: com.google.android.material.datepicker.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f83323b.m76326g(str);
            }
        };
    }

    /* JADX INFO: renamed from: e */
    private Runnable m76324e(final long j3) {
        return new Runnable() { // from class: com.google.android.material.datepicker.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f83321b.m76325f(j3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m76325f(long j3) {
        this.f83162b.setError(String.format(this.f83166g, m76327k(DateStrings.m76342c(j3))));
        mo76328h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m76326g(String str) {
        TextInputLayout textInputLayout = this.f83162b;
        DateFormat dateFormat = this.f83164d;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(R.string.f81514J) + "\n" + String.format(context.getString(R.string.f81516L), m76327k(str)) + "\n" + String.format(context.getString(R.string.f81515K), m76327k(dateFormat.format(new Date(UtcDates.m76505p().getTimeInMillis())))));
        mo76328h();
    }

    /* JADX INFO: renamed from: k */
    private String m76327k(String str) {
        return str.replace(' ', (char) 160);
    }

    @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.f83163c.length() && editable.length() >= this.f83169j) {
            char cCharAt = this.f83163c.charAt(editable.length());
            if (Character.isLetterOrDigit(cCharAt)) {
                return;
            }
            editable.append(cCharAt);
        }
    }

    @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        this.f83169j = charSequence.length();
    }

    /* JADX INFO: renamed from: h */
    void mo76328h() {
    }

    /* JADX INFO: renamed from: i */
    abstract void mo76329i(Long l2);

    /* JADX INFO: renamed from: j */
    public void m76330j(View view, Runnable runnable) {
        view.post(runnable);
    }

    @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        this.f83162b.removeCallbacks(this.f83167h);
        this.f83162b.removeCallbacks(this.f83168i);
        this.f83162b.setError(null);
        mo76329i(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.f83163c.length()) {
            return;
        }
        try {
            Date date = this.f83164d.parse(charSequence.toString());
            this.f83162b.setError(null);
            long time = date.getTime();
            if (this.f83165f.m76299g().mo76311n(time) && this.f83165f.m76306q(time)) {
                mo76329i(Long.valueOf(date.getTime()));
                return;
            }
            Runnable runnableM76324e = m76324e(time);
            this.f83168i = runnableM76324e;
            m76330j(this.f83162b, runnableM76324e);
        } catch (ParseException unused) {
            m76330j(this.f83162b, this.f83167h);
        }
    }
}
