package com.google.android.material.motion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.RestrictTo;
import androidx.view.BackEventCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class MaterialMainContainerBackHelper extends MaterialBackAnimationHelper<View> {

    /* JADX INFO: renamed from: g */
    private final float f83825g;

    /* JADX INFO: renamed from: h */
    private final float f83826h;

    /* JADX INFO: renamed from: i */
    private float f83827i;

    /* JADX INFO: renamed from: j */
    private Rect f83828j;

    /* JADX INFO: renamed from: k */
    private Rect f83829k;

    /* JADX INFO: renamed from: l */
    private Integer f83830l;

    /* JADX INFO: renamed from: h */
    private ValueAnimator m77095h(final ClippableRoundedCornerLayout clippableRoundedCornerLayout) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getCornerRadius(), m77104k());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.motion.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MaterialMainContainerBackHelper.m77100q(clippableRoundedCornerLayout, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: i */
    private AnimatorSet m77096i(final View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f83811b, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f83811b, (Property<View, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.f83811b, (Property<View, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.f83811b, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.motion.MaterialMainContainerBackHelper.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                View view2 = view;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
        });
        return animatorSet;
    }

    /* JADX INFO: renamed from: n */
    private int m77097n() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = this.f83811b.getRootWindowInsets()) == null) {
            return 0;
        }
        return Math.max(Math.max(m77098o(rootWindowInsets, 0), m77098o(rootWindowInsets, 1)), Math.max(m77098o(rootWindowInsets, 3), m77098o(rootWindowInsets, 2)));
    }

    /* JADX INFO: renamed from: o */
    private int m77098o(WindowInsets windowInsets, int i3) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(i3);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return 0;
    }

    /* JADX INFO: renamed from: p */
    private boolean m77099p() {
        int[] iArr = new int[2];
        this.f83811b.getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m77100q(ClippableRoundedCornerLayout clippableRoundedCornerLayout, ValueAnimator valueAnimator) {
        clippableRoundedCornerLayout.m76782e(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: r */
    private void m77101r() {
        this.f83827i = 0.0f;
        this.f83828j = null;
        this.f83829k = null;
    }

    /* JADX INFO: renamed from: g */
    public void m77102g(View view) {
        if (super.m77073b() == null) {
            return;
        }
        AnimatorSet animatorSetM77096i = m77096i(view);
        View view2 = this.f83811b;
        if (view2 instanceof ClippableRoundedCornerLayout) {
            animatorSetM77096i.playTogether(m77095h((ClippableRoundedCornerLayout) view2));
        }
        animatorSetM77096i.setDuration(this.f83814e);
        animatorSetM77096i.start();
        m77101r();
    }

    /* JADX INFO: renamed from: j */
    public void m77103j(long j3, View view) {
        AnimatorSet animatorSetM77096i = m77096i(view);
        animatorSetM77096i.setDuration(j3);
        animatorSetM77096i.start();
        m77101r();
    }

    /* JADX INFO: renamed from: k */
    public int m77104k() {
        if (this.f83830l == null) {
            this.f83830l = Integer.valueOf(m77099p() ? m77097n() : 0);
        }
        return this.f83830l.intValue();
    }

    /* JADX INFO: renamed from: l */
    public Rect m77105l() {
        return this.f83829k;
    }

    /* JADX INFO: renamed from: m */
    public Rect m77106m() {
        return this.f83828j;
    }

    /* JADX INFO: renamed from: s */
    public void m77107s(float f3, View view) {
        this.f83828j = ViewUtils.m77039d(this.f83811b);
        if (view != null) {
            this.f83829k = ViewUtils.m77038c(this.f83811b, view);
        }
        this.f83827i = f3;
    }

    /* JADX INFO: renamed from: t */
    public void m77108t(BackEventCompat backEventCompat, View view) {
        super.m77075d(backEventCompat);
        m77107s(backEventCompat.getTouchY(), view);
    }

    /* JADX INFO: renamed from: u */
    public void m77109u(float f3, boolean z2, float f4, float f5) {
        float fM77072a = m77072a(f3);
        float width = this.f83811b.getWidth();
        float height = this.f83811b.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fM74721a = AnimationUtils.m74721a(1.0f, 0.9f, fM77072a);
        float fM74721a2 = AnimationUtils.m74721a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - this.f83825g), fM77072a) * (z2 ? 1 : -1);
        float fMin = Math.min(Math.max(0.0f, ((height - (fM74721a * height)) / 2.0f) - this.f83825g), this.f83826h);
        float f6 = f4 - this.f83827i;
        float fM74721a3 = AnimationUtils.m74721a(0.0f, fMin, Math.abs(f6) / height) * Math.signum(f6);
        this.f83811b.setScaleX(fM74721a);
        this.f83811b.setScaleY(fM74721a);
        this.f83811b.setTranslationX(fM74721a2);
        this.f83811b.setTranslationY(fM74721a3);
        View view = this.f83811b;
        if (view instanceof ClippableRoundedCornerLayout) {
            ((ClippableRoundedCornerLayout) view).m76782e(AnimationUtils.m74721a(m77104k(), f5, fM77072a));
        }
    }

    /* JADX INFO: renamed from: v */
    public void m77110v(BackEventCompat backEventCompat, View view, float f3) {
        if (super.m77076e(backEventCompat) == null) {
            return;
        }
        if (view != null && view.getVisibility() != 4) {
            view.setVisibility(4);
        }
        m77109u(backEventCompat.getProgress(), backEventCompat.getSwipeEdge() == 0, backEventCompat.getTouchY(), f3);
    }
}
