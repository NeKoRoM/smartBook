package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes6.dex */
public abstract class VirtualLayout extends ConstraintHelper {

    /* JADX INFO: renamed from: l */
    private boolean f34877l;

    /* JADX INFO: renamed from: m */
    private boolean f34878m;

    public VirtualLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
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
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.f34702n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34786u1) {
                    this.f34877l = true;
                } else if (index == R.styleable.f34261B1) {
                    this.f34878m = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f34877l || this.f34878m) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i3 = 0; i3 < this.f33982c; i3++) {
                    View viewById = constraintLayout.getViewById(this.f33981b[i3]);
                    if (viewById != null) {
                        if (this.f34877l) {
                            viewById.setVisibility(visibility);
                        }
                        if (this.f34878m && elevation > 0.0f) {
                            viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        m26113h();
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        m26113h();
    }

    /* JADX INFO: renamed from: x */
    public void mo25566x(androidx.constraintlayout.core.widgets.VirtualLayout virtualLayout, int i3, int i4) {
    }
}
