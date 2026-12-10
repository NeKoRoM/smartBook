package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.transition.TransitionValues;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RequiresApi;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;

/* JADX INFO: loaded from: classes10.dex */
@RequiresApi
public final class MaterialFade extends MaterialVisibility<FadeProvider> {

    /* JADX INFO: renamed from: f */
    private static final int f85475f = R.attr.f81196Y;

    /* JADX INFO: renamed from: g */
    private static final int f85476g = R.attr.f81201b0;

    /* JADX INFO: renamed from: h */
    private static final int f85477h = R.attr.f81207e0;

    /* JADX INFO: renamed from: i */
    private static final int f85478i = R.attr.f81205d0;

    @Override // com.google.android.material.transition.platform.MaterialVisibility
    /* JADX INFO: renamed from: c */
    TimeInterpolator mo78865c(boolean z2) {
        return AnimationUtils.f82171a;
    }

    @Override // com.google.android.material.transition.platform.MaterialVisibility
    /* JADX INFO: renamed from: d */
    int mo78866d(boolean z2) {
        return z2 ? f85475f : f85476g;
    }

    @Override // com.google.android.material.transition.platform.MaterialVisibility
    /* JADX INFO: renamed from: e */
    int mo78867e(boolean z2) {
        return z2 ? f85477h : f85478i;
    }

    @Override // com.google.android.material.transition.platform.MaterialVisibility, android.transition.Visibility
    public /* bridge */ /* synthetic */ Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onAppear(viewGroup, view, transitionValues, transitionValues2);
    }

    @Override // com.google.android.material.transition.platform.MaterialVisibility, android.transition.Visibility
    public /* bridge */ /* synthetic */ Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return super.onDisappear(viewGroup, view, transitionValues, transitionValues2);
    }
}
