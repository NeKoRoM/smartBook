package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.DSW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.C6035eT;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.animation.view.tN */
/* JADX INFO: loaded from: classes14.dex */
public class C6023tN {
    private int AlY;
    Paint YFl;

    /* JADX INFO: renamed from: vc */
    private int f64308vc;

    /* JADX INFO: renamed from: wN */
    private int f64309wN;

    /* JADX INFO: renamed from: Sg */
    Path f64306Sg = new Path();

    /* JADX INFO: renamed from: tN */
    Path f64307tN = new Path();

    public C6023tN() {
        Paint paint = new Paint();
        this.YFl = paint;
        paint.setAntiAlias(true);
    }

    public void YFl(Canvas canvas, IAnimation iAnimation, View view) {
        int iIntValue;
        String str;
        float[] fArrM57084Sg;
        int iIntValue2 = 0;
        if (iAnimation.getRippleValue() != 0.0f) {
            if (com.bytedance.sdk.component.adexpress.YFl.YFl.YFl.YFl().m57048tN() != null) {
                try {
                    str = (String) view.getTag(2097610712);
                    try {
                        fArrM57084Sg = DSW.m57084Sg(str);
                    } catch (Exception unused) {
                        fArrM57084Sg = null;
                    }
                } catch (Exception unused2) {
                    str = "";
                }
                if (str.startsWith("#")) {
                    this.YFl.setColor(Color.parseColor(str));
                    this.YFl.setAlpha(90);
                } else if (fArrM57084Sg != null) {
                    this.YFl.setColor(qsH.YFl(fArrM57084Sg[3] * (1.0f - iAnimation.getRippleValue()), fArrM57084Sg[0] / 256.0f, fArrM57084Sg[1] / 256.0f, fArrM57084Sg[2] / 256.0f));
                }
            }
            ((ViewGroup) view.getParent()).setClipChildren(true);
            int i3 = this.AlY;
            int i4 = this.f64309wN;
            canvas.drawCircle(i3, i4, Math.min(i3, i4) * 2 * iAnimation.getRippleValue(), this.YFl);
        }
        if (iAnimation.getShineValue() != 0.0f) {
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).setClipChildren(true);
            }
            if (view.getParent().getParent() != null) {
                ((ViewGroup) view.getParent().getParent()).setClipChildren(true);
            }
            this.f64306Sg.reset();
            try {
                iIntValue = ((Integer) view.getTag(2097610711)).intValue();
            } catch (Exception unused3) {
                iIntValue = 0;
            }
            if (iIntValue >= 0) {
                int shineValue = ((int) ((((this.AlY * 4) + (iIntValue * 2)) + (this.f64309wN * 2)) * iAnimation.getShineValue())) - ((this.f64309wN * 2) + iIntValue);
                float f3 = shineValue;
                int i5 = this.f64309wN;
                this.YFl.setShader(new LinearGradient(f3, 0.0f, ((iIntValue + i5) / 2) + shineValue, i5 / 2, new int[]{Color.parseColor("#20ffffff"), Color.parseColor("#60ffffff"), Color.parseColor("#65ffffff")}, (float[]) null, Shader.TileMode.MIRROR));
                this.YFl.setStrokeWidth(this.AlY * 2);
                Path path = this.f64307tN;
                if (path != null) {
                    canvas.clipPath(path, Region.Op.INTERSECT);
                }
                int i6 = shineValue + iIntValue;
                int i7 = this.f64309wN;
                canvas.drawLine(f3, 0.0f, i6 + i7, i7, this.YFl);
            }
        }
        if (iAnimation.getMarqueeValue() != 0.0f) {
            try {
                iIntValue2 = ((Integer) view.getTag(2097610709)).intValue();
            } catch (Exception unused4) {
            }
            if (iIntValue2 >= 0) {
                this.f64306Sg.reset();
                this.f64306Sg.moveTo(0.0f, 0.0f);
                this.f64306Sg.lineTo(this.AlY * 2, 0.0f);
                this.f64306Sg.lineTo(this.AlY * 2, this.f64309wN * 2);
                this.f64306Sg.lineTo(0.0f, this.f64309wN * 2);
                this.f64306Sg.lineTo(0.0f, 0.0f);
                this.YFl.setShader(new LinearGradient(0.0f, 0.0f, this.AlY * 2, this.f64309wN * 2, new int[]{(int) (iAnimation.getMarqueeValue() * (-65536.0f)), (int) ((1.0f - iAnimation.getMarqueeValue()) * (-65536.0f))}, (float[]) null, Shader.TileMode.CLAMP));
                this.YFl.setColor(-65536);
                this.YFl.setStyle(Paint.Style.STROKE);
                this.YFl.setStrokeWidth(iIntValue2);
                canvas.drawPath(this.f64306Sg, this.YFl);
            }
        }
    }

    public void YFl(View view, float f3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i3 = this.f64308vc;
        int i4 = (int) (i3 * f3);
        layoutParams.width = i4;
        view.setTranslationX((i3 - i4) / 2);
        if (view instanceof C6035eT) {
            int i5 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i5 >= viewGroup.getChildCount()) {
                    break;
                }
                viewGroup.getChildAt(i5).setTranslationX((-(this.f64308vc - layoutParams.width)) / 2);
                i5++;
            }
        }
        view.setLayoutParams(layoutParams);
    }

    public void YFl(View view, int i3, int i4) {
        String str;
        this.AlY = i3 / 2;
        this.f64309wN = i4 / 2;
        if (this.f64308vc == 0 && view.getLayoutParams().width > 0) {
            this.f64308vc = view.getLayoutParams().width;
        }
        try {
            str = (String) view.getTag(2097610710);
            try {
                this.f64307tN.addRoundRect(new RectF(0.0f, 0.0f, i3, i4), i4 / 2, i4 / 2, Path.Direction.CW);
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = "";
        }
        if (TtmlNode.RIGHT.equals(str)) {
            view.setPivotX(this.AlY * 2);
            view.setPivotY(this.f64309wN);
        } else if (TtmlNode.LEFT.equals(str)) {
            view.setPivotX(0.0f);
            view.setPivotY(this.f64309wN);
        } else {
            view.setPivotX(this.AlY);
            view.setPivotY(this.f64309wN);
        }
    }
}
