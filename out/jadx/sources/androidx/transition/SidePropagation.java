package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class SidePropagation extends VisibilityPropagation {

    /* JADX INFO: renamed from: b */
    private float f47773b;

    /* JADX INFO: renamed from: c */
    private int f47774c;

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    /* JADX INFO: renamed from: h */
    private int m40963h(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int i11 = this.f47774c;
        if (i11 == 8388611) {
            if (view.getLayoutDirection() == 1) {
                i11 = 5;
            } else {
                i11 = 3;
            }
        } else if (i11 == 8388613) {
            if (view.getLayoutDirection() == 1) {
                i11 = 3;
            } else {
                i11 = 5;
            }
        }
        if (i11 == 3) {
            return Math.abs(i6 - i4) + (i9 - i3);
        }
        if (i11 == 5) {
            return Math.abs(i6 - i4) + (i3 - i7);
        }
        if (i11 == 48) {
            return Math.abs(i5 - i3) + (i10 - i4);
        }
        if (i11 != 80) {
            return 0;
        }
        return Math.abs(i5 - i3) + (i4 - i8);
    }

    /* JADX INFO: renamed from: i */
    private int m40964i(ViewGroup viewGroup) {
        int i3 = this.f47774c;
        return (i3 == 3 || i3 == 5 || i3 == 8388611 || i3 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight();
    }

    @Override // androidx.transition.TransitionPropagation
    /* JADX INFO: renamed from: c */
    public long mo40904c(ViewGroup viewGroup, Transition transition, TransitionValues transitionValues, TransitionValues transitionValues2) {
        int i3;
        int iCenterX;
        int iCenterY;
        TransitionValues transitionValues3 = transitionValues;
        if (transitionValues3 == null && transitionValues2 == null) {
            return 0L;
        }
        Rect rectM41029y = transition.m41029y();
        if (transitionValues2 == null || m41118e(transitionValues3) == 0) {
            i3 = -1;
        } else {
            transitionValues3 = transitionValues2;
            i3 = 1;
        }
        int iM41119f = m41119f(transitionValues3);
        int iM41120g = m41120g(transitionValues3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(viewGroup.getTranslationX());
        int iRound2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = iRound + viewGroup.getWidth();
        int height = iRound2 + viewGroup.getHeight();
        if (rectM41029y != null) {
            iCenterX = rectM41029y.centerX();
            iCenterY = rectM41029y.centerY();
        } else {
            iCenterX = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
        }
        float fM40963h = m40963h(viewGroup, iM41119f, iM41120g, iCenterX, iCenterY, iRound, iRound2, width, height) / m40964i(viewGroup);
        long jM41028x = transition.m41028x();
        if (jM41028x < 0) {
            jM41028x = 300;
        }
        return Math.round(((jM41028x * ((long) i3)) / this.f47773b) * fM40963h);
    }
}
