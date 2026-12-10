package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import androidx.core.util.Preconditions;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.MotionSpec;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
abstract class BaseMotionStrategy implements MotionStrategy {

    /* JADX INFO: renamed from: a */
    private final Context f83371a;

    /* JADX INFO: renamed from: b */
    private final ExtendedFloatingActionButton f83372b;

    /* JADX INFO: renamed from: c */
    private final ArrayList f83373c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final AnimatorTracker f83374d;

    /* JADX INFO: renamed from: e */
    private MotionSpec f83375e;

    /* JADX INFO: renamed from: f */
    private MotionSpec f83376f;

    BaseMotionStrategy(ExtendedFloatingActionButton extendedFloatingActionButton, AnimatorTracker animatorTracker) {
        this.f83372b = extendedFloatingActionButton;
        this.f83371a = extendedFloatingActionButton.getContext();
        this.f83374d = animatorTracker;
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    /* JADX INFO: renamed from: a */
    public MotionSpec mo76585a() {
        return this.f83376f;
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    /* JADX INFO: renamed from: d */
    public AnimatorSet mo76586d() {
        return m76591l(m76592m());
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    /* JADX INFO: renamed from: g */
    public void mo76587g() {
        this.f83374d.m76582b();
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    /* JADX INFO: renamed from: h */
    public void mo76588h() {
        this.f83374d.m76582b();
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    /* JADX INFO: renamed from: i */
    public final void mo76589i(MotionSpec motionSpec) {
        this.f83376f = motionSpec;
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    /* JADX INFO: renamed from: j */
    public final List mo76590j() {
        return this.f83373c;
    }

    /* JADX INFO: renamed from: l */
    AnimatorSet m76591l(MotionSpec motionSpec) {
        ArrayList arrayList = new ArrayList();
        if (motionSpec.m74743j("opacity")) {
            arrayList.add(motionSpec.m74739f("opacity", this.f83372b, View.ALPHA));
        }
        if (motionSpec.m74743j("scale")) {
            arrayList.add(motionSpec.m74739f("scale", this.f83372b, View.SCALE_Y));
            arrayList.add(motionSpec.m74739f("scale", this.f83372b, View.SCALE_X));
        }
        if (motionSpec.m74743j("width")) {
            arrayList.add(motionSpec.m74739f("width", this.f83372b, ExtendedFloatingActionButton.f83396O));
        }
        if (motionSpec.m74743j("height")) {
            arrayList.add(motionSpec.m74739f("height", this.f83372b, ExtendedFloatingActionButton.f83397P));
        }
        if (motionSpec.m74743j("paddingStart")) {
            arrayList.add(motionSpec.m74739f("paddingStart", this.f83372b, ExtendedFloatingActionButton.f83398Q));
        }
        if (motionSpec.m74743j("paddingEnd")) {
            arrayList.add(motionSpec.m74739f("paddingEnd", this.f83372b, ExtendedFloatingActionButton.f83399R));
        }
        if (motionSpec.m74743j("labelOpacity")) {
            arrayList.add(motionSpec.m74739f("labelOpacity", this.f83372b, new Property<ExtendedFloatingActionButton, Float>(Float.class, "LABEL_OPACITY_PROPERTY") { // from class: com.google.android.material.floatingactionbutton.BaseMotionStrategy.1
                @Override // android.util.Property
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
                    return Float.valueOf(AnimationUtils.m74721a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton.f83409J.getColorForState(extendedFloatingActionButton.getDrawableState(), BaseMotionStrategy.this.f83372b.f83409J.getDefaultColor()))));
                }

                @Override // android.util.Property
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f3) {
                    int colorForState = extendedFloatingActionButton.f83409J.getColorForState(extendedFloatingActionButton.getDrawableState(), BaseMotionStrategy.this.f83372b.f83409J.getDefaultColor());
                    ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (AnimationUtils.m74721a(0.0f, Color.alpha(colorForState) / 255.0f, f3.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
                    if (f3.floatValue() == 1.0f) {
                        extendedFloatingActionButton.m76620C(extendedFloatingActionButton.f83409J);
                    } else {
                        extendedFloatingActionButton.m76620C(colorStateListValueOf);
                    }
                }
            }));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSetCompat.m74724a(animatorSet, arrayList);
        return animatorSet;
    }

    /* JADX INFO: renamed from: m */
    public final MotionSpec m76592m() {
        MotionSpec motionSpec = this.f83376f;
        if (motionSpec != null) {
            return motionSpec;
        }
        if (this.f83375e == null) {
            this.f83375e = MotionSpec.m74737d(this.f83371a, mo76630c());
        }
        return (MotionSpec) Preconditions.m27670h(this.f83375e);
    }

    @Override // com.google.android.material.floatingactionbutton.MotionStrategy
    public void onAnimationStart(Animator animator) {
        this.f83374d.m76583c(animator);
    }
}
