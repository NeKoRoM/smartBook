package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.motion.MotionUtils;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes14.dex */
class ClearTextEndIconDelegate extends EndIconDelegate {

    /* JADX INFO: renamed from: e */
    private final int f84777e;

    /* JADX INFO: renamed from: f */
    private final int f84778f;

    /* JADX INFO: renamed from: g */
    private final TimeInterpolator f84779g;

    /* JADX INFO: renamed from: h */
    private final TimeInterpolator f84780h;

    /* JADX INFO: renamed from: i */
    private EditText f84781i;

    /* JADX INFO: renamed from: j */
    private final View.OnClickListener f84782j;

    /* JADX INFO: renamed from: k */
    private final View.OnFocusChangeListener f84783k;

    /* JADX INFO: renamed from: l */
    private AnimatorSet f84784l;

    /* JADX INFO: renamed from: m */
    private ValueAnimator f84785m;

    ClearTextEndIconDelegate(EndCompoundLayout endCompoundLayout) {
        super(endCompoundLayout);
        this.f84782j = new View.OnClickListener() { // from class: com.google.android.material.textfield.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f84990b.m78179G(view);
            }
        };
        this.f84783k = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                this.f84991a.m78180H(view, z2);
            }
        };
        this.f84777e = MotionUtils.m77123f(endCompoundLayout.getContext(), R.attr.f81201b0, 100);
        this.f84778f = MotionUtils.m77123f(endCompoundLayout.getContext(), R.attr.f81201b0, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED);
        this.f84779g = MotionUtils.m77124g(endCompoundLayout.getContext(), R.attr.f81211g0, AnimationUtils.f82171a);
        this.f84780h = MotionUtils.m77124g(endCompoundLayout.getContext(), R.attr.f81209f0, AnimationUtils.f82174d);
    }

    /* JADX INFO: renamed from: A */
    private void m78173A(boolean z2) {
        boolean z3 = this.f84839b.m78267F() == z2;
        if (z2 && !this.f84784l.isRunning()) {
            this.f84785m.cancel();
            this.f84784l.start();
            if (z3) {
                this.f84784l.end();
                return;
            }
            return;
        }
        if (z2) {
            return;
        }
        this.f84784l.cancel();
        this.f84785m.start();
        if (z3) {
            this.f84785m.end();
        }
    }

    /* JADX INFO: renamed from: B */
    private ValueAnimator m78174B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f84779g);
        valueAnimatorOfFloat.setDuration(this.f84777e);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f84992a.m78177E(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: C */
    private ValueAnimator m78175C() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f84780h);
        valueAnimatorOfFloat.setDuration(this.f84778f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f84994a.m78178F(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: D */
    private void m78176D() {
        ValueAnimator valueAnimatorM78175C = m78175C();
        ValueAnimator valueAnimatorM78174B = m78174B(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f84784l = animatorSet;
        animatorSet.playTogether(valueAnimatorM78175C, valueAnimatorM78174B);
        this.f84784l.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ClearTextEndIconDelegate.this.f84839b.m78287a0(true);
            }
        });
        ValueAnimator valueAnimatorM78174B2 = m78174B(1.0f, 0.0f);
        this.f84785m = valueAnimatorM78174B2;
        valueAnimatorM78174B2.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.ClearTextEndIconDelegate.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ClearTextEndIconDelegate.this.f84839b.m78287a0(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public /* synthetic */ void m78177E(ValueAnimator valueAnimator) {
        this.f84841d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public /* synthetic */ void m78178F(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f84841d.setScaleX(fFloatValue);
        this.f84841d.setScaleY(fFloatValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public /* synthetic */ void m78179G(View view) {
        EditText editText = this.f84781i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        m78326r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public /* synthetic */ void m78180H(View view, boolean z2) {
        m78173A(m78182J());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public /* synthetic */ void m78181I() {
        m78173A(true);
    }

    /* JADX INFO: renamed from: J */
    private boolean m78182J() {
        EditText editText = this.f84781i;
        return editText != null && (editText.hasFocus() || this.f84841d.hasFocus()) && this.f84781i.getText().length() > 0;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: a */
    void mo78188a(Editable editable) {
        if (this.f84839b.m78316w() != null) {
            return;
        }
        m78173A(m78182J());
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: c */
    int mo78189c() {
        return R.string.f81539e;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: d */
    int mo78190d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: e */
    View.OnFocusChangeListener mo78191e() {
        return this.f84783k;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: f */
    View.OnClickListener mo78192f() {
        return this.f84782j;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: g */
    View.OnFocusChangeListener mo78193g() {
        return this.f84783k;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: n */
    public void mo78194n(EditText editText) {
        this.f84781i = editText;
        this.f84838a.setEndIconVisible(m78182J());
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: q */
    void mo78195q(boolean z2) {
        if (this.f84839b.m78316w() == null) {
            return;
        }
        m78173A(z2);
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: s */
    void mo78196s() {
        m78176D();
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: u */
    void mo78197u() {
        EditText editText = this.f84781i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f84993b.m78181I();
                }
            });
        }
    }
}
