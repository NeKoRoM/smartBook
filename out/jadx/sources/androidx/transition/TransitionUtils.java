package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes14.dex */
class TransitionUtils {

    /* JADX INFO: renamed from: a */
    private static final boolean f47876a;

    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Bitmap m41069a(Picture picture) {
            return Bitmap.createBitmap(picture);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class MatrixEvaluator implements TypeEvaluator<Matrix> {

        /* JADX INFO: renamed from: a */
        final float[] f47877a = new float[9];

        /* JADX INFO: renamed from: b */
        final float[] f47878b = new float[9];

        /* JADX INFO: renamed from: c */
        final Matrix f47879c = new Matrix();

        MatrixEvaluator() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Matrix evaluate(float f3, Matrix matrix, Matrix matrix2) {
            matrix.getValues(this.f47877a);
            matrix2.getValues(this.f47878b);
            for (int i3 = 0; i3 < 9; i3++) {
                float[] fArr = this.f47878b;
                float f4 = fArr[i3];
                float f5 = this.f47877a[i3];
                fArr[i3] = f5 + ((f4 - f5) * f3);
            }
            this.f47879c.setValues(this.f47878b);
            return this.f47879c;
        }
    }

    static {
        f47876a = Build.VERSION.SDK_INT >= 28;
    }

    /* JADX INFO: renamed from: a */
    static View m41066a(ViewGroup viewGroup, View view, View view2) {
        Matrix matrix = new Matrix();
        matrix.setTranslate(-view2.getScrollX(), -view2.getScrollY());
        ViewUtils.m41085h(view, matrix);
        ViewUtils.m41086i(viewGroup, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        matrix.mapRect(rectF);
        int iRound = Math.round(rectF.left);
        int iRound2 = Math.round(rectF.top);
        int iRound3 = Math.round(rectF.right);
        int iRound4 = Math.round(rectF.bottom);
        ImageView imageView = new ImageView(view.getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap bitmapM41067b = m41067b(view, matrix, rectF, viewGroup);
        if (bitmapM41067b != null) {
            imageView.setImageBitmap(bitmapM41067b);
        }
        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824));
        imageView.layout(iRound, iRound2, iRound3, iRound4);
        return imageView;
    }

    /* JADX INFO: renamed from: b */
    private static Bitmap m41067b(View view, Matrix matrix, RectF rectF, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        int iIndexOfChild;
        boolean zIsAttachedToWindow = view.isAttachedToWindow();
        boolean z2 = viewGroup != null && viewGroup.isAttachedToWindow();
        Bitmap bitmapCreateBitmap = null;
        if (zIsAttachedToWindow) {
            viewGroup2 = null;
            iIndexOfChild = 0;
        } else {
            if (!z2) {
                return null;
            }
            viewGroup2 = (ViewGroup) view.getParent();
            iIndexOfChild = viewGroup2.indexOfChild(view);
            viewGroup.getOverlay().add(view);
        }
        int iRound = Math.round(rectF.width());
        int iRound2 = Math.round(rectF.height());
        if (iRound > 0 && iRound2 > 0) {
            float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound2));
            int iRound3 = Math.round(iRound * fMin);
            int iRound4 = Math.round(iRound2 * fMin);
            matrix.postTranslate(-rectF.left, -rectF.top);
            matrix.postScale(fMin, fMin);
            if (f47876a) {
                Picture picture = new Picture();
                Canvas canvasBeginRecording = picture.beginRecording(iRound3, iRound4);
                canvasBeginRecording.concat(matrix);
                view.draw(canvasBeginRecording);
                picture.endRecording();
                bitmapCreateBitmap = Api28Impl.m41069a(picture);
            } else {
                bitmapCreateBitmap = Bitmap.createBitmap(iRound3, iRound4, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.concat(matrix);
                view.draw(canvas);
            }
        }
        if (!zIsAttachedToWindow) {
            viewGroup.getOverlay().remove(view);
            viewGroup2.addView(view, iIndexOfChild);
        }
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: c */
    static Animator m41068c(Animator animator, Animator animator2) {
        if (animator == null) {
            return animator2;
        }
        if (animator2 == null) {
            return animator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animator, animator2);
        return animatorSet;
    }
}
