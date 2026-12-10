package com.bytedance.sdk.openadsdk.core.p176wN;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.wN.vc */
/* JADX INFO: loaded from: classes9.dex */
public class C6825vc extends FrameLayout {
    private Drawable AlY;
    private ValueAnimator DSW;

    /* JADX INFO: renamed from: Sg */
    private int f67063Sg;
    private int YFl;
    private boolean qsH;

    /* JADX INFO: renamed from: tN */
    private Drawable f67064tN;

    /* JADX INFO: renamed from: vc */
    private boolean f67065vc;

    /* JADX INFO: renamed from: wN */
    private Drawable f67066wN;

    public C6825vc(Context context) {
        super(context);
        this.YFl = 100;
    }

    public C6825vc(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.YFl = 100;
    }

    private void YFl() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 10000);
        this.DSW = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(2000L);
        this.DSW.setRepeatCount(-1);
        this.DSW.setInterpolator(new LinearInterpolator());
        this.DSW.setRepeatMode(1);
        this.DSW.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.wN.vc.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C6825vc.this.setProgress(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        this.DSW.start();
        setMax(10000);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f67065vc = true;
        if (this.f67066wN != null) {
            YFl();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f67065vc = false;
        ValueAnimator valueAnimator = this.DSW;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.DSW.removeAllUpdateListeners();
            this.DSW = null;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NonNull View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (i3 != 0) {
            ValueAnimator valueAnimator = this.DSW;
            if (valueAnimator == null || this.qsH) {
                return;
            }
            this.qsH = true;
            valueAnimator.pause();
            return;
        }
        if (this.qsH) {
            this.qsH = false;
            ValueAnimator valueAnimator2 = this.DSW;
            if (valueAnimator2 != null) {
                valueAnimator2.resume();
            } else {
                YFl();
            }
        }
    }

    public void setIndeterminateDrawable(Drawable drawable) {
        this.f67066wN = drawable;
        setProgressDrawable(drawable);
        if (this.f67065vc && this.DSW == null) {
            YFl();
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(NjR.YFl(this, layoutParams));
    }

    public void setMax(int i3) {
        this.YFl = i3;
    }

    @Override // android.view.View
    public void setPadding(int i3, int i4, int i5, int i6) {
        super.setPaddingRelative(i3, i4, i5, i6);
    }

    public void setProgress(int i3) {
        this.f67063Sg = i3;
        Drawable drawable = this.f67064tN;
        if (drawable != null) {
            drawable.setLevel((int) ((i3 * 10000.0f) / this.YFl));
        }
    }

    public void setProgressDrawable(Drawable drawable) {
        this.AlY = drawable;
        setBackground(drawable);
        Drawable drawable2 = this.AlY;
        if (drawable2 instanceof LayerDrawable) {
            int numberOfLayers = ((LayerDrawable) drawable2).getNumberOfLayers();
            for (int i3 = 0; i3 < numberOfLayers; i3++) {
                Drawable drawable3 = ((LayerDrawable) this.AlY).getDrawable(i3);
                if ((drawable3 instanceof ScaleDrawable) || (drawable3 instanceof ClipDrawable)) {
                    this.f67064tN = drawable3;
                }
            }
        }
        Drawable drawable4 = this.AlY;
        if (drawable4 instanceof RotateDrawable) {
            this.f67064tN = drawable4;
        }
    }
}
