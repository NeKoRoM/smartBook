package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityManagerCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.motion.MotionUtils;

/* JADX INFO: loaded from: classes13.dex */
class DropdownMenuEndIconDelegate extends EndIconDelegate {

    /* JADX INFO: renamed from: s */
    private static final boolean f84792s = true;

    /* JADX INFO: renamed from: e */
    private final int f84793e;

    /* JADX INFO: renamed from: f */
    private final int f84794f;

    /* JADX INFO: renamed from: g */
    private final TimeInterpolator f84795g;

    /* JADX INFO: renamed from: h */
    private AutoCompleteTextView f84796h;

    /* JADX INFO: renamed from: i */
    private final View.OnClickListener f84797i;

    /* JADX INFO: renamed from: j */
    private final View.OnFocusChangeListener f84798j;

    /* JADX INFO: renamed from: k */
    private final AccessibilityManagerCompat.TouchExplorationStateChangeListener f84799k;

    /* JADX INFO: renamed from: l */
    private boolean f84800l;

    /* JADX INFO: renamed from: m */
    private boolean f84801m;

    /* JADX INFO: renamed from: n */
    private boolean f84802n;

    /* JADX INFO: renamed from: o */
    private long f84803o;

    /* JADX INFO: renamed from: p */
    private AccessibilityManager f84804p;

    /* JADX INFO: renamed from: q */
    private ValueAnimator f84805q;

    /* JADX INFO: renamed from: r */
    private ValueAnimator f84806r;

