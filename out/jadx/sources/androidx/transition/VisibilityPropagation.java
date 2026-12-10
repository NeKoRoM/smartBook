package androidx.transition;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public abstract class VisibilityPropagation extends TransitionPropagation {

    /* JADX INFO: renamed from: a */
    private static final String[] f47931a = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    /* JADX INFO: renamed from: d */
    private static int m41117d(TransitionValues transitionValues, int i3) {
        int[] iArr;
        if (transitionValues == null || (iArr = (int[]) transitionValues.f47880a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i3];
    }

    @Override // androidx.transition.TransitionPropagation
    /* JADX INFO: renamed from: a */
    public void mo41049a(TransitionValues transitionValues) {
        View view = transitionValues.f47881b;
        Integer numValueOf = (Integer) transitionValues.f47880a.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        transitionValues.f47880a.put("android:visibilityPropagation:visibility", numValueOf);
        int[] iArr = {iRound, 0};
        view.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iRound + (view.getWidth() / 2);
        int iRound2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iRound2;
        iArr[1] = iRound2 + (view.getHeight() / 2);
        transitionValues.f47880a.put("android:visibilityPropagation:center", iArr);
    }

    @Override // androidx.transition.TransitionPropagation
    /* JADX INFO: renamed from: b */
    public String[] mo41050b() {
        return f47931a;
    }

    /* JADX INFO: renamed from: e */
    public int m41118e(TransitionValues transitionValues) {
        Integer num;
        if (transitionValues == null || (num = (Integer) transitionValues.f47880a.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: f */
    public int m41119f(TransitionValues transitionValues) {
        return m41117d(transitionValues, 0);
    }

    /* JADX INFO: renamed from: g */
    public int m41120g(TransitionValues transitionValues) {
        return m41117d(transitionValues, 1);
    }
}
