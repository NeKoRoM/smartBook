package androidx.constraintlayout.utils.widget;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;

/* JADX INFO: loaded from: classes5.dex */
public class MotionTelltales extends MockView {

    /* JADX INFO: renamed from: k */
    private Paint f33954k;

    /* JADX INFO: renamed from: l */
    MotionLayout f33955l;

    /* JADX INFO: renamed from: m */
    float[] f33956m;

    /* JADX INFO: renamed from: n */
    Matrix f33957n;

    /* JADX INFO: renamed from: o */
    int f33958o;

    /* JADX INFO: renamed from: p */
    float f33959p;

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        getMatrix().invert(this.f33957n);
        if (this.f33955l == null) {
            ViewParent parent = getParent();
            if (parent instanceof MotionLayout) {
                this.f33955l = (MotionLayout) parent;
                return;
            }
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float[] fArr = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        for (int i3 = 0; i3 < 5; i3++) {
            float f3 = fArr[i3];
            for (int i4 = 0; i4 < 5; i4++) {
                float f4 = fArr[i4];
                this.f33955l.m25851Z(this, f4, f3, this.f33956m, this.f33958o);
                this.f33957n.mapVectors(this.f33956m);
                float f5 = width * f4;
                float f6 = height * f3;
                float[] fArr2 = this.f33956m;
                float f7 = fArr2[0];
                float f8 = this.f33959p;
                float f9 = f6 - (fArr2[1] * f8);
                this.f33957n.mapVectors(fArr2);
                canvas.drawLine(f5, f6, f5 - (f7 * f8), f9, this.f33954k);
            }
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        postInvalidate();
    }

    public void setText(CharSequence charSequence) {
        this.f33899h = charSequence.toString();
        requestLayout();
    }
}
