package com.kursx.smartbook.shared.view;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes6.dex */
public class SwipeBackLayout extends ViewGroup {

    /* JADX INFO: renamed from: b */
    private DragDirectMode f118350b;

    /* JADX INFO: renamed from: c */
    private DragEdge f118351c;

    /* JADX INFO: renamed from: d */
    private ViewDragHelper f118352d;

    /* JADX INFO: renamed from: f */
    private View f118353f;

    /* JADX INFO: renamed from: g */
    private View f118354g;

    /* JADX INFO: renamed from: h */
    private int f118355h;

    /* JADX INFO: renamed from: i */
    private int f118356i;

    /* JADX INFO: renamed from: j */
    private int f118357j;

    /* JADX INFO: renamed from: k */
    private int f118358k;

    /* JADX INFO: renamed from: l */
    private boolean f118359l;

    /* JADX INFO: renamed from: m */
    private float f118360m;

    /* JADX INFO: renamed from: n */
    private boolean f118361n;

    /* JADX INFO: renamed from: o */
    private SwipeBackListener f118362o;

    /* JADX INFO: renamed from: p */
    float f118363p;

    /* JADX INFO: renamed from: q */
    float f118364q;

    /* JADX INFO: renamed from: r */
    float f118365r;

    /* JADX INFO: renamed from: s */
    float f118366s;

    /* JADX INFO: renamed from: t */
    float f118367t;

    /* JADX INFO: renamed from: u */
    float f118368u;

    /* JADX INFO: renamed from: com.kursx.smartbook.shared.view.SwipeBackLayout$2 */
    static /* synthetic */ class C156842 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f118370a;

