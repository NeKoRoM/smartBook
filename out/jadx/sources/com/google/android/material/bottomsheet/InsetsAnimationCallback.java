package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.animation.AnimationUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class InsetsAnimationCallback extends WindowInsetsAnimationCompat.Callback {

    /* JADX INFO: renamed from: d */
    private final View f82562d;

    /* JADX INFO: renamed from: f */
    private int f82563f;

    /* JADX INFO: renamed from: g */
    private int f82564g;

    /* JADX INFO: renamed from: h */
    private final int[] f82565h;

    public InsetsAnimationCallback(View view) {
        super(0);
        this.f82565h = new int[2];
        this.f82562d = view;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* JADX INFO: renamed from: c */
    public void mo5297c(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.f82562d.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* JADX INFO: renamed from: d */
    public void mo5298d(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        this.f82562d.getLocationOnScreen(this.f82565h);
        this.f82563f = this.f82565h[1];
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* JADX INFO: renamed from: e */
    public WindowInsetsCompat mo5299e(WindowInsetsCompat windowInsetsCompat, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) it.next();
            if ((windowInsetsAnimationCompat.m28151c() & WindowInsetsCompat.Type.m28251c()) != 0) {
                this.f82562d.setTranslationY(AnimationUtils.m74723c(this.f82564g, 0, windowInsetsAnimationCompat.m28150b()));
                break;
            }
        }
        return windowInsetsCompat;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    /* JADX INFO: renamed from: f */
    public WindowInsetsAnimationCompat.BoundsCompat mo5300f(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
        this.f82562d.getLocationOnScreen(this.f82565h);
        int i3 = this.f82563f - this.f82565h[1];
        this.f82564g = i3;
        this.f82562d.setTranslationY(i3);
        return boundsCompat;
    }
}
