package androidx.constraintlayout.compose;

import java.util.List;

/* JADX INFO: renamed from: androidx.constraintlayout.compose.c */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC1882c {
    /* JADX INFO: renamed from: a */
    public static void m24287a(DerivedConstraintSet derivedConstraintSet, State state, List list) {
        ConstraintSet constraintSetMo24057h = derivedConstraintSet.mo24057h();
        if (constraintSetMo24057h != null) {
            constraintSetMo24057h.mo24036j(state, list);
        }
        derivedConstraintSet.mo24058n(state);
    }
}
