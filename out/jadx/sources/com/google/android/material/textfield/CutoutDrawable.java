package com.google.android.material.textfield;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;

/* JADX INFO: loaded from: classes8.dex */
class CutoutDrawable extends MaterialShapeDrawable {

    /* JADX INFO: renamed from: B */
    CutoutDrawableState f84788B;

    private static final class CutoutDrawableState extends MaterialShapeDrawable.MaterialShapeDrawableState {

        /* JADX INFO: renamed from: w */
        private final RectF f84789w;

        private CutoutDrawableState(ShapeAppearanceModel shapeAppearanceModel, RectF rectF) {
            super(shapeAppearanceModel, null);
            this.f84789w = rectF;
        }

        private CutoutDrawableState(CutoutDrawableState cutoutDrawableState) {
            super(cutoutDrawableState);
            this.f84789w = cutoutDrawableState.f84789w;
        }

        @Override // com.google.android.material.shape.MaterialShapeDrawable.MaterialShapeDrawableState, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            CutoutDrawable cutoutDrawableM78200s0 = CutoutDrawable.m78200s0(this);
            cutoutDrawableM78200s0.invalidateSelf();
            return cutoutDrawableM78200s0;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static class ImplApi14 extends CutoutDrawable {

        /* JADX INFO: renamed from: C */
        private Paint f84790C;

        /* JADX INFO: renamed from: D */
        private int f84791D;

        /* JADX INFO: renamed from: A0 */
        private void m78206A0(Canvas canvas) {
            this.f84791D = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
        }

        /* JADX INFO: renamed from: B0 */
        private boolean m78207B0(Drawable.Callback callback) {
            return callback instanceof View;
        }

        /* JADX INFO: renamed from: x0 */
        private Paint m78208x0() {
            if (this.f84790C == null) {
                Paint paint = new Paint(1);
                this.f84790C = paint;
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
                this.f84790C.setColor(-1);
                this.f84790C.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
            }
            return this.f84790C;
        }

        /* JADX INFO: renamed from: y0 */
        private void m78209y0(Canvas canvas) {
            if (m78207B0(getCallback())) {
                return;
            }
            canvas.restoreToCount(this.f84791D);
        }

        /* JADX INFO: renamed from: z0 */
        private void m78210z0(Canvas canvas) {
            Drawable.Callback callback = getCallback();
            if (!m78207B0(callback)) {
                m78206A0(canvas);
                return;
            }
            View view = (View) callback;
            if (view.getLayerType() != 2) {
                view.setLayerType(2, null);
            }
        }

        @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            m78210z0(canvas);
            super.draw(canvas);
            m78209y0(canvas);
        }

        @Override // com.google.android.material.shape.MaterialShapeDrawable
        /* JADX INFO: renamed from: r */
        protected void mo77576r(Canvas canvas) {
            super.mo77576r(canvas);
            canvas.drawRect(this.f84788B.f84789w, m78208x0());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @TargetApi(18)
    private static class ImplApi18 extends CutoutDrawable {
        ImplApi18(CutoutDrawableState cutoutDrawableState) {
            super(cutoutDrawableState);
        }

        @Override // com.google.android.material.shape.MaterialShapeDrawable
        /* JADX INFO: renamed from: r */
        protected void mo77576r(Canvas canvas) {
            if (this.f84788B.f84789w.isEmpty()) {
                super.mo77576r(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.f84788B.f84789w);
            } else {
                canvas.clipRect(this.f84788B.f84789w, Region.Op.DIFFERENCE);
            }
            super.mo77576r(canvas);
            canvas.restore();
        }
    }

    private CutoutDrawable(CutoutDrawableState cutoutDrawableState) {
        super(cutoutDrawableState);
        this.f84788B = cutoutDrawableState;
    }

    /* JADX INFO: renamed from: r0 */
    static CutoutDrawable m78199r0(ShapeAppearanceModel shapeAppearanceModel) {
        if (shapeAppearanceModel == null) {
            shapeAppearanceModel = new ShapeAppearanceModel();
        }
        return m78200s0(new CutoutDrawableState(shapeAppearanceModel, new RectF()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static CutoutDrawable m78200s0(CutoutDrawableState cutoutDrawableState) {
        return new ImplApi18(cutoutDrawableState);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f84788B = new CutoutDrawableState(this.f84788B);
        return this;
    }

    /* JADX INFO: renamed from: t0 */
    boolean m78201t0() {
        return !this.f84788B.f84789w.isEmpty();
    }

    /* JADX INFO: renamed from: u0 */
    void m78202u0() {
        m78203v0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: v0 */
    void m78203v0(float f3, float f4, float f5, float f6) {
        if (f3 == this.f84788B.f84789w.left && f4 == this.f84788B.f84789w.top && f5 == this.f84788B.f84789w.right && f6 == this.f84788B.f84789w.bottom) {
            return;
        }
        this.f84788B.f84789w.set(f3, f4, f5, f6);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: w0 */
    void m78204w0(RectF rectF) {
        m78203v0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
