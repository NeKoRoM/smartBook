package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.annotation.RequiresApi;
import androidx.core.text.AbstractC2010b;
import androidx.core.text.PrecomputedTextCompat;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes7.dex */
class UnprecomputeTextOnModificationSpannable implements Spannable {

    /* JADX INFO: renamed from: b */
    private boolean f37422b = false;

    /* JADX INFO: renamed from: c */
    private Spannable f37423c;

    @RequiresApi
    private static class CharSequenceHelper_API24 {
        /* JADX INFO: renamed from: a */
        static IntStream m30549a(CharSequence charSequence) {
            return charSequence.chars();
        }

        /* JADX INFO: renamed from: b */
        static IntStream m30550b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class PrecomputedTextDetector {
        PrecomputedTextDetector() {
        }

        /* JADX INFO: renamed from: a */
        boolean mo30551a(CharSequence charSequence) {
            return charSequence instanceof PrecomputedTextCompat;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class PrecomputedTextDetector_28 extends PrecomputedTextDetector {
        PrecomputedTextDetector_28() {
        }

        @Override // androidx.emoji2.text.UnprecomputeTextOnModificationSpannable.PrecomputedTextDetector
        /* JADX INFO: renamed from: a */
        boolean mo30551a(CharSequence charSequence) {
            return AbstractC2010b.m27607a(charSequence) || (charSequence instanceof PrecomputedTextCompat);
        }
    }

    UnprecomputeTextOnModificationSpannable(Spannable spannable) {
        this.f37423c = spannable;
    }

    UnprecomputeTextOnModificationSpannable(CharSequence charSequence) {
        this.f37423c = new SpannableString(charSequence);
    }

    /* JADX INFO: renamed from: a */
    private void m30546a() {
        Spannable spannable = this.f37423c;
        if (!this.f37422b && m30547c().mo30551a(spannable)) {
            this.f37423c = new SpannableString(spannable);
        }
        this.f37422b = true;
    }

    /* JADX INFO: renamed from: c */
    static PrecomputedTextDetector m30547c() {
        return Build.VERSION.SDK_INT < 28 ? new PrecomputedTextDetector() : new PrecomputedTextDetector_28();
    }

    /* JADX INFO: renamed from: b */
    Spannable m30548b() {
        return this.f37423c;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i3) {
        return this.f37423c.charAt(i3);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return CharSequenceHelper_API24.m30549a(this.f37423c);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return CharSequenceHelper_API24.m30550b(this.f37423c);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f37423c.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f37423c.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f37423c.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i3, int i4, Class cls) {
        return this.f37423c.getSpans(i3, i4, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f37423c.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i3, int i4, Class cls) {
        return this.f37423c.nextSpanTransition(i3, i4, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        m30546a();
        this.f37423c.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i3, int i4, int i5) {
        m30546a();
        this.f37423c.setSpan(obj, i3, i4, i5);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i3, int i4) {
        return this.f37423c.subSequence(i3, i4);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f37423c.toString();
    }
}
