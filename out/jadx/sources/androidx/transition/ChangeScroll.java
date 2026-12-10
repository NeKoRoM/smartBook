package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public class ChangeScroll extends Transition {

    /* JADX INFO: renamed from: S */
    private static final String[] f47675S = {"android:changeScroll:x", "android:changeScroll:y"};

    /* JADX INFO: renamed from: s0 */
    private void m40885s0(TransitionValues transitionValues) {
        transitionValues.f47880a.put("android:changeScroll:x", Integer.valueOf(transitionValues.f47881b.getScrollX()));
        transitionValues.f47880a.put("android:changeScroll:y", Integer.valueOf(transitionValues.f47881b.getScrollY()));
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: N */
    public String[] mo40849N() {
        return f47675S;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(TransitionValues transitionValues) {
        m40885s0(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        m40885s0(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: q */
    public Animator mo40852q(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2 = null;
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        View view = transitionValues2.f47881b;
        int iIntValue = ((Integer) transitionValues.f47880a.get("android:changeScroll:x")).intValue();
        int iIntValue2 = ((Integer) transitionValues2.f47880a.get("android:changeScroll:x")).intValue();
        int iIntValue3 = ((Integer) transitionValues.f47880a.get("android:changeScroll:y")).intValue();
        int iIntValue4 = ((Integer) transitionValues2.f47880a.get("android:changeScroll:y")).intValue();
        if (iIntValue != iIntValue2) {
            view.setScrollX(iIntValue);
            objectAnimatorOfInt = ObjectAnimator.ofInt(view, "scrollX", iIntValue, iIntValue2);
        } else {
            objectAnimatorOfInt = null;
        }
        if (iIntValue3 != iIntValue4) {
            view.setScrollY(iIntValue3);
            objectAnimatorOfInt2 = ObjectAnimator.ofInt(view, "scrollY", iIntValue3, iIntValue4);
        }
        return TransitionUtils.m41068c(objectAnimatorOfInt, objectAnimatorOfInt2);
    }
}
