package com.google.android.material.carousel;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.math.MathUtils;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.ClampedCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.shape.ShapeableDelegate;

/* JADX INFO: loaded from: classes11.dex */
public class MaskableFrameLayout extends FrameLayout implements Maskable, Shapeable {

    /* JADX INFO: renamed from: b */
    private float f82738b;

    /* JADX INFO: renamed from: c */
    private final RectF f82739c;

    /* JADX INFO: renamed from: d */
    private OnMaskChangedListener f82740d;

    /* JADX INFO: renamed from: f */
    private ShapeAppearanceModel f82741f;

    /* JADX INFO: renamed from: g */
    private final ShapeableDelegate f82742g;

    /* JADX INFO: renamed from: h */
    private Boolean f82743h;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m75605c(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ CornerSize m75606d(CornerSize cornerSize) {
        return cornerSize instanceof AbsoluteCornerSize ? ClampedCornerSize.m77510b((AbsoluteCornerSize) cornerSize) : cornerSize;
    }

    /* JADX INFO: renamed from: e */
    private void m75607e() {
        this.f82742g.m77730e(this, this.f82739c);
        OnMaskChangedListener onMaskChangedListener = this.f82740d;
        if (onMaskChangedListener != null) {
            onMaskChangedListener.m75610a(this.f82739c);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m75608f() {
        if (this.f82738b != -1.0f) {
            float fM74722b = AnimationUtils.m74722b(0.0f, getWidth() / 2.0f, 0.0f, 1.0f, this.f82738b);
            setMaskRectF(new RectF(fM74722b, 0.0f, getWidth() - fM74722b, getHeight()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.f82742g.m77729d(canvas, new CanvasCompat.CanvasOperation() { // from class: com.google.android.material.carousel.d
            @Override // com.google.android.material.canvas.CanvasCompat.CanvasOperation
            /* JADX INFO: renamed from: a */
            public final void mo75372a(Canvas canvas2) {
                this.f82749a.m75605c(canvas2);
            }
        });
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        RectF rectF = this.f82739c;
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    @NonNull
    public RectF getMaskRectF() {
        return this.f82739c;
    }

    @Deprecated
    public float getMaskXPercentage() {
        return this.f82738b;
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f82741f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Boolean bool = this.f82743h;
        if (bool != null) {
            this.f82742g.m77732g(this, bool.booleanValue());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f82743h = Boolean.valueOf(this.f82742g.m77728b());
        this.f82742g.m77732g(this, true);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (this.f82738b != -1.0f) {
            m75608f();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f82739c.isEmpty() && motionEvent.getAction() == 0) {
            if (!this.f82739c.contains(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @RestrictTo
    @VisibleForTesting
    public void setForceCompatClipping(boolean z2) {
        this.f82742g.m77732g(this, z2);
    }

    @Override // com.google.android.material.carousel.Maskable
    public void setMaskRectF(@NonNull RectF rectF) {
        this.f82739c.set(rectF);
        m75607e();
    }

    @Deprecated
    public void setMaskXPercentage(float f3) {
        float fM27401a = MathUtils.m27401a(f3, 0.0f, 1.0f);
        if (this.f82738b != fM27401a) {
            this.f82738b = fM27401a;
            m75608f();
        }
    }

    public void setOnMaskChangedListener(@Nullable OnMaskChangedListener onMaskChangedListener) {
        this.f82740d = onMaskChangedListener;
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        ShapeAppearanceModel shapeAppearanceModelM77618y = shapeAppearanceModel.m77618y(new ShapeAppearanceModel.CornerSizeUnaryOperator() { // from class: com.google.android.material.carousel.c
            @Override // com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator
            /* JADX INFO: renamed from: a */
            public final CornerSize mo75614a(CornerSize cornerSize) {
                return MaskableFrameLayout.m75606d(cornerSize);
            }
        });
        this.f82741f = shapeAppearanceModelM77618y;
        this.f82742g.m77731f(this, shapeAppearanceModelM77618y);
    }
}
