package com.google.android.material.motion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.view.BackEventCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
public class MaterialSideContainerBackHelper extends MaterialBackAnimationHelper<View> {

    /* JADX INFO: renamed from: g */
    private final float f83833g;

    /* JADX INFO: renamed from: h */
    private final float f83834h;

    /* JADX INFO: renamed from: i */
    private final float f83835i;

    public MaterialSideContainerBackHelper(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f83833g = resources.getDimension(R.dimen.f81383u);
        this.f83834h = resources.getDimension(R.dimen.f81381t);
        this.f83835i = resources.getDimension(R.dimen.f81385v);
    }

    /* JADX INFO: renamed from: g */
    private boolean m77111g(int i3, int i4) {
        return (GravityCompat.m27752b(i3, ViewCompat.m27870F(this.f83811b)) & i4) == i4;
    }

    /* JADX INFO: renamed from: i */
    private int m77112i(boolean z2) {
        ViewGroup.LayoutParams layoutParams = this.f83811b.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return z2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
    }

    /* JADX INFO: renamed from: f */
    public void m77113f() {
        if (super.m77073b() == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f83811b, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f83811b, (Property<View, Float>) View.SCALE_Y, 1.0f));
        View view = this.f83811b;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i3), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.f83814e);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: h */
    public void m77114h(BackEventCompat backEventCompat, final int i3, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        final boolean z2 = backEventCompat.getSwipeEdge() == 0;
        boolean zM77111g = m77111g(i3, 3);
        float width = (this.f83811b.getWidth() * this.f83811b.getScaleX()) + m77112i(zM77111g);
        View view = this.f83811b;
        Property property = View.TRANSLATION_X;
        if (zM77111g) {
            width = -width;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, width);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new FastOutSlowInInterpolator());
        objectAnimatorOfFloat.setDuration(AnimationUtils.m74723c(this.f83812c, this.f83813d, backEventCompat.getProgress()));
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.motion.MaterialSideContainerBackHelper.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                MaterialSideContainerBackHelper.this.f83811b.setTranslationX(0.0f);
                MaterialSideContainerBackHelper.this.m77116k(0.0f, z2, i3);
            }
        });
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: j */
    public void m77115j(BackEventCompat backEventCompat) {
        super.m77075d(backEventCompat);
    }

    /* JADX INFO: renamed from: k */
    public void m77116k(float f3, boolean z2, int i3) {
        float fM77072a = m77072a(f3);
        boolean zM77111g = m77111g(i3, 3);
        boolean z3 = z2 == zM77111g;
        int width = this.f83811b.getWidth();
        int height = this.f83811b.getHeight();
        float f4 = width;
        if (f4 > 0.0f) {
            float f5 = height;
            if (f5 <= 0.0f) {
                return;
            }
            float f6 = this.f83833g / f4;
            float f7 = this.f83834h / f4;
            float f8 = this.f83835i / f5;
            View view = this.f83811b;
            if (zM77111g) {
                f4 = 0.0f;
            }
            view.setPivotX(f4);
            if (!z3) {
                f7 = -f6;
            }
            float fM74721a = AnimationUtils.m74721a(0.0f, f7, fM77072a);
            float f9 = fM74721a + 1.0f;
            this.f83811b.setScaleX(f9);
            float fM74721a2 = 1.0f - AnimationUtils.m74721a(0.0f, f8, fM77072a);
            this.f83811b.setScaleY(fM74721a2);
            View view2 = this.f83811b;
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                    View childAt = viewGroup.getChildAt(i4);
                    childAt.setPivotX(zM77111g ? (width - childAt.getRight()) + childAt.getWidth() : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f10 = z3 ? 1.0f - fM74721a : 1.0f;
                    float f11 = fM74721a2 != 0.0f ? (f9 / fM74721a2) * f10 : 1.0f;
                    childAt.setScaleX(f10);
                    childAt.setScaleY(f11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m77117l(BackEventCompat backEventCompat, int i3) {
        if (super.m77076e(backEventCompat) == null) {
            return;
        }
        m77116k(backEventCompat.getProgress(), backEventCompat.getSwipeEdge() == 0, i3);
    }
}
