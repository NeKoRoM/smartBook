package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ListViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeRefreshLayout extends ViewGroup implements NestedScrollingParent3, NestedScrollingParent2, NestedScrollingChild3, NestedScrollingChild2, NestedScrollingParent, NestedScrollingChild {

    /* JADX INFO: renamed from: S */
    private static final String f47565S = "SwipeRefreshLayout";

    /* JADX INFO: renamed from: T */
    private static final int[] f47566T = {R.attr.enabled};

    /* JADX INFO: renamed from: A */
    float f47567A;

    /* JADX INFO: renamed from: B */
    protected int f47568B;

    /* JADX INFO: renamed from: C */
    int f47569C;

    /* JADX INFO: renamed from: D */
    int f47570D;

    /* JADX INFO: renamed from: E */
    CircularProgressDrawable f47571E;

    /* JADX INFO: renamed from: F */
    private Animation f47572F;

    /* JADX INFO: renamed from: G */
    private Animation f47573G;

    /* JADX INFO: renamed from: H */
    private Animation f47574H;

    /* JADX INFO: renamed from: I */
    private Animation f47575I;

    /* JADX INFO: renamed from: J */
    private Animation f47576J;

    /* JADX INFO: renamed from: K */
    boolean f47577K;

    /* JADX INFO: renamed from: L */
    private int f47578L;

    /* JADX INFO: renamed from: M */
    boolean f47579M;

    /* JADX INFO: renamed from: N */
    private OnChildScrollUpCallback f47580N;

    /* JADX INFO: renamed from: O */
    private boolean f47581O;

    /* JADX INFO: renamed from: P */
    private Animation.AnimationListener f47582P;

    /* JADX INFO: renamed from: Q */
    private final Animation f47583Q;

    /* JADX INFO: renamed from: R */
    private final Animation f47584R;

    /* JADX INFO: renamed from: b */
    private View f47585b;

    /* JADX INFO: renamed from: c */
    OnRefreshListener f47586c;

    /* JADX INFO: renamed from: d */
    boolean f47587d;

    /* JADX INFO: renamed from: f */
    private int f47588f;

    /* JADX INFO: renamed from: g */
    private float f47589g;

    /* JADX INFO: renamed from: h */
    private float f47590h;

    /* JADX INFO: renamed from: i */
    private final NestedScrollingParentHelper f47591i;

    /* JADX INFO: renamed from: j */
    private final NestedScrollingChildHelper f47592j;

    /* JADX INFO: renamed from: k */
    private final int[] f47593k;

    /* JADX INFO: renamed from: l */
    private final int[] f47594l;

    /* JADX INFO: renamed from: m */
    private final int[] f47595m;

    /* JADX INFO: renamed from: n */
    private boolean f47596n;

    /* JADX INFO: renamed from: o */
    private int f47597o;

    /* JADX INFO: renamed from: p */
    int f47598p;

    /* JADX INFO: renamed from: q */
    private float f47599q;

    /* JADX INFO: renamed from: r */
    private float f47600r;

    /* JADX INFO: renamed from: s */
    private boolean f47601s;

    /* JADX INFO: renamed from: t */
    private int f47602t;

    /* JADX INFO: renamed from: u */
    boolean f47603u;

    /* JADX INFO: renamed from: v */
    private boolean f47604v;

    /* JADX INFO: renamed from: w */
    private final DecelerateInterpolator f47605w;

    /* JADX INFO: renamed from: x */
    CircleImageView f47606x;

    /* JADX INFO: renamed from: y */
    private int f47607y;

    /* JADX INFO: renamed from: z */
    protected int f47608z;

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$1 */
    /* JADX INFO: loaded from: classes12.dex */
    class AnimationAnimationListenerC34101 implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SwipeRefreshLayout f47609a;

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            OnRefreshListener onRefreshListener;
            SwipeRefreshLayout swipeRefreshLayout = this.f47609a;
            if (!swipeRefreshLayout.f47587d) {
                swipeRefreshLayout.m40829q();
                return;
            }
            swipeRefreshLayout.f47571E.setAlpha(255);
            this.f47609a.f47571E.start();
            SwipeRefreshLayout swipeRefreshLayout2 = this.f47609a;
            if (swipeRefreshLayout2.f47577K && (onRefreshListener = swipeRefreshLayout2.f47586c) != null) {
                onRefreshListener.m40832a();
            }
            SwipeRefreshLayout swipeRefreshLayout3 = this.f47609a;
            swipeRefreshLayout3.f47598p = swipeRefreshLayout3.f47606x.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$6 */
    /* JADX INFO: loaded from: classes12.dex */
    class C34156 extends Animation {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SwipeRefreshLayout f47616b;

        @Override // android.view.animation.Animation
        public void applyTransformation(float f3, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = this.f47616b;
            int iAbs = !swipeRefreshLayout.f47579M ? swipeRefreshLayout.f47569C - Math.abs(swipeRefreshLayout.f47568B) : swipeRefreshLayout.f47569C;
            SwipeRefreshLayout swipeRefreshLayout2 = this.f47616b;
            int i3 = swipeRefreshLayout2.f47608z;
            this.f47616b.setTargetOffsetTopAndBottom((i3 + ((int) ((iAbs - i3) * f3))) - swipeRefreshLayout2.f47606x.getTop());
            this.f47616b.f47571E.m40779e(1.0f - f3);
        }
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.SwipeRefreshLayout$7 */
    class C34167 extends Animation {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SwipeRefreshLayout f47617b;

        @Override // android.view.animation.Animation
        public void applyTransformation(float f3, Transformation transformation) {
            this.f47617b.m40828m(f3);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnChildScrollUpCallback {
        /* JADX INFO: renamed from: a */
        boolean m40831a(SwipeRefreshLayout swipeRefreshLayout, View view);
    }

    /* JADX INFO: loaded from: classes12.dex */
    public interface OnRefreshListener {
        /* JADX INFO: renamed from: a */
        void m40832a();
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        final boolean f47619b;

        SavedState(Parcel parcel) {
            super(parcel);
            this.f47619b = parcel.readByte() != 0;
        }

        SavedState(Parcelable parcelable, boolean z2) {
            super(parcelable);
            this.f47619b = z2;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeByte(this.f47619b ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m40812a(int i3, Animation.AnimationListener animationListener) {
        this.f47608z = i3;
        this.f47583Q.reset();
        this.f47583Q.setDuration(200L);
        this.f47583Q.setInterpolator(this.f47605w);
        if (animationListener != null) {
            this.f47606x.m40771b(animationListener);
        }
        this.f47606x.clearAnimation();
        this.f47606x.startAnimation(this.f47583Q);
    }

    /* JADX INFO: renamed from: b */
    private void m40813b(int i3, Animation.AnimationListener animationListener) {
        if (this.f47603u) {
            m40824x(i3, animationListener);
            return;
        }
        this.f47608z = i3;
        this.f47584R.reset();
        this.f47584R.setDuration(200L);
        this.f47584R.setInterpolator(this.f47605w);
        if (animationListener != null) {
            this.f47606x.m40771b(animationListener);
        }
        this.f47606x.clearAnimation();
        this.f47606x.startAnimation(this.f47584R);
    }

    /* JADX INFO: renamed from: e */
    private void m40814e() {
        if (this.f47585b == null) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (!childAt.equals(this.f47606x)) {
                    this.f47585b = childAt;
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private void m40815f(float f3) {
        if (f3 > this.f47589g) {
            m40819r(true, true);
            return;
        }
        this.f47587d = false;
        this.f47571E.m40782j(0.0f, 0.0f);
        m40813b(this.f47598p, !this.f47603u ? new Animation.AnimationListener() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.5
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
                if (swipeRefreshLayout.f47603u) {
                    return;
                }
                swipeRefreshLayout.m40830w(null);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        } : null);
        this.f47571E.m40778d(false);
    }

    /* JADX INFO: renamed from: g */
    private boolean m40816g(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    private void m40817k(float f3) {
        this.f47571E.m40778d(true);
        float fMin = Math.min(1.0f, Math.abs(f3 / this.f47589g));
        float fMax = (((float) Math.max(((double) fMin) - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f3) - this.f47589g;
        int i3 = this.f47570D;
        if (i3 <= 0) {
            i3 = this.f47579M ? this.f47569C - this.f47568B : this.f47569C;
        }
        float f4 = i3;
        double dMax = Math.max(0.0f, Math.min(fAbs, f4 * 2.0f) / f4) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i4 = this.f47568B + ((int) ((f4 * fMin) + (f4 * fPow * 2.0f)));
        if (this.f47606x.getVisibility() != 0) {
            this.f47606x.setVisibility(0);
        }
        if (!this.f47603u) {
            this.f47606x.setScaleX(1.0f);
            this.f47606x.setScaleY(1.0f);
        }
        if (this.f47603u) {
            setAnimationProgress(Math.min(1.0f, f3 / this.f47589g));
        }
        if (f3 < this.f47589g) {
            if (this.f47571E.getAlpha() > 76 && !m40816g(this.f47574H)) {
                m40823v();
            }
        } else if (this.f47571E.getAlpha() < 255 && !m40816g(this.f47575I)) {
            m40822u();
        }
        this.f47571E.m40782j(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.f47571E.m40779e(Math.min(1.0f, fMax));
        this.f47571E.m40781g((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i4 - this.f47598p);
    }

    /* JADX INFO: renamed from: p */
    private void m40818p(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f47602t) {
            this.f47602t = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m40819r(boolean z2, boolean z3) {
        if (this.f47587d != z2) {
            this.f47577K = z3;
            m40814e();
            this.f47587d = z2;
            if (z2) {
                m40812a(this.f47598p, this.f47582P);
            } else {
                m40830w(this.f47582P);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    private Animation m40820s(final int i3, final int i4) {
        Animation animation = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.4
            @Override // android.view.animation.Animation
            public void applyTransformation(float f3, Transformation transformation) {
                CircularProgressDrawable circularProgressDrawable = SwipeRefreshLayout.this.f47571E;
                int i5 = i3;
                circularProgressDrawable.setAlpha((int) (i5 + ((i4 - i5) * f3)));
            }
        };
        animation.setDuration(300L);
        this.f47606x.m40771b(null);
        this.f47606x.clearAnimation();
        this.f47606x.startAnimation(animation);
        return animation;
    }

    private void setColorViewAlpha(int i3) {
        this.f47606x.getBackground().setAlpha(i3);
        this.f47571E.setAlpha(i3);
    }

    /* JADX INFO: renamed from: t */
    private void m40821t(float f3) {
        float f4 = this.f47600r;
        float f5 = f3 - f4;
        int i3 = this.f47588f;
        if (f5 <= i3 || this.f47601s) {
            return;
        }
        this.f47599q = f4 + i3;
        this.f47601s = true;
        this.f47571E.setAlpha(76);
    }

    /* JADX INFO: renamed from: u */
    private void m40822u() {
        this.f47575I = m40820s(this.f47571E.getAlpha(), 255);
    }

    /* JADX INFO: renamed from: v */
    private void m40823v() {
        this.f47574H = m40820s(this.f47571E.getAlpha(), 76);
    }

    /* JADX INFO: renamed from: x */
    private void m40824x(int i3, Animation.AnimationListener animationListener) {
        this.f47608z = i3;
        this.f47567A = this.f47606x.getScaleX();
        Animation animation = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.8
            @Override // android.view.animation.Animation
            public void applyTransformation(float f3, Transformation transformation) {
                SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
                float f4 = swipeRefreshLayout.f47567A;
                swipeRefreshLayout.setAnimationProgress(f4 + ((-f4) * f3));
                SwipeRefreshLayout.this.m40828m(f3);
            }
        };
        this.f47576J = animation;
        animation.setDuration(150L);
        if (animationListener != null) {
            this.f47606x.m40771b(animationListener);
        }
        this.f47606x.clearAnimation();
        this.f47606x.startAnimation(this.f47576J);
    }

    /* JADX INFO: renamed from: y */
    private void m40825y(Animation.AnimationListener animationListener) {
        this.f47606x.setVisibility(0);
        this.f47571E.setAlpha(255);
        Animation animation = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.2
            @Override // android.view.animation.Animation
            public void applyTransformation(float f3, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(f3);
            }
        };
        this.f47572F = animation;
        animation.setDuration(this.f47597o);
        if (animationListener != null) {
            this.f47606x.m40771b(animationListener);
        }
        this.f47606x.clearAnimation();
        this.f47606x.startAnimation(this.f47572F);
    }

    /* JADX INFO: renamed from: c */
    public boolean mo40826c() {
        OnChildScrollUpCallback onChildScrollUpCallback = this.f47580N;
        if (onChildScrollUpCallback != null) {
            return onChildScrollUpCallback.m40831a(this, this.f47585b);
        }
        View view = this.f47585b;
        return view instanceof ListView ? ListViewCompat.m28688a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    /* JADX INFO: renamed from: d */
    public void m40827d(int i3, int i4, int i5, int i6, int[] iArr, int i7, int[] iArr2) {
        if (i7 == 0) {
            this.f47592j.m27813e(i3, i4, i5, i6, iArr, i7, iArr2);
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f3, float f4, boolean z2) {
        return this.f47592j.m27809a(f3, f4, z2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f3, float f4) {
        return this.f47592j.m27810b(f3, f4);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i3, int i4, int[] iArr, int[] iArr2) {
        return this.f47592j.m27811c(i3, i4, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i3, int i4, int i5, int i6, int[] iArr) {
        return this.f47592j.m27814f(i3, i4, i5, i6, iArr);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i3, int i4) {
        int i5 = this.f47607y;
        if (i5 < 0) {
            return i4;
        }
        if (i4 == i3 - 1) {
            return i5;
        }
        return i4 >= i5 ? i4 + 1 : i4;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f47591i.m27824a();
    }

    public int getProgressCircleDiameter() {
        return this.f47578L;
    }

    public int getProgressViewEndOffset() {
        return this.f47569C;
    }

    public int getProgressViewStartOffset() {
        return this.f47568B;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: h */
    public void mo1237h(View view, View view2, int i3, int i4) {
        if (i4 == 0) {
            onNestedScrollAccepted(view, view2, i3);
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f47592j.m27816k();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: i */
    public void mo1238i(View view, int i3) {
        if (i3 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f47592j.m27818m();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: j */
    public void mo1239j(View view, int i3, int i4, int i5, int i6, int i7) {
        mo1243n(view, i3, i4, i5, i6, i7, this.f47595m);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: l */
    public void mo1241l(View view, int i3, int i4, int[] iArr, int i5) {
        if (i5 == 0) {
            onNestedPreScroll(view, i3, i4, iArr);
        }
    }

    /* JADX INFO: renamed from: m */
    void m40828m(float f3) {
        int i3 = this.f47608z;
        setTargetOffsetTopAndBottom((i3 + ((int) ((this.f47568B - i3) * f3))) - this.f47606x.getTop());
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* JADX INFO: renamed from: n */
    public void mo1243n(View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        if (i7 != 0) {
            return;
        }
        int i8 = iArr[1];
        m40827d(i3, i4, i5, i6, this.f47594l, i7, iArr);
        int i9 = i6 - (iArr[1] - i8);
        int i10 = i9 == 0 ? i6 + this.f47594l[1] : i9;
        if (i10 >= 0 || mo40826c()) {
            return;
        }
        float fAbs = this.f47590h + Math.abs(i10);
        this.f47590h = fAbs;
        m40817k(fAbs);
        iArr[1] = iArr[1] + i9;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: o */
    public boolean mo1244o(View view, View view2, int i3, int i4) {
        if (i4 == 0) {
            return onStartNestedScroll(view, view2, i3);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m40829q();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0058  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m40814e();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f47604v && actionMasked == 0) {
            this.f47604v = false;
        }
        if (!isEnabled() || this.f47604v || mo40826c() || this.f47587d || this.f47596n) {
            return false;
        }
        if (actionMasked == 0) {
            setTargetOffsetTopAndBottom(this.f47568B - this.f47606x.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f47602t = pointerId;
            this.f47601s = false;
            int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
            if (iFindPointerIndex < 0) {
                return false;
            }
            this.f47600r = motionEvent.getY(iFindPointerIndex);
        } else if (actionMasked == 1) {
            this.f47601s = false;
            this.f47602t = -1;
        } else if (actionMasked == 2) {
            int i3 = this.f47602t;
            if (i3 == -1) {
                Log.e(f47565S, "Got ACTION_MOVE event but don't have an active pointer id.");
                return false;
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(i3);
            if (iFindPointerIndex2 < 0) {
                return false;
            }
            m40821t(motionEvent.getY(iFindPointerIndex2));
        } else if (actionMasked == 3) {
            this.f47601s = false;
            this.f47602t = -1;
        } else if (actionMasked == 6) {
            m40818p(motionEvent);
        }
        return this.f47601s;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f47585b == null) {
            m40814e();
        }
        View view = this.f47585b;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f47606x.getMeasuredWidth();
        int measuredHeight2 = this.f47606x.getMeasuredHeight();
        int i7 = measuredWidth / 2;
        int i8 = measuredWidth2 / 2;
        int i9 = this.f47598p;
        this.f47606x.layout(i7 - i8, i9, i7 + i8, measuredHeight2 + i9);
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.f47585b == null) {
            m40814e();
        }
        View view = this.f47585b;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f47606x.measure(View.MeasureSpec.makeMeasureSpec(this.f47578L, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f47578L, 1073741824));
        this.f47607y = -1;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            if (getChildAt(i5) == this.f47606x) {
                this.f47607y = i5;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f3, float f4, boolean z2) {
        return dispatchNestedFling(f3, f4, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f3, float f4) {
        return dispatchNestedPreFling(f3, f4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i3, int i4, int[] iArr) {
        if (i4 > 0) {
            float f3 = this.f47590h;
            if (f3 > 0.0f) {
                float f4 = i4;
                if (f4 > f3) {
                    iArr[1] = (int) f3;
                    this.f47590h = 0.0f;
                } else {
                    this.f47590h = f3 - f4;
                    iArr[1] = i4;
                }
                m40817k(this.f47590h);
            }
        }
        if (this.f47579M && i4 > 0 && this.f47590h == 0.0f && Math.abs(i4 - iArr[1]) > 0) {
            this.f47606x.setVisibility(8);
        }
        int[] iArr2 = this.f47593k;
        if (dispatchNestedPreScroll(i3 - iArr[0], i4 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i3, int i4, int i5, int i6) {
        mo1243n(view, i3, i4, i5, i6, 0, this.f47595m);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i3) {
        this.f47591i.m27825b(view, view2, i3);
        startNestedScroll(i3 & 2);
        this.f47590h = 0.0f;
        this.f47596n = true;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setRefreshing(savedState.f47619b);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.f47587d);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i3) {
        return (!isEnabled() || this.f47604v || this.f47587d || (i3 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f47591i.m27827d(view);
        this.f47596n = false;
        float f3 = this.f47590h;
        if (f3 > 0.0f) {
            m40815f(f3);
            this.f47590h = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f47604v && actionMasked == 0) {
            this.f47604v = false;
        }
        if (!isEnabled() || this.f47604v || mo40826c() || this.f47587d || this.f47596n) {
            return false;
        }
        if (actionMasked == 0) {
            this.f47602t = motionEvent.getPointerId(0);
            this.f47601s = false;
        } else {
            if (actionMasked == 1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f47602t);
                if (iFindPointerIndex < 0) {
                    Log.e(f47565S, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f47601s) {
                    float y2 = (motionEvent.getY(iFindPointerIndex) - this.f47599q) * 0.5f;
                    this.f47601s = false;
                    m40815f(y2);
                }
                this.f47602t = -1;
                return false;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f47602t);
                if (iFindPointerIndex2 < 0) {
                    Log.e(f47565S, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y3 = motionEvent.getY(iFindPointerIndex2);
                m40821t(y3);
                if (this.f47601s) {
                    float f3 = (y3 - this.f47599q) * 0.5f;
                    if (f3 <= 0.0f) {
                        return false;
                    }
                    getParent().requestDisallowInterceptTouchEvent(true);
                    m40817k(f3);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(f47565S, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f47602t = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    m40818p(motionEvent);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    void m40829q() {
        this.f47606x.clearAnimation();
        this.f47571E.stop();
        this.f47606x.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f47603u) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f47568B - this.f47598p);
        }
        this.f47598p = this.f47606x.getTop();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z2) {
        ViewParent parent;
        View view = this.f47585b;
        if (view == null || ViewCompat.m27913a0(view)) {
            super.requestDisallowInterceptTouchEvent(z2);
        } else {
            if (this.f47581O || (parent = getParent()) == null) {
                return;
            }
            parent.requestDisallowInterceptTouchEvent(z2);
        }
    }

    void setAnimationProgress(float f3) {
        this.f47606x.setScaleX(f3);
        this.f47606x.setScaleY(f3);
    }

    @Deprecated
    public void setColorScheme(@ColorRes int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(@ColorInt int... iArr) {
        m40814e();
        this.f47571E.m40780f(iArr);
    }

    public void setColorSchemeResources(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr2[i3] = ContextCompat.getColor(context, iArr[i3]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i3) {
        this.f47589g = i3;
    }

    @Override // android.view.View
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        if (z2) {
            return;
        }
        m40829q();
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z2) {
        this.f47581O = z2;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        this.f47592j.m27819n(z2);
    }

    public void setOnChildScrollUpCallback(@Nullable OnChildScrollUpCallback onChildScrollUpCallback) {
        this.f47580N = onChildScrollUpCallback;
    }

    public void setOnRefreshListener(@Nullable OnRefreshListener onRefreshListener) {
        this.f47586c = onRefreshListener;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i3) {
        setProgressBackgroundColorSchemeResource(i3);
    }

    public void setProgressBackgroundColorSchemeColor(@ColorInt int i3) {
        this.f47606x.setBackgroundColor(i3);
    }

    public void setProgressBackgroundColorSchemeResource(@ColorRes int i3) {
        setProgressBackgroundColorSchemeColor(ContextCompat.getColor(getContext(), i3));
    }

    public void setRefreshing(boolean z2) {
        if (!z2 || this.f47587d == z2) {
            m40819r(z2, false);
            return;
        }
        this.f47587d = z2;
        setTargetOffsetTopAndBottom((!this.f47579M ? this.f47569C + this.f47568B : this.f47569C) - this.f47598p);
        this.f47577K = false;
        m40825y(this.f47582P);
    }

    public void setSize(int i3) {
        if (i3 == 0 || i3 == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i3 == 0) {
                this.f47578L = (int) (displayMetrics.density * 56.0f);
            } else {
                this.f47578L = (int) (displayMetrics.density * 40.0f);
            }
            this.f47606x.setImageDrawable(null);
            this.f47571E.m40783k(i3);
            this.f47606x.setImageDrawable(this.f47571E);
        }
    }

    public void setSlingshotDistance(@Px int i3) {
        this.f47570D = i3;
    }

    void setTargetOffsetTopAndBottom(int i3) {
        this.f47606x.bringToFront();
        ViewCompat.m27926g0(this.f47606x, i3);
        this.f47598p = this.f47606x.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i3) {
        return this.f47592j.m27820p(i3);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f47592j.m27822r();
    }

    /* JADX INFO: renamed from: w */
    void m40830w(Animation.AnimationListener animationListener) {
        Animation animation = new Animation() { // from class: androidx.swiperefreshlayout.widget.SwipeRefreshLayout.3
            @Override // android.view.animation.Animation
            public void applyTransformation(float f3, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(1.0f - f3);
            }
        };
        this.f47573G = animation;
        animation.setDuration(150L);
        this.f47606x.m40771b(animationListener);
        this.f47606x.clearAnimation();
        this.f47606x.startAnimation(this.f47573G);
    }
}
