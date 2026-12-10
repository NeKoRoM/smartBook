package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.resources.MaterialResources;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class IndicatorViewController {

    /* JADX INFO: renamed from: A */
    private ColorStateList f84842A;

    /* JADX INFO: renamed from: B */
    private Typeface f84843B;

    /* JADX INFO: renamed from: a */
    private final int f84844a;

    /* JADX INFO: renamed from: b */
    private final int f84845b;

    /* JADX INFO: renamed from: c */
    private final int f84846c;

    /* JADX INFO: renamed from: d */
    private final TimeInterpolator f84847d;

    /* JADX INFO: renamed from: e */
    private final TimeInterpolator f84848e;

    /* JADX INFO: renamed from: f */
    private final TimeInterpolator f84849f;

    /* JADX INFO: renamed from: g */
    private final Context f84850g;

    /* JADX INFO: renamed from: h */
    private final TextInputLayout f84851h;

    /* JADX INFO: renamed from: i */
    private LinearLayout f84852i;

    /* JADX INFO: renamed from: j */
    private int f84853j;

    /* JADX INFO: renamed from: k */
    private FrameLayout f84854k;

    /* JADX INFO: renamed from: l */
    private Animator f84855l;

    /* JADX INFO: renamed from: m */
    private final float f84856m;

    /* JADX INFO: renamed from: n */
    private int f84857n;

    /* JADX INFO: renamed from: o */
    private int f84858o;

    /* JADX INFO: renamed from: p */
    private CharSequence f84859p;

    /* JADX INFO: renamed from: q */
    private boolean f84860q;

    /* JADX INFO: renamed from: r */
    private TextView f84861r;

    /* JADX INFO: renamed from: s */
    private CharSequence f84862s;

    /* JADX INFO: renamed from: t */
    private int f84863t;

    /* JADX INFO: renamed from: u */
    private int f84864u;

    /* JADX INFO: renamed from: v */
    private ColorStateList f84865v;

    /* JADX INFO: renamed from: w */
    private CharSequence f84866w;

    /* JADX INFO: renamed from: x */
    private boolean f84867x;

    /* JADX INFO: renamed from: y */
    private TextView f84868y;

    /* JADX INFO: renamed from: z */
    private int f84869z;

    public IndicatorViewController(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f84850g = context;
        this.f84851h = textInputLayout;
        this.f84856m = context.getResources().getDimensionPixelSize(R.dimen.f81375q);
        this.f84844a = MotionUtils.m77123f(context, R.attr.f81203c0, 217);
        this.f84845b = MotionUtils.m77123f(context, R.attr.f81196Y, 167);
        this.f84846c = MotionUtils.m77123f(context, R.attr.f81203c0, 167);
        this.f84847d = MotionUtils.m77124g(context, R.attr.f81207e0, AnimationUtils.f82174d);
        int i3 = R.attr.f81207e0;
        TimeInterpolator timeInterpolator = AnimationUtils.f82171a;
        this.f84848e = MotionUtils.m77124g(context, i3, timeInterpolator);
        this.f84849f = MotionUtils.m77124g(context, R.attr.f81211g0, timeInterpolator);
    }

    /* JADX INFO: renamed from: D */
    private void m78337D(int i3, int i4) {
        TextView textViewM78350m;
        TextView textViewM78350m2;
        if (i3 == i4) {
            return;
        }
        if (i4 != 0 && (textViewM78350m2 = m78350m(i4)) != null) {
            textViewM78350m2.setVisibility(0);
            textViewM78350m2.setAlpha(1.0f);
        }
        if (i3 != 0 && (textViewM78350m = m78350m(i3)) != null) {
            textViewM78350m.setVisibility(4);
            if (i3 == 1) {
                textViewM78350m.setText((CharSequence) null);
            }
        }
        this.f84857n = i4;
    }

    /* JADX INFO: renamed from: M */
    private void m78338M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* JADX INFO: renamed from: O */
    private void m78339O(ViewGroup viewGroup, int i3) {
        if (i3 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: P */
    private boolean m78340P(TextView textView, CharSequence charSequence) {
        return ViewCompat.m27910Z(this.f84851h) && this.f84851h.isEnabled() && !(this.f84858o == this.f84857n && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    /* JADX INFO: renamed from: S */
    private void m78341S(final int i3, final int i4, boolean z2) {
        if (i3 == i4) {
            return;
        }
        if (z2) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f84855l = animatorSet;
            ArrayList arrayList = new ArrayList();
            m78347i(arrayList, this.f84867x, this.f84868y, 2, i3, i4);
            m78347i(arrayList, this.f84860q, this.f84861r, 1, i3, i4);
            AnimatorSetCompat.m74724a(animatorSet, arrayList);
            final TextView textViewM78350m = m78350m(i3);
            final TextView textViewM78350m2 = m78350m(i4);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.textfield.IndicatorViewController.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    IndicatorViewController.this.f84857n = i4;
                    IndicatorViewController.this.f84855l = null;
                    TextView textView = textViewM78350m;
                    if (textView != null) {
                        textView.setVisibility(4);
                        if (i3 == 1 && IndicatorViewController.this.f84861r != null) {
                            IndicatorViewController.this.f84861r.setText((CharSequence) null);
                        }
                    }
                    TextView textView2 = textViewM78350m2;
                    if (textView2 != null) {
                        textView2.setTranslationY(0.0f);
                        textViewM78350m2.setAlpha(1.0f);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    TextView textView = textViewM78350m2;
                    if (textView != null) {
                        textView.setVisibility(0);
                        textViewM78350m2.setAlpha(0.0f);
                    }
                }
            });
            animatorSet.start();
        } else {
            m78337D(i3, i4);
        }
        this.f84851h.m78510p0();
        this.f84851h.m78512u0(z2);
        this.f84851h.m78497A0();
    }

    /* JADX INFO: renamed from: g */
    private boolean m78346g() {
        return (this.f84852i == null || this.f84851h.getEditText() == null) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    private void m78347i(List list, boolean z2, TextView textView, int i3, int i4, int i5) {
        if (textView == null || !z2) {
            return;
        }
        if (i3 == i5 || i3 == i4) {
            ObjectAnimator objectAnimatorM78348j = m78348j(textView, i5 == i3);
            if (i3 == i5 && i4 != 0) {
                objectAnimatorM78348j.setStartDelay(this.f84846c);
            }
            list.add(objectAnimatorM78348j);
            if (i5 != i3 || i4 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorM78349k = m78349k(textView);
            objectAnimatorM78349k.setStartDelay(this.f84846c);
            list.add(objectAnimatorM78349k);
        }
    }

    /* JADX INFO: renamed from: j */
    private ObjectAnimator m78348j(TextView textView, boolean z2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z2 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z2 ? this.f84845b : this.f84846c);
        objectAnimatorOfFloat.setInterpolator(z2 ? this.f84848e : this.f84849f);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: k */
    private ObjectAnimator m78349k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f84856m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f84844a);
        objectAnimatorOfFloat.setInterpolator(this.f84847d);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: m */
    private TextView m78350m(int i3) {
        if (i3 == 1) {
            return this.f84861r;
        }
        if (i3 != 2) {
            return null;
        }
        return this.f84868y;
    }

    /* JADX INFO: renamed from: v */
    private int m78351v(boolean z2, int i3, int i4) {
        return z2 ? this.f84850g.getResources().getDimensionPixelSize(i3) : i4;
    }

    /* JADX INFO: renamed from: y */
    private boolean m78352y(int i3) {
        return (i3 != 1 || this.f84861r == null || TextUtils.isEmpty(this.f84859p)) ? false : true;
    }

    /* JADX INFO: renamed from: A */
    boolean m78353A() {
        return this.f84860q;
    }

    /* JADX INFO: renamed from: B */
    boolean m78354B() {
        return this.f84867x;
    }

    /* JADX INFO: renamed from: C */
    void m78355C(TextView textView, int i3) {
        FrameLayout frameLayout;
        if (this.f84852i == null) {
            return;
        }
        if (!m78381z(i3) || (frameLayout = this.f84854k) == null) {
            this.f84852i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i4 = this.f84853j - 1;
        this.f84853j = i4;
        m78339O(this.f84852i, i4);
    }

    /* JADX INFO: renamed from: E */
    void m78356E(int i3) {
        this.f84863t = i3;
        TextView textView = this.f84861r;
        if (textView != null) {
            ViewCompat.m27962y0(textView, i3);
        }
    }

    /* JADX INFO: renamed from: F */
    void m78357F(CharSequence charSequence) {
        this.f84862s = charSequence;
        TextView textView = this.f84861r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: G */
    void m78358G(boolean z2) {
        if (this.f84860q == z2) {
            return;
        }
        m78369h();
        if (z2) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f84850g);
            this.f84861r = appCompatTextView;
            appCompatTextView.setId(R.id.f81446m0);
            this.f84861r.setTextAlignment(5);
            Typeface typeface = this.f84843B;
            if (typeface != null) {
                this.f84861r.setTypeface(typeface);
            }
            m78359H(this.f84864u);
            m78360I(this.f84865v);
            m78357F(this.f84862s);
            m78356E(this.f84863t);
            this.f84861r.setVisibility(4);
            m78367e(this.f84861r, 0);
        } else {
            m78379w();
            m78355C(this.f84861r, 0);
            this.f84861r = null;
            this.f84851h.m78510p0();
            this.f84851h.m78497A0();
        }
        this.f84860q = z2;
    }

    /* JADX INFO: renamed from: H */
    void m78359H(int i3) {
        this.f84864u = i3;
        TextView textView = this.f84861r;
        if (textView != null) {
            this.f84851h.m78504c0(textView, i3);
        }
    }

    /* JADX INFO: renamed from: I */
    void m78360I(ColorStateList colorStateList) {
        this.f84865v = colorStateList;
        TextView textView = this.f84861r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: J */
    void m78361J(int i3) {
        this.f84869z = i3;
        TextView textView = this.f84868y;
        if (textView != null) {
            TextViewCompat.m28767o(textView, i3);
        }
    }

    /* JADX INFO: renamed from: K */
    void m78362K(boolean z2) {
        if (this.f84867x == z2) {
            return;
        }
        m78369h();
        if (z2) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f84850g);
            this.f84868y = appCompatTextView;
            appCompatTextView.setId(R.id.f81448n0);
            this.f84868y.setTextAlignment(5);
            Typeface typeface = this.f84843B;
            if (typeface != null) {
                this.f84868y.setTypeface(typeface);
            }
            this.f84868y.setVisibility(4);
            ViewCompat.m27962y0(this.f84868y, 1);
            m78361J(this.f84869z);
            m78363L(this.f84842A);
            m78367e(this.f84868y, 1);
            this.f84868y.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.google.android.material.textfield.IndicatorViewController.2
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    EditText editText = IndicatorViewController.this.f84851h.getEditText();
                    if (editText != null) {
                        accessibilityNodeInfo.setLabeledBy(editText);
                    }
                }
            });
        } else {
            m78380x();
            m78355C(this.f84868y, 1);
            this.f84868y = null;
            this.f84851h.m78510p0();
            this.f84851h.m78497A0();
        }
        this.f84867x = z2;
    }

    /* JADX INFO: renamed from: L */
    void m78363L(ColorStateList colorStateList) {
        this.f84842A = colorStateList;
        TextView textView = this.f84868y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: N */
    void m78364N(Typeface typeface) {
        if (typeface != this.f84843B) {
            this.f84843B = typeface;
            m78338M(this.f84861r, typeface);
            m78338M(this.f84868y, typeface);
        }
    }

    /* JADX INFO: renamed from: Q */
    void m78365Q(CharSequence charSequence) {
        m78369h();
        this.f84859p = charSequence;
        this.f84861r.setText(charSequence);
        int i3 = this.f84857n;
        if (i3 != 1) {
            this.f84858o = 1;
        }
        m78341S(i3, this.f84858o, m78340P(this.f84861r, charSequence));
    }

    /* JADX INFO: renamed from: R */
    void m78366R(CharSequence charSequence) {
        m78369h();
        this.f84866w = charSequence;
        this.f84868y.setText(charSequence);
        int i3 = this.f84857n;
        if (i3 != 2) {
            this.f84858o = 2;
        }
        m78341S(i3, this.f84858o, m78340P(this.f84868y, charSequence));
    }

    /* JADX INFO: renamed from: e */
    void m78367e(TextView textView, int i3) {
        if (this.f84852i == null && this.f84854k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f84850g);
            this.f84852i = linearLayout;
            linearLayout.setOrientation(0);
            this.f84851h.addView(this.f84852i, -1, -2);
            this.f84854k = new FrameLayout(this.f84850g);
            this.f84852i.addView(this.f84854k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f84851h.getEditText() != null) {
                m78368f();
            }
        }
        if (m78381z(i3)) {
            this.f84854k.setVisibility(0);
            this.f84854k.addView(textView);
        } else {
            this.f84852i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f84852i.setVisibility(0);
        this.f84853j++;
    }

    /* JADX INFO: renamed from: f */
    void m78368f() {
        if (m78346g()) {
            EditText editText = this.f84851h.getEditText();
            boolean zM77348j = MaterialResources.m77348j(this.f84850g);
            ViewCompat.m27889O0(this.f84852i, m78351v(zM77348j, R.dimen.f81346b0, ViewCompat.m27880K(editText)), m78351v(zM77348j, R.dimen.f81348c0, this.f84850g.getResources().getDimensionPixelSize(R.dimen.f81344a0)), m78351v(zM77348j, R.dimen.f81346b0, ViewCompat.m27878J(editText)), 0);
        }
    }

    /* JADX INFO: renamed from: h */
    void m78369h() {
        Animator animator = this.f84855l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: renamed from: l */
    boolean m78370l() {
        return m78352y(this.f84858o);
    }

    /* JADX INFO: renamed from: n */
    int m78371n() {
        return this.f84863t;
    }

    /* JADX INFO: renamed from: o */
    CharSequence m78372o() {
        return this.f84862s;
    }

    /* JADX INFO: renamed from: p */
    CharSequence m78373p() {
        return this.f84859p;
    }

    /* JADX INFO: renamed from: q */
    int m78374q() {
        TextView textView = this.f84861r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    ColorStateList m78375r() {
        TextView textView = this.f84861r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    CharSequence m78376s() {
        return this.f84866w;
    }

    /* JADX INFO: renamed from: t */
    View m78377t() {
        return this.f84868y;
    }

    /* JADX INFO: renamed from: u */
    int m78378u() {
        TextView textView = this.f84868y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: w */
    void m78379w() {
        this.f84859p = null;
        m78369h();
        if (this.f84857n == 1) {
            if (!this.f84867x || TextUtils.isEmpty(this.f84866w)) {
                this.f84858o = 0;
            } else {
                this.f84858o = 2;
            }
        }
        m78341S(this.f84857n, this.f84858o, m78340P(this.f84861r, ""));
    }

    /* JADX INFO: renamed from: x */
    void m78380x() {
        m78369h();
        int i3 = this.f84857n;
        if (i3 == 2) {
            this.f84858o = 0;
        }
        m78341S(i3, this.f84858o, m78340P(this.f84868y, ""));
    }

    /* JADX INFO: renamed from: z */
    boolean m78381z(int i3) {
        return i3 == 0 || i3 == 1;
    }
}
