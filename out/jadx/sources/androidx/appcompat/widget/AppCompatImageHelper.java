package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo
public class AppCompatImageHelper {

    /* JADX INFO: renamed from: a */
    private final ImageView f3118a;

    /* JADX INFO: renamed from: b */
    private TintInfo f3119b;

    /* JADX INFO: renamed from: c */
    private TintInfo f3120c;

    /* JADX INFO: renamed from: d */
    private TintInfo f3121d;

    /* JADX INFO: renamed from: e */
    private int f3122e = 0;

    public AppCompatImageHelper(ImageView imageView) {
        this.f3118a = imageView;
    }

    /* JADX INFO: renamed from: a */
    private boolean m1396a(Drawable drawable) {
        if (this.f3121d == null) {
            this.f3121d = new TintInfo();
        }
        TintInfo tintInfo = this.f3121d;
        tintInfo.m1827a();
        ColorStateList colorStateListM28680a = ImageViewCompat.m28680a(this.f3118a);
        if (colorStateListM28680a != null) {
            tintInfo.f3496d = true;
            tintInfo.f3493a = colorStateListM28680a;
        }
        PorterDuff.Mode modeM28681b = ImageViewCompat.m28681b(this.f3118a);
        if (modeM28681b != null) {
            tintInfo.f3495c = true;
            tintInfo.f3494b = modeM28681b;
        }
        if (!tintInfo.f3496d && !tintInfo.f3495c) {
            return false;
        }
        AppCompatDrawableManager.m1360i(drawable, tintInfo, this.f3118a.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: l */
    private boolean m1397l() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 21) {
            return this.f3119b != null;
        }
        return i3 == 21;
    }

    /* JADX INFO: renamed from: b */
    void m1398b() {
        if (this.f3118a.getDrawable() != null) {
            this.f3118a.getDrawable().setLevel(this.f3122e);
        }
    }

    /* JADX INFO: renamed from: c */
    void m1399c() {
        Drawable drawable = this.f3118a.getDrawable();
        if (drawable != null) {
            DrawableUtils.m1584b(drawable);
        }
        if (drawable != null) {
            if (m1397l() && m1396a(drawable)) {
                return;
            }
            TintInfo tintInfo = this.f3120c;
            if (tintInfo != null) {
                AppCompatDrawableManager.m1360i(drawable, tintInfo, this.f3118a.getDrawableState());
                return;
            }
            TintInfo tintInfo2 = this.f3119b;
            if (tintInfo2 != null) {
                AppCompatDrawableManager.m1360i(drawable, tintInfo2, this.f3118a.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    ColorStateList m1400d() {
        TintInfo tintInfo = this.f3120c;
        if (tintInfo != null) {
            return tintInfo.f3493a;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    PorterDuff.Mode m1401e() {
        TintInfo tintInfo = this.f3120c;
        if (tintInfo != null) {
            return tintInfo.f3494b;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    boolean m1402f() {
        return !(this.f3118a.getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: renamed from: g */
    public void m1403g(AttributeSet attributeSet, int i3) {
        int iM1844n;
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(this.f3118a.getContext(), attributeSet, R.styleable.f1947R, i3, 0);
        ImageView imageView = this.f3118a;
        ViewCompat.m27954u0(imageView, imageView.getContext(), R.styleable.f1947R, attributeSet, tintTypedArrayM1830v.m1848r(), i3, 0);
        try {
            Drawable drawable = this.f3118a.getDrawable();
            if (drawable == null && (iM1844n = tintTypedArrayM1830v.m1844n(R.styleable.f1952S, -1)) != -1 && (drawable = AppCompatResources.m875b(this.f3118a.getContext(), iM1844n)) != null) {
                this.f3118a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                DrawableUtils.m1584b(drawable);
            }
            if (tintTypedArrayM1830v.m1849s(R.styleable.f1957T)) {
                ImageViewCompat.m28682c(this.f3118a, tintTypedArrayM1830v.m1833c(R.styleable.f1957T));
            }
            if (tintTypedArrayM1830v.m1849s(R.styleable.f1962U)) {
                ImageViewCompat.m28683d(this.f3118a, DrawableUtils.m1587e(tintTypedArrayM1830v.m1841k(R.styleable.f1962U, -1), null));
            }
        } finally {
            tintTypedArrayM1830v.m1850w();
        }
    }

    /* JADX INFO: renamed from: h */
    void m1404h(Drawable drawable) {
        this.f3122e = drawable.getLevel();
    }

    /* JADX INFO: renamed from: i */
    public void m1405i(int i3) {
        if (i3 != 0) {
            Drawable drawableM875b = AppCompatResources.m875b(this.f3118a.getContext(), i3);
            if (drawableM875b != null) {
                DrawableUtils.m1584b(drawableM875b);
            }
            this.f3118a.setImageDrawable(drawableM875b);
        } else {
            this.f3118a.setImageDrawable(null);
        }
        m1399c();
    }

    /* JADX INFO: renamed from: j */
    void m1406j(ColorStateList colorStateList) {
        if (this.f3120c == null) {
            this.f3120c = new TintInfo();
        }
        TintInfo tintInfo = this.f3120c;
        tintInfo.f3493a = colorStateList;
        tintInfo.f3496d = true;
        m1399c();
    }

    /* JADX INFO: renamed from: k */
    void m1407k(PorterDuff.Mode mode) {
        if (this.f3120c == null) {
            this.f3120c = new TintInfo();
        }
        TintInfo tintInfo = this.f3120c;
        tintInfo.f3494b = mode;
        tintInfo.f3495c = true;
        m1399c();
    }
}
