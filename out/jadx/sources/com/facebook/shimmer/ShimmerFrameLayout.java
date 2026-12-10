package com.facebook.shimmer;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes14.dex */
public class ShimmerFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: b */
    private final Paint f69228b;

    /* JADX INFO: renamed from: c */
    private final ShimmerDrawable f69229c;

    /* JADX INFO: renamed from: d */
    private boolean f69230d;

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69228b = new Paint();
        this.f69229c = new ShimmerDrawable();
        this.f69230d = true;
        m61737a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private void m61737a(Context context, AttributeSet attributeSet) {
        setWillNotDraw(false);
        this.f69229c.setCallback(this);
        if (attributeSet == null) {
            m61738b(new Shimmer.AlphaHighlightBuilder().m61706a());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f69178a, 0, 0);
        try {
            m61738b(((typedArrayObtainStyledAttributes.hasValue(R.styleable.f69183f) && typedArrayObtainStyledAttributes.getBoolean(R.styleable.f69183f, false)) ? new Shimmer.ColorHighlightBuilder() : new Shimmer.AlphaHighlightBuilder()).mo61707c(typedArrayObtainStyledAttributes).m61706a());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public ShimmerFrameLayout m61738b(Shimmer shimmer) {
        this.f69229c.m61734d(shimmer);
        if (shimmer == null || !shimmer.f69213o) {
            setLayerType(0, null);
        } else {
            setLayerType(2, this.f69228b);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m61739c() {
        this.f69229c.m61735e();
    }

    /* JADX INFO: renamed from: d */
    public void m61740d() {
        this.f69229c.m61736f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f69230d) {
            this.f69229c.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f69229c.m61733b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m61740d();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        this.f69229c.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f69229c;
    }
}
