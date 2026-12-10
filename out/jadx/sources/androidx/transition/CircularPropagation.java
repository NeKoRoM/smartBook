package androidx.transition;

import android.graphics.Rect;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class CircularPropagation extends VisibilityPropagation {

    /* JADX INFO: renamed from: b */
    private float f47706b;

    /* JADX INFO: renamed from: h */
    private static float m40903h(float f3, float f4, float f5, float f6) {
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        return (float) Math.sqrt((f7 * f7) + (f8 * f8));
    }

    @Override // androidx.transition.TransitionPropagation
    /* JADX INFO: renamed from: c */
    public long mo40904c(ViewGroup viewGroup, Transition transition, TransitionValues transitionValues, TransitionValues transitionValues2) {
        int i3;
        int iRound;
        int iCenterX;
        if (transitionValues == null && transitionValues2 == null) {
            return 0L;
        }
        if (transitionValues2 == null || m41118e(transitionValues) == 0) {
            i3 = -1;
        } else {
            transitionValues = transitionValues2;
            i3 = 1;
        }
        int iM41119f = m41119f(transitionValues);
        int iM41120g = m41120g(transitionValues);
        Rect rectM41029y = transition.m41029y();
        if (rectM41029y != null) {
            iCenterX = rectM41029y.centerX();
            iRound = rectM41029y.centerY();
        } else {
            int[] iArr = new int[2];
            viewGroup.getLocationOnScreen(iArr);
            int iRound2 = Math.round(iArr[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            iRound = Math.round(iArr[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            iCenterX = iRound2;
        }
        float fM40903h = m40903h(iM41119f, iM41120g, iCenterX, iRound) / m40903h(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long jM41028x = transition.m41028x();
        if (jM41028x < 0) {
            jM41028x = 300;
        }
        return Math.round(((jM41028x * ((long) i3)) / this.f47706b) * fM40903h);
    }
}