        static {
            int[] iArr = new int[DragEdge.values().length];
            f118370a = iArr;
            try {
                iArr[DragEdge.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f118370a[DragEdge.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f118370a[DragEdge.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f118370a[DragEdge.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public enum DragDirectMode {
        EDGE,
        VERTICAL,
        HORIZONTAL
    }

    /* JADX INFO: loaded from: classes.dex */
    public enum DragEdge {
        LEFT,
        TOP,
        RIGHT,
        BOTTOM
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnFinishListener {
        /* JADX INFO: renamed from: a */
        void mo108986a();
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface SwipeBackListener {
        /* JADX INFO: renamed from: a */
        void mo108806a(float f3, float f4);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class ViewDragHelperCallBack extends ViewDragHelper.Callback {

        /* JADX INFO: renamed from: a */
        private OnFinishListener f118380a;

        public ViewDragHelperCallBack() {
            this.f118380a = new OnFinishListener() { // from class: com.kursx.smartbook.shared.view.SwipeBackLayout.ViewDragHelperCallBack.1
                @Override // com.kursx.smartbook.shared.view.SwipeBackLayout.OnFinishListener
                /* JADX INFO: renamed from: a */
                public void mo108986a() {
                    SwipeBackLayout.this.m108955D();
                }
            };
        }

        public ViewDragHelperCallBack(OnFinishListener onFinishListener) {
            new OnFinishListener() { // from class: com.kursx.smartbook.shared.view.SwipeBackLayout.ViewDragHelperCallBack.1
                @Override // com.kursx.smartbook.shared.view.SwipeBackLayout.OnFinishListener
                /* JADX INFO: renamed from: a */
                public void mo108986a() {
                    SwipeBackLayout.this.m108955D();
                }
            };
            this.f118380a = onFinishListener;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: a */
        public int mo28936a(View view, int i3, int i4) {
            if (SwipeBackLayout.this.f118350b == DragDirectMode.HORIZONTAL) {
                if (!SwipeBackLayout.this.m108981y() && i3 > 0) {
                    SwipeBackLayout.this.f118351c = DragEdge.LEFT;
                } else if (!SwipeBackLayout.this.m108980x() && i3 < 0) {
                    SwipeBackLayout.this.f118351c = DragEdge.RIGHT;
                }
            }
            if (SwipeBackLayout.this.f118351c == DragEdge.LEFT && !SwipeBackLayout.this.m108981y() && i3 > 0) {
                int paddingLeft = SwipeBackLayout.this.getPaddingLeft();
                return Math.min(Math.max(i3, paddingLeft), SwipeBackLayout.this.f118356i);
            }
            if (SwipeBackLayout.this.f118351c != DragEdge.RIGHT || SwipeBackLayout.this.m108980x() || i3 >= 0) {
                return 0;
            }
            int i5 = -SwipeBackLayout.this.f118356i;
            return Math.min(Math.max(i3, i5), SwipeBackLayout.this.getPaddingLeft());
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: b */
        public int mo28937b(View view, int i3, int i4) {
            if (SwipeBackLayout.this.f118350b == DragDirectMode.VERTICAL) {
                if (!SwipeBackLayout.this.m108983z() && i3 > 0) {
                    SwipeBackLayout.this.f118351c = DragEdge.TOP;
                } else if (!SwipeBackLayout.this.m108982w() && i3 < 0) {
                    SwipeBackLayout.this.f118351c = DragEdge.BOTTOM;
                }
            }
            if (SwipeBackLayout.this.f118351c == DragEdge.TOP && !SwipeBackLayout.this.m108983z() && i3 > 0) {
                int paddingTop = SwipeBackLayout.this.getPaddingTop();
                return Math.min(Math.max(i3, paddingTop), SwipeBackLayout.this.f118355h);
            }
            if (SwipeBackLayout.this.f118351c != DragEdge.BOTTOM || SwipeBackLayout.this.m108982w() || i3 >= 0) {
                return 0;
            }
            int i5 = -SwipeBackLayout.this.f118355h;
            return Math.min(Math.max(i3, i5), SwipeBackLayout.this.getPaddingTop());
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: d */
        public int mo28939d(View view) {
            return SwipeBackLayout.this.f118356i;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: e */
        public int mo28940e(View view) {
            return SwipeBackLayout.this.f118355h;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: j */
        public void mo28945j(int i3) {
            if (i3 == SwipeBackLayout.this.f118357j) {
                return;
            }
            if ((SwipeBackLayout.this.f118357j == 1 || SwipeBackLayout.this.f118357j == 2) && i3 == 0 && SwipeBackLayout.this.f118358k == SwipeBackLayout.this.getDragRange()) {
                this.f118380a.mo108986a();
            }
            SwipeBackLayout.this.f118357j = i3;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: k */
        public void mo28946k(View view, int i3, int i4, int i5, int i6) {
            int i7 = C156842.f118370a[SwipeBackLayout.this.f118351c.ordinal()];
            if (i7 == 1 || i7 == 2) {
                SwipeBackLayout.this.f118358k = Math.abs(i4);
            } else if (i7 == 3 || i7 == 4) {
                SwipeBackLayout.this.f118358k = Math.abs(i3);
            }
            float f3 = SwipeBackLayout.this.f118358k / SwipeBackLayout.this.f118360m;
            if (f3 >= 1.0f) {
                f3 = 1.0f;
            }
            float dragRange = SwipeBackLayout.this.f118358k / SwipeBackLayout.this.getDragRange();
            float f4 = dragRange < 1.0f ? dragRange : 1.0f;
            if (SwipeBackLayout.this.f118362o != null) {
                SwipeBackLayout.this.f118362o.mo108806a(f3, f4);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: l */
        public void mo28947l(View view, float f3, float f4) {
            boolean z2;
            if (SwipeBackLayout.this.f118358k == 0 || SwipeBackLayout.this.f118358k == SwipeBackLayout.this.getDragRange()) {
                return;
            }
            if (SwipeBackLayout.this.f118361n && SwipeBackLayout.this.m108979v(f3, f4)) {
                z2 = !SwipeBackLayout.this.m108983z();
            } else if (SwipeBackLayout.this.f118358k >= SwipeBackLayout.this.f118360m) {
                z2 = true;
            } else {
                int unused = SwipeBackLayout.this.f118358k;
                float unused2 = SwipeBackLayout.this.f118360m;
                z2 = false;
            }
            int i3 = C156842.f118370a[SwipeBackLayout.this.f118351c.ordinal()];
            if (i3 == 1) {
                SwipeBackLayout.this.m108957F(z2 ? SwipeBackLayout.this.f118355h : 0);
                return;
            }
            if (i3 == 2) {
                SwipeBackLayout.this.m108957F(z2 ? -SwipeBackLayout.this.f118355h : 0);
            } else if (i3 == 3) {
                SwipeBackLayout.this.m108956E(z2 ? SwipeBackLayout.this.f118356i : 0);
            } else {
                if (i3 != 4) {
                    return;
                }
                SwipeBackLayout.this.m108956E(z2 ? -SwipeBackLayout.this.f118356i : 0);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: m */
        public boolean mo28948m(View view, int i3) {
            return view == SwipeBackLayout.this.f118353f && SwipeBackLayout.this.f118359l;
        }
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f118350b = DragDirectMode.EDGE;
        this.f118351c = DragEdge.TOP;
        this.f118355h = 0;
        this.f118356i = 0;
        this.f118357j = 0;
        this.f118359l = true;
        this.f118360m = 0.0f;
        this.f118361n = true;
        this.f118363p = 0.0f;
        this.f118364q = 0.0f;
        this.f118365r = 0.0f;
        this.f118366s = 0.0f;
        this.f118367t = 0.0f;
        this.f118368u = 0.0f;
        this.f118352d = ViewDragHelper.m28903o(this, 1.0f, new ViewDragHelperCallBack());
        m108952A();
    }

    /* JADX INFO: renamed from: A */
    private void m108952A() {
        setOnTouchListener(new View.OnTouchListener() { // from class: com.kursx.smartbook.shared.view.SwipeBackLayout.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 0) {
                    SwipeBackLayout.this.f118363p = motionEvent.getRawY();
                    SwipeBackLayout.this.f118366s = motionEvent.getRawX();
                } else if (motionEvent.getAction() == 2) {
                    SwipeBackLayout.this.f118364q = motionEvent.getRawY();
                    SwipeBackLayout.this.f118366s = motionEvent.getRawX();
                    SwipeBackLayout swipeBackLayout = SwipeBackLayout.this;
                    swipeBackLayout.f118365r = Math.abs(swipeBackLayout.f118364q - swipeBackLayout.f118363p);
                    SwipeBackLayout swipeBackLayout2 = SwipeBackLayout.this;
                    swipeBackLayout2.f118363p = swipeBackLayout2.f118364q;
                    swipeBackLayout2.f118368u = Math.abs(swipeBackLayout2.f118367t - swipeBackLayout2.f118366s);
                    SwipeBackLayout swipeBackLayout3 = SwipeBackLayout.this;
                    swipeBackLayout3.f118366s = swipeBackLayout3.f118367t;
                    int i3 = C156842.f118370a[swipeBackLayout3.f118351c.ordinal()];
                    if (i3 == 1 || i3 == 2) {
                        SwipeBackLayout swipeBackLayout4 = SwipeBackLayout.this;
                        swipeBackLayout4.setEnablePullToBack(swipeBackLayout4.f118365r > swipeBackLayout4.f118368u);
                    } else if (i3 == 3 || i3 == 4) {
                    }
                    SwipeBackLayout swipeBackLayout5 = SwipeBackLayout.this;
                    swipeBackLayout5.setEnablePullToBack(swipeBackLayout5.f118365r < swipeBackLayout5.f118368u);
                }
                return false;
            }
        });
    }

    /* JADX INFO: renamed from: B */
    private void m108953B() {
        if (this.f118353f == null) {
            if (getChildCount() > 1) {
                throw new IllegalStateException("SwipeBackLayout must contains only one direct child");
            }
            View childAt = getChildAt(0);
            this.f118353f = childAt;
            if (this.f118354g != null || childAt == null) {
                return;
            }
            if (childAt instanceof ViewGroup) {
                m108954C((ViewGroup) childAt);
            } else {
                this.f118354g = childAt;
            }
        }
    }

    /* JADX INFO: renamed from: C */
    private void m108954C(ViewGroup viewGroup) {
        this.f118354g = viewGroup;
        if (viewGroup.getChildCount() > 0) {
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if ((childAt instanceof AbsListView) || (childAt instanceof ScrollView) || (childAt instanceof ViewPager) || (childAt instanceof WebView)) {
                    this.f118354g = childAt;
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m108955D() {
        if (getContext() instanceof Activity) {
            Activity activity = (Activity) getContext();
            activity.finish();
            activity.overridePendingTransition(0, R.anim.fade_out);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public void m108956E(int i3) {
        if (this.f118352d.m28922Q(i3, 0)) {
            ViewCompat.m27938m0(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m108957F(int i3) {
        if (this.f118352d.m28922Q(0, i3)) {
            ViewCompat.m27938m0(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDragRange() {
        int i3 = C156842.f118370a[this.f118351c.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return this.f118355h;
        }
        return (i3 == 3 || i3 == 4) ? this.f118356i : this.f118355h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public boolean m108979v(float f3, float f4) {
        int i3 = C156842.f118370a[this.f118351c.ordinal()];
        if (i3 == 1 || i3 == 2) {
            if (Math.abs(f4) <= Math.abs(f3) || Math.abs(f4) <= 2000.0d) {
                return false;
            }
            if (this.f118351c == DragEdge.TOP) {
                if (m108983z()) {
                    return false;
                }
            } else if (m108982w()) {
                return false;
            }
            return true;
        }
        if ((i3 != 3 && i3 != 4) || Math.abs(f3) <= Math.abs(f4) || Math.abs(f3) <= 2000.0d) {
            return false;
        }
        if (this.f118351c == DragEdge.LEFT) {
            if (m108980x()) {
                return false;
            }
        } else if (m108981y()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public boolean m108980x() {
        return this.f118354g.canScrollHorizontally(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public boolean m108981y() {
        return this.f118354g.canScrollHorizontally(-1);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f118352d.m28931n(true)) {
            ViewCompat.m27938m0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zM28923R;
        m108953B();
        if (isEnabled()) {
            zM28923R = this.f118352d.m28923R(motionEvent);
        } else {
            this.f118352d.m28927b();
            zM28923R = false;
        }
        return !zM28923R ? super.onInterceptTouchEvent(motionEvent) : zM28923R;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        View childAt = getChildAt(0);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (measuredHeight - getPaddingTop()) - getPaddingBottom();
        int paddingLeft2 = getPaddingLeft();
        int paddingTop2 = getPaddingTop();
        try {
            childAt.layout(paddingLeft2, paddingTop2, paddingLeft + paddingLeft2, paddingTop + paddingTop2);
        } catch (IndexOutOfBoundsException e3) {
            e3.printStackTrace();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (getChildCount() > 1) {
            throw new IllegalStateException("SwipeBackLayout must contains only one direct child.");
        }
        if (getChildCount() > 0) {
            getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        this.f118355h = i4;
        this.f118356i = i3;
        int i7 = C156842.f118370a[this.f118351c.ordinal()];
        if (i7 == 1 || i7 == 2) {
            float f3 = this.f118360m;
            if (f3 <= 0.0f) {
                f3 = this.f118355h * 0.5f;
            }
            this.f118360m = f3;
            return;
        }
        if (i7 == 3 || i7 == 4) {
            float f4 = this.f118360m;
            if (f4 <= 0.0f) {
                f4 = this.f118356i * 0.5f;
            }
            this.f118360m = f4;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f118352d.m28917H(motionEvent);
        return true;
    }

    public void setDragDirectMode(DragDirectMode dragDirectMode) {
        this.f118350b = dragDirectMode;
        if (dragDirectMode == DragDirectMode.VERTICAL) {
            this.f118351c = DragEdge.TOP;
        } else if (dragDirectMode == DragDirectMode.HORIZONTAL) {
            this.f118351c = DragEdge.LEFT;
        }
    }

    public void setDragEdge(DragEdge dragEdge) {
        this.f118351c = dragEdge;
    }

    public void setEnableFlingBack(boolean z2) {
        this.f118361n = z2;
    }

    public void setEnablePullToBack(boolean z2) {
        this.f118359l = z2;
        Log.i("SwipeBackLayout", "enablePullToBack:" + this.f118359l);
    }

    public void setFinishAnchor(float f3) {
        this.f118360m = f3;
    }

    public void setOnFinishListener(OnFinishListener onFinishListener) {
        this.f118352d = ViewDragHelper.m28903o(this, 1.0f, new ViewDragHelperCallBack(onFinishListener));
    }

    @Deprecated
    public void setOnPullToBackListener(SwipeBackListener swipeBackListener) {
        this.f118362o = swipeBackListener;
    }

    public void setOnSwipeBackListener(SwipeBackListener swipeBackListener) {
        this.f118362o = swipeBackListener;
    }

    public void setScrollChild(View view) {
        this.f118354g = view;
    }

    /* JADX INFO: renamed from: w */
    public boolean m108982w() {
        return ViewCompat.m27923f(this.f118354g, 1);
    }

    /* JADX INFO: renamed from: z */
    public boolean m108983z() {
        return ViewCompat.m27923f(this.f118354g, -1);
    }
}
