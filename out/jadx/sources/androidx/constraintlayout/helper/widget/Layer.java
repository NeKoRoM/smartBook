package androidx.constraintlayout.helper.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;

/* JADX INFO: loaded from: classes5.dex */
public class Layer extends ConstraintHelper {

    /* JADX INFO: renamed from: A */
    private float f33339A;

    /* JADX INFO: renamed from: B */
    private boolean f33340B;

    /* JADX INFO: renamed from: C */
    private boolean f33341C;

    /* JADX INFO: renamed from: l */
    private float f33342l;

    /* JADX INFO: renamed from: m */
    private float f33343m;

    /* JADX INFO: renamed from: n */
    private float f33344n;

    /* JADX INFO: renamed from: o */
    ConstraintLayout f33345o;

    /* JADX INFO: renamed from: p */
    private float f33346p;

    /* JADX INFO: renamed from: q */
    private float f33347q;

    /* JADX INFO: renamed from: r */
    protected float f33348r;

    /* JADX INFO: renamed from: s */
    protected float f33349s;

    /* JADX INFO: renamed from: t */
    protected float f33350t;

    /* JADX INFO: renamed from: u */
    protected float f33351u;

    /* JADX INFO: renamed from: v */
    protected float f33352v;

    /* JADX INFO: renamed from: w */
    protected float f33353w;

    /* JADX INFO: renamed from: x */
    boolean f33354x;

    /* JADX INFO: renamed from: y */
    View[] f33355y;

    /* JADX INFO: renamed from: z */
    private float f33356z;

    /* JADX INFO: renamed from: y */
    private void m25567y() {
        int i3;
        if (this.f33345o == null || (i3 = this.f33982c) == 0) {
            return;
        }
        View[] viewArr = this.f33355y;
        if (viewArr == null || viewArr.length != i3) {
            this.f33355y = new View[i3];
        }
        for (int i4 = 0; i4 < this.f33982c; i4++) {
            this.f33355y[i4] = this.f33345o.getViewById(this.f33981b[i4]);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m25568z() {
        if (this.f33345o == null) {
            return;
        }
        if (this.f33355y == null) {
            m25567y();
        }
        m25572x();
        double radians = Float.isNaN(this.f33344n) ? 0.0d : Math.toRadians(this.f33344n);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f3 = this.f33346p;
        float f4 = f3 * fCos;
        float f5 = this.f33347q;
        float f6 = (-f5) * fSin;
        float f7 = f3 * fSin;
        float f8 = f5 * fCos;
        for (int i3 = 0; i3 < this.f33982c; i3++) {
            View view = this.f33355y[i3];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top = (view.getTop() + view.getBottom()) / 2;
            float f9 = left - this.f33348r;
            float f10 = top - this.f33349s;
            float f11 = (((f4 * f9) + (f6 * f10)) - f9) + this.f33356z;
            float f12 = (((f9 * f7) + (f8 * f10)) - f10) + this.f33339A;
            view.setTranslationX(f11);
            view.setTranslationY(f12);
            view.setScaleY(this.f33347q);
            view.setScaleX(this.f33346p);
            if (!Float.isNaN(this.f33344n)) {
                view.setRotation(this.f33344n);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: j */
    protected void mo25569j(ConstraintLayout constraintLayout) {
        m26114i(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: o */
    protected void mo25563o(AttributeSet attributeSet) {
        super.mo25563o(attributeSet);
        this.f33985g = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.f34702n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34786u1) {
                    this.f33340B = true;
                } else if (index == R.styleable.f34261B1) {
                    this.f33341C = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f33345o = (ConstraintLayout) getParent();
        if (this.f33340B || this.f33341C) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i3 = 0; i3 < this.f33982c; i3++) {
                View viewById = this.f33345o.getViewById(this.f33981b[i3]);
                if (viewById != null) {
                    if (this.f33340B) {
                        viewById.setVisibility(visibility);
                    }
                    if (this.f33341C && elevation > 0.0f) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: r */
    public void mo25570r(ConstraintLayout constraintLayout) {
        m25567y();
        this.f33348r = Float.NaN;
        this.f33349s = Float.NaN;
        ConstraintWidget constraintWidgetM26126b = ((ConstraintLayout.LayoutParams) getLayoutParams()).m26126b();
        constraintWidgetM26126b.m25310r1(0);
        constraintWidgetM26126b.m25253S0(0);
        m25572x();
        layout(((int) this.f33352v) - getPaddingLeft(), ((int) this.f33353w) - getPaddingTop(), ((int) this.f33350t) + getPaddingRight(), ((int) this.f33351u) + getPaddingBottom());
        m25568z();
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        m26113h();
    }

    @Override // android.view.View
    public void setPivotX(float f3) {
        this.f33342l = f3;
        m25568z();
    }

    @Override // android.view.View
    public void setPivotY(float f3) {
        this.f33343m = f3;
        m25568z();
    }

    @Override // android.view.View
    public void setRotation(float f3) {
        this.f33344n = f3;
        m25568z();
    }

    @Override // android.view.View
    public void setScaleX(float f3) {
        this.f33346p = f3;
        m25568z();
    }

    @Override // android.view.View
    public void setScaleY(float f3) {
        this.f33347q = f3;
        m25568z();
    }

    @Override // android.view.View
    public void setTranslationX(float f3) {
        this.f33356z = f3;
        m25568z();
    }

    @Override // android.view.View
    public void setTranslationY(float f3) {
        this.f33339A = f3;
        m25568z();
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        m26113h();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: t */
    public void mo25571t(ConstraintLayout constraintLayout) {
        this.f33345o = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f33344n = rotation;
        } else {
            if (Float.isNaN(this.f33344n)) {
                return;
            }
            this.f33344n = rotation;
        }
    }

    /* JADX INFO: renamed from: x */
    protected void m25572x() {
        if (this.f33345o == null) {
            return;
        }
        if (this.f33354x || Float.isNaN(this.f33348r) || Float.isNaN(this.f33349s)) {
            if (!Float.isNaN(this.f33342l) && !Float.isNaN(this.f33343m)) {
                this.f33349s = this.f33343m;
                this.f33348r = this.f33342l;
                return;
            }
            View[] viewArrM26115n = m26115n(this.f33345o);
            int left = viewArrM26115n[0].getLeft();
            int top = viewArrM26115n[0].getTop();
            int right = viewArrM26115n[0].getRight();
            int bottom = viewArrM26115n[0].getBottom();
            for (int i3 = 0; i3 < this.f33982c; i3++) {
                View view = viewArrM26115n[i3];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.f33350t = right;
            this.f33351u = bottom;
            this.f33352v = left;
            this.f33353w = top;
            if (Float.isNaN(this.f33342l)) {
                this.f33348r = (left + right) / 2;
            } else {
                this.f33348r = this.f33342l;
            }
            if (Float.isNaN(this.f33343m)) {
                this.f33349s = (top + bottom) / 2;
            } else {
                this.f33349s = this.f33343m;
            }
        }
    }
}
