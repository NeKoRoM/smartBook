package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;

/* JADX INFO: loaded from: classes14.dex */
@SuppressLint({"ViewConstructor"})
class StartCompoundLayout extends LinearLayout {

    /* JADX INFO: renamed from: b */
    private final TextInputLayout f84891b;

    /* JADX INFO: renamed from: c */
    private final TextView f84892c;

    /* JADX INFO: renamed from: d */
    private CharSequence f84893d;

    /* JADX INFO: renamed from: f */
    private final CheckableImageButton f84894f;

    /* JADX INFO: renamed from: g */
    private ColorStateList f84895g;

    /* JADX INFO: renamed from: h */
    private PorterDuff.Mode f84896h;

    /* JADX INFO: renamed from: i */
    private int f84897i;

    /* JADX INFO: renamed from: j */
    private ImageView.ScaleType f84898j;

    /* JADX INFO: renamed from: k */
    private View.OnLongClickListener f84899k;

    /* JADX INFO: renamed from: l */
    private boolean f84900l;

    StartCompoundLayout(TextInputLayout textInputLayout, TintTypedArray tintTypedArray) {
        super(textInputLayout.getContext());
        this.f84891b = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.f81489l, (ViewGroup) this, false);
        this.f84894f = checkableImageButton;
        IconHelper.m78331e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f84892c = appCompatTextView;
        m78405j(tintTypedArray);
        m78404i(tintTypedArray);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    /* JADX INFO: renamed from: C */
    private void m78403C() {
        int i3 = (this.f84893d == null || this.f84900l) ? 8 : 0;
        setVisibility((this.f84894f.getVisibility() == 0 || i3 == 0) ? 0 : 8);
        this.f84892c.setVisibility(i3);
        this.f84891b.m78509o0();
    }

    /* JADX INFO: renamed from: i */
    private void m78404i(TintTypedArray tintTypedArray) {
        this.f84892c.setVisibility(8);
        this.f84892c.setId(R.id.f81452p0);
        this.f84892c.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        ViewCompat.m27962y0(this.f84892c, 1);
        m78420o(tintTypedArray.m1844n(R.styleable.f81961g9, 0));
        if (tintTypedArray.m1849s(R.styleable.f81972h9)) {
            m78421p(tintTypedArray.m1833c(R.styleable.f81972h9));
        }
        m78419n(tintTypedArray.m1846p(R.styleable.f81950f9));
    }

    /* JADX INFO: renamed from: j */
    private void m78405j(TintTypedArray tintTypedArray) {
        if (MaterialResources.m77348j(getContext())) {
            MarginLayoutParamsCompat.m27762c((ViewGroup.MarginLayoutParams) this.f84894f.getLayoutParams(), 0);
        }
        m78426u(null);
        m78427v(null);
        if (tintTypedArray.m1849s(R.styleable.f82038n9)) {
            this.f84895g = MaterialResources.m77340b(getContext(), tintTypedArray, R.styleable.f82038n9);
        }
        if (tintTypedArray.m1849s(R.styleable.f82049o9)) {
            this.f84896h = ViewUtils.m77052q(tintTypedArray.m1841k(R.styleable.f82049o9, -1), null);
        }
        if (tintTypedArray.m1849s(R.styleable.f82005k9)) {
            m78424s(tintTypedArray.m1837g(R.styleable.f82005k9));
            if (tintTypedArray.m1849s(R.styleable.f81994j9)) {
                m78423r(tintTypedArray.m1846p(R.styleable.f81994j9));
            }
            m78422q(tintTypedArray.m1831a(R.styleable.f81983i9, true));
        }
        m78425t(tintTypedArray.m1836f(R.styleable.f82016l9, getResources().getDimensionPixelSize(R.dimen.f81306B0)));
        if (tintTypedArray.m1849s(R.styleable.f82027m9)) {
            m78428w(IconHelper.m78328b(tintTypedArray.m1841k(R.styleable.f82027m9, -1)));
        }
    }

    /* JADX INFO: renamed from: A */
    void m78406A(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        if (this.f84892c.getVisibility() != 0) {
            accessibilityNodeInfoCompat.m28355Z0(this.f84894f);
        } else {
            accessibilityNodeInfoCompat.m28315E0(this.f84892c);
            accessibilityNodeInfoCompat.m28355Z0(this.f84892c);
        }
    }

