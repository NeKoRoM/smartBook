package androidx.transition;

import android.graphics.Matrix;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes7.dex */
class MatrixUtils {

    /* JADX INFO: renamed from: a */
    static final Matrix f47746a = new Matrix() { // from class: androidx.transition.MatrixUtils.1
        /* JADX INFO: renamed from: a */
        void m40946a() {
            throw new IllegalStateException("Matrix can not be modified");
        }

        @Override // android.graphics.Matrix
        public boolean postConcat(Matrix matrix) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f3) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postRotate(float f3, float f4, float f5) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f3, float f4) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postScale(float f3, float f4, float f5, float f6) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f3, float f4) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postSkew(float f3, float f4, float f5, float f6) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean postTranslate(float f3, float f4) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preConcat(Matrix matrix) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f3) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preRotate(float f3, float f4, float f5) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f3, float f4) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preScale(float f3, float f4, float f5, float f6) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f3, float f4) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preSkew(float f3, float f4, float f5, float f6) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean preTranslate(float f3, float f4) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public void reset() {
            m40946a();
        }

        @Override // android.graphics.Matrix
        public void set(Matrix matrix) {
            m40946a();
        }

        @Override // android.graphics.Matrix
        public boolean setConcat(Matrix matrix, Matrix matrix2) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setPolyToPoly(float[] fArr, int i3, float[] fArr2, int i4, int i5) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public boolean setRectToRect(RectF rectF, RectF rectF2, Matrix.ScaleToFit scaleToFit) {
            m40946a();
            return false;
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f3) {
            m40946a();
        }

        @Override // android.graphics.Matrix
        public void setRotate(float f3, float f4, float f5) {
            m40946a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f3, float f4) {
            m40946a();
        }

        @Override // android.graphics.Matrix
        public void setScale(float f3, float f4, float f5, float f6) {
            m40946a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f3, float f4) {
            m40946a();
        }

        @Override // android.graphics.Matrix
        public void setSinCos(float f3, float f4, float f5, float f6) {
            m40946a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f3, float f4) {
            m40946a();
        }

        @Override // android.graphics.Matrix
        public void setSkew(float f3, float f4, float f5, float f6) {
            m40946a();
        }

        @Override // android.graphics.Matrix
        public void setTranslate(float f3, float f4) {
            m40946a();
        }

        @Override // android.graphics.Matrix
        public void setValues(float[] fArr) {
            m40946a();
        }
    };
}
