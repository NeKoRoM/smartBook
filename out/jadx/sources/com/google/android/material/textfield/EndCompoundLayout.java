package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityManagerCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"ViewConstructor"})
class EndCompoundLayout extends LinearLayout {

    /* JADX INFO: renamed from: b */
    final TextInputLayout f84808b;

    /* JADX INFO: renamed from: c */
    private final FrameLayout f84809c;

    /* JADX INFO: renamed from: d */
    private final CheckableImageButton f84810d;

    /* JADX INFO: renamed from: f */
    private ColorStateList f84811f;

    /* JADX INFO: renamed from: g */
    private PorterDuff.Mode f84812g;

    /* JADX INFO: renamed from: h */
    private View.OnLongClickListener f84813h;

    /* JADX INFO: renamed from: i */
    private final CheckableImageButton f84814i;

    /* JADX INFO: renamed from: j */
    private final EndIconDelegates f84815j;

    /* JADX INFO: renamed from: k */
    private int f84816k;

    /* JADX INFO: renamed from: l */
    private final LinkedHashSet f84817l;

    /* JADX INFO: renamed from: m */
    private ColorStateList f84818m;

    /* JADX INFO: renamed from: n */
    private PorterDuff.Mode f84819n;

    /* JADX INFO: renamed from: o */
    private int f84820o;

    /* JADX INFO: renamed from: p */
    private ImageView.ScaleType f84821p;

    /* JADX INFO: renamed from: q */
    private View.OnLongClickListener f84822q;

    /* JADX INFO: renamed from: r */
    private CharSequence f84823r;

    /* JADX INFO: renamed from: s */
    private final TextView f84824s;

    /* JADX INFO: renamed from: t */
    private boolean f84825t;

    /* JADX INFO: renamed from: u */
    private EditText f84826u;

    /* JADX INFO: renamed from: v */
    private final AccessibilityManager f84827v;

    /* JADX INFO: renamed from: w */
    private AccessibilityManagerCompat.TouchExplorationStateChangeListener f84828w;

    /* JADX INFO: renamed from: x */
    private final TextWatcher f84829x;

    /* JADX INFO: renamed from: y */
    private final TextInputLayout.OnEditTextAttachedListener f84830y;

    /* JADX INFO: loaded from: classes5.dex */
    private static class EndIconDelegates {

        /* JADX INFO: renamed from: a */
        private final SparseArray f84834a = new SparseArray();

        /* JADX INFO: renamed from: b */
        private final EndCompoundLayout f84835b;

        /* JADX INFO: renamed from: c */
        private final int f84836c;

        /* JADX INFO: renamed from: d */
        private final int f84837d;

        EndIconDelegates(EndCompoundLayout endCompoundLayout, TintTypedArray tintTypedArray) {
            this.f84835b = endCompoundLayout;
            this.f84836c = tintTypedArray.m1844n(R.styleable.f81620A8, 0);
            this.f84837d = tintTypedArray.m1844n(R.styleable.f81874Y8, 0);
        }

        /* JADX INFO: renamed from: b */
        private EndIconDelegate m78323b(int i3) {
            if (i3 == -1) {
                return new CustomEndIconDelegate(this.f84835b);
            }
            if (i3 == 0) {
                return new NoEndIconDelegate(this.f84835b);
            }
            if (i3 == 1) {
                return new PasswordToggleEndIconDelegate(this.f84835b, this.f84837d);
            }
            if (i3 == 2) {
                return new ClearTextEndIconDelegate(this.f84835b);
            }
            if (i3 == 3) {
                return new DropdownMenuEndIconDelegate(this.f84835b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i3);
        }

        /* JADX INFO: renamed from: c */
        EndIconDelegate m78324c(int i3) {
            EndIconDelegate endIconDelegate = (EndIconDelegate) this.f84834a.get(i3);
            if (endIconDelegate != null) {
                return endIconDelegate;
            }
            EndIconDelegate endIconDelegateM78323b = m78323b(i3);
            this.f84834a.append(i3, endIconDelegateM78323b);
            return endIconDelegateM78323b;
        }
    }

