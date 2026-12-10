package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
public class ActionBarContextView extends AbsActionBarView {

    /* JADX INFO: renamed from: k */
    private CharSequence f2910k;

    /* JADX INFO: renamed from: l */
    private CharSequence f2911l;

    /* JADX INFO: renamed from: m */
    private View f2912m;

    /* JADX INFO: renamed from: n */
    private View f2913n;

    /* JADX INFO: renamed from: o */
    private View f2914o;

    /* JADX INFO: renamed from: p */
    private LinearLayout f2915p;

    /* JADX INFO: renamed from: q */
    private TextView f2916q;

    /* JADX INFO: renamed from: r */
    private TextView f2917r;

    /* JADX INFO: renamed from: s */
    private int f2918s;

    /* JADX INFO: renamed from: t */
    private int f2919t;

    /* JADX INFO: renamed from: u */
    private boolean f2920u;

    /* JADX INFO: renamed from: v */
    private int f2921v;

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f1684k);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(context, attributeSet, R.styleable.f2116y, i3, 0);
        ViewCompat.m27861A0(this, tintTypedArrayM1830v.m1837g(R.styleable.f2121z));
        this.f2918s = tintTypedArrayM1830v.m1844n(R.styleable.f1877D, 0);
        this.f2919t = tintTypedArrayM1830v.m1844n(R.styleable.f1872C, 0);
        this.f2891g = tintTypedArrayM1830v.m1843m(R.styleable.f1867B, 0);
        this.f2921v = tintTypedArrayM1830v.m1844n(R.styleable.f1862A, R.layout.f1820d);
        tintTypedArrayM1830v.m1850w();
    }

    /* JADX INFO: renamed from: j */
    private void m1217j() {
        if (this.f2915p == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.f1817a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f2915p = linearLayout;
            this.f2916q = (TextView) linearLayout.findViewById(R.id.f1795e);
            this.f2917r = (TextView) this.f2915p.findViewById(R.id.f1794d);
            if (this.f2918s != 0) {
                this.f2916q.setTextAppearance(getContext(), this.f2918s);
            }
            if (this.f2919t != 0) {
                this.f2917r.setTextAppearance(getContext(), this.f2919t);
            }
        }
        this.f2916q.setText(this.f2910k);
        this.f2917r.setText(this.f2911l);
        boolean zIsEmpty = TextUtils.isEmpty(this.f2910k);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f2911l);
        this.f2917r.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f2915p.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f2915p.getParent() == null) {
            addView(this.f2915p);
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ ViewPropertyAnimatorCompat mo1209f(int i3, long j3) {
        return super.mo1209f(i3, j3);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    /* JADX INFO: renamed from: g */
    public boolean mo1210g() {
        ActionMenuPresenter actionMenuPresenter = this.f2890f;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.m1269N();
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f2911l;
    }

    public CharSequence getTitle() {
        return this.f2910k;
    }

    /* JADX INFO: renamed from: h */
    public void m1218h() {
        if (this.f2912m == null) {
            m1221l();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m1219i(final ActionMode actionMode) {
        View view = this.f2912m;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f2921v, (ViewGroup) this, false);
            this.f2912m = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f2912m);
        }
        View viewFindViewById = this.f2912m.findViewById(R.id.f1799i);
        this.f2913n = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ActionBarContextView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                actionMode.mo845c();
            }
        });
        MenuBuilder menuBuilder = (MenuBuilder) actionMode.mo847e();
        ActionMenuPresenter actionMenuPresenter = this.f2890f;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m1258B();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.f2890f = actionMenuPresenter2;
        actionMenuPresenter2.m1268M(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        menuBuilder.m1121c(this.f2890f, this.f2888c);
        ActionMenuView actionMenuView = (ActionMenuView) this.f2890f.mo1035r(this);
        this.f2889d = actionMenuView;
        ViewCompat.m27861A0(actionMenuView, null);
        addView(this.f2889d, layoutParams);
    }

    /* JADX INFO: renamed from: k */
    public boolean m1220k() {
        return this.f2920u;
    }

    /* JADX INFO: renamed from: l */
    public void m1221l() {
        removeAllViews();
        this.f2914o = null;
        this.f2889d = null;
        this.f2890f = null;
        View view = this.f2913n;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f2890f;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m1260E();
            this.f2890f.m1261F();
        }
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        boolean zM1938b = ViewUtils.m1938b(this);
        int paddingRight = zM1938b ? (i5 - i3) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i6 - i4) - getPaddingTop()) - getPaddingBottom();
        View view = this.f2912m;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2912m.getLayoutParams();
            int i7 = zM1938b ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i8 = zM1938b ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iM1206d = AbsActionBarView.m1206d(paddingRight, i7, zM1938b);
            paddingRight = AbsActionBarView.m1206d(iM1206d + m1208e(this.f2912m, iM1206d, paddingTop, paddingTop2, zM1938b), i8, zM1938b);
        }
        int iM1208e = paddingRight;
        LinearLayout linearLayout = this.f2915p;
        if (linearLayout != null && this.f2914o == null && linearLayout.getVisibility() != 8) {
            iM1208e += m1208e(this.f2915p, iM1208e, paddingTop, paddingTop2, zM1938b);
        }
        int i9 = iM1208e;
        View view2 = this.f2914o;
        if (view2 != null) {
            m1208e(view2, i9, paddingTop, paddingTop2, zM1938b);
        }
        int paddingLeft = zM1938b ? getPaddingLeft() : (i5 - i3) - getPaddingRight();
        ActionMenuView actionMenuView = this.f2889d;
        if (actionMenuView != null) {
            m1208e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zM1938b);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i4) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i3);
        int size2 = this.f2891g;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i4);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f2912m;
        if (view != null) {
            int iM1207c = m1207c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2912m.getLayoutParams();
            paddingLeft = iM1207c - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f2889d;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m1207c(this.f2889d, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f2915p;
        if (linearLayout != null && this.f2914o == null) {
            if (this.f2920u) {
                this.f2915p.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f2915p.getMeasuredWidth();
                boolean z2 = measuredWidth <= paddingLeft;
                if (z2) {
                    paddingLeft -= measuredWidth;
                }
                this.f2915p.setVisibility(z2 ? 0 : 8);
            } else {
                paddingLeft = m1207c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f2914o;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i5 = layoutParams.width;
            int i6 = i5 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i5 >= 0) {
                paddingLeft = Math.min(i5, paddingLeft);
            }
            int i7 = layoutParams.height;
            int i8 = i7 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i7 >= 0) {
                iMin = Math.min(i7, iMin);
            }
            this.f2914o.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i6), View.MeasureSpec.makeMeasureSpec(iMin, i8));
        }
        if (this.f2891g > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            int measuredHeight = getChildAt(i10).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i9) {
                i9 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i9);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.AbsActionBarView
    public void setContentHeight(int i3) {
        this.f2891g = i3;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f2914o;
        if (view2 != null) {
            removeView(view2);
        }
        this.f2914o = view;
        if (view != null && (linearLayout = this.f2915p) != null) {
            removeView(linearLayout);
            this.f2915p = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f2911l = charSequence;
        m1217j();
    }

    public void setTitle(CharSequence charSequence) {
        this.f2910k = charSequence;
        m1217j();
        ViewCompat.m27964z0(this, charSequence);
    }

    public void setTitleOptional(boolean z2) {
        if (z2 != this.f2920u) {
            requestLayout();
        }
        this.f2920u = z2;
    }

    @Override // androidx.appcompat.widget.AbsActionBarView, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i3) {
        super.setVisibility(i3);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