    /* JADX INFO: renamed from: B */
    void m78407B() {
        EditText editText = this.f84891b.f84940f;
        if (editText == null) {
            return;
        }
        ViewCompat.m27889O0(this.f84892c, m78416k() ? 0 : ViewCompat.m27880K(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R.dimen.f81350d0), editText.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: a */
    CharSequence m78408a() {
        return this.f84893d;
    }

    /* JADX INFO: renamed from: b */
    ColorStateList m78409b() {
        return this.f84892c.getTextColors();
    }

    /* JADX INFO: renamed from: c */
    int m78410c() {
        return ViewCompat.m27880K(this) + ViewCompat.m27880K(this.f84892c) + (m78416k() ? this.f84894f.getMeasuredWidth() + MarginLayoutParamsCompat.m27760a((ViewGroup.MarginLayoutParams) this.f84894f.getLayoutParams()) : 0);
    }

    /* JADX INFO: renamed from: d */
    TextView m78411d() {
        return this.f84892c;
    }

    /* JADX INFO: renamed from: e */
    CharSequence m78412e() {
        return this.f84894f.getContentDescription();
    }

    /* JADX INFO: renamed from: f */
    Drawable m78413f() {
        return this.f84894f.getDrawable();
    }

    /* JADX INFO: renamed from: g */
    int m78414g() {
        return this.f84897i;
    }

    /* JADX INFO: renamed from: h */
    ImageView.ScaleType m78415h() {
        return this.f84898j;
    }

    /* JADX INFO: renamed from: k */
    boolean m78416k() {
        return this.f84894f.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: l */
    void m78417l(boolean z2) {
        this.f84900l = z2;
        m78403C();
    }

    /* JADX INFO: renamed from: m */
    void m78418m() {
        IconHelper.m78330d(this.f84891b, this.f84894f, this.f84895g);
    }

    /* JADX INFO: renamed from: n */
    void m78419n(CharSequence charSequence) {
        this.f84893d = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f84892c.setText(charSequence);
        m78403C();
    }

    /* JADX INFO: renamed from: o */
    void m78420o(int i3) {
        TextViewCompat.m28767o(this.f84892c, i3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        m78407B();
    }

    /* JADX INFO: renamed from: p */
    void m78421p(ColorStateList colorStateList) {
        this.f84892c.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: q */
    void m78422q(boolean z2) {
        this.f84894f.setCheckable(z2);
    }

    /* JADX INFO: renamed from: r */
    void m78423r(CharSequence charSequence) {
        if (m78412e() != charSequence) {
            this.f84894f.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: s */
    void m78424s(Drawable drawable) {
        this.f84894f.setImageDrawable(drawable);
        if (drawable != null) {
            IconHelper.m78327a(this.f84891b, this.f84894f, this.f84895g, this.f84896h);
            m78431z(true);
            m78418m();
        } else {
            m78431z(false);
            m78426u(null);
            m78427v(null);
            m78423r(null);
        }
    }

    /* JADX INFO: renamed from: t */
    void m78425t(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i3 != this.f84897i) {
            this.f84897i = i3;
            IconHelper.m78333g(this.f84894f, i3);
        }
    }

    /* JADX INFO: renamed from: u */
    void m78426u(View.OnClickListener onClickListener) {
        IconHelper.m78334h(this.f84894f, onClickListener, this.f84899k);
    }

    /* JADX INFO: renamed from: v */
    void m78427v(View.OnLongClickListener onLongClickListener) {
        this.f84899k = onLongClickListener;
        IconHelper.m78335i(this.f84894f, onLongClickListener);
    }

    /* JADX INFO: renamed from: w */
    void m78428w(ImageView.ScaleType scaleType) {
        this.f84898j = scaleType;
        IconHelper.m78336j(this.f84894f, scaleType);
    }

    /* JADX INFO: renamed from: x */
    void m78429x(ColorStateList colorStateList) {
        if (this.f84895g != colorStateList) {
            this.f84895g = colorStateList;
            IconHelper.m78327a(this.f84891b, this.f84894f, colorStateList, this.f84896h);
        }
    }

    /* JADX INFO: renamed from: y */
    void m78430y(PorterDuff.Mode mode) {
        if (this.f84896h != mode) {
            this.f84896h = mode;
            IconHelper.m78327a(this.f84891b, this.f84894f, this.f84895g, mode);
        }
    }

    /* JADX INFO: renamed from: z */
    void m78431z(boolean z2) {
        if (m78416k() != z2) {
            this.f84894f.setVisibility(z2 ? 0 : 8);
            m78407B();
            m78403C();
        }
    }
}
