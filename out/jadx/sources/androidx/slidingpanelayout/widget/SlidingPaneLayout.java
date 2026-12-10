package androidx.slidingpanelayout.widget;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.Openable;
import androidx.customview.widget.ViewDragHelper;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import androidx.window.sidecar.AbstractC3595k;
import androidx.window.sidecar.FoldingFeature;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class SlidingPaneLayout extends ViewGroup implements Openable {

    /* JADX INFO: renamed from: A */
    private static boolean f47407A;

    /* JADX INFO: renamed from: b */
    private int f47408b;

    /* JADX INFO: renamed from: c */
    private int f47409c;

    /* JADX INFO: renamed from: d */
    private Drawable f47410d;

    /* JADX INFO: renamed from: f */
    private Drawable f47411f;

    /* JADX INFO: renamed from: g */
    private boolean f47412g;

    /* JADX INFO: renamed from: h */
    View f47413h;

    /* JADX INFO: renamed from: i */
    float f47414i;

    /* JADX INFO: renamed from: j */
    private float f47415j;

    /* JADX INFO: renamed from: k */
    int f47416k;

    /* JADX INFO: renamed from: l */
    boolean f47417l;

    /* JADX INFO: renamed from: m */
    private int f47418m;

    /* JADX INFO: renamed from: n */
    private float f47419n;

    /* JADX INFO: renamed from: o */
    private float f47420o;

    /* JADX INFO: renamed from: p */
    private final List f47421p;

    /* JADX INFO: renamed from: q */
    private PanelSlideListener f47422q;

    /* JADX INFO: renamed from: r */
    final ViewDragHelper f47423r;

    /* JADX INFO: renamed from: s */
    boolean f47424s;

    /* JADX INFO: renamed from: t */
    private boolean f47425t;

    /* JADX INFO: renamed from: u */
    private final Rect f47426u;

    /* JADX INFO: renamed from: v */
    final ArrayList f47427v;

    /* JADX INFO: renamed from: w */
    private int f47428w;

    /* JADX INFO: renamed from: x */
    FoldingFeature f47429x;

    /* JADX INFO: renamed from: y */
    private FoldingFeatureObserver.OnFoldingFeatureChangeListener f47430y;

    /* JADX INFO: renamed from: z */
    private FoldingFeatureObserver f47431z;

    /* JADX INFO: loaded from: classes8.dex */
    class AccessibilityDelegate extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: d */
        private final Rect f47433d = new Rect();

        AccessibilityDelegate() {
        }

        /* JADX INFO: renamed from: n */
        private void m40702n(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2) {
            Rect rect = this.f47433d;
            accessibilityNodeInfoCompat2.m28378n(rect);
            accessibilityNodeInfoCompat.m28375l0(rect);
            accessibilityNodeInfoCompat.m28366e1(accessibilityNodeInfoCompat2.m28354Z());
            accessibilityNodeInfoCompat.m28323J0(accessibilityNodeInfoCompat2.m28400z());
            accessibilityNodeInfoCompat.m28383p0(accessibilityNodeInfoCompat2.m28384q());
            accessibilityNodeInfoCompat.m28390t0(accessibilityNodeInfoCompat2.m28389t());
            accessibilityNodeInfoCompat.m28398x0(accessibilityNodeInfoCompat2.m28332O());
            accessibilityNodeInfoCompat.m28385q0(accessibilityNodeInfoCompat2.m28328M());
            accessibilityNodeInfoCompat.m28401z0(accessibilityNodeInfoCompat2.m28334P());
            accessibilityNodeInfoCompat.m28307A0(accessibilityNodeInfoCompat2.m28336Q());
            accessibilityNodeInfoCompat.m28370h0(accessibilityNodeInfoCompat2.m28322J());
            accessibilityNodeInfoCompat.m28341S0(accessibilityNodeInfoCompat2.m28348W());
            accessibilityNodeInfoCompat.m28318G0(accessibilityNodeInfoCompat2.m28342T());
            accessibilityNodeInfoCompat.m28356a(accessibilityNodeInfoCompat2.m28373k());
            accessibilityNodeInfoCompat.m28321I0(accessibilityNodeInfoCompat2.m28397x());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: f */
        public void mo27691f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo27691f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.slidingpanelayout.widget.SlidingPaneLayout");
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: g */
        public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM28295c0 = AccessibilityNodeInfoCompat.m28295c0(accessibilityNodeInfoCompat);
            super.mo20895g(view, accessibilityNodeInfoCompatM28295c0);
            m40702n(accessibilityNodeInfoCompat, accessibilityNodeInfoCompatM28295c0);
            accessibilityNodeInfoCompatM28295c0.m28365e0();
            accessibilityNodeInfoCompat.m28383p0("androidx.slidingpanelayout.widget.SlidingPaneLayout");
            accessibilityNodeInfoCompat.m28345U0(view);
            Object objM27882L = ViewCompat.m27882L(view);
            if (objM27882L instanceof View) {
                accessibilityNodeInfoCompat.m28327L0((View) objM27882L);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i3);
                if (!m40703o(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.m27873G0(childAt, 1);
                    accessibilityNodeInfoCompat.m28360c(childAt);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: i */
        public boolean mo27693i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (m40703o(view)) {
                return false;
            }
            return super.mo27693i(viewGroup, view, accessibilityEvent);
        }

        /* JADX INFO: renamed from: o */
        public boolean m40703o(View view) {
            return SlidingPaneLayout.this.m40692k(view);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private class DisableLayerRunnable implements Runnable {

        /* JADX INFO: renamed from: b */
        final View f47435b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ SlidingPaneLayout f47436c;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f47435b.getParent() == this.f47436c) {
                this.f47435b.setLayerType(0, null);
                this.f47436c.m40691j(this.f47435b);
            }
            this.f47436c.f47427v.remove(this);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class DragHelperCallback extends ViewDragHelper.Callback {
        DragHelperCallback() {
        }

        /* JADX INFO: renamed from: n */
        private boolean m40704n() {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            if (slidingPaneLayout.f47417l || slidingPaneLayout.getLockMode() == 3) {
                return false;
            }
            if (SlidingPaneLayout.this.m40694m() && SlidingPaneLayout.this.getLockMode() == 1) {
                return false;
            }
            return SlidingPaneLayout.this.m40694m() || SlidingPaneLayout.this.getLockMode() != 2;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: a */
        public int mo28936a(View view, int i3, int i4) {
            LayoutParams layoutParams = (LayoutParams) SlidingPaneLayout.this.f47413h.getLayoutParams();
            if (SlidingPaneLayout.this.m40693l()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + SlidingPaneLayout.this.f47413h.getWidth());
                return Math.max(Math.min(i3, width), width - SlidingPaneLayout.this.f47416k);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            return Math.min(Math.max(i3, paddingLeft), SlidingPaneLayout.this.f47416k + paddingLeft);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: b */
        public int mo28937b(View view, int i3, int i4) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: d */
        public int mo28939d(View view) {
            return SlidingPaneLayout.this.f47416k;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: f */
        public void mo28941f(int i3, int i4) {
            if (m40704n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.f47423r.m28928c(slidingPaneLayout.f47413h, i4);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: h */
        public void mo28943h(int i3, int i4) {
            if (m40704n()) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.f47423r.m28928c(slidingPaneLayout.f47413h, i4);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: i */
        public void mo28944i(View view, int i3) {
            SlidingPaneLayout.this.m40699u();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: j */
        public void mo28945j(int i3) {
            if (SlidingPaneLayout.this.f47423r.m28913C() == 0) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                if (slidingPaneLayout.f47414i != 1.0f) {
                    slidingPaneLayout.m40689e(slidingPaneLayout.f47413h);
                    SlidingPaneLayout.this.f47424s = true;
                } else {
                    slidingPaneLayout.m40701x(slidingPaneLayout.f47413h);
                    SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                    slidingPaneLayout2.m40688d(slidingPaneLayout2.f47413h);
                    SlidingPaneLayout.this.f47424s = false;
                }
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: k */
        public void mo28946k(View view, int i3, int i4, int i5, int i6) {
            SlidingPaneLayout.this.m40696p(i3);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: l */
        public void mo28947l(View view, float f3, float f4) {
            int paddingLeft;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (SlidingPaneLayout.this.m40693l()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (f3 < 0.0f || (f3 == 0.0f && SlidingPaneLayout.this.f47414i > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.f47416k;
                }
                paddingLeft = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f47413h.getWidth();
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                if (f3 > 0.0f || (f3 == 0.0f && SlidingPaneLayout.this.f47414i > 0.5f)) {
                    paddingLeft += SlidingPaneLayout.this.f47416k;
                }
            }
            SlidingPaneLayout.this.f47423r.m28922Q(paddingLeft, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: m */
        public boolean mo28948m(View view, int i3) {
            if (m40704n()) {
                return ((LayoutParams) view.getLayoutParams()).f47440b;
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: e */
        private static final int[] f47438e = {R.attr.layout_weight};

        /* JADX INFO: renamed from: a */
        public float f47439a;

        /* JADX INFO: renamed from: b */
        boolean f47440b;

        /* JADX INFO: renamed from: c */
        boolean f47441c;

        /* JADX INFO: renamed from: d */
        Paint f47442d;

        public LayoutParams() {
            super(-1, -1);
            this.f47439a = 0.0f;
        }

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f47439a = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f47439a = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f47438e);
            this.f47439a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f47439a = 0.0f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f47439a = 0.0f;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface PanelSlideListener {
        /* JADX INFO: renamed from: a */
        void mo39008a(View view);

        /* JADX INFO: renamed from: b */
        void mo39009b(View view);

        /* JADX INFO: renamed from: c */
        void mo39010c(View view, float f3);
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.slidingpanelayout.widget.SlidingPaneLayout.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: d */
        boolean f47443d;

        /* JADX INFO: renamed from: f */
        int f47444f;

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f47443d = parcel.readInt() != 0;
            this.f47444f = parcel.readInt();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f47443d ? 1 : 0);
            parcel.writeInt(this.f47444f);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class SimplePanelSlideListener implements PanelSlideListener {
        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        /* JADX INFO: renamed from: a */
        public void mo39008a(View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        /* JADX INFO: renamed from: b */
        public void mo39009b(View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        /* JADX INFO: renamed from: c */
        public void mo39010c(View view, float f3) {
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class TouchBlocker extends FrameLayout {
        TouchBlocker(View view) {
            super(view.getContext());
            addView(view);
        }

        @Override // android.view.View
        public boolean onGenericMotionEvent(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return true;
        }
    }

    static {
        f47407A = Build.VERSION.SDK_INT >= 29;
    }

    public SlidingPaneLayout(Context context) {
        this(context, null);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f47408b = 0;
        this.f47414i = 1.0f;
        this.f47421p = new CopyOnWriteArrayList();
        this.f47425t = true;
        this.f47426u = new Rect();
        this.f47427v = new ArrayList();
        this.f47430y = new FoldingFeatureObserver.OnFoldingFeatureChangeListener() { // from class: androidx.slidingpanelayout.widget.SlidingPaneLayout.1
            @Override // androidx.slidingpanelayout.widget.FoldingFeatureObserver.OnFoldingFeatureChangeListener
            /* JADX INFO: renamed from: a */
            public void mo40676a(FoldingFeature foldingFeature) {
                SlidingPaneLayout.this.f47429x = foldingFeature;
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.mo41011k0(300L);
                changeBounds.mo41014m0(PathInterpolatorCompat.m28513a(0.2f, 0.0f, 0.0f, 1.0f));
                TransitionManager.m41041b(SlidingPaneLayout.this, changeBounds);
                SlidingPaneLayout.this.requestLayout();
            }
        };
        float f3 = context.getResources().getDisplayMetrics().density;
        setWillNotDraw(false);
        ViewCompat.m27958w0(this, new AccessibilityDelegate());
        ViewCompat.m27873G0(this, 1);
        ViewDragHelper viewDragHelperM28903o = ViewDragHelper.m28903o(this, 0.5f, new DragHelperCallback());
        this.f47423r = viewDragHelperM28903o;
        viewDragHelperM28903o.m28921P(f3 * 400.0f);
        setFoldingFeatureObserver(new FoldingFeatureObserver(AbstractC3595k.m41810a(context), ContextCompat.getMainExecutor(context)));
    }

    /* JADX INFO: renamed from: c */
    private boolean m40677c(int i3) {
        if (!this.f47412g) {
            this.f47424s = false;
        }
        if (!this.f47425t && !m40700v(1.0f, i3)) {
            return false;
        }
        this.f47424s = false;
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static Activity m40678g(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private Insets getSystemGestureInsets() {
        WindowInsetsCompat windowInsetsCompatM27884M;
        if (!f47407A || (windowInsetsCompatM27884M = ViewCompat.m27884M(this)) == null) {
            return null;
        }
        return windowInsetsCompatM27884M.m28193i();
    }

    /* JADX INFO: renamed from: h */
    private static Rect m40679h(FoldingFeature foldingFeature, View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i3 = iArr[0];
        Rect rect = new Rect(i3, iArr[1], view.getWidth() + i3, iArr[1] + view.getWidth());
        Rect rect2 = new Rect(foldingFeature.getBounds());
        boolean zIntersect = rect2.intersect(rect);
        if ((rect2.width() == 0 && rect2.height() == 0) || !zIntersect) {
            return null;
        }
        rect2.offset(-iArr[0], -iArr[1]);
        return rect2;
    }

    /* JADX INFO: renamed from: i */
    private static int m40680i(View view) {
        return view instanceof TouchBlocker ? ViewCompat.m27874H(((TouchBlocker) view).getChildAt(0)) : ViewCompat.m27874H(view);
    }

    /* JADX INFO: renamed from: o */
    private static int m40681o(View view, int i3, int i4) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        return (((ViewGroup.MarginLayoutParams) layoutParams).width != 0 || layoutParams.f47439a <= 0.0f) ? View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824) : ViewGroup.getChildMeasureSpec(i3, i4, ((ViewGroup.MarginLayoutParams) layoutParams).height);
    }

    /* JADX INFO: renamed from: r */
    private boolean m40682r(int i3) {
        if (!this.f47412g) {
            this.f47424s = true;
        }
        if (!this.f47425t && !m40700v(0.0f, i3)) {
            return false;
        }
        this.f47424s = true;
        return true;
    }

    /* JADX INFO: renamed from: s */
    private void m40683s(float f3) {
        boolean zM40693l = m40693l();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != this.f47413h) {
                float f4 = 1.0f - this.f47415j;
                int i4 = this.f47418m;
                this.f47415j = f3;
                int i5 = ((int) (f4 * i4)) - ((int) ((1.0f - f3) * i4));
                if (zM40693l) {
                    i5 = -i5;
                }
                childAt.offsetLeftAndRight(i5);
            }
        }
    }

    private void setFoldingFeatureObserver(FoldingFeatureObserver foldingFeatureObserver) {
        this.f47431z = foldingFeatureObserver;
        foldingFeatureObserver.m40674f(this.f47430y);
    }

    /* JADX INFO: renamed from: w */
    private ArrayList m40684w() {
        Rect rectM40679h;
        FoldingFeature foldingFeature = this.f47429x;
        if (foldingFeature == null || !foldingFeature.mo41707a() || this.f47429x.getBounds().left == 0 || this.f47429x.getBounds().top != 0 || (rectM40679h = m40679h(this.f47429x, this)) == null) {
            return null;
        }
        Rect rect = new Rect(getPaddingLeft(), getPaddingTop(), Math.max(getPaddingLeft(), rectM40679h.left), getHeight() - getPaddingBottom());
        int width = getWidth() - getPaddingRight();
        return new ArrayList(Arrays.asList(rect, new Rect(Math.min(width, rectM40679h.right), getPaddingTop(), width, getHeight() - getPaddingBottom())));
    }

    /* JADX INFO: renamed from: y */
    private static boolean m40685y(View view) {
        return view.isOpaque();
    }

    /* JADX INFO: renamed from: a */
    public void m40686a(PanelSlideListener panelSlideListener) {
        this.f47421p.add(panelSlideListener);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() == 1) {
            super.addView(new TouchBlocker(view), i3, layoutParams);
        } else {
            super.addView(view, i3, layoutParams);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m40687b() {
        return m40677c(0);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f47423r.m28931n(true)) {
            if (this.f47412g) {
                ViewCompat.m27938m0(this);
            } else {
                this.f47423r.m28926a();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    void m40688d(View view) {
        Iterator it = this.f47421p.iterator();
        while (it.hasNext()) {
            ((PanelSlideListener) it.next()).mo39009b(view);
        }
        sendAccessibilityEvent(32);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i3;
        int right;
        super.draw(canvas);
        Drawable drawable = m40693l() ? this.f47411f : this.f47410d;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (m40693l()) {
            right = childAt.getRight();
            i3 = intrinsicWidth + right;
        } else {
            int left = childAt.getLeft();
            int i4 = left - intrinsicWidth;
            i3 = left;
            right = i4;
        }
        drawable.setBounds(right, top, i3, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j3) {
        if (m40693l() ^ m40694m()) {
            this.f47423r.m28920O(1);
            Insets systemGestureInsets = getSystemGestureInsets();
            if (systemGestureInsets != null) {
                ViewDragHelper viewDragHelper = this.f47423r;
                viewDragHelper.m28919N(Math.max(viewDragHelper.m28934x(), systemGestureInsets.f35484a));
            }
        } else {
            this.f47423r.m28920O(2);
            Insets systemGestureInsets2 = getSystemGestureInsets();
            if (systemGestureInsets2 != null) {
                ViewDragHelper viewDragHelper2 = this.f47423r;
                viewDragHelper2.m28919N(Math.max(viewDragHelper2.m28934x(), systemGestureInsets2.f35486c));
            }
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.f47412g && !layoutParams.f47440b && this.f47413h != null) {
            canvas.getClipBounds(this.f47426u);
            if (m40693l()) {
                Rect rect = this.f47426u;
                rect.left = Math.max(rect.left, this.f47413h.getRight());
            } else {
                Rect rect2 = this.f47426u;
                rect2.right = Math.min(rect2.right, this.f47413h.getLeft());
            }
            canvas.clipRect(this.f47426u);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j3);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    /* JADX INFO: renamed from: e */
    void m40689e(View view) {
        Iterator it = this.f47421p.iterator();
        while (it.hasNext()) {
            ((PanelSlideListener) it.next()).mo39008a(view);
        }
        sendAccessibilityEvent(32);
    }

    /* JADX INFO: renamed from: f */
    void m40690f(View view) {
        Iterator it = this.f47421p.iterator();
        while (it.hasNext()) {
            ((PanelSlideListener) it.next()).mo39010c(view, this.f47414i);
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @ColorInt
    @Deprecated
    public int getCoveredFadeColor() {
        return this.f47409c;
    }

    public final int getLockMode() {
        return this.f47428w;
    }

    @Px
    public int getParallaxDistance() {
        return this.f47418m;
    }

    @ColorInt
    @Deprecated
    public int getSliderFadeColor() {
        return this.f47408b;
    }

    /* JADX INFO: renamed from: j */
    void m40691j(View view) {
        ViewCompat.m27881K0(view, ((LayoutParams) view.getLayoutParams()).f47442d);
    }

    /* JADX INFO: renamed from: k */
    boolean m40692k(View view) {
        if (view == null) {
            return false;
        }
        return this.f47412g && ((LayoutParams) view.getLayoutParams()).f47441c && this.f47414i > 0.0f;
    }

    /* JADX INFO: renamed from: l */
    boolean m40693l() {
        return ViewCompat.m27870F(this) == 1;
    }

    /* JADX INFO: renamed from: m */
    public boolean m40694m() {
        return !this.f47412g || this.f47414i == 0.0f;
    }

    /* JADX INFO: renamed from: n */
    public boolean m40695n() {
        return this.f47412g;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Activity activityM40678g;
        super.onAttachedToWindow();
        this.f47425t = true;
        if (this.f47431z == null || (activityM40678g = m40678g(getContext())) == null) {
            return;
        }
        this.f47431z.m40673e(activityM40678g);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f47425t = true;
        FoldingFeatureObserver foldingFeatureObserver = this.f47431z;
        if (foldingFeatureObserver != null) {
            foldingFeatureObserver.m40675g();
        }
        int size = this.f47427v.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((DisableLayerRunnable) this.f47427v.get(i3)).run();
        }
        this.f47427v.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f47412g && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f47424s = this.f47423r.m28916G(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f47412g || (this.f47417l && actionMasked != 0)) {
            this.f47423r.m28927b();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            this.f47423r.m28927b();
            return false;
        }
        if (actionMasked == 0) {
            this.f47417l = false;
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            this.f47419n = x2;
            this.f47420o = y2;
            if (this.f47423r.m28916G(this.f47413h, (int) x2, (int) y2) && m40692k(this.f47413h)) {
                z2 = true;
            }
            return this.f47423r.m28923R(motionEvent) || z2;
        }
        if (actionMasked == 2) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            float fAbs = Math.abs(x3 - this.f47419n);
            float fAbs2 = Math.abs(y3 - this.f47420o);
            if (fAbs > this.f47423r.m28912B() && fAbs2 > fAbs) {
                this.f47423r.m28927b();
                this.f47417l = true;
                return false;
            }
        }
        z2 = false;
        if (this.f47423r.m28923R(motionEvent)) {
            return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean zM40693l = m40693l();
        int i12 = i5 - i3;
        int paddingRight = zM40693l ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = zM40693l ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f47425t) {
            this.f47414i = (this.f47412g && this.f47424s) ? 0.0f : 1.0f;
        }
        int i13 = paddingRight;
        int i14 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() == 8) {
                i7 = i13;
            } else {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.f47440b) {
                    int i15 = i12 - paddingLeft;
                    int iMin = (Math.min(paddingRight, i15) - i13) - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    this.f47416k = iMin;
                    int i16 = zM40693l ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    layoutParams.f47441c = ((i13 + i16) + iMin) + (measuredWidth / 2) > i15;
                    int i17 = (int) (iMin * this.f47414i);
                    this.f47414i = i17 / iMin;
                    i7 = i13 + i16 + i17;
                    i8 = 0;
                } else if (!this.f47412g || (i9 = this.f47418m) == 0) {
                    i7 = paddingRight;
                    i8 = 0;
                } else {
                    i8 = (int) ((1.0f - this.f47414i) * i9);
                    i7 = paddingRight;
                }
                if (zM40693l) {
                    i11 = (i12 - i7) + i8;
                    i10 = i11 - measuredWidth;
                } else {
                    i10 = i7 - i8;
                    i11 = i10 + measuredWidth;
                }
                childAt.layout(i10, paddingTop, i11, childAt.getMeasuredHeight() + paddingTop);
                FoldingFeature foldingFeature = this.f47429x;
                paddingRight += childAt.getWidth() + Math.abs((foldingFeature != null && foldingFeature.getOrientation() == FoldingFeature.Orientation.f48551c && this.f47429x.mo41707a()) ? this.f47429x.getBounds().width() : 0);
            }
            i14++;
            i13 = i7;
        }
        if (this.f47425t) {
            if (this.f47412g && this.f47418m != 0) {
                m40683s(this.f47414i);
            }
            m40701x(this.f47413h);
        }
        this.f47425t = false;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0087 A[PHI: r15
      0x0087: PHI (r15v5 float) = (r15v1 float), (r15v6 float) binds: [B:18:0x007e, B:20:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0099  */
    /* JADX WARN: Code duplicated, block: B:26:0x009b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00da  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v12 */
    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int paddingTop;
        int iMin;
        int i5;
        int iMax;
        int iMakeMeasureSpec;
        int iMax2;
        int i6;
        int iMakeMeasureSpec2;
        int measuredHeight;
        boolean z2;
        int i7;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        ?? r8 = 0;
        if (mode2 == Integer.MIN_VALUE) {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            iMin = 0;
        } else if (mode2 != 1073741824) {
            iMin = 0;
            paddingTop = 0;
        } else {
            iMin = (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop = iMin;
        }
        int iMax3 = Math.max((size - getPaddingLeft()) - getPaddingRight(), 0);
        int childCount = getChildCount();
        if (childCount > 2) {
            Log.e("SlidingPaneLayout", "onMeasure: More than two child views are not supported.");
        }
        this.f47413h = null;
        int i8 = iMax3;
        int i9 = 0;
        boolean z3 = false;
        float f3 = 0.0f;
        while (true) {
            i5 = 8;
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int i10 = size;
            if (childAt.getVisibility() == 8) {
                layoutParams.f47441c = r8;
            } else {
                float f4 = layoutParams.f47439a;
                if (f4 > 0.0f) {
                    f3 += f4;
                    if (((ViewGroup.MarginLayoutParams) layoutParams).width != 0) {
                        iMax2 = Math.max(iMax3 - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin), (int) r8);
                        i6 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                        if (i6 == -2) {
                            if (mode == 0) {
                                i7 = mode;
                            } else {
                                i7 = Integer.MIN_VALUE;
                            }
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, i7);
                        } else if (i6 == -1) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, mode);
                        } else {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                        }
                        childAt.measure(iMakeMeasureSpec2, ViewGroup.getChildMeasureSpec(i4, getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height));
                        int measuredWidth = childAt.getMeasuredWidth();
                        measuredHeight = childAt.getMeasuredHeight();
                        if (measuredHeight > iMin) {
                            if (mode2 == Integer.MIN_VALUE) {
                                iMin = Math.min(measuredHeight, paddingTop);
                            } else if (mode2 == 0) {
                                iMin = measuredHeight;
                            }
                        }
                        i8 -= measuredWidth;
                        if (i9 != 0) {
                            if (i8 < 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            layoutParams.f47440b = z2;
                            z3 |= z2;
                            if (z2) {
                                this.f47413h = childAt;
                            }
                        }
                    }
                } else {
                    iMax2 = Math.max(iMax3 - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin), (int) r8);
                    i6 = ((ViewGroup.MarginLayoutParams) layoutParams).width;
                    if (i6 == -2) {
                        if (mode == 0) {
                            i7 = mode;
                        } else {
                            i7 = Integer.MIN_VALUE;
                        }
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, i7);
                    } else if (i6 == -1) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, mode);
                    } else {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                    }
                    childAt.measure(iMakeMeasureSpec2, ViewGroup.getChildMeasureSpec(i4, getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) layoutParams).height));
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    measuredHeight = childAt.getMeasuredHeight();
                    if (measuredHeight > iMin) {
                        if (mode2 == Integer.MIN_VALUE) {
                            iMin = Math.min(measuredHeight, paddingTop);
                        } else if (mode2 == 0) {
                            iMin = measuredHeight;
                        }
                    }
                    i8 -= measuredWidth2;
                    if (i9 != 0) {
                        if (i8 < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        layoutParams.f47440b = z2;
                        z3 |= z2;
                        if (z2) {
                            this.f47413h = childAt;
                        }
                    }
                }
            }
            i9++;
            size = i10;
            r8 = 0;
        }
        int i11 = size;
        int i12 = i8;
        if (z3 || f3 > 0.0f) {
            int i13 = 0;
            while (i13 < childCount) {
                View childAt2 = getChildAt(i13);
                if (childAt2.getVisibility() != i5) {
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    int measuredWidth3 = (((ViewGroup.MarginLayoutParams) layoutParams2).width != 0 || layoutParams2.f47439a <= 0.0f) ? childAt2.getMeasuredWidth() : 0;
                    if (z3) {
                        iMax = iMax3 - (((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    } else if (layoutParams2.f47439a > 0.0f) {
                        iMax = measuredWidth3 + ((int) ((layoutParams2.f47439a * Math.max(0, i12)) / f3));
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    } else {
                        iMax = measuredWidth3;
                        iMakeMeasureSpec = 0;
                    }
                    int iM40681o = m40681o(childAt2, i4, getPaddingTop() + getPaddingBottom());
                    if (measuredWidth3 != iMax) {
                        childAt2.measure(iMakeMeasureSpec, iM40681o);
                        int measuredHeight2 = childAt2.getMeasuredHeight();
                        if (measuredHeight2 > iMin) {
                            if (mode2 == Integer.MIN_VALUE) {
                                measuredHeight2 = Math.min(measuredHeight2, paddingTop);
                            } else if (mode2 == 0) {
                            }
                            iMin = measuredHeight2;
                        }
                    }
                }
                i13++;
                i5 = 8;
            }
        }
        ArrayList arrayListM40684w = m40684w();
        if (arrayListM40684w != null && !z3) {
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt3 = getChildAt(i14);
                if (childAt3.getVisibility() != 8) {
                    Rect rect = (Rect) arrayListM40684w.get(i14);
                    LayoutParams layoutParams3 = (LayoutParams) childAt3.getLayoutParams();
                    int i15 = ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin;
                    int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(childAt3.getMeasuredHeight(), 1073741824);
                    childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), Integer.MIN_VALUE), iMakeMeasureSpec3);
                    if ((childAt3.getMeasuredWidthAndState() & 16777216) == 1 || (m40680i(childAt3) != 0 && rect.width() < m40680i(childAt3))) {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(iMax3 - i15, 1073741824), iMakeMeasureSpec3);
                        if (i14 != 0) {
                            layoutParams3.f47440b = true;
                            this.f47413h = childAt3;
                            z3 = true;
                        }
                    } else {
                        childAt3.measure(View.MeasureSpec.makeMeasureSpec(rect.width(), 1073741824), iMakeMeasureSpec3);
                    }
                }
            }
        }
        setMeasuredDimension(i11, iMin + getPaddingTop() + getPaddingBottom());
        this.f47412g = z3;
        if (this.f47423r.m28913C() == 0 || z3) {
            return;
        }
        this.f47423r.m28926a();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        if (savedState.f47443d) {
            m40697q();
        } else {
            m40687b();
        }
        this.f47424s = savedState.f47443d;
        setLockMode(savedState.f47444f);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f47443d = m40695n() ? m40694m() : this.f47424s;
        savedState.f47444f = this.f47428w;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (i3 != i5) {
            this.f47425t = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f47412g) {
            return super.onTouchEvent(motionEvent);
        }
        this.f47423r.m28917H(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            this.f47419n = x2;
            this.f47420o = y2;
        } else if (actionMasked == 1 && m40692k(this.f47413h)) {
            float x3 = motionEvent.getX();
            float y3 = motionEvent.getY();
            float f3 = x3 - this.f47419n;
            float f4 = y3 - this.f47420o;
            int iM28912B = this.f47423r.m28912B();
            if ((f3 * f3) + (f4 * f4) < iM28912B * iM28912B && this.f47423r.m28916G(this.f47413h, (int) x3, (int) y3)) {
                m40677c(0);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    void m40696p(int i3) {
        if (this.f47413h == null) {
            this.f47414i = 0.0f;
            return;
        }
        boolean zM40693l = m40693l();
        LayoutParams layoutParams = (LayoutParams) this.f47413h.getLayoutParams();
        int width = this.f47413h.getWidth();
        if (zM40693l) {
            i3 = (getWidth() - i3) - width;
        }
        float paddingRight = (i3 - ((zM40693l ? getPaddingRight() : getPaddingLeft()) + (zM40693l ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin))) / this.f47416k;
        this.f47414i = paddingRight;
        if (this.f47418m != 0) {
            m40683s(paddingRight);
        }
        m40690f(this.f47413h);
    }

    /* JADX INFO: renamed from: q */
    public boolean m40697q() {
        return m40682r(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (view.getParent() instanceof TouchBlocker) {
            super.removeView((View) view.getParent());
        } else {
            super.removeView(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f47412g) {
            return;
        }
        this.f47424s = view == this.f47413h;
    }

    @Deprecated
    public void setCoveredFadeColor(@ColorInt int i3) {
        this.f47409c = i3;
    }

    public final void setLockMode(int i3) {
        this.f47428w = i3;
    }

    @Deprecated
    public void setPanelSlideListener(@Nullable PanelSlideListener panelSlideListener) {
        PanelSlideListener panelSlideListener2 = this.f47422q;
        if (panelSlideListener2 != null) {
            m40698t(panelSlideListener2);
        }
        if (panelSlideListener != null) {
            m40686a(panelSlideListener);
        }
        this.f47422q = panelSlideListener;
    }

    public void setParallaxDistance(@Px int i3) {
        this.f47418m = i3;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(@Nullable Drawable drawable) {
        this.f47410d = drawable;
    }

    public void setShadowDrawableRight(@Nullable Drawable drawable) {
        this.f47411f = drawable;
    }

    @Deprecated
    public void setShadowResource(@DrawableRes int i3) {
        setShadowDrawableLeft(getResources().getDrawable(i3));
    }

    public void setShadowResourceLeft(int i3) {
        setShadowDrawableLeft(ContextCompat.getDrawable(getContext(), i3));
    }

    public void setShadowResourceRight(int i3) {
        setShadowDrawableRight(ContextCompat.getDrawable(getContext(), i3));
    }

    @Deprecated
    public void setSliderFadeColor(@ColorInt int i3) {
        this.f47408b = i3;
    }

    /* JADX INFO: renamed from: t */
    public void m40698t(PanelSlideListener panelSlideListener) {
        this.f47421p.remove(panelSlideListener);
    }

    /* JADX INFO: renamed from: u */
    void m40699u() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    boolean m40700v(float f3, int i3) {
        int paddingLeft;
        if (!this.f47412g) {
            return false;
        }
        boolean zM40693l = m40693l();
        LayoutParams layoutParams = (LayoutParams) this.f47413h.getLayoutParams();
        if (zM40693l) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + (f3 * this.f47416k)) + this.f47413h.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + (f3 * this.f47416k));
        }
        ViewDragHelper viewDragHelper = this.f47423r;
        View view = this.f47413h;
        if (!viewDragHelper.m28924S(view, paddingLeft, view.getTop())) {
            return false;
        }
        m40699u();
        ViewCompat.m27938m0(this);
        return true;
    }

    /* JADX INFO: renamed from: x */
    void m40701x(View view) {
        int left;
        int right;
        int top;
        int bottom;
        View childAt;
        View view2 = view;
        boolean zM40693l = m40693l();
        int width = zM40693l ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = zM40693l ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !m40685y(view)) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = view.getLeft();
            right = view.getRight();
            top = view.getTop();
            bottom = view.getBottom();
        }
        int childCount = getChildCount();
        int i3 = 0;
        while (i3 < childCount && (childAt = getChildAt(i3)) != view2) {
            if (childAt.getVisibility() != 8) {
                childAt.setVisibility((Math.max(zM40693l ? paddingLeft : width, childAt.getLeft()) < left || Math.max(paddingTop, childAt.getTop()) < top || Math.min(zM40693l ? width : paddingLeft, childAt.getRight()) > right || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4);
            }
            i3++;
            view2 = view;
            zM40693l = zM40693l;
        }
    }
}
