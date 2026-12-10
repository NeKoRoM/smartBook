package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.DifferentialMotionFlingController;
import androidx.core.view.DifferentialMotionFlingTarget;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityRecordCompat;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class NestedScrollView extends FrameLayout implements NestedScrollingParent3, NestedScrollingChild3, ScrollingView {

    /* JADX INFO: renamed from: F */
    private static final float f36222F = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* JADX INFO: renamed from: G */
    private static final AccessibilityDelegate f36223G = new AccessibilityDelegate();

    /* JADX INFO: renamed from: H */
    private static final int[] f36224H = {R.attr.fillViewport};

    /* JADX INFO: renamed from: A */
    private final NestedScrollingChildHelper f36225A;

    /* JADX INFO: renamed from: B */
    private float f36226B;

    /* JADX INFO: renamed from: C */
    private OnScrollChangeListener f36227C;

    /* JADX INFO: renamed from: D */
    final DifferentialMotionFlingTargetImpl f36228D;

    /* JADX INFO: renamed from: E */
    DifferentialMotionFlingController f36229E;

    /* JADX INFO: renamed from: b */
    private final float f36230b;

    /* JADX INFO: renamed from: c */
    private long f36231c;

    /* JADX INFO: renamed from: d */
    private final Rect f36232d;

    /* JADX INFO: renamed from: f */
    private OverScroller f36233f;

    /* JADX INFO: renamed from: g */
    public EdgeEffect f36234g;

    /* JADX INFO: renamed from: h */
    public EdgeEffect f36235h;

    /* JADX INFO: renamed from: i */
    private int f36236i;

    /* JADX INFO: renamed from: j */
    private boolean f36237j;

    /* JADX INFO: renamed from: k */
    private boolean f36238k;

    /* JADX INFO: renamed from: l */
    private View f36239l;

    /* JADX INFO: renamed from: m */
    private boolean f36240m;

    /* JADX INFO: renamed from: n */
    private VelocityTracker f36241n;

    /* JADX INFO: renamed from: o */
    private boolean f36242o;

    /* JADX INFO: renamed from: p */
    private boolean f36243p;

    /* JADX INFO: renamed from: q */
    private int f36244q;

    /* JADX INFO: renamed from: r */
    private int f36245r;

    /* JADX INFO: renamed from: s */
    private int f36246s;

    /* JADX INFO: renamed from: t */
    private int f36247t;

    /* JADX INFO: renamed from: u */
    private final int[] f36248u;

    /* JADX INFO: renamed from: v */
    private final int[] f36249v;

    /* JADX INFO: renamed from: w */
    private int f36250w;

    /* JADX INFO: renamed from: x */
    private int f36251x;

    /* JADX INFO: renamed from: y */
    private SavedState f36252y;

    /* JADX INFO: renamed from: z */
    private final NestedScrollingParentHelper f36253z;

    /* JADX INFO: loaded from: classes8.dex */
    static class AccessibilityDelegate extends AccessibilityDelegateCompat {
        AccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: f */
        public void mo27691f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo27691f(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            AccessibilityRecordCompat.m28438a(accessibilityEvent, nestedScrollView.getScrollX());
            AccessibilityRecordCompat.m28439b(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: g */
        public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            int scrollRange;
            super.mo20895g(view, accessibilityNodeInfoCompat);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityNodeInfoCompat.m28383p0(ScrollView.class.getName());
            if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
                return;
            }
            accessibilityNodeInfoCompat.m28339R0(true);
            if (nestedScrollView.getScrollY() > 0) {
                accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36143r);
                accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36110C);
            }
            if (nestedScrollView.getScrollY() < scrollRange) {
                accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36142q);
                accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36112E);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: j */
        public boolean mo27694j(View view, int i3, Bundle bundle) {
            if (super.mo27694j(view, i3, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i3 != 4096) {
                if (i3 == 8192 || i3 == 16908344) {
                    int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (iMax == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.m28724X(0, iMax, true);
                    return true;
                }
                if (i3 != 16908346) {
                    return false;
                }
            }
            int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (iMin == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.m28724X(0, iMin, true);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m28736a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    class DifferentialMotionFlingTargetImpl implements DifferentialMotionFlingTarget {
        DifferentialMotionFlingTargetImpl() {
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        /* JADX INFO: renamed from: a */
        public float mo27727a() {
            return -NestedScrollView.this.getVerticalScrollFactorCompat();
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        /* JADX INFO: renamed from: b */
        public boolean mo27728b(float f3) {
            if (f3 == 0.0f) {
                return false;
            }
            mo27729c();
            NestedScrollView.this.m28733v((int) f3);
            return true;
        }

        @Override // androidx.core.view.DifferentialMotionFlingTarget
        /* JADX INFO: renamed from: c */
        public void mo27729c() {
            NestedScrollView.this.f36233f.abortAnimation();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnScrollChangeListener {
        /* JADX INFO: renamed from: a */
        void mo576a(NestedScrollView nestedScrollView, int i3, int i4, int i5, int i6);
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.core.widget.NestedScrollView.SavedState.1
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
        public int f36255b;

        SavedState(Parcel parcel) {
            super(parcel);
            this.f36255b = parcel.readInt();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "HorizontalScrollView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " scrollPosition=" + this.f36255b + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f36255b);
        }
    }

    public NestedScrollView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, androidx.core.R.attr.f34952c);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f36232d = new Rect();
        this.f36237j = true;
        this.f36238k = false;
        this.f36239l = null;
        this.f36240m = false;
        this.f36243p = true;
        this.f36247t = -1;
        this.f36248u = new int[2];
        this.f36249v = new int[2];
        DifferentialMotionFlingTargetImpl differentialMotionFlingTargetImpl = new DifferentialMotionFlingTargetImpl();
        this.f36228D = differentialMotionFlingTargetImpl;
        this.f36229E = new DifferentialMotionFlingController(getContext(), differentialMotionFlingTargetImpl);
        this.f36234g = EdgeEffectCompat.m28672a(context, attributeSet);
        this.f36235h = EdgeEffectCompat.m28672a(context, attributeSet);
        this.f36230b = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        m28690B();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f36224H, i3, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.f36253z = new NestedScrollingParentHelper(this);
        this.f36225A = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
        ViewCompat.m27958w0(this, f36223G);
    }

    /* JADX INFO: renamed from: A */
    private void m28689A() {
        VelocityTracker velocityTracker = this.f36241n;
        if (velocityTracker == null) {
            this.f36241n = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* JADX INFO: renamed from: B */
    private void m28690B() {
        this.f36233f = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f36244q = viewConfiguration.getScaledTouchSlop();
        this.f36245r = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f36246s = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: renamed from: C */
    private void m28691C() {
        if (this.f36241n == null) {
            this.f36241n = VelocityTracker.obtain();
        }
    }

    /* JADX INFO: renamed from: D */
    private void m28692D(int i3, int i4) {
        this.f36236i = i3;
        this.f36247t = i4;
        m28725Y(2, 0);
    }

    /* JADX INFO: renamed from: E */
    private boolean m28693E(View view) {
        return !m28695G(view, 0, getHeight());
    }

    /* JADX INFO: renamed from: F */
    private static boolean m28694F(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && m28694F((View) parent, view2);
    }

    /* JADX INFO: renamed from: G */
    private boolean m28695G(View view, int i3, int i4) {
        view.getDrawingRect(this.f36232d);
        offsetDescendantRectToMyCoords(view, this.f36232d);
        return this.f36232d.bottom + i3 >= getScrollY() && this.f36232d.top - i3 <= getScrollY() + i4;
    }

    /* JADX INFO: renamed from: H */
    private void m28696H(int i3, int i4, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i3);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f36225A.m27813e(0, scrollY2, 0, i3 - scrollY2, null, i4, iArr);
    }

    /* JADX INFO: renamed from: I */
    private void m28697I(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f36247t) {
            int i3 = actionIndex == 0 ? 1 : 0;
            this.f36236i = (int) motionEvent.getY(i3);
            this.f36247t = motionEvent.getPointerId(i3);
            VelocityTracker velocityTracker = this.f36241n;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: L */
    private void m28698L() {
        VelocityTracker velocityTracker = this.f36241n;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f36241n = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0061  */
    /* JADX INFO: renamed from: M */
    private int m28699M(int i3, float f3) {
        float fM28675d;
        int iRound;
        float width = f3 / getWidth();
        float height = i3 / getHeight();
        float f4 = 0.0f;
        if (EdgeEffectCompat.m28673b(this.f36234g) == 0.0f) {
            if (EdgeEffectCompat.m28673b(this.f36235h) != 0.0f) {
                fM28675d = EdgeEffectCompat.m28675d(this.f36235h, height, 1.0f - width);
                if (EdgeEffectCompat.m28673b(this.f36235h) == 0.0f) {
                    this.f36235h.onRelease();
                }
            }
            iRound = Math.round(f4 * getHeight());
            if (iRound != 0) {
                invalidate();
            }
            return iRound;
        }
        fM28675d = -EdgeEffectCompat.m28675d(this.f36234g, -height, width);
        if (EdgeEffectCompat.m28673b(this.f36234g) == 0.0f) {
            this.f36234g.onRelease();
        }
        f4 = fM28675d;
        iRound = Math.round(f4 * getHeight());
        if (iRound != 0) {
            invalidate();
        }
        return iRound;
    }

    /* JADX INFO: renamed from: N */
    private void m28700N(boolean z2) {
        if (z2) {
            m28725Y(2, 1);
        } else {
            m28726a0(1);
        }
        this.f36251x = getScrollY();
        postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: O */
    private boolean m28701O(int i3, int i4, int i5) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i6 = height + scrollY;
        boolean z2 = false;
        boolean z3 = i3 == 33;
        View viewM28716u = m28716u(z3, i4, i5);
        if (viewM28716u == null) {
            viewM28716u = this;
        }
        if (i4 < scrollY || i5 > i6) {
            m28702P(z3 ? i4 - scrollY : i5 - i6, 0, 1, true);
            z2 = true;
        }
        if (viewM28716u != findFocus()) {
            viewM28716u.requestFocus(i3);
        }
        return z2;
    }

    /* JADX INFO: renamed from: P */
    private int m28702P(int i3, int i4, int i5, boolean z2) {
        int i6;
        int i7;
        VelocityTracker velocityTracker;
        if (i5 == 1) {
            m28725Y(2, i5);
        }
        boolean z3 = false;
        if (m28730m(0, i3, this.f36249v, this.f36248u, i5)) {
            i6 = i3 - this.f36249v[1];
            i7 = this.f36248u[1];
        } else {
            i6 = i3;
            i7 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z4 = m28710d() && !z2;
        boolean z5 = m28719J(0, i6, 0, scrollY, 0, scrollRange, 0, 0, true) && !m28735y(i5);
        int scrollY2 = getScrollY() - scrollY;
        int[] iArr = this.f36249v;
        iArr[1] = 0;
        m28731p(0, scrollY2, 0, i6 - scrollY2, this.f36248u, i5, iArr);
        int i8 = i7 + this.f36248u[1];
        int i9 = i6 - this.f36249v[1];
        int i10 = scrollY + i9;
        if (i10 < 0) {
            if (z4) {
                EdgeEffectCompat.m28675d(this.f36234g, (-i9) / getHeight(), i4 / getWidth());
                if (!this.f36235h.isFinished()) {
                    this.f36235h.onRelease();
                }
            }
        } else if (i10 > scrollRange && z4) {
            EdgeEffectCompat.m28675d(this.f36235h, i9 / getHeight(), 1.0f - (i4 / getWidth()));
            if (!this.f36234g.isFinished()) {
                this.f36234g.onRelease();
            }
        }
        if (this.f36234g.isFinished() && this.f36235h.isFinished()) {
            z3 = z5;
        } else {
            postInvalidateOnAnimation();
        }
        if (z3 && i5 == 0 && (velocityTracker = this.f36241n) != null) {
            velocityTracker.clear();
        }
        if (i5 == 1) {
            m28726a0(i5);
            this.f36234g.onRelease();
            this.f36235h.onRelease();
        }
        return i8;
    }

    /* JADX INFO: renamed from: Q */
    private void m28703Q(View view) {
        view.getDrawingRect(this.f36232d);
        offsetDescendantRectToMyCoords(view, this.f36232d);
        int iM28728g = m28728g(this.f36232d);
        if (iM28728g != 0) {
            scrollBy(0, iM28728g);
        }
    }

    /* JADX INFO: renamed from: R */
    private boolean m28704R(Rect rect, boolean z2) {
        int iM28728g = m28728g(rect);
        boolean z3 = iM28728g != 0;
        if (z3) {
            if (z2) {
                scrollBy(0, iM28728g);
            } else {
                m28721T(0, iM28728g);
            }
        }
        return z3;
    }

    /* JADX INFO: renamed from: S */
    private boolean m28705S(EdgeEffect edgeEffect, int i3) {
        if (i3 > 0) {
            return true;
        }
        return m28717x(-i3) < EdgeEffectCompat.m28673b(edgeEffect) * ((float) getHeight());
    }

    /* JADX INFO: renamed from: U */
    private void m28706U(int i3, int i4, int i5, boolean z2) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f36231c > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f36233f.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i4 + scrollY, Math.max(0, height - height2))) - scrollY, i5);
            m28700N(z2);
        } else {
            if (!this.f36233f.isFinished()) {
                m28708a();
            }
            scrollBy(i3, i4);
        }
        this.f36231c = AnimationUtils.currentAnimationTimeMillis();
    }

    /* JADX INFO: renamed from: Z */
    private boolean m28707Z(MotionEvent motionEvent) {
        boolean z2;
        if (EdgeEffectCompat.m28673b(this.f36234g) != 0.0f) {
            EdgeEffectCompat.m28675d(this.f36234g, 0.0f, motionEvent.getX() / getWidth());
            z2 = true;
        } else {
            z2 = false;
        }
        if (EdgeEffectCompat.m28673b(this.f36235h) == 0.0f) {
            return z2;
        }
        EdgeEffectCompat.m28675d(this.f36235h, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m28708a() {
        this.f36233f.abortAnimation();
        m28726a0(1);
    }

    /* JADX INFO: renamed from: d */
    private boolean m28710d() {
        int overScrollMode = getOverScrollMode();
        if (overScrollMode != 0) {
            return overScrollMode == 1 && getScrollRange() > 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private boolean m28711e() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    /* JADX INFO: renamed from: f */
    private static int m28712f(int i3, int i4, int i5) {
        if (i4 >= i5 || i3 < 0) {
            return 0;
        }
        return i4 + i3 > i5 ? i5 - i4 : i3;
    }

    /* JADX INFO: renamed from: q */
    private void m28713q(int i3) {
        if (i3 != 0) {
            if (this.f36243p) {
                m28721T(0, i3);
            } else {
                scrollBy(0, i3);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private boolean m28714r(int i3) {
        if (EdgeEffectCompat.m28673b(this.f36234g) != 0.0f) {
            if (m28705S(this.f36234g, i3)) {
                this.f36234g.onAbsorb(i3);
            } else {
                m28733v(-i3);
            }
        } else {
            if (EdgeEffectCompat.m28673b(this.f36235h) == 0.0f) {
                return false;
            }
            int i4 = -i3;
            if (m28705S(this.f36235h, i4)) {
                this.f36235h.onAbsorb(i4);
            } else {
                m28733v(i4);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    private void m28715s() {
        this.f36247t = -1;
        this.f36240m = false;
        m28698L();
        m28726a0(0);
        this.f36234g.onRelease();
        this.f36235h.onRelease();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX INFO: renamed from: u */
    private View m28716u(boolean z2, int i3, int i4) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z3 = false;
        for (int i5 = 0; i5 < size; i5++) {
            View view2 = focusables.get(i5);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i3 < bottom && top < i4) {
                boolean z4 = i3 < top && bottom < i4;
                if (view == null) {
                    view = view2;
                    z3 = z4;
                } else {
                    boolean z5 = (z2 && top < view.getTop()) || (!z2 && bottom > view.getBottom());
                    if (z3) {
                        if (z4 && z5) {
                            view = view2;
                        }
                    } else if (z4) {
                        view = view2;
                        z3 = true;
                    } else if (z5) {
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: x */
    private float m28717x(int i3) {
        double dLog = Math.log((Math.abs(i3) * 0.35f) / (this.f36230b * 0.015f));
        float f3 = f36222F;
        return (float) (((double) (this.f36230b * 0.015f)) * Math.exp((((double) f3) / (((double) f3) - 1.0d)) * dLog));
    }

    /* JADX INFO: renamed from: z */
    private boolean m28718z(int i3, int i4) {
        if (getChildCount() <= 0) {
            return false;
        }
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        return i4 >= childAt.getTop() - scrollY && i4 < childAt.getBottom() - scrollY && i3 >= childAt.getLeft() && i3 < childAt.getRight();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0057  */
    /* JADX WARN: Code duplicated, block: B:40:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x005c  */
    /* JADX WARN: Code duplicated, block: B:42:0x005e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0061  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083 A[ADDED_TO_REGION] */
    /* JADX INFO: renamed from: J */
    boolean m28719J(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z2) {
        boolean z3;
        boolean z4;
        int overScrollMode = getOverScrollMode();
        boolean z5 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z6 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z7 = overScrollMode == 0 || (overScrollMode == 1 && z5);
        boolean z8 = overScrollMode == 0 || (overScrollMode == 1 && z6);
        int i11 = i5 + i3;
        int i12 = !z7 ? 0 : i9;
        int i13 = i6 + i4;
        int i14 = !z8 ? 0 : i10;
        int i15 = -i12;
        int i16 = i12 + i7;
        int i17 = -i14;
        int i18 = i14 + i8;
        if (i11 <= i16) {
            if (i11 < i15) {
                i11 = i15;
            } else {
                z3 = false;
            }
            if (i13 > i18) {
                if (i13 < i17) {
                    i13 = i17;
                } else {
                    z4 = false;
                }
                if (z4 && !m28735y(1)) {
                    this.f36233f.springBack(i11, i13, 0, 0, 0, getScrollRange());
                }
                onOverScrolled(i11, i13, z3, z4);
                return !z3 || z4;
            }
            i13 = i18;
            z4 = true;
            if (z4) {
                this.f36233f.springBack(i11, i13, 0, 0, 0, getScrollRange());
            }
            onOverScrolled(i11, i13, z3, z4);
            if (z3) {
            }
        }
        i11 = i16;
        z3 = true;
        if (i13 > i18) {
            if (i13 < i17) {
                i13 = i17;
            } else {
                z4 = false;
            }
            if (z4) {
                this.f36233f.springBack(i11, i13, 0, 0, 0, getScrollRange());
            }
            onOverScrolled(i11, i13, z3, z4);
            if (z3) {
            }
        }
        i13 = i18;
        z4 = true;
        if (z4) {
            this.f36233f.springBack(i11, i13, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i11, i13, z3, z4);
        if (z3) {
        }
    }

    /* JADX INFO: renamed from: K */
    public boolean m28720K(int i3) {
        boolean z2 = i3 == 130;
        int height = getHeight();
        if (z2) {
            this.f36232d.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
                Rect rect = this.f36232d;
                if (rect.top + height > bottom) {
                    rect.top = bottom - height;
                }
            }
        } else {
            this.f36232d.top = getScrollY() - height;
            Rect rect2 = this.f36232d;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.f36232d;
        int i4 = rect3.top;
        int i5 = height + i4;
        rect3.bottom = i5;
        return m28701O(i3, i4, i5);
    }

    /* JADX INFO: renamed from: T */
    public final void m28721T(int i3, int i4) {
        m28706U(i3, i4, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, false);
    }

    /* JADX INFO: renamed from: V */
    public final void m28722V(int i3, int i4) {
        m28723W(i3, i4, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, false);
    }

    /* JADX INFO: renamed from: W */
    void m28723W(int i3, int i4, int i5, boolean z2) {
        m28706U(i3 - getScrollX(), i4 - getScrollY(), i5, z2);
    }

    /* JADX INFO: renamed from: X */
    void m28724X(int i3, int i4, boolean z2) {
        m28723W(i3, i4, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, z2);
    }

    /* JADX INFO: renamed from: Y */
    public boolean m28725Y(int i3, int i4) {
        return this.f36225A.m27821q(i3, i4);
    }

    /* JADX INFO: renamed from: a0 */
    public void m28726a0(int i3) {
        this.f36225A.m27823s(i3);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i3);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, i3, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view, layoutParams);
    }

    /* JADX INFO: renamed from: c */
    public boolean m28727c(int i3) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i3);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !m28695G(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i3 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i3 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getScrollY() + getHeight()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i3 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            m28702P(maxScrollAmount, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.f36232d);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.f36232d);
            m28702P(m28728g(this.f36232d), 0, 1, true);
            viewFindNextFocus.requestFocus(i3);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && m28693E(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f36233f.isFinished()) {
            return;
        }
        this.f36233f.computeScrollOffset();
        int currY = this.f36233f.getCurrY();
        int iM28729k = m28729k(currY - this.f36251x);
        this.f36251x = currY;
        int[] iArr = this.f36249v;
        iArr[1] = 0;
        m28730m(0, iM28729k, iArr, null, 1);
        int i3 = iM28729k - this.f36249v[1];
        int scrollRange = getScrollRange();
        if (i3 != 0) {
            int scrollY = getScrollY();
            m28719J(0, i3, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i4 = i3 - scrollY2;
            int[] iArr2 = this.f36249v;
            iArr2[1] = 0;
            m28731p(0, scrollY2, 0, i4, this.f36248u, 1, iArr2);
            i3 = i4 - this.f36249v[1];
        }
        if (i3 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                if (i3 < 0) {
                    if (this.f36234g.isFinished()) {
                        this.f36234g.onAbsorb((int) this.f36233f.getCurrVelocity());
                    }
                } else if (this.f36235h.isFinished()) {
                    this.f36235h.onAbsorb((int) this.f36233f.getCurrVelocity());
                }
            }
            m28708a();
        }
        if (this.f36233f.isFinished()) {
            m28726a0(1);
        } else {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? bottom + (scrollY - iMax) : bottom;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m28732t(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f3, float f4, boolean z2) {
        return this.f36225A.m27809a(f3, f4, z2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f3, float f4) {
        return this.f36225A.m27810b(f3, f4);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i3, int i4, int[] iArr, int[] iArr2) {
        return m28730m(i3, i4, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i3, int i4, int i5, int i6, int[] iArr) {
        return this.f36225A.m27814f(i3, i4, i5, i6, iArr);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.f36234g.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (Api21Impl.m28736a(this)) {
                width -= getPaddingLeft() + getPaddingRight();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (Api21Impl.m28736a(this)) {
                height -= getPaddingTop() + getPaddingBottom();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.f36234g.setSize(width, height);
            if (this.f36234g.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (this.f36235h.isFinished()) {
            return;
        }
        int iSave2 = canvas.save();
        int width2 = getWidth();
        int height2 = getHeight();
        int iMax = Math.max(getScrollRange(), scrollY) + height2;
        if (Api21Impl.m28736a(this)) {
            width2 -= getPaddingLeft() + getPaddingRight();
            paddingLeft2 = getPaddingLeft();
        }
        if (Api21Impl.m28736a(this)) {
            height2 -= getPaddingTop() + getPaddingBottom();
            iMax -= getPaddingBottom();
        }
        canvas.translate(paddingLeft2 - width2, iMax);
        canvas.rotate(180.0f, width2, 0.0f);
        this.f36235h.setSize(width2, height2);
        if (this.f36235h.draw(canvas)) {
            postInvalidateOnAnimation();
        }
        canvas.restoreToCount(iSave2);
    }

    /* JADX INFO: renamed from: g */
    protected int m28728g(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i3 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i4 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i3 - verticalFadingEdgeLength : i3;
        int i5 = rect.bottom;
        if (i5 > i4 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i4, (childAt.getBottom() + layoutParams.bottomMargin) - i3);
        }
        if (rect.top >= scrollY || i5 >= i4) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i4 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f36253z.m27824a();
    }

    int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @VisibleForTesting
    float getVerticalScrollFactorCompat() {
        if (this.f36226B == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.f36226B = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.f36226B;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: h */
    public void mo1237h(View view, View view2, int i3, int i4) {
        this.f36253z.m27826c(view, view2, i3, i4);
        m28725Y(2, i4);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return m28735y(0);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: i */
    public void mo1238i(View view, int i3) {
        this.f36253z.m27828e(view, i3);
        m28726a0(i3);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f36225A.m27818m();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: j */
    public void mo1239j(View view, int i3, int i4, int i5, int i6, int i7) {
        m28696H(i6, i7, null);
    }

    /* JADX INFO: renamed from: k */
    int m28729k(int i3) {
        int height = getHeight();
        if (i3 > 0 && EdgeEffectCompat.m28673b(this.f36234g) != 0.0f) {
            int iRound = Math.round(((-height) / 4.0f) * EdgeEffectCompat.m28675d(this.f36234g, ((-i3) * 4.0f) / height, 0.5f));
            if (iRound != i3) {
                this.f36234g.finish();
            }
            return i3 - iRound;
        }
        if (i3 >= 0 || EdgeEffectCompat.m28673b(this.f36235h) == 0.0f) {
            return i3;
        }
        float f3 = height;
        int iRound2 = Math.round((f3 / 4.0f) * EdgeEffectCompat.m28675d(this.f36235h, (i3 * 4.0f) / f3, 0.5f));
        if (iRound2 != i3) {
            this.f36235h.finish();
        }
        return i3 - iRound2;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: l */
    public void mo1241l(View view, int i3, int i4, int[] iArr, int i5) {
        m28730m(i3, i4, iArr, null, i5);
    }

    /* JADX INFO: renamed from: m */
    public boolean m28730m(int i3, int i4, int[] iArr, int[] iArr2, int i5) {
        return this.f36225A.m27812d(i3, i4, iArr, iArr2, i5);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i3, int i4) {
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingLeft() + getPaddingRight(), view.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View view, int i3, int i4, int i5, int i6) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i4, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* JADX INFO: renamed from: n */
    public void mo1243n(View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        m28696H(i6, i7, iArr);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: o */
    public boolean mo1244o(View view, View view2, int i3, int i4) {
        return (i3 & 2) != 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f36238k = false;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i3;
        float axisValue;
        int width;
        if (motionEvent.getAction() == 8 && !this.f36240m) {
            if (MotionEventCompat.m27804a(motionEvent, 2)) {
                i3 = 9;
                axisValue = motionEvent.getAxisValue(9);
                width = (int) motionEvent.getX();
            } else if (MotionEventCompat.m27804a(motionEvent, 4194304)) {
                axisValue = motionEvent.getAxisValue(26);
                width = getWidth() / 2;
                i3 = 26;
            } else {
                i3 = 0;
                axisValue = 0.0f;
                width = 0;
            }
            if (axisValue != 0.0f) {
                m28702P(-((int) (axisValue * getVerticalScrollFactorCompat())), width, 1, MotionEventCompat.m27804a(motionEvent, 8194));
                if (i3 != 0) {
                    this.f36229E.m27724g(motionEvent, i3);
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007e  */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z2 = true;
        if (action == 2 && this.f36240m) {
            return true;
        }
        int i3 = action & 255;
        if (i3 == 0) {
            int y2 = (int) motionEvent.getY();
            if (m28718z((int) motionEvent.getX(), y2)) {
                this.f36236i = y2;
                this.f36247t = motionEvent.getPointerId(0);
                m28689A();
                this.f36241n.addMovement(motionEvent);
                this.f36233f.computeScrollOffset();
                if (!m28707Z(motionEvent) && this.f36233f.isFinished()) {
                    z2 = false;
                }
                this.f36240m = z2;
                m28725Y(2, 0);
            } else {
                if (!m28707Z(motionEvent) && this.f36233f.isFinished()) {
                    z2 = false;
                }
                this.f36240m = z2;
                m28698L();
            }
        } else if (i3 == 1) {
            this.f36240m = false;
            this.f36247t = -1;
            m28698L();
            if (this.f36233f.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m28726a0(0);
        } else if (i3 == 2) {
            int i4 = this.f36247t;
            if (i4 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i4);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + i4 + " in onInterceptTouchEvent");
                } else {
                    int y3 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y3 - this.f36236i) > this.f36244q && (2 & getNestedScrollAxes()) == 0) {
                        this.f36240m = true;
                        this.f36236i = y3;
                        m28691C();
                        this.f36241n.addMovement(motionEvent);
                        this.f36250w = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i3 == 3) {
            this.f36240m = false;
            this.f36247t = -1;
            m28698L();
            if (this.f36233f.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            m28726a0(0);
        } else if (i3 == 6) {
            m28697I(motionEvent);
        }
        return this.f36240m;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        int measuredHeight = 0;
        this.f36237j = false;
        View view = this.f36239l;
        if (view != null && m28694F(view, this)) {
            m28703Q(this.f36239l);
        }
        this.f36239l = null;
        if (!this.f36238k) {
            if (this.f36252y != null) {
                scrollTo(getScrollX(), this.f36252y.f36255b);
                this.f36252y = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            }
            int paddingTop = ((i6 - i4) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iM28712f = m28712f(scrollY, paddingTop, measuredHeight);
            if (iM28712f != scrollY) {
                scrollTo(getScrollX(), iM28712f);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f36238k = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (this.f36242o && View.MeasureSpec.getMode(i4) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f3, float f4, boolean z2) {
        if (z2) {
            return false;
        }
        dispatchNestedFling(0.0f, f4, true);
        m28733v((int) f4);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f3, float f4) {
        return dispatchNestedPreFling(f3, f4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i3, int i4, int[] iArr) {
        mo1241l(view, i3, i4, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i3, int i4, int i5, int i6) {
        m28696H(i6, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i3) {
        mo1237h(view, view2, i3, 0);
    }

    @Override // android.view.View
    protected void onOverScrolled(int i3, int i4, boolean z2, boolean z3) {
        super.scrollTo(i3, i4);
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i3, Rect rect) {
        if (i3 == 2) {
            i3 = TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
        } else if (i3 == 1) {
            i3 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i3) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i3);
        if (viewFindNextFocus == null || m28693E(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i3, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f36252y = savedState;
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f36255b = getScrollY();
        return savedState;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i3, int i4, int i5, int i6) {
        super.onScrollChanged(i3, i4, i5, i6);
        OnScrollChangeListener onScrollChangeListener = this.f36227C;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.mo576a(this, i3, i4, i5, i6);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !m28695G(viewFindFocus, 0, i6)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.f36232d);
        offsetDescendantRectToMyCoords(viewFindFocus, this.f36232d);
        m28713q(m28728g(this.f36232d));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i3) {
        return mo1244o(view, view2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo1238i(view, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        m28691C();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f36250w = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.f36250w);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f36241n;
                velocityTracker.computeCurrentVelocity(1000, this.f36246s);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f36247t);
                if (Math.abs(yVelocity) >= this.f36245r) {
                    if (!m28714r(yVelocity)) {
                        int i3 = -yVelocity;
                        float f3 = i3;
                        if (!dispatchNestedPreFling(0.0f, f3)) {
                            dispatchNestedFling(0.0f, f3, true);
                            m28733v(i3);
                        }
                    }
                } else if (this.f36233f.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                m28715s();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f36247t);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f36247t + " in onTouchEvent");
                } else {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    int i4 = this.f36236i - y2;
                    int iM28699M = i4 - m28699M(i4, motionEvent.getX(iFindPointerIndex));
                    if (!this.f36240m && Math.abs(iM28699M) > this.f36244q) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f36240m = true;
                        iM28699M = iM28699M > 0 ? iM28699M - this.f36244q : iM28699M + this.f36244q;
                    }
                    if (this.f36240m) {
                        int iM28702P = m28702P(iM28699M, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        this.f36236i = y2 - iM28702P;
                        this.f36250w += iM28702P;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f36240m && getChildCount() > 0 && this.f36233f.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                m28715s();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f36236i = (int) motionEvent.getY(actionIndex);
                this.f36247t = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                m28697I(motionEvent);
                this.f36236i = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f36247t));
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f36240m && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f36233f.isFinished()) {
                m28708a();
            }
            m28692D((int) motionEvent.getY(), motionEvent.getPointerId(0));
        }
        VelocityTracker velocityTracker2 = this.f36241n;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void m28731p(int i3, int i4, int i5, int i6, int[] iArr, int i7, int[] iArr2) {
        this.f36225A.m27813e(i3, i4, i5, i6, iArr, i7, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.f36237j) {
            this.f36239l = view2;
        } else {
            m28703Q(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return m28704R(rect, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z2) {
        if (z2) {
            m28698L();
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f36237j = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i3, int i4) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iM28712f = m28712f(i3, width, width2);
            int iM28712f2 = m28712f(i4, height, height2);
            if (iM28712f == getScrollX() && iM28712f2 == getScrollY()) {
                return;
            }
            super.scrollTo(iM28712f, iM28712f2);
        }
    }

    public void setFillViewport(boolean z2) {
        if (z2 != this.f36242o) {
            this.f36242o = z2;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        this.f36225A.m27819n(z2);
    }

    public void setOnScrollChangeListener(@Nullable OnScrollChangeListener onScrollChangeListener) {
        this.f36227C = onScrollChangeListener;
    }

    public void setSmoothScrollingEnabled(boolean z2) {
        this.f36243p = z2;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i3) {
        return m28725Y(i3, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        m28726a0(0);
    }

    /* JADX INFO: renamed from: t */
    public boolean m28732t(KeyEvent keyEvent) {
        this.f36232d.setEmpty();
        boolean zM28711e = m28711e();
        int i3 = TsExtractor.TS_STREAM_TYPE_HDMV_DTS;
        if (!zM28711e) {
            if (!isFocused() || keyEvent.getKeyCode() == 4) {
                return false;
            }
            View viewFindFocus = findFocus();
            if (viewFindFocus == this) {
                viewFindFocus = null;
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
            return (viewFindNextFocus == null || viewFindNextFocus == this || !viewFindNextFocus.requestFocus(TsExtractor.TS_STREAM_TYPE_HDMV_DTS)) ? false : true;
        }
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 19) {
            return keyEvent.isAltPressed() ? m28734w(33) : m28727c(33);
        }
        if (keyCode == 20) {
            return keyEvent.isAltPressed() ? m28734w(TsExtractor.TS_STREAM_TYPE_HDMV_DTS) : m28727c(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        }
        if (keyCode == 62) {
            if (keyEvent.isShiftPressed()) {
                i3 = 33;
            }
            m28720K(i3);
            return false;
        }
        if (keyCode == 92) {
            return m28734w(33);
        }
        if (keyCode == 93) {
            return m28734w(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        }
        if (keyCode == 122) {
            m28720K(33);
            return false;
        }
        if (keyCode != 123) {
            return false;
        }
        m28720K(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        return false;
    }

    /* JADX INFO: renamed from: v */
    public void m28733v(int i3) {
        if (getChildCount() > 0) {
            this.f36233f.fling(getScrollX(), getScrollY(), 0, i3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0);
            m28700N(true);
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m28734w(int i3) {
        int childCount;
        boolean z2 = i3 == 130;
        int height = getHeight();
        Rect rect = this.f36232d;
        rect.top = 0;
        rect.bottom = height;
        if (z2 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.f36232d.bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin + getPaddingBottom();
            Rect rect2 = this.f36232d;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.f36232d;
        return m28701O(i3, rect3.top, rect3.bottom);
    }

    /* JADX INFO: renamed from: y */
    public boolean m28735y(int i3) {
        return this.f36225A.m27817l(i3);
    }
}
