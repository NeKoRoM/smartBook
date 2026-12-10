package com.mbridge.msdk.dycreator.baseview.cusview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.tools.C16489af;

/* JADX INFO: loaded from: classes8.dex */
public class MBridgeImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    private Xfermode f122366a;

    /* JADX INFO: renamed from: b */
    private int f122367b;

    /* JADX INFO: renamed from: c */
    private int f122368c;

    /* JADX INFO: renamed from: d */
    private int f122369d;

    /* JADX INFO: renamed from: e */
    private int f122370e;

    /* JADX INFO: renamed from: f */
    private int f122371f;

    /* JADX INFO: renamed from: g */
    private int f122372g;

    /* JADX INFO: renamed from: h */
    private int f122373h;

    /* JADX INFO: renamed from: i */
    private int f122374i;

    /* JADX INFO: renamed from: j */
    private int f122375j;

    /* JADX INFO: renamed from: k */
    private float[] f122376k;

    /* JADX INFO: renamed from: l */
    private float[] f122377l;

    /* JADX INFO: renamed from: m */
    private RectF f122378m;

    /* JADX INFO: renamed from: n */
    private RectF f122379n;

    /* JADX INFO: renamed from: o */
    private boolean f122380o;

    /* JADX INFO: renamed from: p */
    private boolean f122381p;

    /* JADX INFO: renamed from: q */
    private Path f122382q;

    /* JADX INFO: renamed from: r */
    private Paint f122383r;

    public MBridgeImageView(Context context) {
        this(context, null);
    }

    public MBridgeImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MBridgeImageView(Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f122382q = new Path();
        this.f122383r = new Paint();
        this.f122376k = new float[8];
        this.f122377l = new float[8];
        this.f122379n = new RectF();
        this.f122378m = new RectF();
        this.f122366a = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        try {
            canvas.saveLayer(this.f122378m, null, 31);
            int i3 = this.f122367b;
            int i4 = this.f122374i;
            int i5 = this.f122368c;
            canvas.scale(((i3 - (i4 * 2)) * 1.0f) / i3, ((i5 - (i4 * 2)) * 1.0f) / i5, i3 / 2.0f, i5 / 2.0f);
            super.onDraw(canvas);
            Paint paint = this.f122383r;
            if (paint != null) {
                paint.reset();
                this.f122383r.setAntiAlias(true);
                this.f122383r.setStyle(Paint.Style.FILL);
                this.f122383r.setXfermode(this.f122366a);
            }
            Path path = this.f122382q;
            if (path != null) {
                path.reset();
                this.f122382q.addRoundRect(this.f122378m, this.f122377l, Path.Direction.CCW);
            }
            canvas.drawPath(this.f122382q, this.f122383r);
            Paint paint2 = this.f122383r;
            if (paint2 != null) {
                paint2.setXfermode(null);
            }
            canvas.restore();
            if (this.f122380o) {
                int i6 = this.f122374i;
                int i7 = this.f122375j;
                RectF rectF = this.f122379n;
                float[] fArr = this.f122376k;
                try {
                    Path path2 = this.f122382q;
                    if (path2 != null) {
                        path2.reset();
                    }
                    Paint paint3 = this.f122383r;
                    if (paint3 != null) {
                        paint3.setStrokeWidth(i6);
                        this.f122383r.setColor(i7);
                        this.f122383r.setStyle(Paint.Style.STROKE);
                    }
                    Path path3 = this.f122382q;
                    if (path3 != null) {
                        path3.addRoundRect(rectF, fArr, Path.Direction.CCW);
                    }
                    canvas.drawPath(this.f122382q, this.f122383r);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        } catch (Exception e4) {
            C16489af.m112964a("MBridgeImageView", e4.getMessage());
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9;
        super.onSizeChanged(i3, i4, i5, i6);
        this.f122367b = i3;
        this.f122368c = i4;
        int i10 = 0;
        if (this.f122381p) {
            try {
                if (this.f122376k != null && this.f122377l != null) {
                    while (true) {
                        i7 = 2;
                        if (i10 >= 2) {
                            break;
                        }
                        float[] fArr = this.f122376k;
                        int i11 = this.f122370e;
                        fArr[i10] = i11;
                        this.f122377l[i10] = i11 - (this.f122374i / 2.0f);
                        i10++;
                    }
                    while (true) {
                        i8 = 4;
                        if (i7 >= 4) {
                            break;
                        }
                        float[] fArr2 = this.f122376k;
                        int i12 = this.f122371f;
                        fArr2[i7] = i12;
                        this.f122377l[i7] = i12 - (this.f122374i / 2.0f);
                        i7++;
                    }
                    while (true) {
                        if (i8 >= 6) {
                            break;
                        }
                        float[] fArr3 = this.f122376k;
                        int i13 = this.f122372g;
                        fArr3[i8] = i13;
                        this.f122377l[i8] = i13 - (this.f122374i / 2.0f);
                        i8++;
                    }
                    for (i9 = 6; i9 < 8; i9++) {
                        float[] fArr4 = this.f122376k;
                        int i14 = this.f122373h;
                        fArr4[i9] = i14;
                        this.f122377l[i9] = i14 - (this.f122374i / 2.0f);
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        } else if (this.f122376k != null && this.f122377l != null) {
            while (true) {
                try {
                    float[] fArr5 = this.f122376k;
                    if (i10 >= fArr5.length) {
                        break;
                    }
                    int i15 = this.f122369d;
                    fArr5[i10] = i15;
                    this.f122377l[i10] = i15 - (this.f122374i / 2.0f);
                    i10++;
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
        }
        RectF rectF = this.f122379n;
        if (rectF != null) {
            int i16 = this.f122374i;
            rectF.set(i16 / 2.0f, i16 / 2.0f, this.f122367b - (i16 / 2.0f), this.f122368c - (i16 / 2.0f));
        }
        RectF rectF2 = this.f122378m;
        if (rectF2 != null) {
            rectF2.set(0.0f, 0.0f, this.f122367b, this.f122368c);
        }
    }

    public void setBorder(int i3, int i4, int i5) {
        this.f122380o = true;
        this.f122374i = i4;
        this.f122375j = i5;
        this.f122369d = i3;
    }

    public void setCornerRadius(int i3) {
        this.f122369d = i3;
    }

    public void setCustomBorder(int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f122380o = true;
        this.f122381p = true;
        this.f122374i = i7;
        this.f122375j = i8;
        this.f122370e = i3;
        this.f122372g = i5;
        this.f122371f = i4;
        this.f122373h = i6;
    }
}
