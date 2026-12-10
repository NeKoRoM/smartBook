package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.core.util.Preconditions;
import com.google.android.material.R;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shadow.ShadowViewDelegate;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
class FloatingActionButtonImplLollipop extends FloatingActionButtonImpl {

    /* JADX INFO: renamed from: O */
    private StateListAnimator f83532O;

    /* JADX INFO: loaded from: classes2.dex */
    static class AlwaysStatefulMaterialShapeDrawable extends MaterialShapeDrawable {
        AlwaysStatefulMaterialShapeDrawable(ShapeAppearanceModel shapeAppearanceModel) {
            super(shapeAppearanceModel);
        }

        @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    FloatingActionButtonImplLollipop(FloatingActionButton floatingActionButton, ShadowViewDelegate shadowViewDelegate) {
        super(floatingActionButton, shadowViewDelegate);
    }

    /* JADX INFO: renamed from: k0 */
    private StateListAnimator m76743k0(float f3, float f4, float f5) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(FloatingActionButtonImpl.f83469I, m76744l0(f3, f5));
        stateListAnimator.addState(FloatingActionButtonImpl.f83470J, m76744l0(f3, f4));
        stateListAnimator.addState(FloatingActionButtonImpl.f83471K, m76744l0(f3, f4));
        stateListAnimator.addState(FloatingActionButtonImpl.f83472L, m76744l0(f3, f4));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f83500w, "elevation", f3).setDuration(0L));
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 22 && i3 <= 24) {
            FloatingActionButton floatingActionButton = this.f83500w;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.f83500w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(FloatingActionButtonImpl.f83464D);
        stateListAnimator.addState(FloatingActionButtonImpl.f83473M, animatorSet);
        stateListAnimator.addState(FloatingActionButtonImpl.f83474N, m76744l0(0.0f, 0.0f));
        return stateListAnimator;
    }

    /* JADX INFO: renamed from: l0 */
    private Animator m76744l0(float f3, float f4) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f83500w, "elevation", f3).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f83500w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f4).setDuration(100L));
        animatorSet.setInterpolator(FloatingActionButtonImpl.f83464D);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: B */
    void mo76692B() {
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: D */
    void mo76694D() {
        m76725g0();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: F */
    void mo76696F(int[] iArr) {
        if (Build.VERSION.SDK_INT == 21) {
            if (!this.f83500w.isEnabled()) {
                this.f83500w.setElevation(0.0f);
                this.f83500w.setTranslationZ(0.0f);
                return;
            }
            this.f83500w.setElevation(this.f83485h);
            if (this.f83500w.isPressed()) {
                this.f83500w.setTranslationZ(this.f83487j);
            } else if (this.f83500w.isFocused() || this.f83500w.isHovered()) {
                this.f83500w.setTranslationZ(this.f83486i);
            } else {
                this.f83500w.setTranslationZ(0.0f);
            }
        }
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: G */
    void mo76697G(float f3, float f4, float f5) {
        if (Build.VERSION.SDK_INT == 21) {
            this.f83500w.refreshDrawableState();
        } else if (this.f83500w.getStateListAnimator() == this.f83532O) {
            StateListAnimator stateListAnimatorM76743k0 = m76743k0(f3, f4, f5);
            this.f83532O = stateListAnimatorM76743k0;
            this.f83500w.setStateListAnimator(stateListAnimatorM76743k0);
        }
        if (mo76717a0()) {
            m76725g0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: L */
    boolean mo76702L() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: W */
    void mo76713W(ColorStateList colorStateList) {
        Drawable drawable = this.f83480c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(RippleUtils.m77377e(colorStateList));
        } else {
            super.mo76713W(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: a0 */
    boolean mo76717a0() {
        return this.f83501x.mo76676b() || !m76718c0();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: e0 */
    void mo76721e0() {
    }

    /* JADX INFO: renamed from: j0 */
    BorderDrawable m76745j0(int i3, ColorStateList colorStateList) {
        Context context = this.f83500w.getContext();
        BorderDrawable borderDrawable = new BorderDrawable((ShapeAppearanceModel) Preconditions.m27670h(this.f83478a));
        borderDrawable.m76599e(ContextCompat.getColor(context, R.color.f81282f), ContextCompat.getColor(context, R.color.f81281e), ContextCompat.getColor(context, R.color.f81279c), ContextCompat.getColor(context, R.color.f81280d));
        borderDrawable.m76598d(i3);
        borderDrawable.m76597c(colorStateList);
        return borderDrawable;
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: l */
    MaterialShapeDrawable mo76727l() {
        return new AlwaysStatefulMaterialShapeDrawable((ShapeAppearanceModel) Preconditions.m27670h(this.f83478a));
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: n */
    public float mo76729n() {
        return this.f83500w.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: s */
    void mo76733s(Rect rect) {
        if (this.f83501x.mo76676b()) {
            super.mo76733s(rect);
        } else if (m76718c0()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.f83488k - this.f83500w.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl
    /* JADX INFO: renamed from: y */
    void mo76739y(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i3) {
        Drawable layerDrawable;
        MaterialShapeDrawable materialShapeDrawableMo76727l = mo76727l();
        this.f83479b = materialShapeDrawableMo76727l;
        materialShapeDrawableMo76727l.setTintList(colorStateList);
        if (mode != null) {
            this.f83479b.setTintMode(mode);
        }
        this.f83479b.m77553P(this.f83500w.getContext());
        if (i3 > 0) {
            this.f83481d = m76745j0(i3, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) Preconditions.m27670h(this.f83481d), (Drawable) Preconditions.m27670h(this.f83479b)});
        } else {
            this.f83481d = null;
            layerDrawable = this.f83479b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(RippleUtils.m77377e(colorStateList2), layerDrawable, null);
        this.f83480c = rippleDrawable;
        this.f83482e = rippleDrawable;
    }
}
