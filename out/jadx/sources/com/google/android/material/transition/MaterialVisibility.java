package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.TransitionValues;
import androidx.transition.Visibility;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.transition.VisibilityAnimatorProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
abstract class MaterialVisibility<P extends VisibilityAnimatorProvider> extends Visibility {

    /* JADX INFO: renamed from: U */
    private final VisibilityAnimatorProvider f85318U;

    /* JADX INFO: renamed from: V */
    private VisibilityAnimatorProvider f85319V;

    /* JADX INFO: renamed from: W */
    private final List f85320W;

    /* JADX INFO: renamed from: A0 */
    private static void m78766A0(List list, VisibilityAnimatorProvider visibilityAnimatorProvider, ViewGroup viewGroup, View view, boolean z2) {
        if (visibilityAnimatorProvider == null) {
            return;
        }
        Animator animatorMo78716b = z2 ? visibilityAnimatorProvider.mo78716b(viewGroup, view) : visibilityAnimatorProvider.mo78715a(viewGroup, view);
        if (animatorMo78716b != null) {
            list.add(animatorMo78716b);
        }
    }

    /* JADX INFO: renamed from: B0 */
    private Animator m78767B0(ViewGroup viewGroup, View view, boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        m78766A0(arrayList, this.f85318U, viewGroup, view, z2);
        m78766A0(arrayList, this.f85319V, viewGroup, view, z2);
        Iterator it = this.f85320W.iterator();
        while (it.hasNext()) {
            m78766A0(arrayList, (VisibilityAnimatorProvider) it.next(), viewGroup, view, z2);
        }
        m78768F0(viewGroup.getContext(), z2);
        AnimatorSetCompat.m74724a(animatorSet, arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: F0 */
    private void m78768F0(Context context, boolean z2) {
        TransitionUtils.m78792q(this, context, mo78764D0(z2));
        TransitionUtils.m78793r(this, context, mo78765E0(z2), mo78763C0(z2));
    }

    /* JADX INFO: renamed from: C0 */
    TimeInterpolator mo78763C0(boolean z2) {
        return AnimationUtils.f82172b;
    }

    /* JADX INFO: renamed from: D0 */
    int mo78764D0(boolean z2) {
        return 0;
    }

    /* JADX INFO: renamed from: E0 */
    int mo78765E0(boolean z2) {
        return 0;
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: v0 */
    public Animator mo40909v0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return m78767B0(viewGroup, view, true);
    }

    @Override // androidx.transition.Visibility
    /* JADX INFO: renamed from: x0 */
    public Animator mo40910x0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return m78767B0(viewGroup, view, false);
    }
}
