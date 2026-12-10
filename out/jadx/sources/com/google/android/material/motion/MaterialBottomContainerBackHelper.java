package com.google.android.material.motion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.view.BackEventCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public class MaterialBottomContainerBackHelper extends MaterialBackAnimationHelper<View> {

    /* JADX INFO: renamed from: g */
    private final float f83822g;

    /* JADX INFO: renamed from: h */
    private final float f83823h;

    public MaterialBottomContainerBackHelper(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f83822g = resources.getDimension(R.dimen.f81377r);
        this.f83823h = resources.getDimension(R.dimen.f81379s);
    }

    /* JADX INFO: renamed from: g */
    private Animator m77087g() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f83811b, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f83811b, (Property<View, Float>) View.SCALE_Y, 1.0f));
        View view = this.f83811b;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i3), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new FastOutSlowInInterpolator());
        return animatorSet;
    }

    /* JADX INFO: renamed from: f */
    public void m77088f() {
        if (super.m77073b() == null) {
            return;
        }
        Animator animatorM77087g = m77087g();
        animatorM77087g.setDuration(this.f83814e);
        animatorM77087g.start();
    }

    /* JADX INFO: renamed from: h */
    public void m77089h(BackEventCompat backEventCompat, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f83811b, (Property<View, Float>) View.TRANSLATION_Y, this.f83811b.getHeight() * this.f83811b.getScaleY());
        objectAnimatorOfFloat.setInterpolator(new FastOutSlowInInterpolator());
        objectAnimatorOfFloat.setDuration(AnimationUtils.m74723c(this.f83812c, this.f83813d, backEventCompat.getProgress()));
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.motion.MaterialBottomContainerBackHelper.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                MaterialBottomContainerBackHelper.this.f83811b.setTranslationY(0.0f);
                MaterialBottomContainerBackHelper.this.m77092k(0.0f);
            }
        });
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: i */
    public void m77090i(BackEventCompat backEventCompat, Animator.AnimatorListener animatorListener) {
        Animator animatorM77087g = m77087g();
        animatorM77087g.setDuration(AnimationUtils.m74723c(this.f83812c, this.f83813d, backEventCompat.getProgress()));
        if (animatorListener != null) {
            animatorM77087g.addListener(animatorListener);
        }
        animatorM77087g.start();
    }

    /* JADX INFO: renamed from: j */
    public void m77091j(BackEventCompat backEventCompat) {
        super.m77075d(backEventCompat);
    }

    /* JADX INFO: renamed from: k */
    public void m77092k(float f3) {
        float fM77072a = m77072a(f3);
        float width = this.f83811b.getWidth();
        float height = this.f83811b.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f4 = this.f83822g / width;
        float f5 = this.f83823h / height;
        float fM74721a = 1.0f - AnimationUtils.m74721a(0.0f, f4, fM77072a);
        float fM74721a2 = 1.0f - AnimationUtils.m74721a(0.0f, f5, fM77072a);
        this.f83811b.setScaleX(fM74721a);
        this.f83811b.setPivotY(height);
        this.f83811b.setScaleY(fM74721a2);
        View view = this.f83811b;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i3);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(fM74721a2 != 0.0f ? fM74721a / fM74721a2 : 1.0f);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m77093l(BackEventCompat backEventCompat) {
        if (super.m77076e(backEventCompat) == null) {
            return;
        }
        m77092k(backEventCompat.getProgress());
    }
}
