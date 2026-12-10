package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class NjR extends View {
    private static final int[] YFl = {Color.parseColor("#1AFFFFFF"), Color.parseColor("#4DFFFFFF"), Color.parseColor("#99FFFFFF")};
    private final ArrayList<YFl> AlY;
    private int DSW;
    private int NjR;

    /* JADX INFO: renamed from: Sg */
    private final RectF f67070Sg;
    private int qsH;

    /* JADX INFO: renamed from: tN */
    private final RectF f67071tN;

    /* JADX INFO: renamed from: vc */
    private final Paint f67072vc;

    /* JADX INFO: renamed from: wN */
    private final Paint f67073wN;

    /* JADX INFO: loaded from: classes5.dex */
    private static final class YFl {
        float AlY;

        /* JADX INFO: renamed from: Sg */
        public float f67074Sg;
        public Paint YFl;

        /* JADX INFO: renamed from: tN */
        float f67075tN;

        public YFl(Paint paint, float f3, float f4, float f5) {
            this.YFl = paint;
            this.f67074Sg = f3;
            this.f67075tN = f4;
            this.AlY = f5;
        }
    }

    public NjR(Context context) {
        super(context);
        this.f67070Sg = new RectF();
        this.f67071tN = new RectF();
        this.AlY = new ArrayList<>();
        this.f67072vc = new Paint();
        Paint paint = new Paint();
        this.f67073wN = paint;
        paint.setColor(Color.parseColor("#D9D9D9"));
    }

    private void YFl() {
        if (this.DSW <= 0) {
            return;
        }
        this.f67071tN.right = Math.max(this.NjR, (int) (((this.qsH * 1.0f) / 100.0f) * getWidth()));
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.f67070Sg;
        int i3 = this.DSW;
        canvas.drawRoundRect(rectF, i3, i3, this.f67073wN);
        RectF rectF2 = this.f67071tN;
        int i4 = this.DSW;
        canvas.drawRoundRect(rectF2, i4, i4, this.f67072vc);
        int iSave = canvas.save();
        canvas.translate(this.f67071tN.right - this.NjR, 0.0f);
        for (YFl yFl : this.AlY) {
            canvas.drawCircle(yFl.f67075tN, yFl.AlY, yFl.f67074Sg, yFl.YFl);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        int i7 = i4 / 2;
        this.DSW = i7;
        this.NjR = i7 * 5;
        float f3 = i3;
        float f4 = i4;
        this.f67070Sg.set(0.0f, 0.0f, f3, f4);
        this.f67071tN.set(0.0f, 0.0f, 0.0f, f4);
        this.f67072vc.setShader(new LinearGradient(0.0f, 0.0f, f3, f4, new int[]{Color.parseColor("#90C0FF"), Color.parseColor("#196BE4")}, (float[]) null, Shader.TileMode.CLAMP));
        this.AlY.clear();
        float f5 = this.DSW / 4.0f;
        for (int i8 : YFl) {
            Paint paint = new Paint();
            paint.setColor(i8);
            this.AlY.add(new YFl(paint, this.DSW / 2.0f, f5, f4 / 2.0f));
            f5 += (this.DSW / 2.0f) * 3.0f;
        }
        YFl();
    }

    public void setProgress(int i3) {
        int i4 = this.qsH;
        if (i4 == i3) {
            return;
        }
        if (i3 < 0) {
            i3 = 0;
        } else if (i3 > 100) {
            i3 = 100;
        }
        if (i4 == i3) {
            return;
        }
        this.qsH = i3;
        YFl();
    }
}
