package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
class AppCompatSeekBarHelper extends AppCompatProgressBarHelper {

    /* JADX INFO: renamed from: d */
    private final SeekBar f3138d;

    /* JADX INFO: renamed from: e */
    private Drawable f3139e;

    /* JADX INFO: renamed from: f */
    private ColorStateList f3140f;

    /* JADX INFO: renamed from: g */
    private PorterDuff.Mode f3141g;

    /* JADX INFO: renamed from: h */
    private boolean f3142h;

    /* JADX INFO: renamed from: i */
    private boolean f3143i;

    AppCompatSeekBarHelper(SeekBar seekBar) {
        super(seekBar);
        this.f3140f = null;
        this.f3141g = null;
        this.f3142h = false;
        this.f3143i = false;
        this.f3138d = seekBar;
    }

    /* JADX INFO: renamed from: f */
    private void m1422f() {
        Drawable drawable = this.f3139e;
        if (drawable != null) {
            if (this.f3142h || this.f3143i) {
                Drawable drawableM27199r = DrawableCompat.m27199r(drawable.mutate());
                this.f3139e = drawableM27199r;
                if (this.f3142h) {
                    DrawableCompat.m27196o(drawableM27199r, this.f3140f);
                }
                if (this.f3143i) {
                    DrawableCompat.m27197p(this.f3139e, this.f3141g);
                }
                if (this.f3139e.isStateful()) {
                    this.f3139e.setState(this.f3138d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatProgressBarHelper
    /* JADX INFO: renamed from: c */
    void mo1414c(AttributeSet attributeSet, int i3) {
        super.mo1414c(attributeSet, i3);
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(this.f3138d.getContext(), attributeSet, R.styleable.f1967V, i3, 0);
        SeekBar seekBar = this.f3138d;
        ViewCompat.m27954u0(seekBar, seekBar.getContext(), R.styleable.f1967V, attributeSet, tintTypedArrayM1830v.m1848r(), i3, 0);
        Drawable drawableM1838h = tintTypedArrayM1830v.m1838h(R.styleable.f1972W);
        if (drawableM1838h != null) {
            this.f3138d.setThumb(drawableM1838h);
        }
        m1426j(tintTypedArrayM1830v.m1837g(R.styleable.f1977X));
        if (tintTypedArrayM1830v.m1849s(R.styleable.f1987Z)) {
            this.f3141g = DrawableUtils.m1587e(tintTypedArrayM1830v.m1841k(R.styleable.f1987Z, -1), this.f3141g);
            this.f3143i = true;
        }
        if (tintTypedArrayM1830v.m1849s(R.styleable.f1982Y)) {
            this.f3140f = tintTypedArrayM1830v.m1833c(R.styleable.f1982Y);
            this.f3142h = true;
        }
        tintTypedArrayM1830v.m1850w();
        m1422f();
    }

    /* JADX INFO: renamed from: g */
    void m1423g(Canvas canvas) {
        if (this.f3139e != null) {
            int max = this.f3138d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f3139e.getIntrinsicWidth();
                int intrinsicHeight = this.f3139e.getIntrinsicHeight();
                int i3 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i4 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f3139e.setBounds(-i3, -i4, i3, i4);
                float width = ((this.f3138d.getWidth() - this.f3138d.getPaddingLeft()) - this.f3138d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f3138d.getPaddingLeft(), this.f3138d.getHeight() / 2);
                for (int i5 = 0; i5 <= max; i5++) {
                    this.f3139e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    void m1424h() {
        Drawable drawable = this.f3139e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f3138d.getDrawableState())) {
            this.f3138d.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: i */
    void m1425i() {
        Drawable drawable = this.f3139e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: renamed from: j */
    void m1426j(Drawable drawable) {
        Drawable drawable2 = this.f3139e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f3139e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f3138d);
            DrawableCompat.m27194m(drawable, ViewCompat.m27870F(this.f3138d));
            if (drawable.isStateful()) {
                drawable.setState(this.f3138d.getDrawableState());
            }
            m1422f();
        }
        this.f3138d.invalidate();
    }
}
