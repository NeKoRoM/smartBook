package com.bytedance.sdk.component.adexpress.p124vc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AlY extends View {
    private int AlY;
    private boolean DSW;

    /* JADX INFO: renamed from: GA */
    private float f64440GA;
    private List<Integer> NjR;

    /* JADX INFO: renamed from: Sg */
    private int f64441Sg;
    private int YFl;
    private float YoT;

    /* JADX INFO: renamed from: eT */
    private Paint f64442eT;

    /* JADX INFO: renamed from: nc */
    private Paint f64443nc;
    private int pDU;
    private List<Integer> qsH;

    /* JADX INFO: renamed from: tN */
    private float f64444tN;

    /* JADX INFO: renamed from: vc */
    private int f64445vc;

    /* JADX INFO: renamed from: wN */
    private float f64446wN;

    public AlY(Context context) {
        this(context, null);
    }

    public AlY(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public AlY(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.YFl = -1;
        this.f64441Sg = -65536;
        this.f64444tN = 18.0f;
        this.AlY = 3;
        this.f64446wN = 50.0f;
        this.f64445vc = 2;
        this.DSW = false;
        this.qsH = new ArrayList();
        this.NjR = new ArrayList();
        this.pDU = 24;
        m57350tN();
    }

    /* JADX INFO: renamed from: tN */
    private void m57350tN() {
        Paint paint = new Paint();
        this.f64443nc = paint;
        paint.setAntiAlias(true);
        this.f64443nc.setStrokeWidth(this.pDU);
        this.qsH.add(255);
        this.NjR.add(0);
        Paint paint2 = new Paint();
        this.f64442eT = paint2;
        paint2.setAntiAlias(true);
        this.f64442eT.setColor(Color.parseColor("#0FFFFFFF"));
        this.f64442eT.setStyle(Paint.Style.FILL);
    }

    /* JADX INFO: renamed from: Sg */
    public void m57351Sg() {
        this.DSW = false;
        this.NjR.clear();
        this.qsH.clear();
        this.qsH.add(255);
        this.NjR.add(0);
        invalidate();
    }

    public void YFl() {
        this.DSW = true;
        invalidate();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f64443nc.setShader(new LinearGradient(this.YoT, 0.0f, this.f64440GA, getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP));
        int i3 = 0;
        while (true) {
            if (i3 >= this.qsH.size()) {
                break;
            }
            Integer num = this.qsH.get(i3);
            this.f64443nc.setAlpha(num.intValue());
            Integer num2 = this.NjR.get(i3);
            if (this.f64444tN + num2.intValue() < this.f64446wN) {
                canvas.drawCircle(this.YoT, this.f64440GA, this.f64444tN + num2.intValue(), this.f64443nc);
            }
            if (num.intValue() > 0 && num2.intValue() < this.f64446wN) {
                this.qsH.set(i3, Integer.valueOf(num.intValue() - this.f64445vc > 0 ? num.intValue() - (this.f64445vc * 3) : 1));
                this.NjR.set(i3, Integer.valueOf(num2.intValue() + this.f64445vc));
            }
            i3++;
        }
        List<Integer> list = this.NjR;
        if (list.get(list.size() - 1).intValue() >= this.f64446wN / this.AlY) {
            this.qsH.add(255);
            this.NjR.add(0);
        }
        if (this.NjR.size() >= 3) {
            this.NjR.remove(0);
            this.qsH.remove(0);
        }
        this.f64443nc.setAlpha(255);
        this.f64443nc.setColor(this.f64441Sg);
        canvas.drawCircle(this.YoT, this.f64440GA, this.f64444tN, this.f64442eT);
        if (this.DSW) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        float f3 = i3 / 2.0f;
        this.YoT = f3;
        this.f64440GA = i4 / 2.0f;
        float f4 = f3 - (this.pDU / 2.0f);
        this.f64446wN = f4;
        this.f64444tN = f4 / 4.0f;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            invalidate();
        }
    }

    public void setColor(int i3) {
        this.YFl = i3;
    }

    public void setCoreColor(int i3) {
        this.f64441Sg = i3;
    }

    public void setCoreRadius(int i3) {
        this.f64444tN = i3;
    }

    public void setDiffuseSpeed(int i3) {
        this.f64445vc = i3;
    }

    public void setDiffuseWidth(int i3) {
        this.AlY = i3;
    }

    public void setMaxWidth(int i3) {
        this.f64446wN = i3;
    }
}
