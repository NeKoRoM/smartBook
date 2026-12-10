package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class MotionHelper extends ConstraintHelper implements MotionHelperInterface {

    /* JADX INFO: renamed from: l */
    private boolean f33567l;

    /* JADX INFO: renamed from: m */
    private boolean f33568m;

    /* JADX INFO: renamed from: n */
    private float f33569n;

    /* JADX INFO: renamed from: o */
    protected View[] f33570o;

    /* JADX INFO: renamed from: A */
    public void m25800A(MotionLayout motionLayout) {
    }

    /* JADX INFO: renamed from: B */
    public void m25801B(Canvas canvas) {
    }

    /* JADX INFO: renamed from: C */
    public void m25802C(Canvas canvas) {
    }

    /* JADX INFO: renamed from: D */
    public void mo25573D(MotionLayout motionLayout, HashMap map) {
    }

    /* JADX INFO: renamed from: E */
    public void m25803E(View view, float f3) {
    }

    /* JADX INFO: renamed from: a */
    public void mo25555a(MotionLayout motionLayout, int i3, int i4, float f3) {
    }

    /* JADX INFO: renamed from: b */
    public void mo25556b(MotionLayout motionLayout, int i3) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    /* JADX INFO: renamed from: c */
    public void mo25804c(MotionLayout motionLayout, int i3, int i4) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    /* JADX INFO: renamed from: d */
    public void mo25805d(MotionLayout motionLayout, int i3, boolean z2, float f3) {
    }

    public float getProgress() {
        return this.f33569n;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: o */
    protected void mo25563o(AttributeSet attributeSet) {
        super.mo25563o(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.f34376K8);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34399M8) {
                    this.f33567l = typedArrayObtainStyledAttributes.getBoolean(index, this.f33567l);
                } else if (index == R.styleable.f34388L8) {
                    this.f33568m = typedArrayObtainStyledAttributes.getBoolean(index, this.f33568m);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f3) {
        this.f33569n = f3;
        int i3 = 0;
        if (this.f33982c > 0) {
            this.f33570o = m26115n((ConstraintLayout) getParent());
            while (i3 < this.f33982c) {
                m25803E(this.f33570o[i3], f3);
                i3++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i3 < childCount) {
            View childAt = viewGroup.getChildAt(i3);
            if (!(childAt instanceof MotionHelper)) {
                m25803E(childAt, f3);
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: x */
    public boolean mo25574x() {
        return false;
    }

    /* JADX INFO: renamed from: y */
    public boolean m25806y() {
        return this.f33568m;
    }

    /* JADX INFO: renamed from: z */
    public boolean m25807z() {
        return this.f33567l;
    }
}
