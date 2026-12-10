package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.animation.Positioning;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* JADX INFO: renamed from: k */
    private Map f85189k;

    public FabTransformationSheetBehavior() {
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: renamed from: m0 */
    private void m78709m0(View view, boolean z2) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z2) {
                this.f85189k = new HashMap(childCount);
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                boolean z3 = (childAt.getLayoutParams() instanceof CoordinatorLayout.LayoutParams) && (((CoordinatorLayout.LayoutParams) childAt.getLayoutParams()).m26304f() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z3) {
                    if (z2) {
                        this.f85189k.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        ViewCompat.m27873G0(childAt, 4);
                    } else {
                        Map map = this.f85189k;
                        if (map != null && map.containsKey(childAt)) {
                            ViewCompat.m27873G0(childAt, ((Integer) this.f85189k.get(childAt)).intValue());
                        }
                    }
                }
            }
            if (z2) {
                return;
            }
            this.f85189k = null;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    /* JADX INFO: renamed from: N */
    protected boolean mo78683N(View view, View view2, boolean z2, boolean z3) {
        m78709m0(view2, z2);
        return super.mo78683N(view, view2, z2, z3);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    /* JADX INFO: renamed from: k0 */
    protected FabTransformationBehavior.FabTransformationSpec mo78707k0(Context context, boolean z2) {
        int i3 = z2 ? R.animator.f81163h : R.animator.f81162g;
        FabTransformationBehavior.FabTransformationSpec fabTransformationSpec = new FabTransformationBehavior.FabTransformationSpec();
        fabTransformationSpec.f85182a = MotionSpec.m74737d(context, i3);
        fabTransformationSpec.f85183b = new Positioning(17, 0.0f, 0.0f);
        return fabTransformationSpec;
    }
}
