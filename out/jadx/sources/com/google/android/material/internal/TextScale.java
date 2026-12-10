package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public class TextScale extends Transition {
    /* JADX INFO: renamed from: s0 */
    private void m77009s0(TransitionValues transitionValues) {
        View view = transitionValues.f47881b;
        if (view instanceof TextView) {
            transitionValues.f47880a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(TransitionValues transitionValues) {
        m77009s0(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        m77009s0(transitionValues);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: q */
    public Animator mo40852q(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null || transitionValues2 == null || !(transitionValues.f47881b instanceof TextView)) {
            return null;
        }
        View view = transitionValues2.f47881b;
        if (!(view instanceof TextView)) {
            return null;
        }
        final TextView textView = (TextView) view;
        Map map = transitionValues.f47880a;
        Map map2 = transitionValues2.f47880a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.internal.TextScale.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                textView.setScaleX(fFloatValue3);
                textView.setScaleY(fFloatValue3);
            }
        });
        return valueAnimatorOfFloat;
    }
}
