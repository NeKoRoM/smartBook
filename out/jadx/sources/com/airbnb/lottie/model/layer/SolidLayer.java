package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: loaded from: classes8.dex */
public class SolidLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    private final RectF f51620D;

    /* JADX INFO: renamed from: E */
    private final Paint f51621E;

    /* JADX INFO: renamed from: F */
    private final float[] f51622F;

    /* JADX INFO: renamed from: G */
    private final Path f51623G;

    /* JADX INFO: renamed from: H */
    private final Layer f51624H;

    /* JADX INFO: renamed from: I */
    private BaseKeyframeAnimation f51625I;

    SolidLayer(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.f51620D = new RectF();
        LPaint lPaint = new LPaint();
        this.f51621E = lPaint;
        this.f51622F = new float[8];
        this.f51623G = new Path();
        this.f51624H = layer;
        lPaint.setAlpha(0);
        lPaint.setStyle(Paint.Style.FILL);
        lPaint.setColor(layer.m44107o());
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: a */
    public void mo43796a(RectF rectF, Matrix matrix, boolean z2) {
        super.mo43796a(rectF, matrix, z2);
        this.f51620D.set(0.0f, 0.0f, this.f51624H.m44109q(), this.f51624H.m44108p());
        this.f51552o.mapRect(this.f51620D);
        rectF.set(this.f51620D);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        super.mo43800g(obj, lottieValueCallback);
        if (obj == LottieProperty.f50991K) {
            if (lottieValueCallback == null) {
                this.f51625I = null;
            } else {
                this.f51625I = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo44085t(Canvas canvas, Matrix matrix, int i3) {
        int iAlpha = Color.alpha(this.f51624H.m44107o());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i3 / 255.0f) * (((iAlpha / 255.0f) * (this.f51561x.m43903h() == null ? 100 : ((Integer) this.f51561x.m43903h().mo43848h()).intValue())) / 100.0f) * 255.0f);
        this.f51621E.setAlpha(iIntValue);
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51625I;
        if (baseKeyframeAnimation != null) {
            this.f51621E.setColorFilter((ColorFilter) baseKeyframeAnimation.mo43848h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f51622F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f51624H.m44109q();
            float[] fArr2 = this.f51622F;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f51624H.m44109q();
            this.f51622F[5] = this.f51624H.m44108p();
            float[] fArr3 = this.f51622F;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f51624H.m44108p();
            matrix.mapPoints(this.f51622F);
            this.f51623G.reset();
            Path path = this.f51623G;
            float[] fArr4 = this.f51622F;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f51623G;
            float[] fArr5 = this.f51622F;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f51623G;
            float[] fArr6 = this.f51622F;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f51623G;
            float[] fArr7 = this.f51622F;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f51623G;
            float[] fArr8 = this.f51622F;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f51623G.close();
            canvas.drawPath(this.f51623G, this.f51621E);
        }
    }
}
