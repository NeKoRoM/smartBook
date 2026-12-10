package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.mbridge.msdk.foundation.controller.C16315c;

/* JADX INFO: loaded from: classes3.dex */
public class ProgressBar extends View implements InterfaceC16538c {

    /* JADX INFO: renamed from: a */
    Runnable f123672a;

    /* JADX INFO: renamed from: b */
    private float f123673b;

    /* JADX INFO: renamed from: c */
    private float f123674c;

    /* JADX INFO: renamed from: d */
    private float f123675d;

    /* JADX INFO: renamed from: e */
    private Drawable f123676e;

    /* JADX INFO: renamed from: f */
    private float f123677f;

    /* JADX INFO: renamed from: g */
    private long f123678g;

    /* JADX INFO: renamed from: h */
    private Handler f123679h;

    /* JADX INFO: renamed from: i */
    private Drawable f123680i;

    /* JADX INFO: renamed from: j */
    private int f123681j;

    /* JADX INFO: renamed from: k */
    private boolean f123682k;

    /* JADX INFO: renamed from: l */
    private boolean f123683l;

    /* JADX INFO: renamed from: m */
    private long f123684m;

    /* JADX INFO: renamed from: n */
    private float f123685n;

    /* JADX INFO: renamed from: o */
    private boolean f123686o;

    /* JADX INFO: renamed from: p */
    private InterfaceC16538c.a f123687p;

    /* JADX INFO: renamed from: q */
    private Drawable f123688q;

    /* JADX INFO: renamed from: r */
    private Rect f123689r;

    /* JADX INFO: renamed from: s */
    private Drawable f123690s;

    /* JADX INFO: renamed from: t */
    private float f123691t;

    /* JADX INFO: renamed from: u */
    private boolean f123692u;

    /* JADX INFO: renamed from: v */
    private int f123693v;

    /* JADX INFO: renamed from: w */
    private int f123694w;

    /* JADX INFO: renamed from: x */
    private int f123695x;

    /* JADX INFO: renamed from: y */
    private long f123696y;

    public ProgressBar(Context context) {
        super(context);
        this.f123672a = new Runnable() { // from class: com.mbridge.msdk.foundation.webview.ProgressBar.1
            @Override // java.lang.Runnable
            public final void run() {
                ProgressBar.this.invalidate();
            }
        };
        this.f123678g = 25L;
        this.f123679h = new Handler(Looper.getMainLooper());
        this.f123682k = false;
        this.f123685n = 0.95f;
        this.f123686o = false;
        this.f123689r = new Rect();
        setWillNotDraw(false);
    }

    public ProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f123672a = new Runnable() { // from class: com.mbridge.msdk.foundation.webview.ProgressBar.1
            @Override // java.lang.Runnable
            public final void run() {
                ProgressBar.this.invalidate();
            }
        };
        this.f123678g = 25L;
        this.f123679h = new Handler(Looper.getMainLooper());
        this.f123682k = false;
        this.f123685n = 0.95f;
        this.f123686o = false;
        this.f123689r = new Rect();
        setWillNotDraw(false);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        if (!this.f123682k) {
            this.f123682k = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j3 = this.f123686o ? 0L : jCurrentTimeMillis - this.f123684m;
        float fAbs = Math.abs(j3 / 1000.0f);
        this.f123675d = fAbs;
        this.f123684m = jCurrentTimeMillis;
        long j4 = this.f123696y + j3;
        this.f123696y = j4;
        boolean z2 = this.f123692u;
        float f3 = 0.4f;
        if (z2) {
            if (this.f123683l) {
                f3 = 1.0f;
            }
        } else if (j4 >= 2000) {
            f3 = 0.05f;
        } else if (this.f123694w != 1) {
            if (this.f123693v == 1) {
                if (!this.f123683l) {
                }
            } else if (!this.f123683l) {
                f3 = 0.05f;
            }
            f3 = 0.2f;
        } else if (this.f123683l) {
            f3 = 1.0f;
        }
        this.f123674c = f3;
        float f4 = this.f123673b + (f3 * fAbs);
        this.f123673b = f4;
        if (!z2) {
            float f5 = this.f123685n;
            if (f4 > f5) {
                this.f123673b = f5;
            }
        }
        this.f123689r.right = (int) (this.f123673b * this.f123691t);
        this.f123679h.removeCallbacksAndMessages(null);
        this.f123679h.postDelayed(this.f123672a, this.f123678g);
        super.draw(canvas);
        float f6 = this.f123675d;
        if (this.f123692u) {
            float f7 = this.f123677f;
            float f8 = this.f123691t;
            int i3 = (int) ((1.0f - (f7 / (f8 * 0.5f))) * 255.0f);
            if (i3 < 0) {
                i3 = 0;
            }
            if (f7 > f8 * 0.5f) {
                setVisible(false);
            }
            Drawable drawable3 = this.f123690s;
            if (drawable3 != null) {
                drawable3.setAlpha(i3);
            }
            Drawable drawable4 = this.f123676e;
            if (drawable4 != null) {
                drawable4.setAlpha(i3);
            }
            Drawable drawable5 = this.f123688q;
            if (drawable5 != null) {
                drawable5.setAlpha(i3);
            }
            canvas.save();
            canvas.translate(this.f123677f, 0.0f);
        }
        if (this.f123690s != null && this.f123688q != null) {
            int iWidth = (int) (this.f123689r.width() - (this.f123688q.getIntrinsicWidth() * 0.05f));
            Drawable drawable6 = this.f123690s;
            drawable6.setBounds(0, 0, iWidth, drawable6.getIntrinsicHeight());
            this.f123690s.draw(canvas);
        }
        if (this.f123692u && (drawable2 = this.f123676e) != null && this.f123688q != null) {
            int intrinsicWidth = drawable2.getIntrinsicWidth();
            Drawable drawable7 = this.f123676e;
            drawable7.setBounds(0, 0, intrinsicWidth, drawable7.getIntrinsicHeight());
            canvas.save();
            canvas.translate(-intrinsicWidth, 0.0f);
            this.f123676e.draw(canvas);
            canvas.restore();
        }
        if (this.f123688q != null) {
            canvas.save();
            canvas.translate(this.f123689r.width() - getWidth(), 0.0f);
            this.f123688q.draw(canvas);
            canvas.restore();
        }
        if (!this.f123692u && Math.abs(this.f123673b - this.f123685n) < 1.0E-5f && (drawable = this.f123680i) != null) {
            int i4 = (int) (this.f123681j + (f6 * 0.2f * this.f123691t));
            this.f123681j = i4;
            if (i4 + drawable.getIntrinsicWidth() >= this.f123689r.width()) {
                this.f123681j = -this.f123680i.getIntrinsicWidth();
            }
            canvas.save();
            canvas.translate(this.f123681j, 0.0f);
            this.f123680i.draw(canvas);
            canvas.restore();
        }
        if (this.f123692u) {
            canvas.restore();
        }
    }

