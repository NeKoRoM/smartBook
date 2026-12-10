package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class Constraints extends ViewGroup {

    /* JADX INFO: renamed from: b */
    ConstraintSet f34227b;

    /* JADX INFO: loaded from: classes8.dex */
    public static class LayoutParams extends ConstraintLayout.LayoutParams {

        /* JADX INFO: renamed from: A0 */
        public float f34228A0;

        /* JADX INFO: renamed from: B0 */
        public float f34229B0;

        /* JADX INFO: renamed from: C0 */
        public float f34230C0;

        /* JADX INFO: renamed from: D0 */
        public float f34231D0;

        /* JADX INFO: renamed from: E0 */
        public float f34232E0;

        /* JADX INFO: renamed from: F0 */
        public float f34233F0;

        /* JADX INFO: renamed from: G0 */
        public float f34234G0;

        /* JADX INFO: renamed from: H0 */
        public float f34235H0;

        /* JADX INFO: renamed from: I0 */
        public float f34236I0;

        /* JADX INFO: renamed from: J0 */
        public float f34237J0;

        /* JADX INFO: renamed from: x0 */
        public float f34238x0;

        /* JADX INFO: renamed from: y0 */
        public boolean f34239y0;

        /* JADX INFO: renamed from: z0 */
        public float f34240z0;

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f34238x0 = 1.0f;
            this.f34239y0 = false;
            this.f34240z0 = 0.0f;
            this.f34228A0 = 0.0f;
            this.f34229B0 = 0.0f;
            this.f34230C0 = 0.0f;
            this.f34231D0 = 1.0f;
            this.f34232E0 = 1.0f;
            this.f34233F0 = 0.0f;
            this.f34234G0 = 0.0f;
            this.f34235H0 = 0.0f;
            this.f34236I0 = 0.0f;
            this.f34237J0 = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f34238x0 = 1.0f;
            this.f34239y0 = false;
            this.f34240z0 = 0.0f;
            this.f34228A0 = 0.0f;
            this.f34229B0 = 0.0f;
            this.f34230C0 = 0.0f;
            this.f34231D0 = 1.0f;
            this.f34232E0 = 1.0f;
            this.f34233F0 = 0.0f;
            this.f34234G0 = 0.0f;
            this.f34235H0 = 0.0f;
            this.f34236I0 = 0.0f;
            this.f34237J0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f34428P4);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34439Q4) {
                    this.f34238x0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34238x0);
                } else if (index == R.styleable.f34562b5) {
                    this.f34240z0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34240z0);
                    this.f34239y0 = true;
                } else if (index == R.styleable.f34527Y4) {
                    this.f34229B0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34229B0);
                } else if (index == R.styleable.f34538Z4) {
                    this.f34230C0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34230C0);
                } else if (index == R.styleable.f34516X4) {
                    this.f34228A0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34228A0);
                } else if (index == R.styleable.f34494V4) {
                    this.f34231D0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34231D0);
                } else if (index == R.styleable.f34505W4) {
                    this.f34232E0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34232E0);
                } else if (index == R.styleable.f34450R4) {
                    this.f34233F0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34233F0);
                } else if (index == R.styleable.f34461S4) {
                    this.f34234G0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34234G0);
                } else if (index == R.styleable.f34472T4) {
                    this.f34235H0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34235H0);
                } else if (index == R.styleable.f34483U4) {
                    this.f34236I0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34236I0);
                } else if (index == R.styleable.f34550a5) {
                    this.f34237J0 = typedArrayObtainStyledAttributes.getFloat(index, this.f34237J0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public ConstraintSet getConstraintSet() {
        if (this.f34227b == null) {
            this.f34227b = new ConstraintSet();
        }
        this.f34227b.m26179r(this);
        return this.f34227b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
    }
}
