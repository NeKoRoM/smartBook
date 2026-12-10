package com.google.android.exoplayer2.p198ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: b */
    private final AspectRatioUpdateDispatcher f79491b;

    /* JADX INFO: renamed from: c */
    private AspectRatioListener f79492c;

    /* JADX INFO: renamed from: d */
    private float f79493d;

    /* JADX INFO: renamed from: f */
    private int f79494f;

    /* JADX INFO: loaded from: classes7.dex */
    public interface AspectRatioListener {
        /* JADX INFO: renamed from: a */
        void m72859a(float f3, float f4, boolean z2);
    }

    /* JADX INFO: loaded from: classes7.dex */
    private final class AspectRatioUpdateDispatcher implements Runnable {

        /* JADX INFO: renamed from: b */
        private float f79495b;

        /* JADX INFO: renamed from: c */
        private float f79496c;

        /* JADX INFO: renamed from: d */
        private boolean f79497d;

        /* JADX INFO: renamed from: f */
        private boolean f79498f;

        private AspectRatioUpdateDispatcher() {
        }

        /* JADX INFO: renamed from: a */
        public void m72860a(float f3, float f4, boolean z2) {
            this.f79495b = f3;
            this.f79496c = f4;
            this.f79497d = z2;
            if (this.f79498f) {
                return;
            }
            this.f79498f = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f79498f = false;
            if (AspectRatioFrameLayout.this.f79492c == null) {
                return;
            }
            AspectRatioFrameLayout.this.f79492c.m72859a(this.f79495b, this.f79496c, this.f79497d);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface ResizeMode {
    }

    public AspectRatioFrameLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f79494f = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f79689a, 0, 0);
            try {
                this.f79494f = typedArrayObtainStyledAttributes.getInt(R.styleable.f79690b, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f79491b = new AspectRatioUpdateDispatcher();
    }

    public int getResizeMode() {
        return this.f79494f;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        float f3;
        float f4;
        super.onMeasure(i3, i4);
        if (this.f79493d <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f5 = measuredWidth;
        float f6 = measuredHeight;
        float f7 = f5 / f6;
        float f8 = (this.f79493d / f7) - 1.0f;
        if (Math.abs(f8) <= 0.01f) {
            this.f79491b.m72860a(this.f79493d, f7, false);
            return;
        }
        int i5 = this.f79494f;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    f3 = this.f79493d;
                } else if (i5 == 4) {
                    if (f8 > 0.0f) {
                        f3 = this.f79493d;
                    } else {
                        f4 = this.f79493d;
                    }
                }
                measuredWidth = (int) (f6 * f3);
            } else {
                f4 = this.f79493d;
            }
            measuredHeight = (int) (f5 / f4);
        } else if (f8 > 0.0f) {
            f4 = this.f79493d;
            measuredHeight = (int) (f5 / f4);
        } else {
            f3 = this.f79493d;
            measuredWidth = (int) (f6 * f3);
        }
        this.f79491b.m72860a(this.f79493d, f7, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f3) {
        if (this.f79493d != f3) {
            this.f79493d = f3;
            requestLayout();
        }
    }

    public void setAspectRatioListener(@Nullable AspectRatioListener aspectRatioListener) {
        this.f79492c = aspectRatioListener;
    }

    public void setResizeMode(int i3) {
        if (this.f79494f != i3) {
            this.f79494f = i3;
            requestLayout();
        }
    }
}