    EndCompoundLayout(TextInputLayout textInputLayout, TintTypedArray tintTypedArray) {
        super(textInputLayout.getContext());
        this.f84816k = 0;
        this.f84817l = new LinkedHashSet();
        this.f84829x = new TextWatcherAdapter() { // from class: com.google.android.material.textfield.EndCompoundLayout.1
            @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                EndCompoundLayout.this.m78301m().mo78188a(editable);
            }

            @Override // com.google.android.material.internal.TextWatcherAdapter, android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                EndCompoundLayout.this.m78301m().mo78325b(charSequence, i3, i4, i5);
            }
        };
        TextInputLayout.OnEditTextAttachedListener onEditTextAttachedListener = new TextInputLayout.OnEditTextAttachedListener() { // from class: com.google.android.material.textfield.EndCompoundLayout.2
            @Override // com.google.android.material.textfield.TextInputLayout.OnEditTextAttachedListener
            /* JADX INFO: renamed from: a */
            public void mo78321a(TextInputLayout textInputLayout2) {
                if (EndCompoundLayout.this.f84826u == textInputLayout2.getEditText()) {
                    return;
                }
                if (EndCompoundLayout.this.f84826u != null) {
                    EndCompoundLayout.this.f84826u.removeTextChangedListener(EndCompoundLayout.this.f84829x);
                    if (EndCompoundLayout.this.f84826u.getOnFocusChangeListener() == EndCompoundLayout.this.m78301m().mo78191e()) {
                        EndCompoundLayout.this.f84826u.setOnFocusChangeListener(null);
                    }
                }
                EndCompoundLayout.this.f84826u = textInputLayout2.getEditText();
                if (EndCompoundLayout.this.f84826u != null) {
                    EndCompoundLayout.this.f84826u.addTextChangedListener(EndCompoundLayout.this.f84829x);
                }
                EndCompoundLayout.this.m78301m().mo78194n(EndCompoundLayout.this.f84826u);
                EndCompoundLayout endCompoundLayout = EndCompoundLayout.this;
                endCompoundLayout.m78255h0(endCompoundLayout.m78301m());
            }
        };
        this.f84830y = onEditTextAttachedListener;
        this.f84827v = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f84808b = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f84809c = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonM78256i = m78256i(this, layoutInflaterFrom, R.id.f81442k0);
        this.f84810d = checkableImageButtonM78256i;
        CheckableImageButton checkableImageButtonM78256i2 = m78256i(frameLayout, layoutInflaterFrom, R.id.f81440j0);
        this.f84814i = checkableImageButtonM78256i2;
        this.f84815j = new EndIconDelegates(this, tintTypedArray);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f84824s = appCompatTextView;
        m78245C(tintTypedArray);
        m78244B(tintTypedArray);
        m78246D(tintTypedArray);
        frameLayout.addView(checkableImageButtonM78256i2);
        addView(appCompatTextView);
        addView(frameLayout);
        addView(checkableImageButtonM78256i);
        textInputLayout.m78506i(onEditTextAttachedListener);
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.google.android.material.textfield.EndCompoundLayout.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                EndCompoundLayout.this.m78254g();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                EndCompoundLayout.this.m78247M();
            }
        });
    }

    /* JADX INFO: renamed from: B */
    private void m78244B(TintTypedArray tintTypedArray) {
        if (!tintTypedArray.m1849s(R.styleable.f81884Z8)) {
            if (tintTypedArray.m1849s(R.styleable.f81664E8)) {
                this.f84818m = MaterialResources.m77340b(getContext(), tintTypedArray, R.styleable.f81664E8);
            }
            if (tintTypedArray.m1849s(R.styleable.f81675F8)) {
                this.f84819n = ViewUtils.m77052q(tintTypedArray.m1841k(R.styleable.f81675F8, -1), null);
            }
        }
        if (tintTypedArray.m1849s(R.styleable.f81642C8)) {
            m78281U(tintTypedArray.m1841k(R.styleable.f81642C8, 0));
            if (tintTypedArray.m1849s(R.styleable.f82169z8)) {
                m78277Q(tintTypedArray.m1846p(R.styleable.f82169z8));
            }
            m78275O(tintTypedArray.m1831a(R.styleable.f82158y8, true));
        } else if (tintTypedArray.m1849s(R.styleable.f81884Z8)) {
            if (tintTypedArray.m1849s(R.styleable.f81895a9)) {
                this.f84818m = MaterialResources.m77340b(getContext(), tintTypedArray, R.styleable.f81895a9);
            }
            if (tintTypedArray.m1849s(R.styleable.f81906b9)) {
                this.f84819n = ViewUtils.m77052q(tintTypedArray.m1841k(R.styleable.f81906b9, -1), null);
            }
            m78281U(tintTypedArray.m1831a(R.styleable.f81884Z8, false) ? 1 : 0);
            m78277Q(tintTypedArray.m1846p(R.styleable.f81864X8));
        }
        m78280T(tintTypedArray.m1836f(R.styleable.f81631B8, getResources().getDimensionPixelSize(R.dimen.f81306B0)));
        if (tintTypedArray.m1849s(R.styleable.f81653D8)) {
            m78284X(IconHelper.m78328b(tintTypedArray.m1841k(R.styleable.f81653D8, -1)));
        }
    }

    /* JADX INFO: renamed from: C */
    private void m78245C(TintTypedArray tintTypedArray) {
        if (tintTypedArray.m1849s(R.styleable.f81730K8)) {
            this.f84811f = MaterialResources.m77340b(getContext(), tintTypedArray, R.styleable.f81730K8);
        }
        if (tintTypedArray.m1849s(R.styleable.f81741L8)) {
            this.f84812g = ViewUtils.m77052q(tintTypedArray.m1841k(R.styleable.f81741L8, -1), null);
        }
        if (tintTypedArray.m1849s(R.styleable.f81719J8)) {
            m78289c0(tintTypedArray.m1837g(R.styleable.f81719J8));
        }
        this.f84810d.setContentDescription(getResources().getText(R.string.f81541f));
        ViewCompat.m27873G0(this.f84810d, 2);
        this.f84810d.setClickable(false);
        this.f84810d.setPressable(false);
        this.f84810d.setFocusable(false);
    }

    /* JADX INFO: renamed from: D */
    private void m78246D(TintTypedArray tintTypedArray) {
        this.f84824s.setVisibility(8);
        this.f84824s.setId(R.id.f81454q0);
        this.f84824s.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        ViewCompat.m27962y0(this.f84824s, 1);
        m78310q0(tintTypedArray.m1844n(R.styleable.f82071q9, 0));
        if (tintTypedArray.m1849s(R.styleable.f82082r9)) {
            m78312r0(tintTypedArray.m1833c(R.styleable.f82082r9));
        }
        m78308p0(tintTypedArray.m1846p(R.styleable.f82060p9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m78247M() {
        AccessibilityManager accessibilityManager;
        AccessibilityManagerCompat.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f84828w;
        if (touchExplorationStateChangeListener == null || (accessibilityManager = this.f84827v) == null) {
            return;
        }
        AccessibilityManagerCompat.m28288b(accessibilityManager, touchExplorationStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m78254g() {
        if (this.f84828w == null || this.f84827v == null || !ViewCompat.m27908Y(this)) {
            return;
        }
        AccessibilityManagerCompat.m28287a(this.f84827v, this.f84828w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public void m78255h0(EndIconDelegate endIconDelegate) {
        if (this.f84826u == null) {
            return;
        }
        if (endIconDelegate.mo78191e() != null) {
            this.f84826u.setOnFocusChangeListener(endIconDelegate.mo78191e());
        }
        if (endIconDelegate.mo78193g() != null) {
            this.f84814i.setOnFocusChangeListener(endIconDelegate.mo78193g());
        }
    }

    /* JADX INFO: renamed from: i */
    private CheckableImageButton m78256i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i3) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.f81488k, viewGroup, false);
        checkableImageButton.setId(i3);
        IconHelper.m78331e(checkableImageButton);
        if (MaterialResources.m77348j(getContext())) {
            MarginLayoutParamsCompat.m27763d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    /* JADX INFO: renamed from: j */
    private void m78257j(int i3) {
        Iterator it = this.f84817l.iterator();
        while (it.hasNext()) {
            ((TextInputLayout.OnEndIconChangedListener) it.next()).m78514a(this.f84808b, i3);
        }
    }

    /* JADX INFO: renamed from: s0 */
    private void m78258s0(EndIconDelegate endIconDelegate) {
        endIconDelegate.mo78196s();
        this.f84828w = endIconDelegate.mo78234h();
        m78254g();
    }

    /* JADX INFO: renamed from: t */
    private int m78259t(EndIconDelegate endIconDelegate) {
        int i3 = this.f84815j.f84836c;
        return i3 == 0 ? endIconDelegate.mo78190d() : i3;
    }

    /* JADX INFO: renamed from: t0 */
    private void m78260t0(EndIconDelegate endIconDelegate) {
        m78247M();
        this.f84828w = null;
        endIconDelegate.mo78197u();
    }

    /* JADX INFO: renamed from: u0 */
    private void m78261u0(boolean z2) {
        if (!z2 || m78303n() == null) {
            IconHelper.m78327a(this.f84808b, this.f84814i, this.f84818m, this.f84819n);
            return;
        }
        Drawable drawableMutate = DrawableCompat.m27199r(m78303n()).mutate();
        DrawableCompat.m27195n(drawableMutate, this.f84808b.getErrorCurrentTextColors());
        this.f84814i.setImageDrawable(drawableMutate);
    }

    /* JADX INFO: renamed from: v0 */
    private void m78262v0() {
        this.f84809c.setVisibility((this.f84814i.getVisibility() != 0 || m78268G()) ? 8 : 0);
        setVisibility((m78267F() || m78268G() || ((this.f84823r == null || this.f84825t) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* JADX INFO: renamed from: w0 */
    private void m78263w0() {
        this.f84810d.setVisibility(m78313s() != null && this.f84808b.m78499N() && this.f84808b.m78505d0() ? 0 : 8);
        m78262v0();
        m78318x0();
        if (m78265A()) {
            return;
        }
        this.f84808b.m78509o0();
    }

    /* JADX INFO: renamed from: y0 */
    private void m78264y0() {
        int visibility = this.f84824s.getVisibility();
        int i3 = (this.f84823r == null || this.f84825t) ? 8 : 0;
        if (visibility != i3) {
            m78301m().mo78195q(i3 == 0);
        }
        m78262v0();
        this.f84824s.setVisibility(i3);
        this.f84808b.m78509o0();
    }

    /* JADX INFO: renamed from: A */
    boolean m78265A() {
        return this.f84816k != 0;
    }

    /* JADX INFO: renamed from: E */
    boolean m78266E() {
        return m78265A() && this.f84814i.isChecked();
    }

    /* JADX INFO: renamed from: F */
    boolean m78267F() {
        return this.f84809c.getVisibility() == 0 && this.f84814i.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: G */
    boolean m78268G() {
        return this.f84810d.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: H */
    void m78269H(boolean z2) {
        this.f84825t = z2;
        m78264y0();
    }

    /* JADX INFO: renamed from: I */
    void m78270I() {
        m78263w0();
        m78272K();
        m78271J();
        if (m78301m().mo78242t()) {
            m78261u0(this.f84808b.m78505d0());
        }
    }

    /* JADX INFO: renamed from: J */
    void m78271J() {
        IconHelper.m78330d(this.f84808b, this.f84814i, this.f84818m);
    }

    /* JADX INFO: renamed from: K */
    void m78272K() {
        IconHelper.m78330d(this.f84808b, this.f84810d, this.f84811f);
    }

    /* JADX INFO: renamed from: L */
    void m78273L(boolean z2) {
        boolean z3;
        boolean zIsActivated;
        boolean zIsChecked;
        EndIconDelegate endIconDelegateM78301m = m78301m();
        boolean z4 = true;
        if (!endIconDelegateM78301m.mo78238l() || (zIsChecked = this.f84814i.isChecked()) == endIconDelegateM78301m.mo78239m()) {
            z3 = false;
        } else {
            this.f84814i.setChecked(!zIsChecked);
            z3 = true;
        }
        if (!endIconDelegateM78301m.mo78236j() || (zIsActivated = this.f84814i.isActivated()) == endIconDelegateM78301m.mo78237k()) {
            z4 = z3;
        } else {
            m78274N(!zIsActivated);
        }
        if (z2 || z4) {
            m78271J();
        }
    }

    /* JADX INFO: renamed from: N */
    void m78274N(boolean z2) {
        this.f84814i.setActivated(z2);
    }

    /* JADX INFO: renamed from: O */
    void m78275O(boolean z2) {
        this.f84814i.setCheckable(z2);
    }

    /* JADX INFO: renamed from: P */
    void m78276P(int i3) {
        m78277Q(i3 != 0 ? getResources().getText(i3) : null);
    }

    /* JADX INFO: renamed from: Q */
    void m78277Q(CharSequence charSequence) {
        if (m78299l() != charSequence) {
            this.f84814i.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: R */
    void m78278R(int i3) {
        m78279S(i3 != 0 ? AppCompatResources.m875b(getContext(), i3) : null);
    }

    /* JADX INFO: renamed from: S */
    void m78279S(Drawable drawable) {
        this.f84814i.setImageDrawable(drawable);
        if (drawable != null) {
            IconHelper.m78327a(this.f84808b, this.f84814i, this.f84818m, this.f84819n);
            m78271J();
        }
    }

    /* JADX INFO: renamed from: T */
    void m78280T(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i3 != this.f84820o) {
            this.f84820o = i3;
            IconHelper.m78333g(this.f84814i, i3);
            IconHelper.m78333g(this.f84810d, i3);
        }
    }

    /* JADX INFO: renamed from: U */
    void m78281U(int i3) {
        if (this.f84816k == i3) {
            return;
        }
        m78260t0(m78301m());
        int i4 = this.f84816k;
        this.f84816k = i3;
        m78257j(i4);
        m78287a0(i3 != 0);
        EndIconDelegate endIconDelegateM78301m = m78301m();
        m78278R(m78259t(endIconDelegateM78301m));
        m78276P(endIconDelegateM78301m.mo78189c());
        m78275O(endIconDelegateM78301m.mo78238l());
        if (!endIconDelegateM78301m.mo78235i(this.f84808b.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f84808b.getBoxBackgroundMode() + " is not supported by the end icon mode " + i3);
        }
        m78258s0(endIconDelegateM78301m);
        m78282V(endIconDelegateM78301m.mo78192f());
        EditText editText = this.f84826u;
        if (editText != null) {
            endIconDelegateM78301m.mo78194n(editText);
            m78255h0(endIconDelegateM78301m);
        }
        IconHelper.m78327a(this.f84808b, this.f84814i, this.f84818m, this.f84819n);
        m78273L(true);
    }

    /* JADX INFO: renamed from: V */
    void m78282V(View.OnClickListener onClickListener) {
        IconHelper.m78334h(this.f84814i, onClickListener, this.f84822q);
    }

    /* JADX INFO: renamed from: W */
    void m78283W(View.OnLongClickListener onLongClickListener) {
        this.f84822q = onLongClickListener;
        IconHelper.m78335i(this.f84814i, onLongClickListener);
    }

    /* JADX INFO: renamed from: X */
    void m78284X(ImageView.ScaleType scaleType) {
        this.f84821p = scaleType;
        IconHelper.m78336j(this.f84814i, scaleType);
        IconHelper.m78336j(this.f84810d, scaleType);
    }

    /* JADX INFO: renamed from: Y */
    void m78285Y(ColorStateList colorStateList) {
        if (this.f84818m != colorStateList) {
            this.f84818m = colorStateList;
            IconHelper.m78327a(this.f84808b, this.f84814i, colorStateList, this.f84819n);
        }
    }

    /* JADX INFO: renamed from: Z */
    void m78286Z(PorterDuff.Mode mode) {
        if (this.f84819n != mode) {
            this.f84819n = mode;
            IconHelper.m78327a(this.f84808b, this.f84814i, this.f84818m, mode);
        }
    }

    /* JADX INFO: renamed from: a0 */
    void m78287a0(boolean z2) {
        if (m78267F() != z2) {
            this.f84814i.setVisibility(z2 ? 0 : 8);
            m78262v0();
            m78318x0();
            this.f84808b.m78509o0();
        }
    }

    /* JADX INFO: renamed from: b0 */
    void m78288b0(int i3) {
        m78289c0(i3 != 0 ? AppCompatResources.m875b(getContext(), i3) : null);
        m78272K();
    }

    /* JADX INFO: renamed from: c0 */
    void m78289c0(Drawable drawable) {
        this.f84810d.setImageDrawable(drawable);
        m78263w0();
        IconHelper.m78327a(this.f84808b, this.f84810d, this.f84811f, this.f84812g);
    }

    /* JADX INFO: renamed from: d0 */
    void m78290d0(View.OnClickListener onClickListener) {
        IconHelper.m78334h(this.f84810d, onClickListener, this.f84813h);
    }

    /* JADX INFO: renamed from: e0 */
    void m78291e0(View.OnLongClickListener onLongClickListener) {
        this.f84813h = onLongClickListener;
        IconHelper.m78335i(this.f84810d, onLongClickListener);
    }

    /* JADX INFO: renamed from: f0 */
    void m78292f0(ColorStateList colorStateList) {
        if (this.f84811f != colorStateList) {
            this.f84811f = colorStateList;
            IconHelper.m78327a(this.f84808b, this.f84810d, colorStateList, this.f84812g);
        }
    }

    /* JADX INFO: renamed from: g0 */
    void m78293g0(PorterDuff.Mode mode) {
        if (this.f84812g != mode) {
            this.f84812g = mode;
            IconHelper.m78327a(this.f84808b, this.f84810d, this.f84811f, mode);
        }
    }

    /* JADX INFO: renamed from: h */
    void m78294h() {
        this.f84814i.performClick();
        this.f84814i.jumpDrawablesToCurrentState();
    }

    /* JADX INFO: renamed from: i0 */
    void m78295i0(int i3) {
        m78296j0(i3 != 0 ? getResources().getText(i3) : null);
    }

    /* JADX INFO: renamed from: j0 */
    void m78296j0(CharSequence charSequence) {
        this.f84814i.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: k */
    CheckableImageButton m78297k() {
        if (m78268G()) {
            return this.f84810d;
        }
        if (m78265A() && m78267F()) {
            return this.f84814i;
        }
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    void m78298k0(int i3) {
        m78300l0(i3 != 0 ? AppCompatResources.m875b(getContext(), i3) : null);
    }

    /* JADX INFO: renamed from: l */
    CharSequence m78299l() {
        return this.f84814i.getContentDescription();
    }

    /* JADX INFO: renamed from: l0 */
    void m78300l0(Drawable drawable) {
        this.f84814i.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: m */
    EndIconDelegate m78301m() {
        return this.f84815j.m78324c(this.f84816k);
    }

    /* JADX INFO: renamed from: m0 */
    void m78302m0(boolean z2) {
        if (z2 && this.f84816k != 1) {
            m78281U(1);
        } else {
            if (z2) {
                return;
            }
            m78281U(0);
        }
    }

    /* JADX INFO: renamed from: n */
    Drawable m78303n() {
        return this.f84814i.getDrawable();
    }

    /* JADX INFO: renamed from: n0 */
    void m78304n0(ColorStateList colorStateList) {
        this.f84818m = colorStateList;
        IconHelper.m78327a(this.f84808b, this.f84814i, colorStateList, this.f84819n);
    }

    /* JADX INFO: renamed from: o */
    int m78305o() {
        return this.f84820o;
    }

    /* JADX INFO: renamed from: o0 */
    void m78306o0(PorterDuff.Mode mode) {
        this.f84819n = mode;
        IconHelper.m78327a(this.f84808b, this.f84814i, this.f84818m, mode);
    }

    /* JADX INFO: renamed from: p */
    int m78307p() {
        return this.f84816k;
    }

    /* JADX INFO: renamed from: p0 */
    void m78308p0(CharSequence charSequence) {
        this.f84823r = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f84824s.setText(charSequence);
        m78264y0();
    }

    /* JADX INFO: renamed from: q */
    ImageView.ScaleType m78309q() {
        return this.f84821p;
    }

    /* JADX INFO: renamed from: q0 */
    void m78310q0(int i3) {
        TextViewCompat.m28767o(this.f84824s, i3);
    }

    /* JADX INFO: renamed from: r */
    CheckableImageButton m78311r() {
        return this.f84814i;
    }

    /* JADX INFO: renamed from: r0 */
    void m78312r0(ColorStateList colorStateList) {
        this.f84824s.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: s */
    Drawable m78313s() {
        return this.f84810d.getDrawable();
    }

    /* JADX INFO: renamed from: u */
    CharSequence m78314u() {
        return this.f84814i.getContentDescription();
    }

    /* JADX INFO: renamed from: v */
    Drawable m78315v() {
        return this.f84814i.getDrawable();
    }

    /* JADX INFO: renamed from: w */
    CharSequence m78316w() {
        return this.f84823r;
    }

    /* JADX INFO: renamed from: x */
    ColorStateList m78317x() {
        return this.f84824s.getTextColors();
    }

    /* JADX INFO: renamed from: x0 */
    void m78318x0() {
        if (this.f84808b.f84940f == null) {
            return;
        }
        ViewCompat.m27889O0(this.f84824s, getContext().getResources().getDimensionPixelSize(R.dimen.f81350d0), this.f84808b.f84940f.getPaddingTop(), (m78267F() || m78268G()) ? 0 : ViewCompat.m27878J(this.f84808b.f84940f), this.f84808b.f84940f.getPaddingBottom());
    }

    /* JADX INFO: renamed from: y */
    int m78319y() {
        return ViewCompat.m27878J(this) + ViewCompat.m27878J(this.f84824s) + ((m78267F() || m78268G()) ? this.f84814i.getMeasuredWidth() + MarginLayoutParamsCompat.m27761b((ViewGroup.MarginLayoutParams) this.f84814i.getLayoutParams()) : 0);
    }

    /* JADX INFO: renamed from: z */
    TextView m78320z() {
        return this.f84824s;
    }
}
