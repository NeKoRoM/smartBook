package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.TransitionValues;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;

/* JADX INFO: loaded from: classes12.dex */
public final class MaterialFade extends MaterialVisibility<FadeProvider> {

    /* JADX INFO: renamed from: X */
    private static final int f85310X = R.attr.f81196Y;

    /* JADX INFO: renamed from: Y */
    private static final int f85311Y = R.attr.f81201b0;

    /* JADX INFO: renamed from: Z */
    private static final int f85312Z = R.attr.f81207e0;

    /* JADX INFO: renamed from: a0 */
    private static final int f85313a0 = R.attr.f81205d0;

    @Override // com.google.android.material.transition.MaterialVisibility
    /* JADX INFO: renamed from: C0 */
    TimeInterpolator mo78763C0(boolean z2) {
        return AnimationUtils.f82171a;
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    /* JADX INFO: renamed from: D0 */
    int mo78764D0(boolean z2) {
        return z2 ? f85310X : f85311Y;
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    /* JADX INFO: renamed from: E0 */
    int mo78765E0(boolean z2) {
        return z2 ? f85312Z : f85313a0;
    }

    @Override // com.google.android.material.transition.MaterialVisibility, androidx.transition.Visibility
    /* JADX INFO: renamed from: v0 */
    public /* bridge */ /* synthetic */ Animator mo40909v0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.mo40909v0(viewGroup, view, transitionValues, transitionValues2);
    }

    @Override // com.google.android.material.transition.MaterialVisibility, androidx.transition.Visibility
    /* JADX INFO: renamed from: x0 */
    public /* bridge */ /* synthetic */ Animator mo40910x0(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.mo40910x0(viewGroup, view, transitionValues, transitionValues2);
    }
}
