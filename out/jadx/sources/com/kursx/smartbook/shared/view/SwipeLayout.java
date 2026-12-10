package com.kursx.smartbook.shared.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class SwipeLayout extends FrameLayout {

    /* JADX INFO: renamed from: A */
    private static final DragEdge f118383A = DragEdge.Right;

    /* JADX INFO: renamed from: b */
    View.OnClickListener f118384b;

    /* JADX INFO: renamed from: c */
    View.OnLongClickListener f118385c;

    /* JADX INFO: renamed from: d */
    private final int f118386d;

    /* JADX INFO: renamed from: f */
    private DragEdge f118387f;

    /* JADX INFO: renamed from: g */
    private final ViewDragHelper f118388g;

    /* JADX INFO: renamed from: h */
    private int f118389h;

    /* JADX INFO: renamed from: i */
    private final LinkedHashMap f118390i;

    /* JADX INFO: renamed from: j */
    private final ShowMode f118391j;

    /* JADX INFO: renamed from: k */
    private final float[] f118392k;

    /* JADX INFO: renamed from: l */
    private final List f118393l;

    /* JADX INFO: renamed from: m */
    private final List f118394m;

    /* JADX INFO: renamed from: n */
    private final Map f118395n;

    /* JADX INFO: renamed from: o */
    private final Map f118396o;

    /* JADX INFO: renamed from: p */
    private DoubleClickListener f118397p;

    /* JADX INFO: renamed from: q */
    private boolean f118398q;

    /* JADX INFO: renamed from: r */
    private final boolean[] f118399r;

    /* JADX INFO: renamed from: s */
    private boolean f118400s;

    /* JADX INFO: renamed from: t */
    private int f118401t;

    /* JADX INFO: renamed from: u */
    private List f118402u;

    /* JADX INFO: renamed from: v */
    private boolean f118403v;

    /* JADX INFO: renamed from: w */
    private float f118404w;

    /* JADX INFO: renamed from: x */
    private float f118405x;

    /* JADX INFO: renamed from: y */
    private Rect f118406y;

    /* JADX INFO: renamed from: z */
    private final GestureDetector f118407z;

    /* JADX INFO: renamed from: com.kursx.smartbook.shared.view.SwipeLayout$4 */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class C156894 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f118412a;

        static {
            int[] iArr = new int[DragEdge.values().length];
            f118412a = iArr;
            try {
                iArr[DragEdge.Top.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f118412a[DragEdge.Bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f118412a[DragEdge.Left.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f118412a[DragEdge.Right.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface DoubleClickListener {
        /* JADX INFO: renamed from: a */
        void m109028a(SwipeLayout swipeLayout, boolean z2);
    }

    /* JADX INFO: loaded from: classes13.dex */
    public enum DragEdge {
        Left,
        Top,
        Right,
        Bottom
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface OnLayout {
        /* JADX INFO: renamed from: a */
        void m109030a(SwipeLayout swipeLayout);
    }

    /* JADX INFO: loaded from: classes.dex */
    public interface OnRevealListener {
        /* JADX INFO: renamed from: a */
        void m109031a(View view, DragEdge dragEdge, float f3, int i3);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public enum ShowMode {
        LayDown,
        PullOut
    }

    /* JADX INFO: loaded from: classes8.dex */
    public enum Status {
        Middle,
        Open,
        Close
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface SwipeDenier {
        /* JADX INFO: renamed from: a */
        boolean m109034a(MotionEvent motionEvent);
    }

    /* JADX INFO: loaded from: classes.dex */
    class SwipeDetector extends GestureDetector.SimpleOnGestureListener {
        SwipeDetector() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (SwipeLayout.this.f118397p != null) {
                View currentBottomView = SwipeLayout.this.getCurrentBottomView();
                View surfaceView = SwipeLayout.this.getSurfaceView();
                if (currentBottomView == null || motionEvent.getX() <= currentBottomView.getLeft() || motionEvent.getX() >= currentBottomView.getRight() || motionEvent.getY() <= currentBottomView.getTop() || motionEvent.getY() >= currentBottomView.getBottom()) {
                    currentBottomView = surfaceView;
                }
                SwipeLayout.this.f118397p.m109028a(SwipeLayout.this, currentBottomView == surfaceView);
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (SwipeLayout.this.f118400s && SwipeLayout.this.m108987C(motionEvent)) {
                SwipeLayout.this.m109019m();
            }
            return super.onSingleTapUp(motionEvent);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface SwipeListener {
        /* JADX INFO: renamed from: a */
        void m109035a(SwipeLayout swipeLayout);

        /* JADX INFO: renamed from: b */
        void m109036b(SwipeLayout swipeLayout, int i3, int i4);

        /* JADX INFO: renamed from: c */
        void m109037c(SwipeLayout swipeLayout, float f3, float f4);

        /* JADX INFO: renamed from: d */
        void m109038d(SwipeLayout swipeLayout);

        /* JADX INFO: renamed from: e */
        void m109039e(SwipeLayout swipeLayout);

        /* JADX INFO: renamed from: f */
        void m109040f(SwipeLayout swipeLayout);
    }

    public SwipeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f118387f = f118383A;
        this.f118389h = 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f118390i = linkedHashMap;
        float[] fArr = new float[4];
        this.f118392k = fArr;
        this.f118393l = new ArrayList();
        this.f118394m = new ArrayList();
        this.f118395n = new HashMap();
        this.f118396o = new HashMap();
        this.f118398q = true;
        this.f118399r = new boolean[]{true, true, true, true};
        this.f118400s = false;
        this.f118401t = 0;
        this.f118404w = -1.0f;
        this.f118405x = -1.0f;
        this.f118407z = new GestureDetector(getContext(), new SwipeDetector());
        this.f118388g = ViewDragHelper.m28904p(this, new ViewDragHelper.Callback() { // from class: com.kursx.smartbook.shared.view.SwipeLayout.1

            /* JADX INFO: renamed from: a */
            boolean f118408a = true;

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: a */
            public int mo28936a(View view, int i4, int i5) {
                if (view == SwipeLayout.this.getSurfaceView()) {
                    int i6 = C156894.f118412a[SwipeLayout.this.f118387f.ordinal()];
                    if (i6 == 1 || i6 == 2) {
                        return SwipeLayout.this.getPaddingLeft();
                    }
                    if (i6 != 3) {
                        if (i6 == 4) {
                            if (i4 > SwipeLayout.this.getPaddingLeft()) {
                                return SwipeLayout.this.getPaddingLeft();
                            }
                            if (i4 < SwipeLayout.this.getPaddingLeft() - SwipeLayout.this.f118389h) {
                                return SwipeLayout.this.getPaddingLeft() - SwipeLayout.this.f118389h;
                            }
                        }
                    } else {
                        if (i4 < SwipeLayout.this.getPaddingLeft()) {
                            return SwipeLayout.this.getPaddingLeft();
                        }
                        if (i4 > SwipeLayout.this.getPaddingLeft() + SwipeLayout.this.f118389h) {
                            return SwipeLayout.this.getPaddingLeft() + SwipeLayout.this.f118389h;
                        }
                    }
                } else if (SwipeLayout.this.getCurrentBottomView() == view) {
                    int i7 = C156894.f118412a[SwipeLayout.this.f118387f.ordinal()];
                    if (i7 == 1 || i7 == 2) {
                        return SwipeLayout.this.getPaddingLeft();
                    }
                    if (i7 != 3) {
                        if (i7 == 4 && SwipeLayout.this.f118391j == ShowMode.PullOut && i4 < SwipeLayout.this.getMeasuredWidth() - SwipeLayout.this.f118389h) {
                            return SwipeLayout.this.getMeasuredWidth() - SwipeLayout.this.f118389h;
                        }
                    } else if (SwipeLayout.this.f118391j == ShowMode.PullOut && i4 > SwipeLayout.this.getPaddingLeft()) {
                        return SwipeLayout.this.getPaddingLeft();
                    }
                }
                return i4;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: b */
            public int mo28937b(View view, int i4, int i5) {
                if (view == SwipeLayout.this.getSurfaceView()) {
                    int i6 = C156894.f118412a[SwipeLayout.this.f118387f.ordinal()];
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 == 3 || i6 == 4) {
                                return SwipeLayout.this.getPaddingTop();
                            }
                        } else {
                            if (i4 < SwipeLayout.this.getPaddingTop() - SwipeLayout.this.f118389h) {
                                return SwipeLayout.this.getPaddingTop() - SwipeLayout.this.f118389h;
                            }
                            if (i4 > SwipeLayout.this.getPaddingTop()) {
                                return SwipeLayout.this.getPaddingTop();
                            }
                        }
                    } else {
                        if (i4 < SwipeLayout.this.getPaddingTop()) {
                            return SwipeLayout.this.getPaddingTop();
                        }
                        if (i4 > SwipeLayout.this.getPaddingTop() + SwipeLayout.this.f118389h) {
                            return SwipeLayout.this.getPaddingTop() + SwipeLayout.this.f118389h;
                        }
                    }
                } else {
                    View surfaceView = SwipeLayout.this.getSurfaceView();
                    int top = surfaceView == null ? 0 : surfaceView.getTop();
                    int i7 = C156894.f118412a[SwipeLayout.this.f118387f.ordinal()];
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 == 3 || i7 == 4) {
                                return SwipeLayout.this.getPaddingTop();
                            }
                        } else if (SwipeLayout.this.f118391j != ShowMode.PullOut) {
                            int i8 = top + i5;
                            if (i8 >= SwipeLayout.this.getPaddingTop()) {
                                return SwipeLayout.this.getPaddingTop();
                            }
                            if (i8 <= SwipeLayout.this.getPaddingTop() - SwipeLayout.this.f118389h) {
                                return SwipeLayout.this.getPaddingTop() - SwipeLayout.this.f118389h;
                            }
                        } else if (i4 < SwipeLayout.this.getMeasuredHeight() - SwipeLayout.this.f118389h) {
                            return SwipeLayout.this.getMeasuredHeight() - SwipeLayout.this.f118389h;
                        }
                    } else if (SwipeLayout.this.f118391j != ShowMode.PullOut) {
                        int i9 = top + i5;
                        if (i9 < SwipeLayout.this.getPaddingTop()) {
                            return SwipeLayout.this.getPaddingTop();
                        }
                        if (i9 > SwipeLayout.this.getPaddingTop() + SwipeLayout.this.f118389h) {
                            return SwipeLayout.this.getPaddingTop() + SwipeLayout.this.f118389h;
                        }
                    } else if (i4 > SwipeLayout.this.getPaddingTop()) {
                        return SwipeLayout.this.getPaddingTop();
                    }
                }
                return i4;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: d */
            public int mo28939d(View view) {
                return SwipeLayout.this.f118389h;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: e */
            public int mo28940e(View view) {
                return SwipeLayout.this.f118389h;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: k */
            public void mo28946k(View view, int i4, int i5, int i6, int i7) {
                View surfaceView = SwipeLayout.this.getSurfaceView();
                if (surfaceView == null) {
                    return;
                }
                View currentBottomView = SwipeLayout.this.getCurrentBottomView();
                int left = surfaceView.getLeft();
                int right = surfaceView.getRight();
                int top = surfaceView.getTop();
                int bottom = surfaceView.getBottom();
                if (view == surfaceView) {
                    if (SwipeLayout.this.f118391j == ShowMode.PullOut && currentBottomView != null) {
                        if (SwipeLayout.this.f118387f == DragEdge.Left || SwipeLayout.this.f118387f == DragEdge.Right) {
                            currentBottomView.offsetLeftAndRight(i6);
                        } else {
                            currentBottomView.offsetTopAndBottom(i7);
                        }
                    }
                } else if (SwipeLayout.this.getBottomViews().contains(view)) {
                    if (SwipeLayout.this.f118391j == ShowMode.PullOut) {
                        surfaceView.offsetLeftAndRight(i6);
                        surfaceView.offsetTopAndBottom(i7);
                    } else {
                        SwipeLayout swipeLayout = SwipeLayout.this;
                        Rect rectM109003o = swipeLayout.m109003o(swipeLayout.f118387f);
                        if (currentBottomView != null) {
                            currentBottomView.layout(rectM109003o.left, rectM109003o.top, rectM109003o.right, rectM109003o.bottom);
                        }
                        int left2 = surfaceView.getLeft() + i6;
                        int top2 = surfaceView.getTop() + i7;
                        if (SwipeLayout.this.f118387f == DragEdge.Left && left2 < SwipeLayout.this.getPaddingLeft()) {
                            left2 = SwipeLayout.this.getPaddingLeft();
                        } else if (SwipeLayout.this.f118387f == DragEdge.Right && left2 > SwipeLayout.this.getPaddingLeft()) {
                            left2 = SwipeLayout.this.getPaddingLeft();
                        } else if (SwipeLayout.this.f118387f == DragEdge.Top && top2 < SwipeLayout.this.getPaddingTop()) {
                            top2 = SwipeLayout.this.getPaddingTop();
                        } else if (SwipeLayout.this.f118387f == DragEdge.Bottom && top2 > SwipeLayout.this.getPaddingTop()) {
                            top2 = SwipeLayout.this.getPaddingTop();
                        }
                        surfaceView.layout(left2, top2, SwipeLayout.this.getMeasuredWidth() + left2, SwipeLayout.this.getMeasuredHeight() + top2);
                    }
                }
                SwipeLayout.this.m109021r(left, top, right, bottom);
                SwipeLayout.this.m109022s(left, top, i6, i7);
                SwipeLayout.this.invalidate();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: l */
            public void mo28947l(View view, float f3, float f4) {
                super.mo28947l(view, f3, f4);
                Iterator it = SwipeLayout.this.f118393l.iterator();
                while (it.hasNext()) {
                    ((SwipeListener) it.next()).m109037c(SwipeLayout.this, f3, f4);
                }
                SwipeLayout.this.m109017M(f3, f4, this.f118408a);
                SwipeLayout.this.invalidate();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: m */
            public boolean mo28948m(View view, int i4) {
                boolean z2 = view == SwipeLayout.this.getSurfaceView() || SwipeLayout.this.getBottomViews().contains(view);
                if (z2) {
                    this.f118408a = SwipeLayout.this.getOpenStatus() == Status.Close;
                }
                return z2;
            }
        });
        this.f118386d = ViewConfiguration.get(context).getScaledTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f117931a);
        int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.f117934d, 2);
        DragEdge dragEdge = DragEdge.Left;
        fArr[dragEdge.ordinal()] = typedArrayObtainStyledAttributes.getDimension(R.styleable.f117935e, 0.0f);
        DragEdge dragEdge2 = DragEdge.Right;
        fArr[dragEdge2.ordinal()] = typedArrayObtainStyledAttributes.getDimension(R.styleable.f117936f, 0.0f);
        DragEdge dragEdge3 = DragEdge.Top;
        fArr[dragEdge3.ordinal()] = typedArrayObtainStyledAttributes.getDimension(R.styleable.f117938h, 0.0f);
        DragEdge dragEdge4 = DragEdge.Bottom;
        fArr[dragEdge4.ordinal()] = typedArrayObtainStyledAttributes.getDimension(R.styleable.f117932b, 0.0f);
        setClickToClose(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f117933c, this.f118400s));
        if ((i4 & 1) == 1) {
            linkedHashMap.put(dragEdge, null);
        }
        if ((i4 & 4) == 4) {
            linkedHashMap.put(dragEdge3, null);
        }
        if ((i4 & 2) == 2) {
            linkedHashMap.put(dragEdge2, null);
        }
        if ((i4 & 8) == 8) {
            linkedHashMap.put(dragEdge4, null);
        }
        this.f118391j = ShowMode.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.f117937g, ShowMode.PullOut.ordinal())];
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public boolean m108987C(MotionEvent motionEvent) {
        View surfaceView = getSurfaceView();
        if (surfaceView == null) {
            return false;
        }
        if (this.f118406y == null) {
            this.f118406y = new Rect();
        }
        surfaceView.getHitRect(this.f118406y);
        return this.f118406y.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public void m108988K() {
        AdapterView adapterView;
        int positionForView;
        if (getOpenStatus() != Status.Close) {
            return;
        }
        ViewParent parent = getParent();
        if (!(parent instanceof AdapterView) || (positionForView = (adapterView = (AdapterView) parent).getPositionForView(this)) == -1) {
            return;
        }
        adapterView.performItemClick(adapterView.getChildAt(positionForView - adapterView.getFirstVisiblePosition()), positionForView, adapterView.getAdapter().getItemId(positionForView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public boolean m108989L() {
        AdapterView<?> adapterView;
        int positionForView;
        if (getOpenStatus() != Status.Close) {
            return false;
        }
        ViewParent parent = getParent();
        if (!(parent instanceof AdapterView) || (positionForView = (adapterView = (AdapterView) parent).getPositionForView(this)) == -1) {
            return false;
        }
        long itemIdAtPosition = adapterView.getItemIdAtPosition(positionForView);
        try {
            Method declaredMethod = AbsListView.class.getDeclaredMethod("performLongPress", View.class, Integer.TYPE, Long.TYPE);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(adapterView, this, Integer.valueOf(positionForView), Long.valueOf(itemIdAtPosition))).booleanValue();
        } catch (Exception unused) {
            boolean zOnItemLongClick = adapterView.getOnItemLongClickListener() != null ? adapterView.getOnItemLongClickListener().onItemLongClick(adapterView, this, positionForView, itemIdAtPosition) : false;
            if (!zOnItemLongClick) {
                return zOnItemLongClick;
            }
            adapterView.performHapticFeedback(0);
            return zOnItemLongClick;
        }
    }

    /* JADX INFO: renamed from: N */
    private void m108990N() {
        Status openStatus = getOpenStatus();
        List<View> bottomViews = getBottomViews();
        if (openStatus != Status.Close) {
            View currentBottomView = getCurrentBottomView();
            if (currentBottomView == null || currentBottomView.getVisibility() == 0) {
                return;
            }
            currentBottomView.setVisibility(0);
            return;
        }
        for (View view : bottomViews) {
            if (view != null && view.getVisibility() != 4) {
                view.setVisibility(4);
            }
        }
    }

    /* JADX INFO: renamed from: O */
    private void m108991O() {
        View currentBottomView = getCurrentBottomView();
        if (currentBottomView != null) {
            DragEdge dragEdge = this.f118387f;
            if (dragEdge == DragEdge.Left || dragEdge == DragEdge.Right) {
                this.f118389h = currentBottomView.getMeasuredWidth() - m109006u(getCurrentOffset());
            } else {
                this.f118389h = currentBottomView.getMeasuredHeight() - m109006u(getCurrentOffset());
            }
        }
        ShowMode showMode = this.f118391j;
        if (showMode == ShowMode.PullOut) {
            m109013G();
        } else if (showMode == ShowMode.LayDown) {
            m109012F();
        }
    }

    private AdapterView getAdapterView() {
        ViewParent parent = getParent();
        if (parent instanceof AdapterView) {
            return (AdapterView) parent;
        }
        return null;
    }

    private float getCurrentOffset() {
        DragEdge dragEdge = this.f118387f;
        if (dragEdge == null) {
            return 0.0f;
        }
        return this.f118392k[dragEdge.ordinal()];
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00a7  */
    /* JADX INFO: renamed from: l */
    private void m109002l(MotionEvent motionEvent) {
        boolean z2;
        DragEdge dragEdge;
        if (this.f118403v) {
            return;
        }
        Status openStatus = getOpenStatus();
        Status status = Status.Middle;
        if (openStatus == status) {
            this.f118403v = true;
            return;
        }
        Status openStatus2 = getOpenStatus();
        float rawX = motionEvent.getRawX() - this.f118404w;
        float rawY = motionEvent.getRawY() - this.f118405x;
        float degrees = (float) Math.toDegrees(Math.atan(Math.abs(rawY / rawX)));
        Status openStatus3 = getOpenStatus();
        Status status2 = Status.Close;
        if (openStatus3 == status2) {
            if (degrees < 45.0f) {
                if (rawX > 0.0f && m109026y()) {
                    dragEdge = DragEdge.Left;
                } else if (rawX >= 0.0f || !m109027z()) {
                    return;
                } else {
                    dragEdge = DragEdge.Right;
                }
            } else if (rawY > 0.0f && m109009B()) {
                dragEdge = DragEdge.Top;
            } else if (rawY >= 0.0f || !m109025x()) {
                return;
            } else {
                dragEdge = DragEdge.Bottom;
            }
            setCurrentDragEdge(dragEdge);
        }
        DragEdge dragEdge2 = this.f118387f;
        if (dragEdge2 != DragEdge.Right) {
            z2 = false;
        } else {
            boolean z3 = (openStatus2 == Status.Open && rawX > ((float) this.f118386d)) || (openStatus2 == status2 && rawX < ((float) (-this.f118386d))) || openStatus2 == status;
            if (degrees > 30.0f || !z3) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (dragEdge2 == DragEdge.Left) {
            boolean z4 = (openStatus2 == Status.Open && rawX < ((float) (-this.f118386d))) || (openStatus2 == status2 && rawX > ((float) this.f118386d)) || openStatus2 == status;
            if (degrees > 30.0f || !z4) {
                z2 = true;
            }
        }
        if (dragEdge2 == DragEdge.Top) {
            boolean z5 = (openStatus2 == Status.Open && rawY < ((float) (-this.f118386d))) || (openStatus2 == status2 && rawY > ((float) this.f118386d)) || openStatus2 == status;
            if (degrees < 60.0f || !z5) {
                z2 = true;
            }
        }
        if (dragEdge2 == DragEdge.Bottom) {
            boolean z6 = (openStatus2 == Status.Open && rawY > ((float) this.f118386d)) || (openStatus2 == status2 && rawY < ((float) (-this.f118386d))) || openStatus2 == status;
            if (degrees < 60.0f || !z6) {
                z2 = true;
            }
        }
        this.f118403v = !z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public Rect m109003o(DragEdge dragEdge) {
        int measuredWidth;
        int measuredHeight;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        DragEdge dragEdge2 = DragEdge.Right;
        if (dragEdge == dragEdge2) {
            paddingLeft = getMeasuredWidth() - this.f118389h;
        } else if (dragEdge == DragEdge.Bottom) {
            paddingTop = getMeasuredHeight() - this.f118389h;
        }
        if (dragEdge == DragEdge.Left || dragEdge == dragEdge2) {
            measuredWidth = this.f118389h + paddingLeft;
            measuredHeight = getMeasuredHeight();
        } else {
            measuredWidth = getMeasuredWidth() + paddingLeft;
            measuredHeight = this.f118389h;
        }
        return new Rect(paddingLeft, paddingTop, measuredWidth, measuredHeight + paddingTop);
    }

    /* JADX INFO: renamed from: p */
    private Rect m109004p(ShowMode showMode, Rect rect) {
        View currentBottomView = getCurrentBottomView();
        int i3 = rect.left;
        int i4 = rect.top;
        int measuredWidth = rect.right;
        int measuredHeight = rect.bottom;
        if (showMode == ShowMode.PullOut) {
            DragEdge dragEdge = this.f118387f;
            DragEdge dragEdge2 = DragEdge.Left;
            if (dragEdge == dragEdge2) {
                i3 -= this.f118389h;
            } else if (dragEdge == DragEdge.Right) {
                i3 = measuredWidth;
            } else {
                i4 = dragEdge == DragEdge.Top ? i4 - this.f118389h : measuredHeight;
            }
            if (dragEdge == dragEdge2 || dragEdge == DragEdge.Right) {
                measuredWidth = (currentBottomView != null ? currentBottomView.getMeasuredWidth() : 0) + i3;
            } else {
                measuredHeight = i4 + (currentBottomView != null ? currentBottomView.getMeasuredHeight() : 0);
                measuredWidth = rect.right;
            }
        } else if (showMode == ShowMode.LayDown) {
            DragEdge dragEdge3 = this.f118387f;
            if (dragEdge3 == DragEdge.Left) {
                measuredWidth = i3 + this.f118389h;
            } else if (dragEdge3 == DragEdge.Right) {
                i3 = measuredWidth - this.f118389h;
            } else if (dragEdge3 == DragEdge.Top) {
                measuredHeight = i4 + this.f118389h;
            } else {
                i4 = measuredHeight - this.f118389h;
            }
        }
        return new Rect(i3, i4, measuredWidth, measuredHeight);
    }

    /* JADX INFO: renamed from: q */
    private Rect m109005q(boolean z2) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        if (z2) {
            DragEdge dragEdge = this.f118387f;
            if (dragEdge == DragEdge.Left) {
                paddingLeft = this.f118389h + getPaddingLeft();
            } else if (dragEdge == DragEdge.Right) {
                paddingLeft = getPaddingLeft() - this.f118389h;
            } else if (dragEdge == DragEdge.Top) {
                paddingTop = this.f118389h + getPaddingTop();
            } else {
                paddingTop = getPaddingTop() - this.f118389h;
            }
        }
        return new Rect(paddingLeft, paddingTop, getMeasuredWidth() + paddingLeft, getMeasuredHeight() + paddingTop);
    }

    private void setCurrentDragEdge(DragEdge dragEdge) {
        if (this.f118387f != dragEdge) {
            this.f118387f = dragEdge;
            m108991O();
        }
    }

    /* JADX INFO: renamed from: u */
    private int m109006u(float f3) {
        return (int) ((f3 * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: w */
    private boolean m109007w() {
        return getAdapterView() != null;
    }

    /* JADX INFO: renamed from: A */
    public boolean m109008A() {
        return !this.f118398q;
    }

    /* JADX INFO: renamed from: B */
    public boolean m109009B() {
        LinkedHashMap linkedHashMap = this.f118390i;
        DragEdge dragEdge = DragEdge.Top;
        View view = (View) linkedHashMap.get(dragEdge);
        return view != null && view.getParent() == this && view != getSurfaceView() && this.f118399r[dragEdge.ordinal()];
    }

    /* JADX INFO: renamed from: D */
    protected boolean m109010D(View view, Rect rect, DragEdge dragEdge, int i3, int i4, int i5, int i6) {
        int i7 = rect.left;
        int i8 = rect.right;
        int i9 = rect.top;
        int i10 = rect.bottom;
        if (getShowMode() == ShowMode.LayDown) {
            int i11 = C156894.f118412a[dragEdge.ordinal()];
            if (i11 == 1) {
                return i4 >= i9 && i4 < i10;
            }
            if (i11 == 2) {
                return i6 > i9 && i6 <= i10;
            }
            if (i11 != 3) {
                return i11 == 4 && i5 > i7 && i5 <= i8;
            }
            return i3 < i8 && i3 >= i7;
        }
        if (getShowMode() != ShowMode.PullOut) {
            return false;
        }
        int i12 = C156894.f118412a[dragEdge.ordinal()];
        if (i12 == 1) {
            return i9 < getPaddingTop() && i10 >= getPaddingTop();
        }
        if (i12 == 2) {
            return i9 < getHeight() && i9 >= getPaddingTop();
        }
        if (i12 != 3) {
            return i12 == 4 && i7 <= getWidth() && i8 > getWidth();
        }
        return i8 >= getPaddingLeft() && i7 < getPaddingLeft();
    }

    /* JADX INFO: renamed from: E */
    protected boolean m109011E(View view, Rect rect, DragEdge dragEdge, int i3, int i4, int i5, int i6) {
        if (((Boolean) this.f118396o.get(view)).booleanValue()) {
            return false;
        }
        int i7 = rect.left;
        int i8 = rect.right;
        int i9 = rect.top;
        int i10 = rect.bottom;
        if (getShowMode() == ShowMode.LayDown) {
            if ((dragEdge != DragEdge.Right || i5 > i7) && ((dragEdge != DragEdge.Left || i3 < i8) && ((dragEdge != DragEdge.Top || i4 < i10) && (dragEdge != DragEdge.Bottom || i6 > i9)))) {
                return false;
            }
        } else {
            if (getShowMode() != ShowMode.PullOut) {
                return false;
            }
            if ((dragEdge != DragEdge.Right || i8 > getWidth()) && ((dragEdge != DragEdge.Left || i7 < getPaddingLeft()) && ((dragEdge != DragEdge.Top || i9 < getPaddingTop()) && (dragEdge != DragEdge.Bottom || i10 > getHeight())))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: F */
    void m109012F() {
        Rect rectM109005q = m109005q(false);
        View surfaceView = getSurfaceView();
        if (surfaceView != null) {
            surfaceView.layout(rectM109005q.left, rectM109005q.top, rectM109005q.right, rectM109005q.bottom);
            bringChildToFront(surfaceView);
        }
        Rect rectM109004p = m109004p(ShowMode.LayDown, rectM109005q);
        View currentBottomView = getCurrentBottomView();
        if (currentBottomView != null) {
            currentBottomView.layout(rectM109004p.left, rectM109004p.top, rectM109004p.right, rectM109004p.bottom);
        }
    }

    /* JADX INFO: renamed from: G */
    void m109013G() {
        Rect rectM109005q = m109005q(false);
        View surfaceView = getSurfaceView();
        if (surfaceView != null) {
            surfaceView.layout(rectM109005q.left, rectM109005q.top, rectM109005q.right, rectM109005q.bottom);
            bringChildToFront(surfaceView);
        }
        Rect rectM109004p = m109004p(ShowMode.PullOut, rectM109005q);
        View currentBottomView = getCurrentBottomView();
        if (currentBottomView != null) {
            currentBottomView.layout(rectM109004p.left, rectM109004p.top, rectM109004p.right, rectM109004p.bottom);
        }
    }

    /* JADX INFO: renamed from: H */
    public void m109014H() {
        m109016J(true, true);
    }

    /* JADX INFO: renamed from: I */
    public void m109015I(DragEdge dragEdge) {
        setCurrentDragEdge(dragEdge);
        m109016J(true, true);
    }

    /* JADX INFO: renamed from: J */
    public void m109016J(boolean z2, boolean z3) {
        View surfaceView = getSurfaceView();
        View currentBottomView = getCurrentBottomView();
        if (surfaceView == null) {
            return;
        }
        Rect rectM109005q = m109005q(true);
        if (z2) {
            this.f118388g.m28924S(surfaceView, rectM109005q.left, rectM109005q.top);
        } else {
            int left = rectM109005q.left - surfaceView.getLeft();
            int top = rectM109005q.top - surfaceView.getTop();
            surfaceView.layout(rectM109005q.left, rectM109005q.top, rectM109005q.right, rectM109005q.bottom);
            ShowMode showMode = getShowMode();
            ShowMode showMode2 = ShowMode.PullOut;
            if (showMode == showMode2) {
                Rect rectM109004p = m109004p(showMode2, rectM109005q);
                if (currentBottomView != null) {
                    currentBottomView.layout(rectM109004p.left, rectM109004p.top, rectM109004p.right, rectM109004p.bottom);
                }
            }
            if (z3) {
                m109021r(rectM109005q.left, rectM109005q.top, rectM109005q.right, rectM109005q.bottom);
                m109022s(rectM109005q.left, rectM109005q.top, left, top);
            } else {
                m108990N();
            }
        }
        invalidate();
    }

    /* JADX INFO: renamed from: M */
    protected void m109017M(float f3, float f4, boolean z2) {
        float fM28911A = this.f118388g.m28911A();
        View surfaceView = getSurfaceView();
        DragEdge dragEdge = this.f118387f;
        if (dragEdge == null || surfaceView == null) {
            return;
        }
        float f5 = z2 ? 0.25f : 0.75f;
        if (dragEdge == DragEdge.Left) {
            if (f3 > fM28911A) {
                m109014H();
                return;
            }
            if (f3 < (-fM28911A)) {
                m109019m();
                return;
            } else if ((getSurfaceView().getLeft() * 1.0f) / this.f118389h > f5) {
                m109014H();
                return;
            } else {
                m109019m();
                return;
            }
        }
        if (dragEdge == DragEdge.Right) {
            if (f3 > fM28911A) {
                m109019m();
                return;
            }
            if (f3 < (-fM28911A)) {
                m109014H();
                return;
            } else if (((-getSurfaceView().getLeft()) * 1.0f) / this.f118389h > f5) {
                m109014H();
                return;
            } else {
                m109019m();
                return;
            }
        }
        if (dragEdge == DragEdge.Top) {
            if (f4 > fM28911A) {
                m109014H();
                return;
            }
            if (f4 < (-fM28911A)) {
                m109019m();
                return;
            } else if ((getSurfaceView().getTop() * 1.0f) / this.f118389h > f5) {
                m109014H();
                return;
            } else {
                m109019m();
                return;
            }
        }
        if (dragEdge == DragEdge.Bottom) {
            if (f4 > fM28911A) {
                m109019m();
                return;
            }
            if (f4 < (-fM28911A)) {
                m109014H();
            } else if (((-getSurfaceView().getTop()) * 1.0f) / this.f118389h > f5) {
                m109014H();
            } else {
                m109019m();
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        int iIntValue;
        try {
            iIntValue = ((Integer) layoutParams.getClass().getField("gravity").get(layoutParams)).intValue();
        } catch (Exception e3) {
            e3.printStackTrace();
            iIntValue = 0;
        }
        if (iIntValue <= 0) {
            for (Map.Entry entry : this.f118390i.entrySet()) {
                if (entry.getValue() == null) {
                    this.f118390i.put((DragEdge) entry.getKey(), view);
                    break;
                }
            }
        } else {
            int iM27752b = GravityCompat.m27752b(iIntValue, ViewCompat.m27870F(this));
            if ((iM27752b & 8388611) == 8388611) {
                this.f118390i.put(DragEdge.Left, view);
            }
            if ((iM27752b & 8388613) == 8388613) {
                this.f118390i.put(DragEdge.Right, view);
            }
            if ((iM27752b & 48) == 48) {
                this.f118390i.put(DragEdge.Top, view);
            }
            if ((iM27752b & 80) == 80) {
                this.f118390i.put(DragEdge.Bottom, view);
            }
        }
        if (view == null || view.getParent() == this) {
            return;
        }
        super.addView(view, i3, layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f118388g.m28931n(true)) {
            ViewCompat.m27938m0(this);
        }
    }

    public List<View> getBottomViews() {
        ArrayList arrayList = new ArrayList();
        for (DragEdge dragEdge : DragEdge.values()) {
            arrayList.add((View) this.f118390i.get(dragEdge));
        }
        return arrayList;
    }

    @Nullable
    public View getCurrentBottomView() {
        List<View> bottomViews = getBottomViews();
        if (this.f118387f.ordinal() < bottomViews.size()) {
            return bottomViews.get(this.f118387f.ordinal());
        }
        return null;
    }

    public int getDragDistance() {
        return this.f118389h;
    }

    public DragEdge getDragEdge() {
        return this.f118387f;
    }

    public Map<DragEdge, View> getDragEdgeMap() {
        return this.f118390i;
    }

    @Deprecated
    public List<DragEdge> getDragEdges() {
        return new ArrayList(this.f118390i.keySet());
    }

    public Status getOpenStatus() {
        View surfaceView = getSurfaceView();
        if (surfaceView == null) {
            return Status.Close;
        }
        int left = surfaceView.getLeft();
        int top = surfaceView.getTop();
        if (left == getPaddingLeft() && top == getPaddingTop()) {
            return Status.Close;
        }
        return (left == getPaddingLeft() - this.f118389h || left == getPaddingLeft() + this.f118389h || top == getPaddingTop() - this.f118389h || top == getPaddingTop() + this.f118389h) ? Status.Open : Status.Middle;
    }

    public ShowMode getShowMode() {
        return this.f118391j;
    }

    public View getSurfaceView() {
        if (getChildCount() == 0) {
            return null;
        }
        return getChildAt(getChildCount() - 1);
    }

    /* JADX INFO: renamed from: k */
    public void m109018k(DragEdge dragEdge, View view) {
        int i3;
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        if (!checkLayoutParams(layoutParamsGenerateDefaultLayoutParams)) {
            layoutParamsGenerateDefaultLayoutParams = generateLayoutParams(layoutParamsGenerateDefaultLayoutParams);
        }
        int i4 = C156894.f118412a[dragEdge.ordinal()];
        if (i4 == 1) {
            i3 = 48;
        } else if (i4 == 2) {
            i3 = 80;
        } else if (i4 != 3) {
            i3 = i4 != 4 ? -1 : 8388613;
        } else {
            i3 = 8388611;
        }
        if (layoutParamsGenerateDefaultLayoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParamsGenerateDefaultLayoutParams).gravity = i3;
        }
        addView(view, 0, layoutParamsGenerateDefaultLayoutParams);
    }

    /* JADX INFO: renamed from: m */
    public void m109019m() {
        m109020n(true);
    }

    /* JADX INFO: renamed from: n */
    public void m109020n(boolean z2) {
        View surfaceView = getSurfaceView();
        if (surfaceView == null) {
            return;
        }
        if (z2) {
            this.f118388g.m28924S(getSurfaceView(), getPaddingLeft(), getPaddingTop());
        } else {
            Rect rectM109005q = m109005q(false);
            int left = rectM109005q.left - surfaceView.getLeft();
            int top = rectM109005q.top - surfaceView.getTop();
            surfaceView.layout(rectM109005q.left, rectM109005q.top, rectM109005q.right, rectM109005q.bottom);
            m109021r(rectM109005q.left, rectM109005q.top, rectM109005q.right, rectM109005q.bottom);
            m109022s(rectM109005q.left, rectM109005q.top, left, top);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m109007w()) {
            if (this.f118384b == null) {
                setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.view.SwipeLayout.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        SwipeLayout.this.m108988K();
                    }
                });
            }
            if (this.f118385c == null) {
                setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.shared.view.SwipeLayout.3
                    @Override // android.view.View.OnLongClickListener
                    public boolean onLongClick(View view) {
                        SwipeLayout.this.m108989L();
                        return true;
                    }
                });
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        if (m109008A()) {
            return false;
        }
        if (this.f118400s && getOpenStatus() == Status.Open && m108987C(motionEvent)) {
            return true;
        }
        for (SwipeDenier swipeDenier : this.f118394m) {
            if (swipeDenier != null && swipeDenier.m109034a(motionEvent)) {
                return false;
            }
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f118388g.m28917H(motionEvent);
            this.f118403v = false;
            this.f118404w = motionEvent.getRawX();
            this.f118405x = motionEvent.getRawY();
            if (getOpenStatus() == Status.Middle) {
                this.f118403v = true;
            }
        } else if (action == 1) {
            this.f118403v = false;
            this.f118388g.m28917H(motionEvent);
        } else if (action == 2) {
            boolean z2 = this.f118403v;
            m109002l(motionEvent);
            if (this.f118403v && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!z2 && this.f118403v) {
                return false;
            }
        } else if (action != 3) {
            this.f118388g.m28917H(motionEvent);
        } else {
            this.f118403v = false;
            this.f118388g.m28917H(motionEvent);
        }
        return this.f118403v;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        m108991O();
        if (this.f118402u != null) {
            for (int i7 = 0; i7 < this.f118402u.size(); i7++) {
                ((OnLayout) this.f118402u.get(i7)).m109030a(this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[Catch: IllegalArgumentException -> 0x000c, TryCatch #0 {IllegalArgumentException -> 0x000c, blocks: (B:3:0x0001, B:5:0x0007, B:9:0x000e, B:16:0x0022, B:22:0x0054, B:24:0x005a, B:19:0x0041, B:21:0x0048, B:17:0x0028, B:18:0x0030), top: B:32:0x0001 }] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            if (m109008A()) {
                return super.onTouchEvent(motionEvent);
            }
            int actionMasked = motionEvent.getActionMasked();
            this.f118407z.onTouchEvent(motionEvent);
            if (actionMasked != 0) {
                if (actionMasked == 1) {
                    this.f118403v = false;
                    this.f118388g.m28917H(motionEvent);
                } else if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        this.f118388g.m28917H(motionEvent);
                    } else {
                        this.f118403v = false;
                        this.f118388g.m28917H(motionEvent);
                    }
                }
                return !super.onTouchEvent(motionEvent) ? true : true;
            }
            this.f118388g.m28917H(motionEvent);
            this.f118404w = motionEvent.getRawX();
            this.f118405x = motionEvent.getRawY();
            m109002l(motionEvent);
            if (this.f118403v) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.f118388g.m28917H(motionEvent);
            }
            return !super.onTouchEvent(motionEvent) ? true : true;
        } catch (IllegalArgumentException e3) {
            LoggerKt.m108355b(e3, "");
            return true;
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        for (Map.Entry entry : new HashMap(this.f118390i).entrySet()) {
            if (entry.getValue() == view) {
                this.f118390i.remove(entry.getKey());
            }
        }
    }

    /* JADX INFO: renamed from: r */
    protected void m109021r(int i3, int i4, int i5, int i6) {
        float f3;
        int height;
        if (this.f118395n.isEmpty()) {
            return;
        }
        for (Map.Entry entry : this.f118395n.entrySet()) {
            View view = (View) entry.getKey();
            Rect rectM109024v = m109024v(view);
            if (m109010D(view, rectM109024v, this.f118387f, i3, i4, i5, i6)) {
                this.f118396o.put(view, Boolean.FALSE);
                int paddingTop = 0;
                float f4 = 0.0f;
                if (getShowMode() == ShowMode.LayDown) {
                    int i7 = C156894.f118412a[this.f118387f.ordinal()];
                    if (i7 == 1) {
                        paddingTop = rectM109024v.top - i4;
                        f3 = paddingTop;
                        height = view.getHeight();
                    } else if (i7 == 2) {
                        paddingTop = rectM109024v.bottom - i6;
                        f3 = paddingTop;
                        height = view.getHeight();
                    } else if (i7 == 3) {
                        paddingTop = rectM109024v.left - i3;
                        f3 = paddingTop;
                        height = view.getWidth();
                    } else if (i7 == 4) {
                        paddingTop = rectM109024v.right - i5;
                        f3 = paddingTop;
                        height = view.getWidth();
                    }
                    f4 = f3 / height;
                } else if (getShowMode() == ShowMode.PullOut) {
                    int i8 = C156894.f118412a[this.f118387f.ordinal()];
                    if (i8 == 1) {
                        paddingTop = rectM109024v.bottom - getPaddingTop();
                        f3 = paddingTop;
                        height = view.getHeight();
                    } else if (i8 == 2) {
                        paddingTop = rectM109024v.top - getHeight();
                        f3 = paddingTop;
                        height = view.getHeight();
                    } else if (i8 == 3) {
                        paddingTop = rectM109024v.right - getPaddingLeft();
                        f3 = paddingTop;
                        height = view.getWidth();
                    } else if (i8 == 4) {
                        paddingTop = rectM109024v.left - getWidth();
                        f3 = paddingTop;
                        height = view.getWidth();
                    }
                    f4 = f3 / height;
                }
                Iterator it = ((ArrayList) entry.getValue()).iterator();
                while (it.hasNext()) {
                    ((OnRevealListener) it.next()).m109031a(view, this.f118387f, Math.abs(f4), paddingTop);
                    if (Math.abs(f4) == 1.0f) {
                        this.f118396o.put(view, Boolean.TRUE);
                    }
                }
            }
            if (m109011E(view, rectM109024v, this.f118387f, i3, i4, i5, i6)) {
                this.f118396o.put(view, Boolean.TRUE);
                for (OnRevealListener onRevealListener : (ArrayList) entry.getValue()) {
                    DragEdge dragEdge = this.f118387f;
                    if (dragEdge == DragEdge.Left || dragEdge == DragEdge.Right) {
                        onRevealListener.m109031a(view, dragEdge, 1.0f, view.getWidth());
                    } else {
                        onRevealListener.m109031a(view, dragEdge, 1.0f, view.getHeight());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    protected void m109022s(int i3, int i4, int i5, int i6) {
        DragEdge dragEdge = getDragEdge();
        boolean z2 = false;
        if (dragEdge != DragEdge.Left ? dragEdge != DragEdge.Right ? dragEdge != DragEdge.Top ? dragEdge != DragEdge.Bottom || i6 <= 0 : i6 >= 0 : i5 <= 0 : i5 >= 0) {
            z2 = true;
        }
        m109023t(i3, i4, z2);
    }

    public void setBottomSwipeEnabled(boolean z2) {
        this.f118399r[DragEdge.Bottom.ordinal()] = z2;
    }

    public void setClickToClose(boolean z2) {
        this.f118400s = z2;
    }

    @Deprecated
    public void setDragEdge(DragEdge dragEdge) {
        if (getChildCount() >= 2) {
            this.f118390i.put(dragEdge, getChildAt(getChildCount() - 2));
        }
        setCurrentDragEdge(dragEdge);
    }

    @Deprecated
    public void setDragEdges(List<DragEdge> list) {
        int iMin = Math.min(list.size(), getChildCount() - 1);
        for (int i3 = 0; i3 < iMin; i3++) {
            this.f118390i.put(list.get(i3), getChildAt(i3));
        }
        if (list.size() == 0 || list.contains(f118383A)) {
            setCurrentDragEdge(f118383A);
        } else {
            setCurrentDragEdge(list.get(0));
        }
    }

    public void setLeftSwipeEnabled(boolean z2) {
        this.f118399r[DragEdge.Left.ordinal()] = z2;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.f118384b = onClickListener;
    }

    public void setOnDoubleClickListener(DoubleClickListener doubleClickListener) {
        this.f118397p = doubleClickListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
        this.f118385c = onLongClickListener;
    }

    public void setRightSwipeEnabled(boolean z2) {
        this.f118399r[DragEdge.Right.ordinal()] = z2;
    }

    public void setSwipeEnabled(boolean z2) {
        this.f118398q = z2;
    }

    public void setTopSwipeEnabled(boolean z2) {
        this.f118399r[DragEdge.Top.ordinal()] = z2;
    }

    /* JADX INFO: renamed from: t */
    protected void m109023t(int i3, int i4, boolean z2) {
        m108990N();
        Status openStatus = getOpenStatus();
        if (this.f118393l.isEmpty()) {
            return;
        }
        this.f118401t++;
        for (SwipeListener swipeListener : this.f118393l) {
            if (this.f118401t == 1) {
                if (z2) {
                    swipeListener.m109038d(this);
                } else {
                    swipeListener.m109035a(this);
                }
            }
            swipeListener.m109036b(this, i3 - getPaddingLeft(), i4 - getPaddingTop());
        }
        if (openStatus == Status.Close) {
            Iterator it = this.f118393l.iterator();
            while (it.hasNext()) {
                ((SwipeListener) it.next()).m109040f(this);
            }
            this.f118401t = 0;
        }
        if (openStatus == Status.Open) {
            View currentBottomView = getCurrentBottomView();
            if (currentBottomView != null) {
                currentBottomView.setEnabled(true);
            }
            Iterator it2 = this.f118393l.iterator();
            while (it2.hasNext()) {
                ((SwipeListener) it2.next()).m109039e(this);
            }
            this.f118401t = 0;
        }
    }

    /* JADX INFO: renamed from: v */
    protected Rect m109024v(View view) {
        Rect rect = new Rect(view.getLeft(), view.getTop(), 0, 0);
        View view2 = view;
        while (view2.getParent() != null && view2 != getRootView() && (view2 = (View) view2.getParent()) != this) {
            rect.left += view2.getLeft();
            rect.top += view2.getTop();
        }
        rect.right = rect.left + view.getMeasuredWidth();
        rect.bottom = rect.top + view.getMeasuredHeight();
        return rect;
    }

    /* JADX INFO: renamed from: x */
    public boolean m109025x() {
        LinkedHashMap linkedHashMap = this.f118390i;
        DragEdge dragEdge = DragEdge.Bottom;
        View view = (View) linkedHashMap.get(dragEdge);
        return view != null && view.getParent() == this && view != getSurfaceView() && this.f118399r[dragEdge.ordinal()];
    }

    /* JADX INFO: renamed from: y */
    public boolean m109026y() {
        LinkedHashMap linkedHashMap = this.f118390i;
        DragEdge dragEdge = DragEdge.Left;
        View view = (View) linkedHashMap.get(dragEdge);
        return view != null && view.getParent() == this && view != getSurfaceView() && this.f118399r[dragEdge.ordinal()];
    }

    /* JADX INFO: renamed from: z */
    public boolean m109027z() {
        LinkedHashMap linkedHashMap = this.f118390i;
        DragEdge dragEdge = DragEdge.Right;
        View view = (View) linkedHashMap.get(dragEdge);
        return view != null && view.getParent() == this && view != getSurfaceView() && this.f118399r[dragEdge.ordinal()];
    }
}
