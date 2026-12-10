package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: b */
    private boolean f2900b;

    /* JADX INFO: renamed from: c */
    private View f2901c;

    /* JADX INFO: renamed from: d */
    private View f2902d;

    /* JADX INFO: renamed from: f */
    private View f2903f;

    /* JADX INFO: renamed from: g */
    Drawable f2904g;

    /* JADX INFO: renamed from: h */
    Drawable f2905h;

    /* JADX INFO: renamed from: i */
    Drawable f2906i;

    /* JADX INFO: renamed from: j */
    boolean f2907j;

    /* JADX INFO: renamed from: k */
    boolean f2908k;

    /* JADX INFO: renamed from: l */
    private int f2909l;

    @RequiresApi
    private static class Api21Impl {
        /* JADX INFO: renamed from: a */
        public static void m1216a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ViewCompat.m27861A0(this, new ActionBarBackgroundDrawable(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f1992a);
        this.f2904g = typedArrayObtainStyledAttributes.getDrawable(R.styleable.f1998b);
        this.f2905h = typedArrayObtainStyledAttributes.getDrawable(R.styleable.f2010d);
        this.f2909l = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f2041j, -1);
        boolean z2 = true;
        if (getId() == R.id.f1782N) {
            this.f2907j = true;
            this.f2906i = typedArrayObtainStyledAttributes.getDrawable(R.styleable.f2004c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f2907j ? this.f2904g != null || this.f2905h != null : this.f2906i != null) {
            z2 = false;
        }
        setWillNotDraw(z2);
    }

    /* JADX INFO: renamed from: a */
    private int m1214a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: b */
    private boolean m1215b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2904g;
        if (drawable != null && drawable.isStateful()) {
            this.f2904g.setState(getDrawableState());
        }
        Drawable drawable2 = this.f2905h;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f2905h.setState(getDrawableState());
        }
        Drawable drawable3 = this.f2906i;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f2906i.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f2901c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2904g;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2905h;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f2906i;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f2902d = findViewById(R.id.f1791a);
        this.f2903f = findViewById(R.id.f1796f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f2900b || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        Drawable drawable;
        super.onLayout(z2, i3, i4, i5, i6);
        View view = this.f2901c;
        boolean z3 = true;
        boolean z4 = false;
        boolean z5 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i7 = layoutParams.bottomMargin;
            view.layout(i3, measuredHeight2 - i7, i5, measuredHeight - i7);
        }
        if (this.f2907j) {
            Drawable drawable2 = this.f2906i;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z3 = false;
            }
        } else {
            if (this.f2904g != null) {
                if (this.f2902d.getVisibility() == 0) {
                    this.f2904g.setBounds(this.f2902d.getLeft(), this.f2902d.getTop(), this.f2902d.getRight(), this.f2902d.getBottom());
                } else {
                    View view2 = this.f2903f;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f2904g.setBounds(0, 0, 0, 0);
                    } else {
                        this.f2904g.setBounds(this.f2903f.getLeft(), this.f2903f.getTop(), this.f2903f.getRight(), this.f2903f.getBottom());
                    }
                }
                z4 = true;
            }
            this.f2908k = z5;
            if (!z5 || (drawable = this.f2905h) == null) {
                z3 = z4;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z3) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        int iM1214a;
        int i5;
        if (this.f2902d == null && View.MeasureSpec.getMode(i4) == Integer.MIN_VALUE && (i5 = this.f2909l) >= 0) {
            i4 = View.MeasureSpec.makeMeasureSpec(Math.min(i5, View.MeasureSpec.getSize(i4)), Integer.MIN_VALUE);
        }
        super.onMeasure(i3, i4);
        if (this.f2902d == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i4);
        View view = this.f2901c;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (m1215b(this.f2902d)) {
            iM1214a = !m1215b(this.f2903f) ? m1214a(this.f2903f) : 0;
        } else {
            iM1214a = m1214a(this.f2902d);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iM1214a + m1214a(this.f2901c), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i4) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f2904g;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f2904g);
        }
        this.f2904g = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f2902d;
            if (view != null) {
                this.f2904g.setBounds(view.getLeft(), this.f2902d.getTop(), this.f2902d.getRight(), this.f2902d.getBottom());
            }
        }
        boolean z2 = false;
        if (!this.f2907j ? !(this.f2904g != null || this.f2905h != null) : this.f2906i == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        Api21Impl.m1216a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2906i;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2906i);
        }
        this.f2906i = drawable;
        boolean z2 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2907j && (drawable2 = this.f2906i) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f2907j ? !(this.f2904g != null || this.f2905h != null) : this.f2906i == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        Api21Impl.m1216a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2905h;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2905h);
        }
        this.f2905h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2908k && (drawable2 = this.f2905h) != null) {
                drawable2.setBounds(this.f2901c.getLeft(), this.f2901c.getTop(), this.f2901c.getRight(), this.f2901c.getBottom());
            }
        }
        boolean z2 = false;
        if (!this.f2907j ? !(this.f2904g != null || this.f2905h != null) : this.f2906i == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        invalidate();
        Api21Impl.m1216a(this);
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f2901c;
        if (view != null) {
            removeView(view);
        }
        this.f2901c = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z2) {
        this.f2900b = z2;
        setDescendantFocusability(z2 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z2 = i3 == 0;
        Drawable drawable = this.f2904g;
        if (drawable != null) {
            drawable.setVisible(z2, false);
        }
        Drawable drawable2 = this.f2905h;
        if (drawable2 != null) {
            drawable2.setVisible(z2, false);
        }
        Drawable drawable3 = this.f2906i;
        if (drawable3 != null) {
            drawable3.setVisible(z2, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i3) {
        if (i3 != 0) {
            return super.startActionModeForChild(view, callback, i3);
        }
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.f2904g && !this.f2907j) || (drawable == this.f2905h && this.f2908k) || ((drawable == this.f2906i && this.f2907j) || super.verifyDrawable(drawable));
    }
}
