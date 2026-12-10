package com.yandex.div.internal.widget.tabs;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.core.view.ViewCompat;
import com.yandex.div.core.font.DivTypefaceProvider;
import com.yandex.div.core.font.DivTypefaceType;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.reuse.InputFocusTracker;
import com.yandex.div.internal.widget.SuperLineHeightTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class TabView extends SuperLineHeightTextView {

    /* JADX INFO: renamed from: k */
    private DivTypefaceProvider f136266k;

    /* JADX INFO: renamed from: l */
    private InputFocusTracker f136267l;

    /* JADX INFO: renamed from: m */
    private int f136268m;

    /* JADX INFO: renamed from: n */
    private boolean f136269n;

    /* JADX INFO: renamed from: o */
    private boolean f136270o;

    /* JADX INFO: renamed from: p */
    private MaxWidthProvider f136271p;

    /* JADX INFO: renamed from: q */
    private OnUpdateListener f136272q;

    /* JADX INFO: renamed from: r */
    private BaseIndicatorTabLayout.Tab f136273r;

    /* JADX INFO: renamed from: s */
    private DivTypefaceType f136274s;

    /* JADX INFO: renamed from: t */
    private DivTypefaceType f136275t;

    /* JADX INFO: renamed from: u */
    private boolean f136276u;

    /* JADX INFO: loaded from: classes13.dex */
    interface MaxWidthProvider {
        /* JADX INFO: renamed from: w */
        int mo124134w();
    }

    /* JADX INFO: loaded from: classes6.dex */
    interface OnUpdateListener {
        /* JADX INFO: renamed from: a */
        void mo124135a(TabView tabView);
    }

    public TabView(Context context) {
        this(context, null);
    }

    public TabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TabView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f136271p = new MaxWidthProvider() { // from class: com.yandex.div.internal.widget.tabs.j
            @Override // com.yandex.div.internal.widget.tabs.TabView.MaxWidthProvider
            /* JADX INFO: renamed from: w */
            public final int mo124134w() {
                return TabView.m124125B();
            }
        };
        setGravity(8388627);
        setClickable(true);
        setMaxLines(1);
        setSingleLine(true);
        setOnClickListener(new View.OnClickListener() { // from class: com.yandex.div.internal.widget.tabs.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TabView.m124126C(view);
            }
        });
    }

    /* JADX INFO: renamed from: A */
    private void m124124A(int i3, int i4) {
        BaseIndicatorTabLayout.Tab tab;
        CharSequence charSequenceM124094h;
        TextPaint paint;
        Layout layout = getLayout();
        if (layout == null || layout.getEllipsisCount(0) <= 0 || (tab = this.f136273r) == null || (charSequenceM124094h = tab.m124094h()) == null || (paint = layout.getPaint()) == null) {
            return;
        }
        TransformationMethod transformationMethod = getTransformationMethod();
        if (transformationMethod != null) {
            charSequenceM124094h = transformationMethod.getTransformation(charSequenceM124094h, this);
        }
        if (charSequenceM124094h == null) {
            return;
        }
        setText(TextUtils.ellipsize(charSequenceM124094h, paint, ((int) layout.getLineMax(0)) - paint.measureText("..."), TextUtils.TruncateAt.END));
        super.onMeasure(i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static /* synthetic */ int m124125B() {
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m124126C(View view) {
    }

    /* JADX INFO: renamed from: G */
    private void m124127G() {
        if (isSelected()) {
            return;
        }
        setTextAppearance(getContext(), this.f136268m);
    }

    @Nullable
    private Typeface getDefaultTypeface() {
        DivTypefaceProvider divTypefaceProvider = this.f136266k;
        if (divTypefaceProvider != null) {
            if (this.f136276u) {
                DivTypefaceType divTypefaceType = this.f136275t;
                if (divTypefaceType != null) {
                    return divTypefaceType.m120511b(divTypefaceProvider);
                }
            } else {
                DivTypefaceType divTypefaceType2 = this.f136274s;
                if (divTypefaceType2 != null) {
                    return divTypefaceType2.m120511b(divTypefaceProvider);
                }
            }
        }
        if (divTypefaceProvider != null) {
            return divTypefaceProvider.getMedium();
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    void m124130D() {
        setTab(null);
        setSelected(false);
    }

    /* JADX INFO: renamed from: E */
    public void m124131E(int i3, int i4, int i5, int i6) {
        ViewCompat.m27889O0(this, i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: F */
    void m124132F(DivTypefaceProvider divTypefaceProvider, int i3) {
        this.f136266k = divTypefaceProvider;
        this.f136268m = i3;
        m124127G();
    }

    /* JADX INFO: renamed from: H */
    void m124133H() {
        BaseIndicatorTabLayout.Tab tab = this.f136273r;
        setText(tab == null ? null : tab.m124094h());
        OnUpdateListener onUpdateListener = this.f136272q;
        if (onUpdateListener != null) {
            onUpdateListener.mo124135a(this);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ActionBar.Tab.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ActionBar.Tab.class.getName());
    }

    @Override // com.yandex.div.internal.widget.SuperLineHeightTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i3, int i4) {
        Typeface defaultTypeface;
        TextPaint paint = getPaint();
        if (paint != null && (defaultTypeface = getDefaultTypeface()) != null) {
            paint.setTypeface(defaultTypeface);
        }
        if (!this.f136270o) {
            super.onMeasure(i3, i4);
            return;
        }
        int size = View.MeasureSpec.getSize(i3);
        int mode = View.MeasureSpec.getMode(i3);
        int iMo124134w = this.f136271p.mo124134w();
        if (iMo124134w > 0 && (mode == 0 || size > iMo124134w)) {
            i3 = View.MeasureSpec.makeMeasureSpec(iMo124134w, Integer.MIN_VALUE);
        }
        super.onMeasure(i3, i4);
        m124124A(i3, i4);
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean zPerformClick = super.performClick();
        InputFocusTracker inputFocusTracker = this.f136267l;
        if (inputFocusTracker != null) {
            BaseDivViewExtensionsKt.m121319E(this, inputFocusTracker);
        }
        BaseIndicatorTabLayout.Tab tab = this.f136273r;
        if (tab == null) {
            return zPerformClick;
        }
        tab.m124095j();
        return true;
    }

    public void setActiveTypefaceType(@Nullable DivTypefaceType divTypefaceType) {
        this.f136275t = divTypefaceType;
    }

    void setBoldTextOnSelection(boolean z2) {
        this.f136269n = z2;
    }

    void setEllipsizeEnabled(boolean z2) {
        this.f136270o = z2;
        setEllipsize(z2 ? TextUtils.TruncateAt.END : null);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        setAlpha(z2 ? 1.0f : 0.2f);
    }

    public void setInactiveTypefaceType(@Nullable DivTypefaceType divTypefaceType) {
        this.f136274s = divTypefaceType;
    }

    void setInputFocusTracker(InputFocusTracker inputFocusTracker) {
        this.f136267l = inputFocusTracker;
    }

    public void setMaxWidthProvider(@NonNull MaxWidthProvider maxWidthProvider) {
        this.f136271p = maxWidthProvider;
    }

    void setOnUpdateListener(@Nullable OnUpdateListener onUpdateListener) {
        this.f136272q = onUpdateListener;
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean z2) {
        boolean z3 = isSelected() != z2;
        super.setSelected(z2);
        setTypefaceType(z2);
        if (this.f136269n && z3) {
            m124127G();
        }
        if (z3 && z2) {
            sendAccessibilityEvent(4);
        }
    }

    void setTab(@Nullable BaseIndicatorTabLayout.Tab tab) {
        if (tab != this.f136273r) {
            this.f136273r = tab;
            m124133H();
        }
    }

    void setTextColorList(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            setTextColor(colorStateList);
        }
    }

    public void setTypefaceType(boolean z2) {
        boolean z3 = this.f136276u != z2;
        this.f136276u = z2;
        if (z3) {
            requestLayout();
        }
    }
}
