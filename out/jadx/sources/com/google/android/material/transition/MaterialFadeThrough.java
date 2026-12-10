package com.google.android.material.transition;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.TransitionValues;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes.dex */
public final class MaterialFadeThrough extends MaterialVisibility<FadeThroughProvider> {

    /* JADX INFO: renamed from: X */
    private static final int f85314X = R.attr.f81192U;

    /* JADX INFO: renamed from: Y */
    private static final int f85315Y = R.attr.f81209f0;

    @Override // com.google.android.material.transition.MaterialVisibility
    /* JADX INFO: renamed from: D0 */
    int mo78764D0(boolean z2) {
        return f85314X;
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    /* JADX INFO: renamed from: E0 */
    int mo78765E0(boolean z2) {
        return f85315Y;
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
