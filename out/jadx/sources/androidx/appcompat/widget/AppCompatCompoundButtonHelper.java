package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CompoundButtonCompat;

/* JADX INFO: loaded from: classes7.dex */
class AppCompatCompoundButtonHelper {

    /* JADX INFO: renamed from: a */
    private final CompoundButton f3089a;

    /* JADX INFO: renamed from: b */
    private ColorStateList f3090b = null;

    /* JADX INFO: renamed from: c */
    private PorterDuff.Mode f3091c = null;

    /* JADX INFO: renamed from: d */
    private boolean f3092d = false;

    /* JADX INFO: renamed from: e */
    private boolean f3093e = false;

    /* JADX INFO: renamed from: f */
    private boolean f3094f;

    AppCompatCompoundButtonHelper(CompoundButton compoundButton) {
        this.f3089a = compoundButton;
    }

    /* JADX INFO: renamed from: a */
    void m1348a() {
        Drawable drawableM28653a = CompoundButtonCompat.m28653a(this.f3089a);
        if (drawableM28653a != null) {
            if (this.f3092d || this.f3093e) {
                Drawable drawableMutate = DrawableCompat.m27199r(drawableM28653a).mutate();
                if (this.f3092d) {
                    DrawableCompat.m27196o(drawableMutate, this.f3090b);
                }
                if (this.f3093e) {
                    DrawableCompat.m27197p(drawableMutate, this.f3091c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f3089a.getDrawableState());
                }
                this.f3089a.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    int m1349b(int i3) {
        return i3;
    }

    /* JADX INFO: renamed from: c */
    ColorStateList m1350c() {
        return this.f3090b;
    }

    /* JADX INFO: renamed from: d */
    PorterDuff.Mode m1351d() {
        return this.f3091c;
    }

    /* JADX INFO: renamed from: e */
    void m1352e(AttributeSet attributeSet, int i3) {
        int iM1844n;
        int iM1844n2;
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(this.f3089a.getContext(), attributeSet, R.styleable.f1973W0, i3, 0);
        CompoundButton compoundButton = this.f3089a;
        ViewCompat.m27954u0(compoundButton, compoundButton.getContext(), R.styleable.f1973W0, attributeSet, tintTypedArrayM1830v.m1848r(), i3, 0);
        try {
            if (tintTypedArrayM1830v.m1849s(R.styleable.f1983Y0) && (iM1844n2 = tintTypedArrayM1830v.m1844n(R.styleable.f1983Y0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f3089a;
                    compoundButton2.setButtonDrawable(AppCompatResources.m875b(compoundButton2.getContext(), iM1844n2));
                } catch (Resources.NotFoundException unused) {
                    if (tintTypedArrayM1830v.m1849s(R.styleable.f1978X0)) {
                        CompoundButton compoundButton3 = this.f3089a;
                        compoundButton3.setButtonDrawable(AppCompatResources.m875b(compoundButton3.getContext(), iM1844n));
                    }
                }
            } else if (tintTypedArrayM1830v.m1849s(R.styleable.f1978X0) && (iM1844n = tintTypedArrayM1830v.m1844n(R.styleable.f1978X0, 0)) != 0) {
                CompoundButton compoundButton4 = this.f3089a;
                compoundButton4.setButtonDrawable(AppCompatResources.m875b(compoundButton4.getContext(), iM1844n));
            }
            if (tintTypedArrayM1830v.m1849s(R.styleable.f1988Z0)) {
                CompoundButtonCompat.m28656d(this.f3089a, tintTypedArrayM1830v.m1833c(R.styleable.f1988Z0));
            }
            if (tintTypedArrayM1830v.m1849s(R.styleable.f1994a1)) {
                CompoundButtonCompat.m28657e(this.f3089a, DrawableUtils.m1587e(tintTypedArrayM1830v.m1841k(R.styleable.f1994a1, -1), null));
            }
        } finally {
            tintTypedArrayM1830v.m1850w();
        }
    }

    /* JADX INFO: renamed from: f */
    void m1353f() {
        if (this.f3094f) {
            this.f3094f = false;
        } else {
            this.f3094f = true;
            m1348a();
        }
    }

    /* JADX INFO: renamed from: g */
    void m1354g(ColorStateList colorStateList) {
        this.f3090b = colorStateList;
        this.f3092d = true;
        m1348a();
    }

    /* JADX INFO: renamed from: h */
    void m1355h(PorterDuff.Mode mode) {
        this.f3091c = mode;
        this.f3093e = true;
        m1348a();
    }
}
