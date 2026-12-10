package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import com.google.android.material.animation.MotionSpec;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface MotionStrategy {
    /* JADX INFO: renamed from: a */
    MotionSpec mo76585a();

    /* JADX INFO: renamed from: b */
    boolean mo76629b();

    /* JADX INFO: renamed from: c */
    int mo76630c();

    /* JADX INFO: renamed from: d */
    AnimatorSet mo76586d();

    /* JADX INFO: renamed from: e */
    void mo76631e(ExtendedFloatingActionButton.OnChangedCallback onChangedCallback);

    /* JADX INFO: renamed from: f */
    void mo76632f();

    /* JADX INFO: renamed from: g */
    void mo76587g();

    /* JADX INFO: renamed from: h */
    void mo76588h();

    /* JADX INFO: renamed from: i */
    void mo76589i(MotionSpec motionSpec);

    /* JADX INFO: renamed from: j */
    List mo76590j();

    void onAnimationStart(Animator animator);
}
