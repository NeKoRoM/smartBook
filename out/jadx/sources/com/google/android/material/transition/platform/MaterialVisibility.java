package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RequiresApi;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.transition.platform.VisibilityAnimatorProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
abstract class MaterialVisibility<P extends VisibilityAnimatorProvider> extends Visibility {

    /* JADX INFO: renamed from: b */
    private final VisibilityAnimatorProvider f85483b;

    /* JADX INFO: renamed from: c */
    private VisibilityAnimatorProvider f85484c;

    /* JADX INFO: renamed from: d */
    private final List f85485d;

    /* JADX INFO: renamed from: a */
    private static void m78868a(List list, VisibilityAnimatorProvider visibilityAnimatorProvider, ViewGroup viewGroup, View view, boolean z2) {
        if (visibilityAnimatorProvider == null) {
            return;
        }
        Animator animatorMo78806b = z2 ? visibilityAnimatorProvider.mo78806b(viewGroup, view) : visibilityAnimatorProvider.mo78805a(viewGroup, view);
        if (animatorMo78806b != null) {
            list.add(animatorMo78806b);
        }
    }

    /* JADX INFO: renamed from: b */
    private Animator m78869b(ViewGroup viewGroup, View view, boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        m78868a(arrayList, this.f85483b, viewGroup, view, z2);
        m78868a(arrayList, this.f85484c, viewGroup, view, z2);
        Iterator it = this.f85485d.iterator();
        while (it.hasNext()) {
            m78868a(arrayList, (VisibilityAnimatorProvider) it.next(), viewGroup, view, z2);
        }
        m78870f(viewGroup.getContext(), z2);
        AnimatorSetCompat.m74724a(animatorSet, arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: f */
    private void m78870f(Context context, boolean z2) {
        TransitionUtils.m78895r(this, context, mo78866d(z2));
        TransitionUtils.m78896s(this, context, mo78867e(z2), mo78865c(z2));
    }

    /* JADX INFO: renamed from: c */
    TimeInterpolator mo78865c(boolean z2) {
        return AnimationUtils.f82172b;
    }

    /* JADX INFO: renamed from: d */
    int mo78866d(boolean z2) {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    int mo78867e(boolean z2) {
        return 0;
    }

    @Override // android.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return m78869b(viewGroup, view, true);
    }

    @Override // android.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return m78869b(viewGroup, view, false);
    }
}
