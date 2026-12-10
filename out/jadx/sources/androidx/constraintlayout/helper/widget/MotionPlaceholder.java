package androidx.constraintlayout.helper.widget;

import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.Placeholder;
import androidx.constraintlayout.widget.VirtualLayout;

/* JADX INFO: loaded from: classes2.dex */
public class MotionPlaceholder extends VirtualLayout {

    /* JADX INFO: renamed from: n */
    Placeholder f33365n;

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: o */
    protected void mo25563o(AttributeSet attributeSet) {
        super.mo25563o(attributeSet);
        this.f33984f = new Placeholder();
        m26118w();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onMeasure(int i3, int i4) {
        mo25566x(this.f33365n, i3, i4);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: u */
    public void mo25575u(ConstraintWidgetContainer constraintWidgetContainer, Helper helper, SparseArray sparseArray) {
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
