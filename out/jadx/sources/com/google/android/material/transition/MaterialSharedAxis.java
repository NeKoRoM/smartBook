package com.google.android.material.transition;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.transition.TransitionValues;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes5.dex */
public final class MaterialSharedAxis extends MaterialVisibility<VisibilityAnimatorProvider> {

    /* JADX INFO: renamed from: X */
    private static final int f85316X = R.attr.f81192U;

    /* JADX INFO: renamed from: Y */
    private static final int f85317Y = R.attr.f81209f0;

    /* JADX INFO: loaded from: classes7.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Axis {
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    /* JADX INFO: renamed from: D0 */
    int mo78764D0(boolean z2) {
        return f85316X;
    }

    @Override // com.google.android.material.transition.MaterialVisibility
    /* JADX INFO: renamed from: E0 */
    int mo78765E0(boolean z2) {
        return f85317Y;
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
