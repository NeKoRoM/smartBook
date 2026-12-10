package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.ActionBarPolicy;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: m */
    private static final Interpolator f3352m = new DecelerateInterpolator();

    /* JADX INFO: renamed from: b */
    Runnable f3353b;

    /* JADX INFO: renamed from: c */
    private TabClickListener f3354c;

    /* JADX INFO: renamed from: d */
    LinearLayoutCompat f3355d;

    /* JADX INFO: renamed from: f */
    private Spinner f3356f;

    /* JADX INFO: renamed from: g */
    private boolean f3357g;

    /* JADX INFO: renamed from: h */
    int f3358h;

    /* JADX INFO: renamed from: i */
    int f3359i;

    /* JADX INFO: renamed from: j */
    private int f3360j;

    /* JADX INFO: renamed from: k */
    private int f3361k;

    /* JADX INFO: renamed from: l */
    protected ViewPropertyAnimator f3362l;

    private class TabAdapter extends BaseAdapter {
        TabAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f3355d.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i3) {
            return ((TabView) ScrollingTabContainerView.this.f3355d.getChildAt(i3)).m1718b();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i3) {
            return i3;
        }

        @Override // android.widget.Adapter
        public View getView(int i3, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.m1716c((ActionBar.Tab) getItem(i3), true);
            }
            ((TabView) view).m1717a((ActionBar.Tab) getItem(i3));
            return view;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class TabClickListener implements View.OnClickListener {
        TabClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((TabView) view).m1718b().mo535f();
            int childCount = ScrollingTabContainerView.this.f3355d.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ScrollingTabContainerView.this.f3355d.getChildAt(i3);
                childAt.setSelected(childAt == view);
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private class TabView extends LinearLayout {

        /* JADX INFO: renamed from: b */
        private final int[] f3367b;

        /* JADX INFO: renamed from: c */
        private ActionBar.Tab f3368c;

        /* JADX INFO: renamed from: d */
        private TextView f3369d;

        /* JADX INFO: renamed from: f */
        private ImageView f3370f;

        /* JADX INFO: renamed from: g */
        private View f3371g;

        public TabView(Context context, ActionBar.Tab tab, boolean z2) {
            super(context, null, R.attr.f1677d);
            int[] iArr = {android.R.attr.background};
            this.f3367b = iArr;
            this.f3368c = tab;
            TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(context, null, iArr, R.attr.f1677d, 0);
            if (tintTypedArrayM1830v.m1849s(0)) {
                setBackgroundDrawable(tintTypedArrayM1830v.m1837g(0));
            }
            tintTypedArrayM1830v.m1850w();
            if (z2) {
                setGravity(8388627);
            }
            m1719c();
        }

        /* JADX INFO: renamed from: a */
        public void m1717a(ActionBar.Tab tab) {
            this.f3368c = tab;
            m1719c();
        }

        /* JADX INFO: renamed from: b */
        public ActionBar.Tab m1718b() {
            return this.f3368c;
        }

        /* JADX INFO: renamed from: c */
        public void m1719c() {
            ActionBar.Tab tab = this.f3368c;
            View viewMo531b = tab.mo531b();
            if (viewMo531b != null) {
                ViewParent parent = viewMo531b.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewMo531b);
                    }
                    addView(viewMo531b);
                }
                this.f3371g = viewMo531b;
                TextView textView = this.f3369d;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f3370f;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f3370f.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f3371g;
            if (view != null) {
                removeView(view);
                this.f3371g = null;
            }
            Drawable drawableMo532c = tab.mo532c();
            CharSequence charSequenceMo534e = tab.mo534e();
            if (drawableMo532c != null) {
                if (this.f3370f == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f3370f = appCompatImageView;
                }
                this.f3370f.setImageDrawable(drawableMo532c);
                this.f3370f.setVisibility(0);
            } else {
                ImageView imageView2 = this.f3370f;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f3370f.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceMo534e);
            if (zIsEmpty) {
                TextView textView2 = this.f3369d;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f3369d.setText((CharSequence) null);
                }
            } else {
                if (this.f3369d == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, R.attr.f1678e);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f3369d = appCompatTextView;
                }
                this.f3369d.setText(charSequenceMo534e);
                this.f3369d.setVisibility(0);
            }
            ImageView imageView3 = this.f3370f;
            if (imageView3 != null) {
                imageView3.setContentDescription(tab.mo530a());
            }
            TooltipCompat.m1915a(this, zIsEmpty ? tab.mo530a() : null);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i3, int i4) {
            super.onMeasure(i3, i4);
            if (ScrollingTabContainerView.this.f3358h > 0) {
                int measuredWidth = getMeasuredWidth();
                int i5 = ScrollingTabContainerView.this.f3358h;
                if (measuredWidth > i5) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), i4);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z2) {
            boolean z3 = isSelected() != z2;
            super.setSelected(z2);
            if (z3 && z2) {
                sendAccessibilityEvent(4);
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    protected class VisibilityAnimListener extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        private boolean f3373a;

        /* JADX INFO: renamed from: b */
        private int f3374b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ScrollingTabContainerView f3375c;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3373a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f3373a) {
                return;
            }
            ScrollingTabContainerView scrollingTabContainerView = this.f3375c;
            scrollingTabContainerView.f3362l = null;
            scrollingTabContainerView.setVisibility(this.f3374b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f3375c.setVisibility(0);
            this.f3373a = false;
        }
    }

    /* JADX INFO: renamed from: b */
    private Spinner m1711b() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, R.attr.f1681h);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    /* JADX INFO: renamed from: d */
    private boolean m1712d() {
        Spinner spinner = this.f3356f;
        return spinner != null && spinner.getParent() == this;
    }

    /* JADX INFO: renamed from: e */
    private void m1713e() {
        if (m1712d()) {
            return;
        }
        if (this.f3356f == null) {
            this.f3356f = m1711b();
        }
        removeView(this.f3355d);
        addView(this.f3356f, new ViewGroup.LayoutParams(-2, -1));
        if (this.f3356f.getAdapter() == null) {
            this.f3356f.setAdapter((SpinnerAdapter) new TabAdapter());
        }
        Runnable runnable = this.f3353b;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f3353b = null;
        }
        this.f3356f.setSelection(this.f3361k);
    }

    /* JADX INFO: renamed from: f */
    private boolean m1714f() {
        if (!m1712d()) {
            return false;
        }
        removeView(this.f3356f);
        addView(this.f3355d, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f3356f.getSelectedItemPosition());
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m1715a(int i3) {
        final View childAt = this.f3355d.getChildAt(i3);
        Runnable runnable = this.f3353b;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: androidx.appcompat.widget.ScrollingTabContainerView.1
            @Override // java.lang.Runnable
            public void run() {
                ScrollingTabContainerView.this.smoothScrollTo(childAt.getLeft() - ((ScrollingTabContainerView.this.getWidth() - childAt.getWidth()) / 2), 0);
                ScrollingTabContainerView.this.f3353b = null;
            }
        };
        this.f3353b = runnable2;
        post(runnable2);
    }

    /* JADX INFO: renamed from: c */
    TabView m1716c(ActionBar.Tab tab, boolean z2) {
        TabView tabView = new TabView(getContext(), tab, z2);
        if (z2) {
            tabView.setBackgroundDrawable(null);
            tabView.setLayoutParams(new AbsListView.LayoutParams(-1, this.f3360j));
        } else {
            tabView.setFocusable(true);
            if (this.f3354c == null) {
                this.f3354c = new TabClickListener();
            }
            tabView.setOnClickListener(this.f3354c);
        }
        return tabView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f3353b;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionBarPolicy actionBarPolicyM957b = ActionBarPolicy.m957b(getContext());
        setContentHeight(actionBarPolicyM957b.m962f());
        this.f3359i = actionBarPolicyM957b.m961e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f3353b;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i3, long j3) {
        ((TabView) view).m1718b().mo535f();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        boolean z2 = mode == 1073741824;
        setFillViewport(z2);
        int childCount = this.f3355d.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f3358h = -1;
        } else {
            if (childCount > 2) {
                this.f3358h = (int) (View.MeasureSpec.getSize(i3) * 0.4f);
            } else {
                this.f3358h = View.MeasureSpec.getSize(i3) / 2;
            }
            this.f3358h = Math.min(this.f3358h, this.f3359i);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f3360j, 1073741824);
        if (z2 || !this.f3357g) {
            m1714f();
        } else {
            this.f3355d.measure(0, iMakeMeasureSpec);
            if (this.f3355d.getMeasuredWidth() > View.MeasureSpec.getSize(i3)) {
                m1713e();
            } else {
                m1714f();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i3, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z2 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f3361k);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }

    public void setAllowCollapse(boolean z2) {
        this.f3357g = z2;
    }

    public void setContentHeight(int i3) {
        this.f3360j = i3;
        requestLayout();
    }

    public void setTabSelected(int i3) {
        this.f3361k = i3;
        int childCount = this.f3355d.getChildCount();
        int i4 = 0;
        while (i4 < childCount) {
            View childAt = this.f3355d.getChildAt(i4);
            boolean z2 = i4 == i3;
            childAt.setSelected(z2);
            if (z2) {
                m1715a(i3);
            }
            i4++;
        }
        Spinner spinner = this.f3356f;
        if (spinner == null || i3 < 0) {
            return;
        }
        spinner.setSelection(i3);
    }
}
