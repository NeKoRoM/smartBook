package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: b */
    Drawable f83727b;

    /* JADX INFO: renamed from: c */
    Rect f83728c;

    /* JADX INFO: renamed from: d */
    private Rect f83729d;

    /* JADX INFO: renamed from: f */
    private boolean f83730f;

    /* JADX INFO: renamed from: g */
    private boolean f83731g;

    /* JADX INFO: renamed from: h */
    private boolean f83732h;

    /* JADX INFO: renamed from: i */
    private boolean f83733i;

    /* JADX INFO: renamed from: com.google.android.material.internal.ScrimInsetsFrameLayout$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C106941 implements OnApplyWindowInsetsListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ScrimInsetsFrameLayout f83734b;

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        /* JADX INFO: renamed from: a */
        public WindowInsetsCompat mo721a(View view, WindowInsetsCompat windowInsetsCompat) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = this.f83734b;
            if (scrimInsetsFrameLayout.f83728c == null) {
                scrimInsetsFrameLayout.f83728c = new Rect();
            }
            this.f83734b.f83728c.set(windowInsetsCompat.m28195k(), windowInsetsCompat.m28197m(), windowInsetsCompat.m28196l(), windowInsetsCompat.m28194j());
            this.f83734b.mo76977g(windowInsetsCompat);
            this.f83734b.setWillNotDraw(!windowInsetsCompat.m28198n() || this.f83734b.f83727b == null);
            ViewCompat.m27938m0(this.f83734b);
            return windowInsetsCompat.m28187c();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f83728c == null || this.f83727b == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f83730f) {
            this.f83729d.set(0, 0, width, this.f83728c.top);
            this.f83727b.setBounds(this.f83729d);
            this.f83727b.draw(canvas);
        }
        if (this.f83731g) {
            this.f83729d.set(0, height - this.f83728c.bottom, width, height);
            this.f83727b.setBounds(this.f83729d);
            this.f83727b.draw(canvas);
        }
        if (this.f83732h) {
            Rect rect = this.f83729d;
            Rect rect2 = this.f83728c;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f83727b.setBounds(this.f83729d);
            this.f83727b.draw(canvas);
        }
        if (this.f83733i) {
            Rect rect3 = this.f83729d;
            Rect rect4 = this.f83728c;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.f83727b.setBounds(this.f83729d);
            this.f83727b.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: g */
    protected void mo76977g(WindowInsetsCompat windowInsetsCompat) {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f83727b;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f83727b;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z2) {
        this.f83731g = z2;
    }

    public void setDrawLeftInsetForeground(boolean z2) {
        this.f83732h = z2;
    }

    public void setDrawRightInsetForeground(boolean z2) {
        this.f83733i = z2;
    }

    public void setDrawTopInsetForeground(boolean z2) {
        this.f83730f = z2;
    }

    public void setScrimInsetForeground(@Nullable Drawable drawable) {
        this.f83727b = drawable;
    }
}