    @Override // android.view.View
    public Bitmap getDrawingCache(boolean z2) {
        return null;
    }

    public float getProgress() {
        return this.f123673b;
    }

    public void initResource(boolean z2) {
        if (z2 || (this.f123680i == null && this.f123688q == null && this.f123690s == null && this.f123676e == null)) {
            Drawable drawable = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_highlight", "drawable", C16315c.m112030m().m111993g()));
            this.f123680i = drawable;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.f123680i.getIntrinsicHeight());
            }
            Drawable drawable2 = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_head", "drawable", C16315c.m112030m().m111993g()));
            this.f123688q = drawable2;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), this.f123688q.getIntrinsicHeight());
            }
            this.f123690s = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_tail", "drawable", C16315c.m112030m().m111993g()));
            this.f123676e = getResources().getDrawable(getResources().getIdentifier("mbridge_cm_end_animation", "drawable", C16315c.m112030m().m111993g()));
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.f123691t = getMeasuredWidth();
    }

    public void onThemeChange() {
        if (this.f123682k) {
            initResource(true);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        Drawable drawable = this.f123680i;
        if (drawable != null) {
            drawable.setBounds(0, 0, (int) (((double) drawable.getIntrinsicWidth()) * 1.5d), getHeight());
        }
        Drawable drawable2 = this.f123688q;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    public void setPaused(boolean z2) {
        this.f123686o = z2;
        if (z2) {
            return;
        }
        this.f123684m = System.currentTimeMillis();
    }

    public void setProgress(float f3, boolean z2) {
        if (!z2 || f3 < 1.0f) {
            return;
        }
        startEndAnimation();
    }

    public void setProgressBarListener(InterfaceC16538c.a aVar) {
        this.f123687p = aVar;
    }

    public void setProgressState(int i3) {
        if (i3 == 5) {
            this.f123693v = 1;
            this.f123694w = 0;
            this.f123695x = 0;
            this.f123696y = 0L;
            return;
        }
        if (i3 == 6) {
            this.f123694w = 1;
            if (this.f123695x == 1) {
                startEndAnimation();
            }
            this.f123696y = 0L;
            return;
        }
        if (i3 == 7) {
            startEndAnimation();
        } else {
            if (i3 != 8) {
                return;
            }
            this.f123695x = 1;
            if (this.f123694w == 1) {
                startEndAnimation();
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        if (i3 == 0) {
            InterfaceC16538c.a aVar = this.f123687p;
            if (aVar != null) {
                aVar.m113212a(true);
                return;
            }
            return;
        }
        InterfaceC16538c.a aVar2 = this.f123687p;
        if (aVar2 != null) {
            aVar2.m113212a(false);
        }
    }

    public void setVisible(boolean z2) {
        if (!z2) {
            setVisibility(4);
            return;
        }
        this.f123683l = true;
        this.f123684m = System.currentTimeMillis();
        this.f123675d = 0.0f;
        this.f123696y = 0L;
        this.f123692u = false;
        this.f123677f = 0.0f;
        this.f123673b = 0.0f;
        this.f123691t = getMeasuredWidth();
        this.f123686o = false;
        this.f123693v = 0;
        this.f123694w = 0;
        this.f123695x = 0;
        Drawable drawable = this.f123680i;
        if (drawable != null) {
            this.f123681j = -drawable.getIntrinsicWidth();
        } else {
            this.f123681j = 0;
        }
        Drawable drawable2 = this.f123690s;
        if (drawable2 != null) {
            drawable2.setAlpha(255);
        }
        Drawable drawable3 = this.f123676e;
        if (drawable3 != null) {
            drawable3.setAlpha(255);
        }
        Drawable drawable4 = this.f123688q;
        if (drawable4 != null) {
            drawable4.setAlpha(255);
        }
        setVisibility(0);
        invalidate();
    }

    public void startEndAnimation() {
        if (this.f123692u) {
            return;
        }
        this.f123692u = true;
        this.f123677f = 0.0f;
    }
}
