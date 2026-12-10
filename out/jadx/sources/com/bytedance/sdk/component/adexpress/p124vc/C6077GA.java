package com.bytedance.sdk.component.adexpress.p124vc;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.NjR.AlY.AbstractC5848a;
import com.bytedance.adsdk.ugeno.NjR.AlY.AbstractC5849b;
import com.bytedance.sdk.component.utils.YoT;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.vc.GA */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class C6077GA extends ImageView {
    private AnimatedImageDrawable AlY;
    private float DSW;

    /* JADX INFO: renamed from: GA */
    private boolean f64452GA;
    private float NjR;

    /* JADX INFO: renamed from: Sg */
    private long f64453Sg;
    private Movie YFl;
    private volatile boolean YoT;

    /* JADX INFO: renamed from: eT */
    private int f64454eT;

    /* JADX INFO: renamed from: nc */
    private int f64455nc;
    private boolean pDU;
    private float qsH;

    /* JADX INFO: renamed from: tN */
    private int f64456tN;

    /* JADX INFO: renamed from: vc */
    private boolean f64457vc;

    /* JADX INFO: renamed from: wN */
    private boolean f64458wN;

    public C6077GA(Context context) {
        super(context);
        this.f64458wN = Build.VERSION.SDK_INT >= 28;
        this.f64457vc = false;
        this.f64452GA = true;
        this.pDU = true;
        YFl();
    }

    /* JADX INFO: renamed from: Sg */
    private void m57358Sg() {
        if (this.YFl == null || this.f64458wN || !this.f64452GA) {
            return;
        }
        postInvalidateOnAnimation();
    }

    private void YFl(Canvas canvas) {
        Movie movie = this.YFl;
        if (movie == null) {
            return;
        }
        movie.setTime(this.f64456tN);
        float f3 = this.NjR;
        if (f3 == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.YFl.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f3, f3);
            Movie movie2 = this.YFl;
            float f4 = this.DSW;
            float f5 = this.NjR;
            movie2.draw(canvas, f4 / f5, this.qsH / f5);
        }
        canvas.restore();
    }

    private void setDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        setImageDrawable(drawable);
        if (Build.VERSION.SDK_INT >= 28 && AbstractC5848a.m56489a(drawable)) {
            AnimatedImageDrawable animatedImageDrawableM56490a = AbstractC5849b.m56490a(drawable);
            this.AlY = animatedImageDrawableM56490a;
            if (!this.YoT) {
                animatedImageDrawableM56490a.start();
            }
            if (!this.pDU) {
                animatedImageDrawableM56490a.setRepeatCount(0);
            }
        }
        m57358Sg();
    }

    /* JADX INFO: renamed from: tN */
    private void m57359tN() {
        if (this.YFl == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f64453Sg == 0) {
            this.f64453Sg = jUptimeMillis;
        }
        int iDuration = this.YFl.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        if (this.pDU || Math.abs(iDuration - this.f64456tN) >= 60) {
            this.f64456tN = (int) ((jUptimeMillis - this.f64453Sg) % ((long) iDuration));
        } else {
            this.f64456tN = iDuration;
            this.YoT = true;
        }
    }

    void YFl() {
        if (this.f64458wN) {
            return;
        }
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.YFl == null || this.f64458wN) {
            super.onDraw(canvas);
            return;
        }
        try {
            if (this.YoT) {
                YFl(canvas);
                return;
            }
            m57359tN();
            YFl(canvas);
            m57358Sg();
        } catch (Throwable th) {
            YoT.YFl("GifView", "onDraw->Throwable->", th);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        if (this.YFl != null && !this.f64458wN) {
            this.DSW = (getWidth() - this.f64455nc) / 2.0f;
            this.qsH = (getHeight() - this.f64454eT) / 2.0f;
        }
        this.f64452GA = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i3, int i4) {
        Movie movie;
        int size;
        int size2;
        super.onMeasure(i3, i4);
        if (this.f64458wN || (movie = this.YFl) == null) {
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.YFl.height();
        float fMax = 1.0f / Math.max((View.MeasureSpec.getMode(i3) == 0 || iWidth <= (size2 = View.MeasureSpec.getSize(i3))) ? 1.0f : iWidth / size2, (View.MeasureSpec.getMode(i4) == 0 || iHeight <= (size = View.MeasureSpec.getSize(i4))) ? 1.0f : iHeight / size);
        this.NjR = fMax;
        int i5 = (int) (iWidth * fMax);
        this.f64455nc = i5;
        int i6 = (int) (iHeight * fMax);
        this.f64454eT = i6;
        setMeasuredDimension(i5, i6);
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i3) {
        super.onScreenStateChanged(i3);
        if (this.YFl != null) {
            this.f64452GA = i3 == 1;
            m57358Sg();
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    protected void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (this.YFl != null) {
            this.f64452GA = i3 == 0;
            m57358Sg();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        if (this.YFl != null) {
            this.f64452GA = i3 == 0;
            m57358Sg();
        }
    }

    public void setRepeatConfig(boolean z2) {
        AnimatedImageDrawable animatedImageDrawable;
        this.pDU = z2;
        if (z2) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 28 || (animatedImageDrawable = this.AlY) == null) {
                return;
            }
            animatedImageDrawable.setRepeatCount(0);
        } catch (Exception e3) {
            YoT.YFl("GifView", "setRepeatConfig error", e3);
        }
    }
}
