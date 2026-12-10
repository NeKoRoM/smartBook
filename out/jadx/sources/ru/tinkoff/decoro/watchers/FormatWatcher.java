package ru.tinkoff.decoro.watchers;

import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.view.inputmethod.BaseInputConnection;
import android.widget.EditText;
import android.widget.TextView;
import ru.tinkoff.decoro.FormattedTextChangeListener;
import ru.tinkoff.decoro.Mask;
import ru.tinkoff.decoro.MaskFactory;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FormatWatcher implements TextWatcher, MaskFactory {

    /* JADX INFO: renamed from: c */
    private CharSequence f188113c;

    /* JADX INFO: renamed from: d */
    private Mask f188114d;

    /* JADX INFO: renamed from: f */
    private TextView f188115f;

    /* JADX INFO: renamed from: g */
    private boolean f188116g;

    /* JADX INFO: renamed from: k */
    private FormattedTextChangeListener f188120k;

    /* JADX INFO: renamed from: b */
    private DiffMeasures f188112b = new DiffMeasures();

    /* JADX INFO: renamed from: h */
    private boolean f188117h = false;

    /* JADX INFO: renamed from: i */
    private boolean f188118i = false;

    /* JADX INFO: renamed from: j */
    private boolean f188119j = false;

    protected FormatWatcher() {
    }

    /* JADX INFO: renamed from: d */
    private void m165990d() {
        if (this.f188114d == null) {
            throw new IllegalStateException("Mask cannot be null at this point. Check maybe you forgot to call refreshMask()");
        }
    }

    /* JADX INFO: renamed from: j */
    private void m165991j(int i3) {
        TextView textView = this.f188115f;
        if (!(textView instanceof EditText) || i3 > textView.length()) {
            return;
        }
        ((EditText) this.f188115f).setSelection(i3);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        Mask mask;
        CharSequence charSequence;
        if (this.f188119j || this.f188117h || (mask = this.f188114d) == null || this.f188118i) {
            this.f188119j = false;
            this.f188118i = false;
            return;
        }
        String string = mask.toString();
        int iM165980b = this.f188112b.m165980b();
        if (!string.equals(editable.toString())) {
            int composingSpanStart = BaseInputConnection.getComposingSpanStart(editable);
            int length = iM165980b > editable.length() ? editable.length() : iM165980b;
            if (composingSpanStart == -1 || length == -1) {
                charSequence = string;
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) string.substring(0, composingSpanStart));
                SpannableString spannableString = new SpannableString(string.substring(composingSpanStart, length));
                BaseInputConnection.setComposingSpans(spannableString);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) string.substring(length, string.length()));
                charSequence = spannableStringBuilder;
            }
            this.f188117h = true;
            editable.replace(0, editable.length(), charSequence, 0, string.length());
            this.f188117h = false;
        }
        if (iM165980b >= 0 && iM165980b <= editable.length()) {
            m165991j(iM165980b);
        }
        this.f188113c = null;
        FormattedTextChangeListener formattedTextChangeListener = this.f188120k;
        if (formattedTextChangeListener != null) {
            formattedTextChangeListener.m165890b(this, toString());
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        if (this.f188117h || this.f188114d == null) {
            return;
        }
        this.f188113c = new String(charSequence.toString());
        this.f188112b.m165979a(i3, i4, i5);
    }

    /* JADX INFO: renamed from: e */
    public void m165992e(TextView textView) {
        m165993f(textView, false);
    }

    /* JADX INFO: renamed from: f */
    protected void m165993f(TextView textView, boolean z2) {
        if (textView == null) {
            throw new IllegalArgumentException("text view cannot be null");
        }
        this.f188115f = textView;
        this.f188116g = z2;
        textView.removeTextChangedListener(this);
        textView.addTextChangedListener(this);
        this.f188114d = null;
        m165995h();
    }

    /* JADX INFO: renamed from: g */
    public boolean m165994g() {
        return this.f188115f != null;
    }

    /* JADX INFO: renamed from: h */
    public void m165995h() {
        m165996i(null);
    }

    /* JADX INFO: renamed from: i */
    public void m165996i(CharSequence charSequence) {
        boolean z2 = this.f188114d == null;
        this.f188114d = mo165908b();
        m165990d();
        boolean z3 = charSequence != null;
        DiffMeasures diffMeasures = new DiffMeasures();
        this.f188112b = diffMeasures;
        if (z3) {
            diffMeasures.m165989k(this.f188114d.mo165893K0(charSequence));
        }
        if ((!z2 || this.f188116g || z3) && m165994g()) {
            this.f188117h = true;
            String string = this.f188114d.toString();
            TextView textView = this.f188115f;
            if (textView instanceof EditText) {
                Editable editable = (Editable) textView.getText();
                editable.replace(0, editable.length(), string, 0, string.length());
            } else {
                textView.setText(string);
            }
            m165991j(this.f188114d.mo165894i0());
            this.f188117h = false;
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        CharSequence charSequenceSubSequence;
        if (this.f188117h || this.f188114d == null) {
            return;
        }
        if (this.f188112b.m165985g()) {
            charSequenceSubSequence = charSequence.subSequence(this.f188112b.m165984f(), this.f188112b.m165981c());
            if (this.f188112b.m165987i() && this.f188113c.subSequence(this.f188112b.m165984f(), this.f188112b.m165981c()).equals(charSequenceSubSequence)) {
                this.f188112b.m165988j(charSequenceSubSequence.length());
            }
        } else {
            charSequenceSubSequence = null;
        }
        FormattedTextChangeListener formattedTextChangeListener = this.f188120k;
        if (formattedTextChangeListener != null && formattedTextChangeListener.m165889a(this.f188113c.toString(), charSequence.toString())) {
            this.f188119j = true;
            return;
        }
        boolean zEquals = this.f188113c.equals(charSequence.toString());
        this.f188118i = zEquals;
        if (zEquals) {
            return;
        }
        if (this.f188112b.m165986h()) {
            if (this.f188112b.m165985g()) {
                DiffMeasures diffMeasures = this.f188112b;
                diffMeasures.m165989k(this.f188114d.mo165895l0(diffMeasures.m165982d(), this.f188112b.m165983e()));
            } else {
                DiffMeasures diffMeasures2 = this.f188112b;
                diffMeasures2.m165989k(this.f188114d.mo165897y1(diffMeasures2.m165982d(), this.f188112b.m165983e()));
            }
        }
        if (this.f188112b.m165985g()) {
            DiffMeasures diffMeasures3 = this.f188112b;
            diffMeasures3.m165989k(this.f188114d.mo165896x1(diffMeasures3.m165984f(), charSequenceSubSequence));
        }
    }

    public String toString() {
        Mask mask = this.f188114d;
        return mask == null ? "" : mask.toString();
    }
}
