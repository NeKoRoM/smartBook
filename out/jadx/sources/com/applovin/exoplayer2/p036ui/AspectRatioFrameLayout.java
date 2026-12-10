package com.applovin.exoplayer2.p036ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.applovin.sdk.C5388R;

/* JADX INFO: loaded from: classes13.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private final RunnableC4097c f52582a;

    /* JADX INFO: renamed from: b */
    private float f52583b;

    /* JADX INFO: renamed from: c */
    private int f52584c;

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.AspectRatioFrameLayout$b */
    public interface InterfaceC4096b {
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.AspectRatioFrameLayout$c */
    private final class RunnableC4097c implements Runnable {

        /* JADX INFO: renamed from: a */
        private float f52585a;

        /* JADX INFO: renamed from: b */
        private float f52586b;

        /* JADX INFO: renamed from: c */
        private boolean f52587c;

        /* JADX INFO: renamed from: d */
        private boolean f52588d;

        private RunnableC4097c() {
        }

        /* JADX INFO: renamed from: a */
        public void m45517a(float f3, float f4, boolean z2) {
            this.f52585a = f3;
            this.f52586b = f4;
            this.f52587c = z2;
            if (this.f52588d) {
                return;
            }
            this.f52588d = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f52588d = false;
            AspectRatioFrameLayout.m45516a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context) {
        this(context, null);
    }

    public AspectRatioFrameLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f52584c = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C5388R.styleable.AppLovinAspectRatioFrameLayout, 0, 0);
            try {
                this.f52584c = typedArrayObtainStyledAttributes.getInt(C5388R.styleable.AppLovinAspectRatioFrameLayout_al_resize_mode, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f52582a = new RunnableC4097c();
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ InterfaceC4096b m45516a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f52584c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        float f3;
        float f4;
        super.onMeasure(i3, i4);
        if (this.f52583b <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f5 = measuredWidth;
        float f6 = measuredHeight;
        float f7 = f5 / f6;
        float f8 = (this.f52583b / f7) - 1.0f;
        if (Math.abs(f8) <= 0.01f) {
            this.f52582a.m45517a(this.f52583b, f7, false);
            return;
        }
        int i5 = this.f52584c;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 == 2) {
                    f3 = this.f52583b;
                } else if (i5 == 4) {
                    if (f8 > 0.0f) {
                        f3 = this.f52583b;
                    } else {
                        f4 = this.f52583b;
                    }
                }
                measuredWidth = (int) (f6 * f3);
            } else {
                f4 = this.f52583b;
            }
            measuredHeight = (int) (f5 / f4);
        } else if (f8 > 0.0f) {
            f4 = this.f52583b;
            measuredHeight = (int) (f5 / f4);
        } else {
            f3 = this.f52583b;
            measuredWidth = (int) (f6 * f3);
        }
        this.f52582a.m45517a(this.f52583b, f7, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f3) {
        if (this.f52583b != f3) {
            this.f52583b = f3;
            requestLayout();
        }
    }

    public void setAspectRatioListener(@Nullable InterfaceC4096b interfaceC4096b) {
    }

    public void setResizeMode(int i3) {
        if (this.f52584c != i3) {
            this.f52584c = i3;
            requestLayout();
        }
    }
}
