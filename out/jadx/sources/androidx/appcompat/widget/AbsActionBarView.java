package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListener;

/* JADX INFO: loaded from: classes4.dex */
abstract class AbsActionBarView extends ViewGroup {

    /* JADX INFO: renamed from: b */
    protected final VisibilityAnimListener f2887b;

    /* JADX INFO: renamed from: c */
    protected final Context f2888c;

    /* JADX INFO: renamed from: d */
    protected ActionMenuView f2889d;

    /* JADX INFO: renamed from: f */
    protected ActionMenuPresenter f2890f;

    /* JADX INFO: renamed from: g */
    protected int f2891g;

    /* JADX INFO: renamed from: h */
    protected ViewPropertyAnimatorCompat f2892h;

    /* JADX INFO: renamed from: i */
    private boolean f2893i;

    /* JADX INFO: renamed from: j */
    private boolean f2894j;

    /* JADX INFO: renamed from: androidx.appcompat.widget.AbsActionBarView$1 */
    /* JADX INFO: loaded from: classes14.dex */
    class RunnableC04141 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbsActionBarView f2895b;

        @Override // java.lang.Runnable
        public void run() {
            this.f2895b.mo1210g();
        }
    }

    protected class VisibilityAnimListener implements ViewPropertyAnimatorListener {

        /* JADX INFO: renamed from: a */
        private boolean f2896a = false;

        /* JADX INFO: renamed from: b */
        int f2897b;

        protected VisibilityAnimListener() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* JADX INFO: renamed from: a */
        public void mo1211a(View view) {
            this.f2896a = true;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* JADX INFO: renamed from: b */
        public void mo724b(View view) {
            if (this.f2896a) {
                return;
            }
            AbsActionBarView absActionBarView = AbsActionBarView.this;
            absActionBarView.f2892h = null;
            AbsActionBarView.super.setVisibility(this.f2897b);
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        /* JADX INFO: renamed from: c */
        public void mo725c(View view) {
            AbsActionBarView.super.setVisibility(0);
            this.f2896a = false;
        }

        /* JADX INFO: renamed from: d */
        public VisibilityAnimListener m1212d(ViewPropertyAnimatorCompat viewPropertyAnimatorCompat, int i3) {
            AbsActionBarView.this.f2892h = viewPropertyAnimatorCompat;
            this.f2897b = i3;
            return this;
        }
    }

    AbsActionBarView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f2887b = new VisibilityAnimListener();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.f1674a, typedValue, true) || typedValue.resourceId == 0) {
            this.f2888c = context;
        } else {
            this.f2888c = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    /* JADX INFO: renamed from: d */
    protected static int m1206d(int i3, int i4, boolean z2) {
        return z2 ? i3 - i4 : i3 + i4;
    }

    /* JADX INFO: renamed from: c */
    protected int m1207c(View view, int i3, int i4, int i5) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), i4);
        return Math.max(0, (i3 - view.getMeasuredWidth()) - i5);
    }

    /* JADX INFO: renamed from: e */
    protected int m1208e(View view, int i3, int i4, int i5, boolean z2) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i6 = i4 + ((i5 - measuredHeight) / 2);
        if (z2) {
            view.layout(i3 - measuredWidth, i6, i3, measuredHeight + i6);
        } else {
            view.layout(i3, i6, i3 + measuredWidth, measuredHeight + i6);
        }
        return z2 ? -measuredWidth : measuredWidth;
    }

    /* JADX INFO: renamed from: f */
    public ViewPropertyAnimatorCompat mo1209f(int i3, long j3) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f2892h;
        if (viewPropertyAnimatorCompat != null) {
            viewPropertyAnimatorCompat.m28125c();
        }
        if (i3 != 0) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompatM28124b = ViewCompat.m27921e(this).m28124b(0.0f);
            viewPropertyAnimatorCompatM28124b.m28127f(j3);
            viewPropertyAnimatorCompatM28124b.m28129h(this.f2887b.m1212d(viewPropertyAnimatorCompatM28124b, i3));
            return viewPropertyAnimatorCompatM28124b;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatM28124b2 = ViewCompat.m27921e(this).m28124b(1.0f);
        viewPropertyAnimatorCompatM28124b2.m28127f(j3);
        viewPropertyAnimatorCompatM28124b2.m28129h(this.f2887b.m1212d(viewPropertyAnimatorCompatM28124b2, i3));
        return viewPropertyAnimatorCompatM28124b2;
    }

    /* JADX INFO: renamed from: g */
    public boolean mo1210g() {
        ActionMenuPresenter actionMenuPresenter = this.f2890f;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m1269N();
        }
        return false;
    }

    public int getAnimatedVisibility() {
        return this.f2892h != null ? this.f2887b.f2897b : getVisibility();
    }

    public int getContentHeight() {
        return this.f2891g;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R.styleable.f1992a, R.attr.f1676c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(R.styleable.f2041j, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f2890f;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m1264I(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2894j = false;
        }
        if (!this.f2894j) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2894j = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2894j = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2893i = false;
        }
        if (!this.f2893i) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2893i = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2893i = false;
        }
        return true;
    }

    public void setContentHeight(int i3) {
        this.f2891g = i3;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        if (i3 != getVisibility()) {
            ViewPropertyAnimatorCompat viewPropertyAnimatorCompat = this.f2892h;
            if (viewPropertyAnimatorCompat != null) {
                viewPropertyAnimatorCompat.m28125c();
            }
            super.setVisibility(i3);
        }
    }
}
