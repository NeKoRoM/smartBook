package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes14.dex */
class AppCompatBackgroundHelper {

    /* JADX INFO: renamed from: a */
    private final View f3066a;

    /* JADX INFO: renamed from: d */
    private TintInfo f3069d;

    /* JADX INFO: renamed from: e */
    private TintInfo f3070e;

    /* JADX INFO: renamed from: f */
    private TintInfo f3071f;

    /* JADX INFO: renamed from: c */
    private int f3068c = -1;

    /* JADX INFO: renamed from: b */
    private final AppCompatDrawableManager f3067b = AppCompatDrawableManager.m1357b();

    AppCompatBackgroundHelper(View view) {
        this.f3066a = view;
    }

    /* JADX INFO: renamed from: a */
    private boolean m1330a(Drawable drawable) {
        if (this.f3071f == null) {
            this.f3071f = new TintInfo();
        }
        TintInfo tintInfo = this.f3071f;
        tintInfo.m1827a();
        ColorStateList colorStateListM27957w = ViewCompat.m27957w(this.f3066a);
        if (colorStateListM27957w != null) {
            tintInfo.f3496d = true;
            tintInfo.f3493a = colorStateListM27957w;
        }
        PorterDuff.Mode modeM27959x = ViewCompat.m27959x(this.f3066a);
        if (modeM27959x != null) {
            tintInfo.f3495c = true;
            tintInfo.f3494b = modeM27959x;
        }
        if (!tintInfo.f3496d && !tintInfo.f3495c) {
            return false;
        }
        AppCompatDrawableManager.m1360i(drawable, tintInfo, this.f3066a.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: k */
    private boolean m1331k() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 21) {
            return this.f3069d != null;
        }
        return i3 == 21;
    }

    /* JADX INFO: renamed from: b */
    void m1332b() {
        Drawable background = this.f3066a.getBackground();
        if (background != null) {
            if (m1331k() && m1330a(background)) {
                return;
            }
            TintInfo tintInfo = this.f3070e;
            if (tintInfo != null) {
                AppCompatDrawableManager.m1360i(background, tintInfo, this.f3066a.getDrawableState());
                return;
            }
            TintInfo tintInfo2 = this.f3069d;
            if (tintInfo2 != null) {
                AppCompatDrawableManager.m1360i(background, tintInfo2, this.f3066a.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    ColorStateList m1333c() {
        TintInfo tintInfo = this.f3070e;
        if (tintInfo != null) {
            return tintInfo.f3493a;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    PorterDuff.Mode m1334d() {
        TintInfo tintInfo = this.f3070e;
        if (tintInfo != null) {
            return tintInfo.f3494b;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    void m1335e(AttributeSet attributeSet, int i3) {
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(this.f3066a.getContext(), attributeSet, R.styleable.f1976W3, i3, 0);
        View view = this.f3066a;
        ViewCompat.m27954u0(view, view.getContext(), R.styleable.f1976W3, attributeSet, tintTypedArrayM1830v.m1848r(), i3, 0);
        try {
            if (tintTypedArrayM1830v.m1849s(R.styleable.f1981X3)) {
                this.f3068c = tintTypedArrayM1830v.m1844n(R.styleable.f1981X3, -1);
                ColorStateList colorStateListM1363f = this.f3067b.m1363f(this.f3066a.getContext(), this.f3068c);
                if (colorStateListM1363f != null) {
                    m1338h(colorStateListM1363f);
                }
            }
            if (tintTypedArrayM1830v.m1849s(R.styleable.f1986Y3)) {
                ViewCompat.m27863B0(this.f3066a, tintTypedArrayM1830v.m1833c(R.styleable.f1986Y3));
            }
            if (tintTypedArrayM1830v.m1849s(R.styleable.f1991Z3)) {
                ViewCompat.m27865C0(this.f3066a, DrawableUtils.m1587e(tintTypedArrayM1830v.m1841k(R.styleable.f1991Z3, -1), null));
            }
        } finally {
            tintTypedArrayM1830v.m1850w();
        }
    }

    /* JADX INFO: renamed from: f */
    void m1336f(Drawable drawable) {
        this.f3068c = -1;
        m1338h(null);
        m1332b();
    }

    /* JADX INFO: renamed from: g */
    void m1337g(int i3) {
        this.f3068c = i3;
        AppCompatDrawableManager appCompatDrawableManager = this.f3067b;
        m1338h(appCompatDrawableManager != null ? appCompatDrawableManager.m1363f(this.f3066a.getContext(), i3) : null);
        m1332b();
    }

    /* JADX INFO: renamed from: h */
    void m1338h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f3069d == null) {
                this.f3069d = new TintInfo();
            }
            TintInfo tintInfo = this.f3069d;
            tintInfo.f3493a = colorStateList;
            tintInfo.f3496d = true;
        } else {
            this.f3069d = null;
        }
        m1332b();
    }

    /* JADX INFO: renamed from: i */
    void m1339i(ColorStateList colorStateList) {
        if (this.f3070e == null) {
            this.f3070e = new TintInfo();
        }
        TintInfo tintInfo = this.f3070e;
        tintInfo.f3493a = colorStateList;
        tintInfo.f3496d = true;
        m1332b();
    }

    /* JADX INFO: renamed from: j */
    void m1340j(PorterDuff.Mode mode) {
        if (this.f3070e == null) {
            this.f3070e = new TintInfo();
        }
        TintInfo tintInfo = this.f3070e;
        tintInfo.f3494b = mode;
        tintInfo.f3495c = true;
        m1332b();
    }
}
