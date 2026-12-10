package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.NjR.AlY.AbstractC5848a;
import com.bytedance.adsdk.ugeno.NjR.AlY.AbstractC5849b;
import com.bytedance.sdk.component.utils.C6135vc;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.wN */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class C6845wN extends ImageView {
    private int AlY;
    private boolean DSW;

    /* JADX INFO: renamed from: EH */
    private boolean f67149EH;

    /* JADX INFO: renamed from: GA */
    private volatile boolean f67150GA;
    private float NjR;

    /* JADX INFO: renamed from: Sg */
    private Movie f67151Sg;
    private int YFl;
    private int YoT;

    /* JADX INFO: renamed from: eT */
    private int f67152eT;

    /* JADX INFO: renamed from: nc */
    private float f67153nc;
    private boolean pDU;
    private float qsH;

    /* JADX INFO: renamed from: tN */
    private long f67154tN;

    /* JADX INFO: renamed from: vc */
    private boolean f67155vc;

    /* JADX INFO: renamed from: wN */
    private AnimatedImageDrawable f67156wN;

    public C6845wN(Context context) {
        super(context);
        this.f67155vc = Build.VERSION.SDK_INT >= 28;
        this.DSW = false;
        this.pDU = true;
        this.f67149EH = true;
        YFl();
    }

    private void AlY() {
        if (this.f67151Sg == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f67154tN == 0) {
            this.f67154tN = jUptimeMillis;
        }
        int iDuration = this.f67151Sg.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        if (this.f67149EH || Math.abs(iDuration - this.AlY) >= 60) {
            this.AlY = (int) ((jUptimeMillis - this.f67154tN) % ((long) iDuration));
        } else {
            this.AlY = iDuration;
            this.f67150GA = true;
        }
    }

    /* JADX INFO: renamed from: Sg */
    private AnimatedImageDrawable m59788Sg(int i3) {
        if (i3 != -1 && Build.VERSION.SDK_INT >= 28) {
            return YFl(ImageDecoder.createSource(getResources(), i3));
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    private AnimatedImageDrawable m59789Sg(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return YFl(m59790tN(bArr));
    }

    private Movie YFl(int i3) {
        try {
            return Movie.decodeStream(getResources().openRawResource(i3));
        } catch (Throwable unused) {
            return null;
        }
    }

    private Movie YFl(byte[] bArr) {
        try {
            return Movie.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            return null;
        }
    }

    private AnimatedImageDrawable YFl(ImageDecoder.Source source) {
        try {
            if (Build.VERSION.SDK_INT < 28) {
                return null;
            }
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source);
            setImageDrawable(drawableDecodeDrawable);
            if (AbstractC5848a.m56489a(drawableDecodeDrawable)) {
                AnimatedImageDrawable animatedImageDrawableM56490a = AbstractC5849b.m56490a(drawableDecodeDrawable);
                if (!this.f67150GA) {
                    animatedImageDrawableM56490a.start();
                }
                return animatedImageDrawableM56490a;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static File YFl(Context context, String str, String str2) {
        return C6135vc.YFl(context, C6863Sg.m59812tN(), str, str2);
    }

    private void YFl(Canvas canvas) {
        Movie movie = this.f67151Sg;
        if (movie == null) {
            return;
        }
        movie.setTime(this.AlY);
        float f3 = this.f67153nc;
        if (f3 == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.f67151Sg.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f3, f3);
            Movie movie2 = this.f67151Sg;
            float f4 = this.qsH;
            float f5 = this.f67153nc;
            movie2.draw(canvas, f4 / f5, this.NjR / f5);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: tN */
    private ImageDecoder.Source m59790tN(byte[] bArr) {
        FileOutputStream fileOutputStream;
        try {
            File fileYFl = YFl(getContext(), C6863Sg.m59812tN() ? "GIF_AD_CACHE/" : "/GIF_CACHE/", "TT_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileYFl);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT >= 28) {
                    ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(fileYFl);
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused) {
                    }
                    return sourceCreateSource;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    com.bytedance.sdk.component.utils.YoT.YFl("GifView", "GifView  getSourceByFile fail : ", th);
                    return null;
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused2) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        return null;
    }

    /* JADX INFO: renamed from: tN */
    private void m59791tN() {
        if (this.f67151Sg == null || this.f67155vc || !this.pDU) {
            return;
        }
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: Sg */
    public void m59792Sg() {
        if (this.f67151Sg == null || !this.f67150GA) {
            return;
        }
        this.f67150GA = false;
        if (!this.f67155vc) {
            this.f67154tN = SystemClock.uptimeMillis() - ((long) this.AlY);
            invalidate();
            return;
        }
        AnimatedImageDrawable animatedImageDrawable = this.f67156wN;
        if (animatedImageDrawable == null || animatedImageDrawable.isRunning()) {
            return;
        }
        this.f67156wN.start();
    }

    void YFl() {
        if (this.f67155vc) {
            return;
        }
        setLayerType(1, null);
    }

    public void YFl(int i3, boolean z2) {
        this.f67150GA = z2;
        this.YFl = i3;
        if (i3 != -1) {
            if (this.f67155vc) {
                this.f67156wN = m59788Sg(i3);
            } else {
                this.f67151Sg = YFl(i3);
            }
        }
    }

    public void YFl(byte[] bArr, boolean z2) {
        this.f67150GA = z2;
        if (bArr != null) {
            if (this.f67155vc) {
                this.f67156wN = m59789Sg(bArr);
            } else {
                this.f67151Sg = YFl(bArr);
            }
            m59791tN();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f67151Sg == null || this.f67155vc) {
            super.onDraw(canvas);
            return;
        }
        try {
            if (this.f67150GA) {
                YFl(canvas);
                return;
            }
            AlY();
            YFl(canvas);
            m59791tN();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("GifView", "onDraw->Throwable->", th);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        if (this.f67151Sg != null && !this.f67155vc) {
            this.qsH = (getWidth() - this.f67152eT) / 2.0f;
            this.NjR = (getHeight() - this.YoT) / 2.0f;
        }
        this.pDU = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i3, int i4) {
        Movie movie;
        int size;
        int size2;
        super.onMeasure(i3, i4);
        if (this.f67155vc || (movie = this.f67151Sg) == null) {
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.f67151Sg.height();
        float fMax = 1.0f / Math.max((View.MeasureSpec.getMode(i3) == 0 || iWidth <= (size2 = View.MeasureSpec.getSize(i3))) ? 1.0f : iWidth / size2, (View.MeasureSpec.getMode(i4) == 0 || iHeight <= (size = View.MeasureSpec.getSize(i4))) ? 1.0f : iHeight / size);
        this.f67153nc = fMax;
        int i5 = (int) (iWidth * fMax);
        this.f67152eT = i5;
        int i6 = (int) (iHeight * fMax);
        this.YoT = i6;
        setMeasuredDimension(i5, i6);
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i3) {
        super.onScreenStateChanged(i3);
        if (this.f67151Sg != null) {
            this.pDU = i3 == 1;
            m59791tN();
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    protected void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        if (this.f67151Sg != null) {
            this.pDU = i3 == 0;
            m59791tN();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        if (this.f67151Sg != null) {
            this.pDU = i3 == 0;
            m59791tN();
        }
    }

    public void setRepeatConfig(boolean z2) {
        AnimatedImageDrawable animatedImageDrawable;
        this.f67149EH = z2;
        if (z2) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 28 || (animatedImageDrawable = this.f67156wN) == null) {
                return;
            }
            animatedImageDrawable.setRepeatCount(0);
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("GifView", "setRepeatConfig error", e3);
        }
    }
}
