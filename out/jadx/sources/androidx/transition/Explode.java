package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class Explode extends Visibility {

    /* JADX INFO: renamed from: V */
    private static final TimeInterpolator f47707V = new DecelerateInterpolator();

    /* JADX INFO: renamed from: W */
    private static final TimeInterpolator f47708W = new AccelerateInterpolator();

    /* JADX INFO: renamed from: U */
    private int[] f47709U;

    /* JADX INFO: renamed from: A0 */
    private static float m40905A0(float f3, float f4) {
        return (float) Math.sqrt((f3 * f3) + (f4 * f4));
    }

    /* JADX INFO: renamed from: B0 */
    private static float m40906B0(View view, int i3, int i4) {
        return m40905A0(Math.max(i3, view.getWidth() - i3), Math.max(i4, view.getHeight() - i4));
    }

    /* JADX INFO: renamed from: C0 */
    private void m40907C0(View view, Rect rect, int[] iArr) {
        int iCenterY;
        int width;
        view.getLocationOnScreen(this.f47709U);
        int[] iArr2 = this.f47709U;
        int i3 = iArr2[0];
        int i4 = iArr2[1];
        Rect rectM41029y = m41029y();
        if (rectM41029y == null) {
            width = (view.getWidth() / 2) + i3 + Math.round(view.getTranslationX());
            iCenterY = (view.getHeight() / 2) + i4 + Math.round(view.getTranslationY());
        } else {
            int iCenterX = rectM41029y.centerX();
            iCenterY = rectM41029y.centerY();
            width = iCenterX;
        }
        float fCenterX = rect.centerX() - width;
        float fCenterY = rect.centerY() - iCenterY;
        if (fCenterX == 0.0f && fCenterY == 0.0f) {
            fCenterX = ((float) (Math.random() * 2.0d)) - 1.0f;
            fCenterY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float fM40905A0 = m40905A0(fCenterX, fCenterY);
        float fM40906B0 = m40906B0(view, width - i3, iCenterY - i4);
        iArr[0] = Math.round((fCenterX / fM40905A0) * fM40906B0);
        iArr[1] = Math.round(fM40906B0 * (fCenterY / fM40905A0));
    }

    /* JADX INFO: renamed from: s0 */
    private void m40908s0(TransitionValues transitionValues) {
        View view = transitionValues.f47881b;
        view.getLocationOnScreen(this.f47709U);
        int[] iArr = this.f47709U;
        int i3 = iArr[0];
        int i4 = iArr[1];
        transitionValues.f47880a.put("android:explode:screenBounds", new Rect(i3, i4, view.getWidth() + i3, view.getHeight() + i4));
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(TransitionValues transitionValues) {
        super.mo40850h(transitionValues);
        m40908s0(transitionValues);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        super.mo40851m(transitionValues);
        m40908s0(transitionValues);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: v0 */
    public Animator mo40909v0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues2 == null) {
            return null;
        }
        Rect rect = (Rect) transitionValues2.f47880a.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        m40907C0(viewGroup, rect, this.f47709U);
        int[] iArr = this.f47709U;
        return TranslationAnimationCreator.m41071a(view, transitionValues2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, f47707V, this);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: x0 */
    public Animator mo40910x0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        float f3;
        float f4;
        if (transitionValues == null) {
            return null;
        }
        Rect rect = (Rect) transitionValues.f47880a.get("android:explode:screenBounds");
        int i3 = rect.left;
        int i4 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) transitionValues.f47881b.getTag(R.id.f47764i);
        if (iArr != null) {
            int i5 = iArr[0];
            f3 = (i5 - rect.left) + translationX;
            int i6 = iArr[1];
            f4 = (i6 - rect.top) + translationY;
            rect.offsetTo(i5, i6);
        } else {
            f3 = translationX;
            f4 = translationY;
        }
        m40907C0(viewGroup, rect, this.f47709U);
        int[] iArr2 = this.f47709U;
        return TranslationAnimationCreator.m41071a(view, transitionValues, i3, i4, translationX, translationY, f3 + iArr2[0], f4 + iArr2[1], f47708W, this);
    }
}
