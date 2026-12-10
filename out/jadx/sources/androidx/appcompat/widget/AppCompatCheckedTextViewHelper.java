package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CheckedTextViewCompat;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
class AppCompatCheckedTextViewHelper {

    /* JADX INFO: renamed from: a */
    private final CheckedTextView f3083a;

    /* JADX INFO: renamed from: b */
    private ColorStateList f3084b = null;

    /* JADX INFO: renamed from: c */
    private PorterDuff.Mode f3085c = null;

    /* JADX INFO: renamed from: d */
    private boolean f3086d = false;

    /* JADX INFO: renamed from: e */
    private boolean f3087e = false;

    /* JADX INFO: renamed from: f */
    private boolean f3088f;

    AppCompatCheckedTextViewHelper(CheckedTextView checkedTextView) {
        this.f3083a = checkedTextView;
    }

    /* JADX INFO: renamed from: a */
    void m1341a() {
        Drawable drawableM28648a = CheckedTextViewCompat.m28648a(this.f3083a);
        if (drawableM28648a != null) {
            if (this.f3086d || this.f3087e) {
                Drawable drawableMutate = DrawableCompat.m27199r(drawableM28648a).mutate();
                if (this.f3086d) {
                    DrawableCompat.m27196o(drawableMutate, this.f3084b);
                }
                if (this.f3087e) {
                    DrawableCompat.m27197p(drawableMutate, this.f3085c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f3083a.getDrawableState());
                }
                this.f3083a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    ColorStateList m1342b() {
        return this.f3084b;
    }

    /* JADX INFO: renamed from: c */
    PorterDuff.Mode m1343c() {
        return this.f3085c;
    }

    /* JADX INFO: renamed from: d */
    void m1344d(AttributeSet attributeSet, int i3) {
        int iM1844n;
        int iM1844n2;
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(this.f3083a.getContext(), attributeSet, R.styleable.f1948R0, i3, 0);
        CheckedTextView checkedTextView = this.f3083a;
        ViewCompat.m27954u0(checkedTextView, checkedTextView.getContext(), R.styleable.f1948R0, attributeSet, tintTypedArrayM1830v.m1848r(), i3, 0);
        try {
            if (tintTypedArrayM1830v.m1849s(R.styleable.f1958T0) && (iM1844n2 = tintTypedArrayM1830v.m1844n(R.styleable.f1958T0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f3083a;
                    checkedTextView2.setCheckMarkDrawable(AppCompatResources.m875b(checkedTextView2.getContext(), iM1844n2));
                } catch (Resources.NotFoundException unused) {
                    if (tintTypedArrayM1830v.m1849s(R.styleable.f1953S0)) {
                        CheckedTextView checkedTextView3 = this.f3083a;
                        checkedTextView3.setCheckMarkDrawable(AppCompatResources.m875b(checkedTextView3.getContext(), iM1844n));
                    }
                }
            } else if (tintTypedArrayM1830v.m1849s(R.styleable.f1953S0) && (iM1844n = tintTypedArrayM1830v.m1844n(R.styleable.f1953S0, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f3083a;
                checkedTextView4.setCheckMarkDrawable(AppCompatResources.m875b(checkedTextView4.getContext(), iM1844n));
            }
            if (tintTypedArrayM1830v.m1849s(R.styleable.f1963U0)) {
                CheckedTextViewCompat.m28649b(this.f3083a, tintTypedArrayM1830v.m1833c(R.styleable.f1963U0));
            }
            if (tintTypedArrayM1830v.m1849s(R.styleable.f1968V0)) {
                CheckedTextViewCompat.m28650c(this.f3083a, DrawableUtils.m1587e(tintTypedArrayM1830v.m1841k(R.styleable.f1968V0, -1), null));
            }
        } finally {
            tintTypedArrayM1830v.m1850w();
        }
    }

    /* JADX INFO: renamed from: e */
    void m1345e() {
        if (this.f3088f) {
            this.f3088f = false;
        } else {
            this.f3088f = true;
            m1341a();
        }
    }

    /* JADX INFO: renamed from: f */
    void m1346f(ColorStateList colorStateList) {
        this.f3084b = colorStateList;
        this.f3086d = true;
        m1341a();
    }

    /* JADX INFO: renamed from: g */
    void m1347g(PorterDuff.Mode mode) {
        this.f3085c = mode;
        this.f3087e = true;
        m1341a();
    }
}