    DropdownMenuEndIconDelegate(EndCompoundLayout endCompoundLayout) {
        super(endCompoundLayout);
        this.f84797i = new View.OnClickListener() { // from class: com.google.android.material.textfield.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f84998b.m78220J(view);
            }
        };
        this.f84798j = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.j
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                this.f84999a.m78221K(view, z2);
            }
        };
        this.f84799k = new AccessibilityManagerCompat.TouchExplorationStateChangeListener() { // from class: com.google.android.material.textfield.k
            @Override // androidx.core.view.accessibility.AccessibilityManagerCompat.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z2) {
                this.f85000a.m78222L(z2);
            }
        };
        this.f84803o = Long.MAX_VALUE;
        this.f84794f = MotionUtils.m77123f(endCompoundLayout.getContext(), R.attr.f81201b0, 67);
        this.f84793e = MotionUtils.m77123f(endCompoundLayout.getContext(), R.attr.f81201b0, 50);
        this.f84795g = MotionUtils.m77124g(endCompoundLayout.getContext(), R.attr.f81211g0, AnimationUtils.f82171a);
    }

    /* JADX INFO: renamed from: D */
    private static AutoCompleteTextView m78214D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* JADX INFO: renamed from: E */
    private ValueAnimator m78215E(int i3, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f84795g);
        valueAnimatorOfFloat.setDuration(i3);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.f
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f84995a.m78219I(valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: F */
    private void m78216F() {
        this.f84806r = m78215E(this.f84794f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorM78215E = m78215E(this.f84793e, 1.0f, 0.0f);
        this.f84805q = valueAnimatorM78215E;
        valueAnimatorM78215E.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.DropdownMenuEndIconDelegate.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                DropdownMenuEndIconDelegate.this.m78326r();
                DropdownMenuEndIconDelegate.this.f84806r.start();
            }
        });
    }

    /* JADX INFO: renamed from: G */
    private boolean m78217G() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f84803o;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public /* synthetic */ void m78218H() {
        boolean zIsPopupShowing = this.f84796h.isPopupShowing();
        m78225O(zIsPopupShowing);
        this.f84801m = zIsPopupShowing;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public /* synthetic */ void m78219I(ValueAnimator valueAnimator) {
        this.f84841d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public /* synthetic */ void m78220J(View view) {
        m78227Q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public /* synthetic */ void m78221K(View view, boolean z2) {
        this.f84800l = z2;
        m78326r();
        if (z2) {
            return;
        }
        m78225O(false);
        this.f84801m = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public /* synthetic */ void m78222L(boolean z2) {
        AutoCompleteTextView autoCompleteTextView = this.f84796h;
        if (autoCompleteTextView == null || EditTextUtils.m78243a(autoCompleteTextView)) {
            return;
        }
        ViewCompat.m27873G0(this.f84841d, z2 ? 2 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public /* synthetic */ boolean m78223M(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (m78217G()) {
                this.f84801m = false;
            }
            m78227Q();
            m78228R();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public /* synthetic */ void m78224N() {
        m78228R();
        m78225O(false);
    }

    /* JADX INFO: renamed from: O */
    private void m78225O(boolean z2) {
        if (this.f84802n != z2) {
            this.f84802n = z2;
            this.f84806r.cancel();
            this.f84805q.start();
        }
    }

    /* JADX INFO: renamed from: P */
    private void m78226P() {
        this.f84796h.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f84996b.m78223M(view, motionEvent);
            }
        });
        if (f84792s) {
            this.f84796h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.h
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    this.f84997a.m78224N();
                }
            });
        }
        this.f84796h.setThreshold(0);
    }

    /* JADX INFO: renamed from: Q */
    private void m78227Q() {
        if (this.f84796h == null) {
            return;
        }
        if (m78217G()) {
            this.f84801m = false;
        }
        if (this.f84801m) {
            this.f84801m = false;
            return;
        }
        if (f84792s) {
            m78225O(!this.f84802n);
        } else {
            this.f84802n = !this.f84802n;
            m78326r();
        }
        if (!this.f84802n) {
            this.f84796h.dismissDropDown();
        } else {
            this.f84796h.requestFocus();
            this.f84796h.showDropDown();
        }
    }

    /* JADX INFO: renamed from: R */
    private void m78228R() {
        this.f84801m = true;
        this.f84803o = System.currentTimeMillis();
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: a */
    public void mo78188a(Editable editable) {
        if (this.f84804p.isTouchExplorationEnabled() && EditTextUtils.m78243a(this.f84796h) && !this.f84841d.hasFocus()) {
            this.f84796h.dismissDropDown();
        }
        this.f84796h.post(new Runnable() { // from class: com.google.android.material.textfield.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f85001b.m78218H();
            }
        });
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: c */
    int mo78189c() {
        return R.string.f81542g;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: d */
    int mo78190d() {
        return f84792s ? R.drawable.mtrl_dropdown_arrow : R.drawable.mtrl_ic_arrow_drop_down;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: e */
    View.OnFocusChangeListener mo78191e() {
        return this.f84798j;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: f */
    View.OnClickListener mo78192f() {
        return this.f84797i;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: h */
    public AccessibilityManagerCompat.TouchExplorationStateChangeListener mo78234h() {
        return this.f84799k;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: i */
    boolean mo78235i(int i3) {
        return i3 != 0;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: j */
    boolean mo78236j() {
        return true;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: k */
    boolean mo78237k() {
        return this.f84800l;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: l */
    boolean mo78238l() {
        return true;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: m */
    boolean mo78239m() {
        return this.f84802n;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: n */
    public void mo78194n(EditText editText) {
        this.f84796h = m78214D(editText);
        m78226P();
        this.f84838a.setErrorIconDrawable((Drawable) null);
        if (!EditTextUtils.m78243a(editText) && this.f84804p.isTouchExplorationEnabled()) {
            ViewCompat.m27873G0(this.f84841d, 2);
        }
        this.f84838a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: o */
    public void mo78240o(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (!EditTextUtils.m78243a(this.f84796h)) {
            accessibilityNodeInfoCompat.m28383p0(Spinner.class.getName());
        }
        if (accessibilityNodeInfoCompat.m28350X()) {
            accessibilityNodeInfoCompat.m28311C0(null);
        }
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: p */
    public void mo78241p(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.f84804p.isEnabled() || EditTextUtils.m78243a(this.f84796h)) {
            return;
        }
        boolean z2 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f84802n && !this.f84796h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z2) {
            m78227Q();
            m78228R();
        }
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: s */
    void mo78196s() {
        m78216F();
        this.f84804p = (AccessibilityManager) this.f84840c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: t */
    boolean mo78242t() {
        return true;
    }

    @Override // com.google.android.material.textfield.EndIconDelegate
    /* JADX INFO: renamed from: u */
    void mo78197u() {
        AutoCompleteTextView autoCompleteTextView = this.f84796h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f84792s) {
                this.f84796h.setOnDismissListener(null);
            }
        }
    }
}
