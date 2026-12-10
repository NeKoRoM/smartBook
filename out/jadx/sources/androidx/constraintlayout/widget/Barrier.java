package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.HelperWidget;

/* JADX INFO: loaded from: classes.dex */
public class Barrier extends ConstraintHelper {

    /* JADX INFO: renamed from: l */
    private int f33960l;

    /* JADX INFO: renamed from: m */
    private int f33961m;

    /* JADX INFO: renamed from: n */
    private androidx.constraintlayout.core.widgets.Barrier f33962n;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    /* JADX INFO: renamed from: x */
    private void m26094x(ConstraintWidget constraintWidget, int i3, boolean z2) {
        this.f33961m = i3;
        if (z2) {
            int i4 = this.f33960l;
            if (i4 == 5) {
                this.f33961m = 1;
            } else if (i4 == 6) {
                this.f33961m = 0;
            }
        } else {
            int i5 = this.f33960l;
            if (i5 == 5) {
                this.f33961m = 0;
            } else if (i5 == 6) {
                this.f33961m = 1;
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.Barrier) {
            ((androidx.constraintlayout.core.widgets.Barrier) constraintWidget).m25179H1(this.f33961m);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f33962n.m25173B1();
    }

    public int getMargin() {
        return this.f33962n.m25175D1();
    }

    public int getType() {
        return this.f33960l;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: o */
    protected void mo25563o(AttributeSet attributeSet) {
        super.mo25563o(attributeSet);
        this.f33962n = new androidx.constraintlayout.core.widgets.Barrier();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.f34702n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34285D1) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.f34273C1) {
                    this.f33962n.m25178G1(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == R.styleable.f34297E1) {
                    this.f33962n.m25180I1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f33984f = this.f33962n;
        m26118w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: p */
    public void mo25564p(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        super.mo25564p(constraint, helperWidget, layoutParams, sparseArray);
        if (helperWidget instanceof androidx.constraintlayout.core.widgets.Barrier) {
            androidx.constraintlayout.core.widgets.Barrier barrier = (androidx.constraintlayout.core.widgets.Barrier) helperWidget;
            m26094x(barrier, constraint.f34106e.f34164h0, ((ConstraintWidgetContainer) helperWidget.m25243N()).m25357Y1());
            barrier.m25178G1(constraint.f34106e.f34180p0);
            barrier.m25180I1(constraint.f34106e.f34166i0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: q */
    public void mo25565q(ConstraintWidget constraintWidget, boolean z2) {
        m26094x(constraintWidget, this.f33960l, z2);
    }

    public void setAllowsGoneWidget(boolean z2) {
        this.f33962n.m25178G1(z2);
    }

    public void setDpMargin(int i3) {
        this.f33962n.m25180I1((int) ((i3 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i3) {
        this.f33962n.m25180I1(i3);
    }

    public void setType(int i3) {
        this.f33960l = i3;
    }
}
