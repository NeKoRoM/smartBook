package com.airbnb.lottie.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;

/* JADX INFO: loaded from: classes14.dex */
public class ImageLayer extends BaseLayer {

    /* JADX INFO: renamed from: D */
    private final Paint f51573D;

    /* JADX INFO: renamed from: E */
    private final Rect f51574E;

    /* JADX INFO: renamed from: F */
    private final Rect f51575F;

    /* JADX INFO: renamed from: G */
    private final LottieImageAsset f51576G;

    /* JADX INFO: renamed from: H */
    private BaseKeyframeAnimation f51577H;

    /* JADX INFO: renamed from: I */
    private BaseKeyframeAnimation f51578I;

    ImageLayer(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.f51573D = new LPaint(3);
        this.f51574E = new Rect();
        this.f51575F = new Rect();
        this.f51576G = lottieDrawable.m43719L(layer.m44105m());
    }

    /* JADX INFO: renamed from: P */
    private Bitmap m44092P() {
        Bitmap bitmap;
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51578I;
        if (baseKeyframeAnimation != null && (bitmap = (Bitmap) baseKeyframeAnimation.mo43848h()) != null) {
            return bitmap;
        }
        Bitmap bitmapM43706D = this.f51553p.m43706D(this.f51554q.m44105m());
        if (bitmapM43706D != null) {
            return bitmapM43706D;
        }
        LottieImageAsset lottieImageAsset = this.f51576G;
        if (lottieImageAsset != null) {
            return lottieImageAsset.m43761a();
        }
        return null;
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    /* JADX INFO: renamed from: a */
    public void mo43796a(RectF rectF, Matrix matrix, boolean z2) {
        super.mo43796a(rectF, matrix, z2);
        if (this.f51576G != null) {
            float fM44350e = Utils.m44350e();
            rectF.set(0.0f, 0.0f, this.f51576G.m43765e() * fM44350e, this.f51576G.m43763c() * fM44350e);
            this.f51552o.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    /* JADX INFO: renamed from: g */
    public void mo43800g(Object obj, LottieValueCallback lottieValueCallback) {
        super.mo43800g(obj, lottieValueCallback);
        if (obj == LottieProperty.f50991K) {
            if (lottieValueCallback == null) {
                this.f51577H = null;
                return;
            } else {
                this.f51577H = new ValueCallbackKeyframeAnimation(lottieValueCallback);
                return;
            }
        }
        if (obj == LottieProperty.f50994N) {
            if (lottieValueCallback == null) {
                this.f51578I = null;
            } else {
                this.f51578I = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    /* JADX INFO: renamed from: t */
    public void mo44085t(Canvas canvas, Matrix matrix, int i3) {
        Bitmap bitmapM44092P = m44092P();
        if (bitmapM44092P == null || bitmapM44092P.isRecycled() || this.f51576G == null) {
            return;
        }
        float fM44350e = Utils.m44350e();
        this.f51573D.setAlpha(i3);
        BaseKeyframeAnimation baseKeyframeAnimation = this.f51577H;
        if (baseKeyframeAnimation != null) {
            this.f51573D.setColorFilter((ColorFilter) baseKeyframeAnimation.mo43848h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.f51574E.set(0, 0, bitmapM44092P.getWidth(), bitmapM44092P.getHeight());
        if (this.f51553p.m43721M()) {
            this.f51575F.set(0, 0, (int) (this.f51576G.m43765e() * fM44350e), (int) (this.f51576G.m43763c() * fM44350e));
        } else {
            this.f51575F.set(0, 0, (int) (bitmapM44092P.getWidth() * fM44350e), (int) (bitmapM44092P.getHeight() * fM44350e));
        }
        canvas.drawBitmap(bitmapM44092P, this.f51574E, this.f51575F, this.f51573D);
        canvas.restore();
    }
}
