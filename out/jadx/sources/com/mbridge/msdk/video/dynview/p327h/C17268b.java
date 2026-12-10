package com.mbridge.msdk.video.dynview.p327h;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.mbridge.msdk.foundation.tools.C16494ak;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.h.b */
/* JADX INFO: loaded from: classes11.dex */
public final class C17268b {
    /* JADX INFO: renamed from: a */
    private PropertyValuesHolder m115206a(Property property, float f3) {
        float f4 = f3 - 0.2f;
        float f5 = f3 + 0.3f;
        return PropertyValuesHolder.ofKeyframe(property, Keyframe.ofFloat(0.0f, f3), Keyframe.ofFloat(0.1f, f3 - 0.4f), Keyframe.ofFloat(0.2f, f4), Keyframe.ofFloat(0.3f, f5), Keyframe.ofFloat(0.4f, f4), Keyframe.ofFloat(0.5f, f5), Keyframe.ofFloat(0.6f, f3 - 0.1f), Keyframe.ofFloat(0.7f, f5), Keyframe.ofFloat(0.8f, f3), Keyframe.ofFloat(0.9f, 0.1f + f3), Keyframe.ofFloat(1.0f, f3));
    }

    /* JADX INFO: renamed from: b */
    private PropertyValuesHolder m115207b(Property property, float f3) {
        float f4 = (-2.0f) * f3;
        float f5 = f3 * 2.0f;
        return PropertyValuesHolder.ofKeyframe(property, Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, f4), Keyframe.ofFloat(0.2f, f4), Keyframe.ofFloat(0.3f, f5), Keyframe.ofFloat(0.4f, f4), Keyframe.ofFloat(0.5f, f5), Keyframe.ofFloat(0.6f, f4), Keyframe.ofFloat(0.7f, f5), Keyframe.ofFloat(0.8f, f4), Keyframe.ofFloat(0.9f, f5), Keyframe.ofFloat(1.0f, 0.0f));
    }

    /* JADX INFO: renamed from: c */
    private PropertyValuesHolder m115208c(Property property, float f3) {
        float f4 = f3 - 0.4f;
        return PropertyValuesHolder.ofKeyframe(property, Keyframe.ofFloat(0.0f, f3), Keyframe.ofFloat(0.1f, f4), Keyframe.ofFloat(0.2f, f4), Keyframe.ofFloat(0.3f, f3), Keyframe.ofFloat(0.4f, f3), Keyframe.ofFloat(0.5f, f3), Keyframe.ofFloat(0.6f, f3), Keyframe.ofFloat(0.7f, f3), Keyframe.ofFloat(0.8f, f3), Keyframe.ofFloat(0.9f, f3), Keyframe.ofFloat(1.0f, f3));
    }

    /* JADX INFO: renamed from: a */
    public final ObjectAnimator m115209a(View view) {
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(view, m115206a(View.SCALE_X, 1.0f), m115206a(View.SCALE_Y, 1.0f), m115207b(View.ROTATION_X, 5.0f)).setDuration(2000L);
        duration.setRepeatCount(-1);
        return duration;
    }

    /* JADX INFO: renamed from: a */
    public final void m115210a(final View view, int i3, int i4, int i5, int i6, long j3) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, i4);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mbridge.msdk.video.dynview.h.b.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                View view2 = view;
                if (view2 != null) {
                    view2.getLayoutParams().width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    view.requestLayout();
                }
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i5, i6);
        valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mbridge.msdk.video.dynview.h.b.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                View view2 = view;
                if (view2 != null) {
                    view2.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    view.requestLayout();
                    if (view.getVisibility() != 0) {
                        view.setVisibility(0);
                    }
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2);
        animatorSet.setDuration(j3);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: a */
    public final void m115211a(final View view, long j3) {
        if (view == null) {
            return;
        }
        int iM113066f = C16494ak.m113066f(view.getContext().getApplicationContext());
        ValueAnimator valueAnimatorOfInt = view.getLayoutParams().width == 0 ? ValueAnimator.ofInt(0, iM113066f) : ValueAnimator.ofInt(iM113066f, 0);
        valueAnimatorOfInt.setDuration(j3);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mbridge.msdk.video.dynview.h.b.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                view.setLayoutParams(layoutParams);
            }
        });
        ValueAnimator valueAnimatorOfFloat = view.getLayoutParams().width == 0 ? ValueAnimator.ofFloat(0.0f, 1.0f) : ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(j3);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mbridge.msdk.video.dynview.h.b.6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.setScaleX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                view.setScaleY(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfFloat);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: a */
    public final void m115212a(final List<View> list, int i3, int i4, long j3) {
        ValueAnimator duration = ValueAnimator.ofInt(i3, i4).setDuration(j3);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mbridge.msdk.video.dynview.h.b.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                List list2 = list;
                if (list2 == null || list2.size() <= 0) {
                    return;
                }
                for (View view : list) {
                    if (view != null) {
                        view.setPadding(0, 0, 0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                        view.requestLayout();
                    }
                }
            }
        });
        duration.start();
    }

    /* JADX INFO: renamed from: b */
    public final ObjectAnimator m115213b(View view) {
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(view, m115208c(View.SCALE_X, 1.0f), m115208c(View.SCALE_Y, 1.0f)).setDuration(2000L);
        duration.setRepeatCount(-1);
        return duration;
    }

    /* JADX INFO: renamed from: b */
    public final void m115214b(final View view, long j3) {
        if (view != null) {
            view.setAlpha(1.0f);
            view.animate().alpha(0.0f).setDuration(j3).setListener(new Animator.AnimatorListener() { // from class: com.mbridge.msdk.video.dynview.h.b.1
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    View view2 = view;
                    if (view2 == null || !(view2 instanceof ViewGroup)) {
                        return;
                    }
                    ((ViewGroup) view2).removeAllViews();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    View view2 = view;
                    if (view2 == null || !(view2 instanceof ViewGroup)) {
                        return;
                    }
                    ((ViewGroup) view2).removeAllViews();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public final ObjectAnimator m115215c(View view) {
        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(view, m115207b(View.ROTATION, 2.0f)).setDuration(1000L);
        duration.setRepeatCount(-1);
        return duration;
    }

    /* JADX INFO: renamed from: c */
    public final void m115216c(View view, long j3) {
        if (view != null) {
            view.setVisibility(0);
            view.setAlpha(0.0f);
            view.animate().alpha(1.0f).setDuration(j3);
        }
    }
}
