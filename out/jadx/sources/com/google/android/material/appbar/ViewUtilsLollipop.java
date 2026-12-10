package com.google.android.material.appbar;

import android.R;
import android.animation.AnimatorInflater;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.RequiresApi;
import com.google.android.material.internal.ThemeEnforcement;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
class ViewUtilsLollipop {

    /* JADX INFO: renamed from: a */
    private static final int[] f82285a = {R.attr.stateListAnimator};

    /* JADX INFO: renamed from: a */
    static void m74886a(View view) {
        view.setOutlineProvider(ViewOutlineProvider.BOUNDS);
    }

    /* JADX INFO: renamed from: b */
    static void m74887b(View view, float f3) {
        int integer = view.getResources().getInteger(com.google.android.material.R.integer.f81467a);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j3 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, com.google.android.material.R.attr.f81243w0, -com.google.android.material.R.attr.f81245x0}, ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(j3));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(view, "elevation", f3).setDuration(j3));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", 0.0f).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }

    /* JADX INFO: renamed from: c */
    static void m74888c(View view, AttributeSet attributeSet, int i3, int i4) {
        Context context = view.getContext();
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context, attributeSet, f82285a, i3, i4, new int[0]);
        try {
            if (typedArrayM77018i.hasValue(0)) {
                view.setStateListAnimator(AnimatorInflater.loadStateListAnimator(context, typedArrayM77018i.getResourceId(0, 0)));
            }
        } finally {
            typedArrayM77018i.recycle();
        }
    }
}
