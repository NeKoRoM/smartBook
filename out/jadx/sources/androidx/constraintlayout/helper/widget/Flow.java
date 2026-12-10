package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.VirtualLayout;

/* JADX INFO: loaded from: classes10.dex */
public class Flow extends VirtualLayout {

    /* JADX INFO: renamed from: n */
    private androidx.constraintlayout.core.widgets.Flow f33338n;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: o */
    protected void mo25563o(AttributeSet attributeSet) {
        super.mo25563o(attributeSet);
        this.f33338n = new androidx.constraintlayout.core.widgets.Flow();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.f34702n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34714o1) {
                    this.f33338n.m25404K2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.f34726p1) {
                    this.f33338n.m25454P1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.f34846z1) {
                    this.f33338n.m25459U1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.f34249A1) {
                    this.f33338n.m25456R1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.f34738q1) {
                    this.f33338n.m25457S1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.f34750r1) {
                    this.f33338n.m25460V1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.f34762s1) {
                    this.f33338n.m25458T1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.f34774t1) {
                    this.f33338n.m25455Q1(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.f34595e2) {
                    this.f33338n.m25409P2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.f34480U1) {
                    this.f33338n.m25398E2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.f34583d2) {
                    this.f33338n.m25408O2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.f34414O1) {
                    this.f33338n.m25411y2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.f34502W1) {
                    this.f33338n.m25400G2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.f34436Q1) {
                    this.f33338n.m25394A2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.f34524Y1) {
                    this.f33338n.m25402I2(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == R.styleable.f34458S1) {
                    this.f33338n.m25396C2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.f34403N1) {
                    this.f33338n.m25410x2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.f34491V1) {
                    this.f33338n.m25399F2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.f34425P1) {
                    this.f33338n.m25412z2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.f34513X1) {
                    this.f33338n.m25401H2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.f34559b2) {
                    this.f33338n.m25406M2(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R.styleable.f34447R1) {
                    this.f33338n.m25395B2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == R.styleable.f34547a2) {
                    this.f33338n.m25405L2(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == R.styleable.f34469T1) {
                    this.f33338n.m25397D2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.f34571c2) {
                    this.f33338n.m25407N2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R.styleable.f34535Z1) {
                    this.f33338n.m25403J2(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f33984f = this.f33338n;
        m26118w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onMeasure(int i3, int i4) {
        mo25566x(this.f33338n, i3, i4);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: p */
    public void mo25564p(ConstraintSet.Constraint constraint, HelperWidget helperWidget, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        super.mo25564p(constraint, helperWidget, layoutParams, sparseArray);
        if (helperWidget instanceof androidx.constraintlayout.core.widgets.Flow) {
            androidx.constraintlayout.core.widgets.Flow flow = (androidx.constraintlayout.core.widgets.Flow) helperWidget;
            int i3 = layoutParams.f34016Z;
            if (i3 != -1) {
                flow.m25404K2(i3);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: q */
    public void mo25565q(ConstraintWidget constraintWidget, boolean z2) {
        this.f33338n.m25440A1(z2);
    }

    public void setFirstHorizontalBias(float f3) {
        this.f33338n.m25410x2(f3);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i3) {
        this.f33338n.m25411y2(i3);
        requestLayout();
    }

    public void setFirstVerticalBias(float f3) {
        this.f33338n.m25412z2(f3);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i3) {
        this.f33338n.m25394A2(i3);
        requestLayout();
    }

    public void setHorizontalAlign(int i3) {
        this.f33338n.m25395B2(i3);
        requestLayout();
    }

    public void setHorizontalBias(float f3) {
        this.f33338n.m25396C2(f3);
        requestLayout();
    }

    public void setHorizontalGap(int i3) {
        this.f33338n.m25397D2(i3);
        requestLayout();
    }

    public void setHorizontalStyle(int i3) {
        this.f33338n.m25398E2(i3);
        requestLayout();
    }

    public void setLastHorizontalBias(float f3) {
        this.f33338n.m25399F2(f3);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i3) {
        this.f33338n.m25400G2(i3);
        requestLayout();
    }

    public void setLastVerticalBias(float f3) {
        this.f33338n.m25401H2(f3);
        requestLayout();
    }

    public void setLastVerticalStyle(int i3) {
        this.f33338n.m25402I2(i3);
        requestLayout();
    }

    public void setMaxElementsWrap(int i3) {
        this.f33338n.m25403J2(i3);
        requestLayout();
    }

    public void setOrientation(int i3) {
        this.f33338n.m25404K2(i3);
        requestLayout();
    }

    public void setPadding(int i3) {
        this.f33338n.m25454P1(i3);
        requestLayout();
    }

    public void setPaddingBottom(int i3) {
        this.f33338n.m25455Q1(i3);
        requestLayout();
    }

    public void setPaddingLeft(int i3) {
        this.f33338n.m25457S1(i3);
        requestLayout();
    }

    public void setPaddingRight(int i3) {
        this.f33338n.m25458T1(i3);
        requestLayout();
    }

    public void setPaddingTop(int i3) {
        this.f33338n.m25460V1(i3);
        requestLayout();
    }

    public void setVerticalAlign(int i3) {
        this.f33338n.m25405L2(i3);
        requestLayout();
    }

    public void setVerticalBias(float f3) {
        this.f33338n.m25406M2(f3);
        requestLayout();
    }

    public void setVerticalGap(int i3) {
        this.f33338n.m25407N2(i3);
        requestLayout();
    }

    public void setVerticalStyle(int i3) {
        this.f33338n.m25408O2(i3);
        requestLayout();
    }

    public void setWrapMode(int i3) {
        this.f33338n.m25409P2(i3);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    /* JADX INFO: renamed from: x */
    public void mo25566x(androidx.constraintlayout.core.widgets.VirtualLayout virtualLayout, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (virtualLayout == null) {
            setMeasuredDimension(0, 0);
        } else {
            virtualLayout.mo25164J1(mode, size, mode2, size2);
            setMeasuredDimension(virtualLayout.m25444E1(), virtualLayout.m25443D1());
        }
    }
}
