package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.google.android.material.R;
import com.json.InterfaceC13347c3;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public class ForegroundLinearLayout extends LinearLayoutCompat {

    /* JADX INFO: renamed from: b */
    private Drawable f83661b;

    /* JADX INFO: renamed from: c */
    private final Rect f83662c;

    /* JADX INFO: renamed from: d */
    private final Rect f83663d;

    /* JADX INFO: renamed from: f */
    private int f83664f;

    /* JADX INFO: renamed from: g */
    protected boolean f83665g;

    /* JADX INFO: renamed from: h */
    boolean f83666h;

    public ForegroundLinearLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f83662c = new Rect();
        this.f83663d = new Rect();
        this.f83664f = 119;
        this.f83665g = true;
        this.f83666h = false;
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context, attributeSet, R.styleable.f81735L2, i3, 0, new int[0]);
        this.f83664f = typedArrayM77018i.getInt(R.styleable.f81757N2, this.f83664f);
        Drawable drawable = typedArrayM77018i.getDrawable(R.styleable.f81746M2);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f83665g = typedArrayM77018i.getBoolean(R.styleable.f81768O2, true);
        typedArrayM77018i.recycle();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f83661b;
        if (drawable != null) {
            if (this.f83666h) {
                this.f83666h = false;
                Rect rect = this.f83662c;
                Rect rect2 = this.f83663d;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f83665g) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f83664f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f3, float f4) {
        super.drawableHotspotChanged(f3, f4);
        Drawable drawable = this.f83661b;
        if (drawable != null) {
            drawable.setHotspot(f3, f4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f83661b;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f83661b.setState(getDrawableState());
    }

    @Override // android.view.View
    @Nullable
    public Drawable getForeground() {
        return this.f83661b;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f83664f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f83661b;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        this.f83666h = z2 | this.f83666h;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.f83666h = true;
    }

    @Override // android.view.View
    public void setForeground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f83661b;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f83661b);
            }
            this.f83661b = drawable;
            this.f83666h = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f83664f == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i3) {
        if (this.f83664f != i3) {
            if ((8388615 & i3) == 0) {
                i3 |= 8388611;
            }
            if ((i3 & InterfaceC13347c3.d.b.f99519j) == 0) {
                i3 |= 48;
            }
            this.f83664f = i3;
            if (i3 == 119 && this.f83661b != null) {
                this.f83661b.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f83661b;
    }
}
