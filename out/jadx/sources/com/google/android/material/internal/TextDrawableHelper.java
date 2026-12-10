package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.RestrictTo;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.resources.TextAppearanceFontCallback;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class TextDrawableHelper {

    /* JADX INFO: renamed from: c */
    private float f83762c;

    /* JADX INFO: renamed from: d */
    private float f83763d;

    /* JADX INFO: renamed from: g */
    private TextAppearance f83766g;

    /* JADX INFO: renamed from: a */
    private final TextPaint f83760a = new TextPaint(1);

    /* JADX INFO: renamed from: b */
    private final TextAppearanceFontCallback f83761b = new TextAppearanceFontCallback() { // from class: com.google.android.material.internal.TextDrawableHelper.1
        @Override // com.google.android.material.resources.TextAppearanceFontCallback
        /* JADX INFO: renamed from: a */
        public void mo75659a(int i3) {
            TextDrawableHelper.this.f83764e = true;
            TextDrawableDelegate textDrawableDelegate = (TextDrawableDelegate) TextDrawableHelper.this.f83765f.get();
            if (textDrawableDelegate != null) {
                textDrawableDelegate.mo74933a();
            }
        }

        @Override // com.google.android.material.resources.TextAppearanceFontCallback
        /* JADX INFO: renamed from: b */
        public void mo75660b(Typeface typeface, boolean z2) {
            if (z2) {
                return;
            }
            TextDrawableHelper.this.f83764e = true;
            TextDrawableDelegate textDrawableDelegate = (TextDrawableDelegate) TextDrawableHelper.this.f83765f.get();
            if (textDrawableDelegate != null) {
                textDrawableDelegate.mo74933a();
            }
        }
    };

    /* JADX INFO: renamed from: e */
    private boolean f83764e = true;

    /* JADX INFO: renamed from: f */
    private WeakReference f83765f = new WeakReference(null);

    public interface TextDrawableDelegate {
        /* JADX INFO: renamed from: a */
        void mo74933a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public TextDrawableHelper(TextDrawableDelegate textDrawableDelegate) {
        m77004j(textDrawableDelegate);
    }

    /* JADX INFO: renamed from: c */
    private float m76997c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f83760a.getFontMetrics().ascent);
    }

    /* JADX INFO: renamed from: d */
    private float m76998d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f83760a.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: i */
    private void m76999i(String str) {
        this.f83762c = m76998d(str);
        this.f83763d = m76997c(str);
        this.f83764e = false;
    }

    /* JADX INFO: renamed from: e */
    public TextAppearance m77000e() {
        return this.f83766g;
    }

    /* JADX INFO: renamed from: f */
    public float m77001f(String str) {
        if (!this.f83764e) {
            return this.f83763d;
        }
        m76999i(str);
        return this.f83763d;
    }

    /* JADX INFO: renamed from: g */
    public TextPaint m77002g() {
        return this.f83760a;
    }

    /* JADX INFO: renamed from: h */
    public float m77003h(String str) {
        if (!this.f83764e) {
            return this.f83762c;
        }
        m76999i(str);
        return this.f83762c;
    }

    /* JADX INFO: renamed from: j */
    public void m77004j(TextDrawableDelegate textDrawableDelegate) {
        this.f83765f = new WeakReference(textDrawableDelegate);
    }

    /* JADX INFO: renamed from: k */
    public void m77005k(TextAppearance textAppearance, Context context) {
        if (this.f83766g != textAppearance) {
            this.f83766g = textAppearance;
            if (textAppearance != null) {
                textAppearance.m77364o(context, this.f83760a, this.f83761b);
                TextDrawableDelegate textDrawableDelegate = (TextDrawableDelegate) this.f83765f.get();
                if (textDrawableDelegate != null) {
                    this.f83760a.drawableState = textDrawableDelegate.getState();
                }
                textAppearance.m77363n(context, this.f83760a, this.f83761b);
                this.f83764e = true;
            }
            TextDrawableDelegate textDrawableDelegate2 = (TextDrawableDelegate) this.f83765f.get();
            if (textDrawableDelegate2 != null) {
                textDrawableDelegate2.mo74933a();
                textDrawableDelegate2.onStateChange(textDrawableDelegate2.getState());
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m77006l(boolean z2) {
        this.f83764e = z2;
    }

    /* JADX INFO: renamed from: m */
    public void m77007m(boolean z2) {
        this.f83764e = z2;
    }

    /* JADX INFO: renamed from: n */
    public void m77008n(Context context) {
        this.f83766g.m77363n(context, this.f83760a, this.f83761b);
    }
}
