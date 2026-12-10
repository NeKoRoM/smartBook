package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.R;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Pools;
import androidx.core.view.GravityCompat;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.json.InterfaceC13347c3;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class CoordinatorLayout extends ViewGroup implements NestedScrollingParent2, NestedScrollingParent3 {

    /* JADX INFO: renamed from: A */
    private static final Pools.Pool f34897A;

    /* JADX INFO: renamed from: w */
    static final String f34898w;

    /* JADX INFO: renamed from: x */
    static final Class[] f34899x;

    /* JADX INFO: renamed from: y */
    static final ThreadLocal f34900y;

    /* JADX INFO: renamed from: z */
    static final Comparator f34901z;

    /* JADX INFO: renamed from: b */
    private final List f34902b;

    /* JADX INFO: renamed from: c */
    private final DirectedAcyclicGraph f34903c;

    /* JADX INFO: renamed from: d */
    private final List f34904d;

    /* JADX INFO: renamed from: f */
    private final List f34905f;

    /* JADX INFO: renamed from: g */
    private Paint f34906g;

    /* JADX INFO: renamed from: h */
    private final int[] f34907h;

    /* JADX INFO: renamed from: i */
    private final int[] f34908i;

    /* JADX INFO: renamed from: j */
    private boolean f34909j;

    /* JADX INFO: renamed from: k */
    private boolean f34910k;

    /* JADX INFO: renamed from: l */
    private int[] f34911l;

    /* JADX INFO: renamed from: m */
    private View f34912m;

    /* JADX INFO: renamed from: n */
    private View f34913n;

    /* JADX INFO: renamed from: o */
    private OnPreDrawListener f34914o;

    /* JADX INFO: renamed from: p */
    private boolean f34915p;

    /* JADX INFO: renamed from: q */
    private WindowInsetsCompat f34916q;

    /* JADX INFO: renamed from: r */
    private boolean f34917r;

    /* JADX INFO: renamed from: s */
    private Drawable f34918s;

    /* JADX INFO: renamed from: t */
    ViewGroup.OnHierarchyChangeListener f34919t;

    /* JADX INFO: renamed from: u */
    private OnApplyWindowInsetsListener f34920u;

    /* JADX INFO: renamed from: v */
    private final NestedScrollingParentHelper f34921v;

    /* JADX INFO: loaded from: classes3.dex */
    public interface AttachedBehavior {
        Behavior getBehavior();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class Behavior<V extends View> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }

        /* JADX INFO: renamed from: A */
        public void m26266A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3) {
        }

        /* JADX INFO: renamed from: B */
        public void m26267B(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3, int i4) {
            if (i4 == 0) {
                m26266A(coordinatorLayout, view, view2, view3, i3);
            }
        }

        /* JADX INFO: renamed from: C */
        public boolean mo26268C(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z2) {
            return false;
        }

        /* JADX INFO: renamed from: D */
        public void mo26269D(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: E */
        public Parcelable mo26270E(CoordinatorLayout coordinatorLayout, View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        /* JADX INFO: renamed from: F */
        public boolean m26271F(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3) {
            return false;
        }

        /* JADX INFO: renamed from: G */
        public boolean mo26272G(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3, int i4) {
            if (i4 == 0) {
                return m26271F(coordinatorLayout, view, view2, view3, i3);
            }
            return false;
        }

        /* JADX INFO: renamed from: H */
        public void m26273H(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        /* JADX INFO: renamed from: I */
        public void mo26274I(CoordinatorLayout coordinatorLayout, View view, View view2, int i3) {
            if (i3 == 0) {
                m26273H(coordinatorLayout, view, view2);
            }
        }

        /* JADX INFO: renamed from: J */
        public boolean mo26275J(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: g */
        public boolean m26276g(CoordinatorLayout coordinatorLayout, View view) {
            return m26279j(coordinatorLayout, view) > 0.0f;
        }

        /* JADX INFO: renamed from: h */
        public boolean mo26277h(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            return false;
        }

        /* JADX INFO: renamed from: i */
        public int m26278i(CoordinatorLayout coordinatorLayout, View view) {
            return -16777216;
        }

        /* JADX INFO: renamed from: j */
        public float m26279j(CoordinatorLayout coordinatorLayout, View view) {
            return 0.0f;
        }

        /* JADX INFO: renamed from: k */
        public boolean mo26280k(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        /* JADX INFO: renamed from: l */
        public WindowInsetsCompat m26281l(CoordinatorLayout coordinatorLayout, View view, WindowInsetsCompat windowInsetsCompat) {
            return windowInsetsCompat;
        }

        /* JADX INFO: renamed from: m */
        public void mo26282m(LayoutParams layoutParams) {
        }

        /* JADX INFO: renamed from: n */
        public boolean mo26283n(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return false;
        }

        /* JADX INFO: renamed from: o */
        public void mo26284o(CoordinatorLayout coordinatorLayout, View view, View view2) {
        }

        /* JADX INFO: renamed from: p */
        public void mo26285p() {
        }

        /* JADX INFO: renamed from: q */
        public boolean mo26286q(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: r */
        public boolean mo26287r(CoordinatorLayout coordinatorLayout, View view, int i3) {
            return false;
        }

        /* JADX INFO: renamed from: s */
        public boolean mo26288s(CoordinatorLayout coordinatorLayout, View view, int i3, int i4, int i5, int i6) {
            return false;
        }

        /* JADX INFO: renamed from: t */
        public boolean m26289t(CoordinatorLayout coordinatorLayout, View view, View view2, float f3, float f4, boolean z2) {
            return false;
        }

        /* JADX INFO: renamed from: u */
        public boolean mo26290u(CoordinatorLayout coordinatorLayout, View view, View view2, float f3, float f4) {
            return false;
        }

        /* JADX INFO: renamed from: v */
        public void m26291v(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i4, int[] iArr) {
        }

        /* JADX INFO: renamed from: w */
        public void mo26292w(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i4, int[] iArr, int i5) {
            if (i5 == 0) {
                m26291v(coordinatorLayout, view, view2, i3, i4, iArr);
            }
        }

        /* JADX INFO: renamed from: x */
        public void m26293x(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i4, int i5, int i6) {
        }

        /* JADX INFO: renamed from: y */
        public void m26294y(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i4, int i5, int i6, int i7) {
            if (i7 == 0) {
                m26293x(coordinatorLayout, view, view2, i3, i4, i5, i6);
            }
        }

        /* JADX INFO: renamed from: z */
        public void mo26295z(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
            iArr[0] = iArr[0] + i5;
            iArr[1] = iArr[1] + i6;
            m26294y(coordinatorLayout, view, view2, i3, i4, i5, i6, i7);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface DefaultBehavior {
        Class value();
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface DispatchChangeEvent {
    }

    /* JADX INFO: loaded from: classes8.dex */
    private class HierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {
        HierarchyChangeListener() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f34919t;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m26249L(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f34919t;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        Behavior f34924a;

        /* JADX INFO: renamed from: b */
        boolean f34925b;

        /* JADX INFO: renamed from: c */
        public int f34926c;

        /* JADX INFO: renamed from: d */
        public int f34927d;

        /* JADX INFO: renamed from: e */
        public int f34928e;

        /* JADX INFO: renamed from: f */
        int f34929f;

        /* JADX INFO: renamed from: g */
        public int f34930g;

        /* JADX INFO: renamed from: h */
        public int f34931h;

        /* JADX INFO: renamed from: i */
        int f34932i;

        /* JADX INFO: renamed from: j */
        int f34933j;

        /* JADX INFO: renamed from: k */
        View f34934k;

        /* JADX INFO: renamed from: l */
        View f34935l;

        /* JADX INFO: renamed from: m */
        private boolean f34936m;

        /* JADX INFO: renamed from: n */
        private boolean f34937n;

        /* JADX INFO: renamed from: o */
        private boolean f34938o;

        /* JADX INFO: renamed from: p */
        private boolean f34939p;

        /* JADX INFO: renamed from: q */
        final Rect f34940q;

        /* JADX INFO: renamed from: r */
        Object f34941r;

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f34925b = false;
            this.f34926c = 0;
            this.f34927d = 0;
            this.f34928e = -1;
            this.f34929f = -1;
            this.f34930g = 0;
            this.f34931h = 0;
            this.f34940q = new Rect();
        }

        LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f34925b = false;
            this.f34926c = 0;
            this.f34927d = 0;
            this.f34928e = -1;
            this.f34929f = -1;
            this.f34930g = 0;
            this.f34931h = 0;
            this.f34940q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f34885e);
            this.f34926c = typedArrayObtainStyledAttributes.getInteger(R.styleable.f34886f, 0);
            this.f34929f = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f34887g, -1);
            this.f34927d = typedArrayObtainStyledAttributes.getInteger(R.styleable.f34888h, 0);
            this.f34928e = typedArrayObtainStyledAttributes.getInteger(R.styleable.f34892l, -1);
            this.f34930g = typedArrayObtainStyledAttributes.getInt(R.styleable.f34891k, 0);
            this.f34931h = typedArrayObtainStyledAttributes.getInt(R.styleable.f34890j, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(R.styleable.f34889i);
            this.f34925b = zHasValue;
            if (zHasValue) {
                this.f34924a = CoordinatorLayout.m26229O(context, attributeSet, typedArrayObtainStyledAttributes.getString(R.styleable.f34889i));
            }
            typedArrayObtainStyledAttributes.recycle();
            Behavior behavior = this.f34924a;
            if (behavior != null) {
                behavior.mo26282m(this);
            }
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f34925b = false;
            this.f34926c = 0;
            this.f34927d = 0;
            this.f34928e = -1;
            this.f34929f = -1;
            this.f34930g = 0;
            this.f34931h = 0;
            this.f34940q = new Rect();
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f34925b = false;
            this.f34926c = 0;
            this.f34927d = 0;
            this.f34928e = -1;
            this.f34929f = -1;
            this.f34930g = 0;
            this.f34931h = 0;
            this.f34940q = new Rect();
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f34925b = false;
            this.f34926c = 0;
            this.f34927d = 0;
            this.f34928e = -1;
            this.f34929f = -1;
            this.f34930g = 0;
            this.f34931h = 0;
            this.f34940q = new Rect();
        }

        /* JADX INFO: renamed from: n */
        private void m26296n(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f34929f);
            this.f34934k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f34935l = null;
                    this.f34934k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f34929f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f34935l = null;
                this.f34934k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f34935l = null;
                    this.f34934k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f34935l = viewFindViewById;
        }

        /* JADX INFO: renamed from: s */
        private boolean m26297s(View view, int i3) {
            int iM27752b = GravityCompat.m27752b(((LayoutParams) view.getLayoutParams()).f34930g, i3);
            return iM27752b != 0 && (GravityCompat.m27752b(this.f34931h, i3) & iM27752b) == iM27752b;
        }

        /* JADX INFO: renamed from: t */
        private boolean m26298t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f34934k.getId() != this.f34929f) {
                return false;
            }
            View view2 = this.f34934k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f34935l = null;
                    this.f34934k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f34935l = view2;
            return true;
        }

        /* JADX INFO: renamed from: a */
        boolean m26299a() {
            return this.f34934k == null && this.f34929f != -1;
        }

        /* JADX INFO: renamed from: b */
        boolean m26300b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            Behavior behavior;
            return view2 == this.f34935l || m26297s(view2, ViewCompat.m27870F(coordinatorLayout)) || ((behavior = this.f34924a) != null && behavior.mo26280k(coordinatorLayout, view, view2));
        }

        /* JADX INFO: renamed from: c */
        boolean m26301c() {
            if (this.f34924a == null) {
                this.f34936m = false;
            }
            return this.f34936m;
        }

        /* JADX INFO: renamed from: d */
        View m26302d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f34929f == -1) {
                this.f34935l = null;
                this.f34934k = null;
                return null;
            }
            if (this.f34934k == null || !m26298t(view, coordinatorLayout)) {
                m26296n(view, coordinatorLayout);
            }
            return this.f34934k;
        }

        /* JADX INFO: renamed from: e */
        public int m26303e() {
            return this.f34929f;
        }

        /* JADX INFO: renamed from: f */
        public Behavior m26304f() {
            return this.f34924a;
        }

        /* JADX INFO: renamed from: g */
        boolean m26305g() {
            return this.f34939p;
        }

        /* JADX INFO: renamed from: h */
        Rect m26306h() {
            return this.f34940q;
        }

        /* JADX INFO: renamed from: i */
        boolean m26307i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z2 = this.f34936m;
            if (z2) {
                return true;
            }
            Behavior behavior = this.f34924a;
            boolean zM26276g = (behavior != null ? behavior.m26276g(coordinatorLayout, view) : false) | z2;
            this.f34936m = zM26276g;
            return zM26276g;
        }

        /* JADX INFO: renamed from: j */
        boolean m26308j(int i3) {
            if (i3 == 0) {
                return this.f34937n;
            }
            if (i3 != 1) {
                return false;
            }
            return this.f34938o;
        }

        /* JADX INFO: renamed from: k */
        void m26309k() {
            this.f34939p = false;
        }

        /* JADX INFO: renamed from: l */
        void m26310l(int i3) {
            m26315r(i3, false);
        }

        /* JADX INFO: renamed from: m */
        void m26311m() {
            this.f34936m = false;
        }

        /* JADX INFO: renamed from: o */
        public void m26312o(Behavior behavior) {
            Behavior behavior2 = this.f34924a;
            if (behavior2 != behavior) {
                if (behavior2 != null) {
                    behavior2.mo26285p();
                }
                this.f34924a = behavior;
                this.f34941r = null;
                this.f34925b = true;
                if (behavior != null) {
                    behavior.mo26282m(this);
                }
            }
        }

        /* JADX INFO: renamed from: p */
        void m26313p(boolean z2) {
            this.f34939p = z2;
        }

        /* JADX INFO: renamed from: q */
        void m26314q(Rect rect) {
            this.f34940q.set(rect);
        }

        /* JADX INFO: renamed from: r */
        void m26315r(int i3, boolean z2) {
            if (i3 == 0) {
                this.f34937n = z2;
            } else {
                if (i3 != 1) {
                    return;
                }
                this.f34938o = z2;
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    class OnPreDrawListener implements ViewTreeObserver.OnPreDrawListener {
        OnPreDrawListener() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m26249L(0);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: d */
        SparseArray f34943d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i3 = parcel.readInt();
            int[] iArr = new int[i3];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f34943d = new SparseArray(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                this.f34943d.append(iArr[i4], parcelableArray[i4]);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            SparseArray sparseArray = this.f34943d;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i4 = 0; i4 < size; i4++) {
                iArr[i4] = this.f34943d.keyAt(i4);
                parcelableArr[i4] = (Parcelable) this.f34943d.valueAt(i4);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i3);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class ViewElevationComparator implements Comparator<View> {
        ViewElevationComparator() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fM27896S = ViewCompat.m27896S(view);
            float fM27896S2 = ViewCompat.m27896S(view2);
            if (fM27896S > fM27896S2) {
                return -1;
            }
            return fM27896S < fM27896S2 ? 1 : 0;
        }
    }

    static {
        Package r2 = CoordinatorLayout.class.getPackage();
        f34898w = r2 != null ? r2.getName() : null;
        f34901z = new ViewElevationComparator();
        f34899x = new Class[]{Context.class, AttributeSet.class};
        f34900y = new ThreadLocal();
        f34897A = new Pools.SynchronizedPool(12);
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f34879a);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f34902b = new ArrayList();
        this.f34903c = new DirectedAcyclicGraph();
        this.f34904d = new ArrayList();
        this.f34905f = new ArrayList();
        this.f34907h = new int[2];
        this.f34908i = new int[2];
        this.f34921v = new NestedScrollingParentHelper(this);
        TypedArray typedArrayObtainStyledAttributes = i3 == 0 ? context.obtainStyledAttributes(attributeSet, R.styleable.f34882b, 0, R.style.f34880a) : context.obtainStyledAttributes(attributeSet, R.styleable.f34882b, i3, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            if (i3 == 0) {
                saveAttributeDataForStyleable(context, R.styleable.f34882b, attributeSet, typedArrayObtainStyledAttributes, 0, R.style.f34880a);
            } else {
                saveAttributeDataForStyleable(context, R.styleable.f34882b, attributeSet, typedArrayObtainStyledAttributes, i3, 0);
            }
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f34883c, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f34911l = resources.getIntArray(resourceId);
            float f3 = resources.getDisplayMetrics().density;
            int length = this.f34911l.length;
            for (int i4 = 0; i4 < length; i4++) {
                int[] iArr = this.f34911l;
                iArr[i4] = (int) (iArr[i4] * f3);
            }
        }
        this.f34918s = typedArrayObtainStyledAttributes.getDrawable(R.styleable.f34884d);
        typedArrayObtainStyledAttributes.recycle();
        m26239b0();
        super.setOnHierarchyChangeListener(new HierarchyChangeListener());
        if (ViewCompat.m27866D(this) == 0) {
            ViewCompat.m27873G0(this, 1);
        }
    }

    /* JADX INFO: renamed from: A */
    private int m26222A(int i3) {
        int[] iArr = this.f34911l;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i3);
            return 0;
        }
        if (i3 >= 0 && i3 < iArr.length) {
            return iArr[i3];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i3 + " out of range for " + this);
        return 0;
    }

    /* JADX INFO: renamed from: D */
    private void m26223D(List list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i3) : i3));
        }
        Comparator comparator = f34901z;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* JADX INFO: renamed from: E */
    private boolean m26224E(View view) {
        return this.f34903c.m26330j(view);
    }

    /* JADX INFO: renamed from: G */
    private void m26225G(View view, int i3) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rectM26240e = m26240e();
        rectM26240e.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        if (this.f34916q != null && ViewCompat.m27864C(this) && !ViewCompat.m27864C(view)) {
            rectM26240e.left += this.f34916q.m28195k();
            rectM26240e.top += this.f34916q.m28197m();
            rectM26240e.right -= this.f34916q.m28196l();
            rectM26240e.bottom -= this.f34916q.m28194j();
        }
        Rect rectM26240e2 = m26240e();
        GravityCompat.m27751a(m26235W(layoutParams.f34926c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectM26240e, rectM26240e2, i3);
        view.layout(rectM26240e2.left, rectM26240e2.top, rectM26240e2.right, rectM26240e2.bottom);
        m26232S(rectM26240e);
        m26232S(rectM26240e2);
    }

    /* JADX INFO: renamed from: H */
    private void m26226H(View view, View view2, int i3) {
        Rect rectM26240e = m26240e();
        Rect rectM26240e2 = m26240e();
        try {
            m26264x(view2, rectM26240e);
            m26265y(view, i3, rectM26240e, rectM26240e2);
            view.layout(rectM26240e2.left, rectM26240e2.top, rectM26240e2.right, rectM26240e2.bottom);
        } finally {
            m26232S(rectM26240e);
            m26232S(rectM26240e2);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m26227I(View view, int i3, int i4) {
        int i5;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iM27752b = GravityCompat.m27752b(m26236X(layoutParams.f34926c), i4);
        int i6 = iM27752b & 7;
        int i7 = iM27752b & InterfaceC13347c3.d.b.f99519j;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i4 == 1) {
            i3 = width - i3;
        }
        int iM26222A = m26222A(i3) - measuredWidth;
        if (i6 == 1) {
            iM26222A += measuredWidth / 2;
        } else if (i6 == 5) {
            iM26222A += measuredWidth;
        }
        if (i7 != 16) {
            i5 = i7 != 80 ? 0 : measuredHeight;
        } else {
            i5 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, Math.min(iM26222A, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, Math.min(i5, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    /* JADX INFO: renamed from: J */
    private void m26228J(View view, Rect rect, int i3) {
        boolean z2;
        boolean z3;
        int width;
        int i4;
        int i5;
        int i6;
        int height;
        int i7;
        int i8;
        int i9;
        if (ViewCompat.m27910Z(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Behavior behaviorM26304f = layoutParams.m26304f();
            Rect rectM26240e = m26240e();
            Rect rectM26240e2 = m26240e();
            rectM26240e2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (behaviorM26304f == null || !behaviorM26304f.mo26277h(this, view, rectM26240e)) {
                rectM26240e.set(rectM26240e2);
            } else if (!rectM26240e2.contains(rectM26240e)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectM26240e.toShortString() + " | Bounds:" + rectM26240e2.toShortString());
            }
            m26232S(rectM26240e2);
            if (rectM26240e.isEmpty()) {
                m26232S(rectM26240e);
                return;
            }
            int iM27752b = GravityCompat.m27752b(layoutParams.f34931h, i3);
            boolean z4 = true;
            if ((iM27752b & 48) != 48 || (i8 = (rectM26240e.top - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - layoutParams.f34933j) >= (i9 = rect.top)) {
                z2 = false;
            } else {
                m26238Z(view, i9 - i8);
                z2 = true;
            }
            if ((iM27752b & 80) == 80 && (height = ((getHeight() - rectM26240e.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + layoutParams.f34933j) < (i7 = rect.bottom)) {
                m26238Z(view, height - i7);
                z2 = true;
            }
            if (!z2) {
                m26238Z(view, 0);
            }
            if ((iM27752b & 3) != 3 || (i5 = (rectM26240e.left - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - layoutParams.f34932i) >= (i6 = rect.left)) {
                z3 = false;
            } else {
                m26237Y(view, i6 - i5);
                z3 = true;
            }
            if ((iM27752b & 5) != 5 || (width = ((getWidth() - rectM26240e.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + layoutParams.f34932i) >= (i4 = rect.right)) {
                z4 = z3;
            } else {
                m26237Y(view, width - i4);
            }
            if (!z4) {
                m26237Y(view, 0);
            }
            m26232S(rectM26240e);
        }
    }

    /* JADX INFO: renamed from: O */
    static Behavior m26229O(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f34898w;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal threadLocal = f34900y;
            Map map = (Map) threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f34899x);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (Behavior) constructor.newInstance(context, attributeSet);
        } catch (Exception e3) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e3);
        }
    }

    /* JADX INFO: renamed from: P */
    private boolean m26230P(MotionEvent motionEvent, int i3) {
        int actionMasked = motionEvent.getActionMasked();
        List list = this.f34904d;
        m26223D(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zMo26286q = false;
        boolean z2 = false;
        for (int i4 = 0; i4 < size; i4++) {
            View view = (View) list.get(i4);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Behavior behaviorM26304f = layoutParams.m26304f();
            if (!(zMo26286q || z2) || actionMasked == 0) {
                if (!zMo26286q && behaviorM26304f != null) {
                    if (i3 == 0) {
                        zMo26286q = behaviorM26304f.mo26286q(this, view, motionEvent);
                    } else if (i3 == 1) {
                        zMo26286q = behaviorM26304f.mo26275J(this, view, motionEvent);
                    }
                    if (zMo26286q) {
                        this.f34912m = view;
                    }
                }
                boolean zM26301c = layoutParams.m26301c();
                boolean zM26307i = layoutParams.m26307i(this, view);
                z2 = zM26307i && !zM26301c;
                if (zM26307i && !z2) {
                    break;
                }
            } else if (behaviorM26304f != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i3 == 0) {
                    behaviorM26304f.mo26286q(this, view, motionEventObtain);
                } else if (i3 == 1) {
                    behaviorM26304f.mo26275J(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zMo26286q;
    }

    /* JADX INFO: renamed from: Q */
    private void m26231Q() {
        this.f34902b.clear();
        this.f34903c.m26325c();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            LayoutParams layoutParamsM26246C = m26246C(childAt);
            layoutParamsM26246C.m26302d(this, childAt);
            this.f34903c.m26324b(childAt);
            for (int i4 = 0; i4 < childCount; i4++) {
                if (i4 != i3) {
                    View childAt2 = getChildAt(i4);
                    if (layoutParamsM26246C.m26300b(this, childAt, childAt2)) {
                        if (!this.f34903c.m26326d(childAt2)) {
                            this.f34903c.m26324b(childAt2);
                        }
                        this.f34903c.m26323a(childAt2, childAt);
                    }
                }
            }
        }
        this.f34902b.addAll(this.f34903c.m26329i());
        Collections.reverse(this.f34902b);
    }

    /* JADX INFO: renamed from: S */
    private static void m26232S(Rect rect) {
        rect.setEmpty();
        f34897A.mo27661b(rect);
    }

    /* JADX INFO: renamed from: U */
    private void m26233U(boolean z2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            Behavior behaviorM26304f = ((LayoutParams) childAt.getLayoutParams()).m26304f();
            if (behaviorM26304f != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z2) {
                    behaviorM26304f.mo26286q(this, childAt, motionEventObtain);
                } else {
                    behaviorM26304f.mo26275J(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            ((LayoutParams) getChildAt(i4).getLayoutParams()).m26311m();
        }
        this.f34912m = null;
        this.f34909j = false;
    }

    /* JADX INFO: renamed from: V */
    private static int m26234V(int i3) {
        if (i3 == 0) {
            return 17;
        }
        return i3;
    }

    /* JADX INFO: renamed from: W */
    private static int m26235W(int i3) {
        if ((i3 & 7) == 0) {
            i3 |= 8388611;
        }
        return (i3 & InterfaceC13347c3.d.b.f99519j) == 0 ? i3 | 48 : i3;
    }

    /* JADX INFO: renamed from: X */
    private static int m26236X(int i3) {
        if (i3 == 0) {
            return 8388661;
        }
        return i3;
    }

    /* JADX INFO: renamed from: Y */
    private void m26237Y(View view, int i3) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i4 = layoutParams.f34932i;
        if (i4 != i3) {
            ViewCompat.m27924f0(view, i3 - i4);
            layoutParams.f34932i = i3;
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m26238Z(View view, int i3) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i4 = layoutParams.f34933j;
        if (i4 != i3) {
            ViewCompat.m27926g0(view, i3 - i4);
            layoutParams.f34933j = i3;
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m26239b0() {
        if (!ViewCompat.m27864C(this)) {
            ViewCompat.m27887N0(this, null);
            return;
        }
        if (this.f34920u == null) {
            this.f34920u = new OnApplyWindowInsetsListener() { // from class: androidx.coordinatorlayout.widget.CoordinatorLayout.1
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                /* JADX INFO: renamed from: a */
                public WindowInsetsCompat mo721a(View view, WindowInsetsCompat windowInsetsCompat) {
                    return CoordinatorLayout.this.m26254a0(windowInsetsCompat);
                }
            };
        }
        ViewCompat.m27887N0(this, this.f34920u);
        setSystemUiVisibility(1280);
    }

    /* JADX INFO: renamed from: e */
    private static Rect m26240e() {
        Rect rect = (Rect) f34897A.mo27660a();
        return rect == null ? new Rect() : rect;
    }

    /* JADX INFO: renamed from: g */
    private static int m26241g(int i3, int i4, int i5) {
        if (i3 < i4) {
            return i4;
        }
        return i3 > i5 ? i5 : i3;
    }

    /* JADX INFO: renamed from: k */
    private void m26242k(LayoutParams layoutParams, Rect rect, int i3, int i4) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i3) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i4) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
        rect.set(iMax, iMax2, i3 + iMax, i4 + iMax2);
    }

    /* JADX INFO: renamed from: m */
    private WindowInsetsCompat m26243m(WindowInsetsCompat windowInsetsCompat) {
        Behavior behaviorM26304f;
        if (windowInsetsCompat.m28200q()) {
            return windowInsetsCompat;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (ViewCompat.m27864C(childAt) && (behaviorM26304f = ((LayoutParams) childAt.getLayoutParams()).m26304f()) != null) {
                windowInsetsCompat = behaviorM26304f.m26281l(this, childAt, windowInsetsCompat);
                if (windowInsetsCompat.m28200q()) {
                    break;
                }
            }
        }
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: z */
    private void m26244z(View view, int i3, Rect rect, Rect rect2, LayoutParams layoutParams, int i4, int i5) {
        int iWidth;
        int iHeight;
        int iM27752b = GravityCompat.m27752b(m26234V(layoutParams.f34926c), i3);
        int iM27752b2 = GravityCompat.m27752b(m26235W(layoutParams.f34927d), i3);
        int i6 = iM27752b & 7;
        int i7 = iM27752b & InterfaceC13347c3.d.b.f99519j;
        int i8 = iM27752b2 & 7;
        int i9 = iM27752b2 & InterfaceC13347c3.d.b.f99519j;
        if (i8 != 1) {
            iWidth = i8 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i9 != 16) {
            iHeight = i9 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i6 == 1) {
            iWidth -= i4 / 2;
        } else if (i6 != 5) {
            iWidth -= i4;
        }
        if (i7 == 16) {
            iHeight -= i5 / 2;
        } else if (i7 != 80) {
            iHeight -= i5;
        }
        rect2.set(iWidth, iHeight, i4 + iWidth, i5 + iHeight);
    }

    /* JADX INFO: renamed from: B */
    void m26245B(View view, Rect rect) {
        rect.set(((LayoutParams) view.getLayoutParams()).m26306h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    LayoutParams m26246C(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.f34925b) {
            if (view instanceof AttachedBehavior) {
                Behavior behavior = ((AttachedBehavior) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                layoutParams.m26312o(behavior);
                layoutParams.f34925b = true;
            } else {
                DefaultBehavior defaultBehavior = null;
                for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    defaultBehavior = (DefaultBehavior) superclass.getAnnotation(DefaultBehavior.class);
                    if (defaultBehavior != null) {
                        break;
                    }
                }
                if (defaultBehavior != null) {
                    try {
                        layoutParams.m26312o((Behavior) defaultBehavior.value().getDeclaredConstructor(null).newInstance(null));
                    } catch (Exception e3) {
                        Log.e("CoordinatorLayout", "Default behavior class " + defaultBehavior.value().getName() + " could not be instantiated. Did you forget a default constructor?", e3);
                    }
                }
                layoutParams.f34925b = true;
            }
        }
        return layoutParams;
    }

    /* JADX INFO: renamed from: F */
    public boolean m26247F(View view, int i3, int i4) {
        Rect rectM26240e = m26240e();
        m26264x(view, rectM26240e);
        try {
            return rectM26240e.contains(i3, i4);
        } finally {
            m26232S(rectM26240e);
        }
    }

    /* JADX INFO: renamed from: K */
    void m26248K(View view, int i3) {
        Behavior behaviorM26304f;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (layoutParams.f34934k != null) {
            Rect rectM26240e = m26240e();
            Rect rectM26240e2 = m26240e();
            Rect rectM26240e3 = m26240e();
            m26264x(layoutParams.f34934k, rectM26240e);
            m26261u(view, false, rectM26240e2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m26244z(view, i3, rectM26240e, rectM26240e3, layoutParams, measuredWidth, measuredHeight);
            boolean z2 = (rectM26240e3.left == rectM26240e2.left && rectM26240e3.top == rectM26240e2.top) ? false : true;
            m26242k(layoutParams, rectM26240e3, measuredWidth, measuredHeight);
            int i4 = rectM26240e3.left - rectM26240e2.left;
            int i5 = rectM26240e3.top - rectM26240e2.top;
            if (i4 != 0) {
                ViewCompat.m27924f0(view, i4);
            }
            if (i5 != 0) {
                ViewCompat.m27926g0(view, i5);
            }
            if (z2 && (behaviorM26304f = layoutParams.m26304f()) != null) {
                behaviorM26304f.mo26283n(this, view, layoutParams.f34934k);
            }
            m26232S(rectM26240e);
            m26232S(rectM26240e2);
            m26232S(rectM26240e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX INFO: renamed from: L */
    final void m26249L(int i3) {
        int i4;
        Behavior behaviorM26304f;
        boolean zMo26283n;
        int iM27870F = ViewCompat.m27870F(this);
        int size = this.f34902b.size();
        Rect rectM26240e = m26240e();
        Rect rectM26240e2 = m26240e();
        Rect rectM26240e3 = m26240e();
        for (int i5 = 0; i5 < size; i5++) {
            View view = (View) this.f34902b.get(i5);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (i3 != 0 || view.getVisibility() != 8) {
                for (int i6 = 0; i6 < i5; i6++) {
                    if (layoutParams.f34935l == ((View) this.f34902b.get(i6))) {
                        m26248K(view, iM27870F);
                    }
                }
                m26261u(view, true, rectM26240e2);
                if (layoutParams.f34930g != 0 && !rectM26240e2.isEmpty()) {
                    int iM27752b = GravityCompat.m27752b(layoutParams.f34930g, iM27870F);
                    int i7 = iM27752b & InterfaceC13347c3.d.b.f99519j;
                    if (i7 == 48) {
                        rectM26240e.top = Math.max(rectM26240e.top, rectM26240e2.bottom);
                    } else if (i7 == 80) {
                        rectM26240e.bottom = Math.max(rectM26240e.bottom, getHeight() - rectM26240e2.top);
                    }
                    int i8 = iM27752b & 7;
                    if (i8 == 3) {
                        rectM26240e.left = Math.max(rectM26240e.left, rectM26240e2.right);
                    } else if (i8 == 5) {
                        rectM26240e.right = Math.max(rectM26240e.right, getWidth() - rectM26240e2.left);
                    }
                }
                if (layoutParams.f34931h != 0 && view.getVisibility() == 0) {
                    m26228J(view, rectM26240e, iM27870F);
                }
                if (i3 != 2) {
                    m26245B(view, rectM26240e3);
                    if (!rectM26240e3.equals(rectM26240e2)) {
                        m26252R(view, rectM26240e2);
                        for (i4 = i5 + 1; i4 < size; i4++) {
                            View view2 = (View) this.f34902b.get(i4);
                            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
                            behaviorM26304f = layoutParams2.m26304f();
                            if (behaviorM26304f == null && behaviorM26304f.mo26280k(this, view2, view)) {
                                if (i3 == 0 && layoutParams2.m26305g()) {
                                    layoutParams2.m26309k();
                                } else {
                                    if (i3 != 2) {
                                        zMo26283n = behaviorM26304f.mo26283n(this, view2, view);
                                    } else {
                                        behaviorM26304f.mo26284o(this, view2, view);
                                        zMo26283n = true;
                                    }
                                    if (i3 == 1) {
                                        layoutParams2.m26313p(zMo26283n);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i4 < size) {
                        View view3 = (View) this.f34902b.get(i4);
                        LayoutParams layoutParams3 = (LayoutParams) view3.getLayoutParams();
                        behaviorM26304f = layoutParams3.m26304f();
                        if (behaviorM26304f == null) {
                        }
                    }
                }
            }
        }
        m26232S(rectM26240e);
        m26232S(rectM26240e2);
        m26232S(rectM26240e3);
    }

    /* JADX INFO: renamed from: M */
    public void m26250M(View view, int i3) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (layoutParams.m26299a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = layoutParams.f34934k;
        if (view2 != null) {
            m26226H(view, view2, i3);
            return;
        }
        int i4 = layoutParams.f34928e;
        if (i4 >= 0) {
            m26227I(view, i4, i3);
        } else {
            m26225G(view, i3);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m26251N(View view, int i3, int i4, int i5, int i6) {
        measureChildWithMargins(view, i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: R */
    void m26252R(View view, Rect rect) {
        ((LayoutParams) view.getLayoutParams()).m26314q(rect);
    }

    /* JADX INFO: renamed from: T */
    void m26253T() {
        if (this.f34910k && this.f34914o != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f34914o);
        }
        this.f34915p = false;
    }

    /* JADX INFO: renamed from: a0 */
    final WindowInsetsCompat m26254a0(WindowInsetsCompat windowInsetsCompat) {
        if (ObjectsCompat.m27654a(this.f34916q, windowInsetsCompat)) {
            return windowInsetsCompat;
        }
        this.f34916q = windowInsetsCompat;
        boolean z2 = false;
        boolean z3 = windowInsetsCompat != null && windowInsetsCompat.m28197m() > 0;
        this.f34917r = z3;
        if (!z3 && getBackground() == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        WindowInsetsCompat windowInsetsCompatM26243m = m26243m(windowInsetsCompat);
        requestLayout();
        return windowInsetsCompatM26243m;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j3) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Behavior behavior = layoutParams.f34924a;
        if (behavior != null) {
            float fM26279j = behavior.m26279j(this, view);
            if (fM26279j > 0.0f) {
                if (this.f34906g == null) {
                    this.f34906g = new Paint();
                }
                this.f34906g.setColor(layoutParams.f34924a.m26278i(this, view));
                this.f34906g.setAlpha(m26241g(Math.round(fM26279j * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f34906g);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j3);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f34918s;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: f */
    void m26255f() {
        if (this.f34910k) {
            if (this.f34914o == null) {
                this.f34914o = new OnPreDrawListener();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f34914o);
        }
        this.f34915p = true;
    }

    @VisibleForTesting
    final List<View> getDependencySortedChildren() {
        m26231Q();
        return Collections.unmodifiableList(this.f34902b);
    }

    @RestrictTo
    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f34916q;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f34921v.m27824a();
    }

    @Nullable
    public Drawable getStatusBarBackground() {
        return this.f34918s;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: h */
    public void mo1237h(View view, View view2, int i3, int i4) {
        Behavior behaviorM26304f;
        this.f34921v.m27826c(view, view2, i3, i4);
        this.f34913n = view2;
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.m26308j(i4) && (behaviorM26304f = layoutParams.m26304f()) != null) {
                behaviorM26304f.m26267B(this, childAt, view, view2, i3, i4);
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: i */
    public void mo1238i(View view, int i3) {
        this.f34921v.m27828e(view, i3);
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.m26308j(i3)) {
                Behavior behaviorM26304f = layoutParams.m26304f();
                if (behaviorM26304f != null) {
                    behaviorM26304f.mo26274I(this, childAt, view, i3);
                }
                layoutParams.m26310l(i3);
                layoutParams.m26309k();
            }
        }
        this.f34913n = null;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: j */
    public void mo1239j(View view, int i3, int i4, int i5, int i6, int i7) {
        mo1243n(view, i3, i4, i5, i6, 0, this.f34908i);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: l */
    public void mo1241l(View view, int i3, int i4, int[] iArr, int i5) {
        Behavior behaviorM26304f;
        int childCount = getChildCount();
        boolean z2 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m26308j(i5) && (behaviorM26304f = layoutParams.m26304f()) != null) {
                    int[] iArr2 = this.f34907h;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behaviorM26304f.mo26292w(this, childAt, view, i3, i4, iArr2, i5);
                    int[] iArr3 = this.f34907h;
                    iMax = i3 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f34907h;
                    iMax2 = i4 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z2) {
            m26249L(1);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* JADX INFO: renamed from: n */
    public void mo1243n(View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        Behavior behaviorM26304f;
        int childCount = getChildCount();
        boolean z2 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m26308j(i7) && (behaviorM26304f = layoutParams.m26304f()) != null) {
                    int[] iArr2 = this.f34907h;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    behaviorM26304f.mo26295z(this, childAt, view, i3, i4, i5, i6, i7, iArr2);
                    int[] iArr3 = this.f34907h;
                    iMax = i5 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    iMax2 = i6 > 0 ? Math.max(iMax2, this.f34907h[1]) : Math.min(iMax2, this.f34907h[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z2) {
            m26249L(1);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: o */
    public boolean mo1244o(View view, View view2, int i3, int i4) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Behavior behaviorM26304f = layoutParams.m26304f();
                if (behaviorM26304f != null) {
                    boolean zMo26272G = behaviorM26304f.mo26272G(this, childAt, view, view2, i3, i4);
                    z2 |= zMo26272G;
                    layoutParams.m26315r(i4, zMo26272G);
                } else {
                    layoutParams.m26315r(i4, false);
                }
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m26233U(false);
        if (this.f34915p) {
            if (this.f34914o == null) {
                this.f34914o = new OnPreDrawListener();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f34914o);
        }
        if (this.f34916q == null && ViewCompat.m27864C(this)) {
            ViewCompat.m27950s0(this);
        }
        this.f34910k = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m26233U(false);
        if (this.f34915p && this.f34914o != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f34914o);
        }
        View view = this.f34913n;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f34910k = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f34917r || this.f34918s == null) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.f34916q;
        int iM28197m = windowInsetsCompat != null ? windowInsetsCompat.m28197m() : 0;
        if (iM28197m > 0) {
            this.f34918s.setBounds(0, 0, getWidth(), iM28197m);
            this.f34918s.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m26233U(true);
        }
        boolean zM26230P = m26230P(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m26233U(true);
        }
        return zM26230P;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        Behavior behaviorM26304f;
        int iM27870F = ViewCompat.m27870F(this);
        int size = this.f34902b.size();
        for (int i7 = 0; i7 < size; i7++) {
            View view = (View) this.f34902b.get(i7);
            if (view.getVisibility() != 8 && ((behaviorM26304f = ((LayoutParams) view.getLayoutParams()).m26304f()) == null || !behaviorM26304f.mo26287r(this, view, iM27870F))) {
                m26250M(view, iM27870F);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:46:0x011f  */
    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int i5;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        Behavior behaviorM26304f;
        LayoutParams layoutParams;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        m26231Q();
        m26257q();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int iM27870F = ViewCompat.m27870F(this);
        boolean z2 = iM27870F == 1;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        int i12 = paddingLeft + paddingRight;
        int i13 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z3 = this.f34916q != null && ViewCompat.m27864C(this);
        int size3 = this.f34902b.size();
        int i14 = suggestedMinimumWidth;
        int i15 = suggestedMinimumHeight;
        int iCombineMeasuredStates = 0;
        int i16 = 0;
        while (i16 < size3) {
            View view = (View) this.f34902b.get(i16);
            if (view.getVisibility() == 8) {
                i10 = i16;
                i7 = size3;
                i8 = paddingLeft;
            } else {
                LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
                int i17 = layoutParams2.f34928e;
                if (i17 < 0 || mode == 0) {
                    i5 = iCombineMeasuredStates;
                } else {
                    int iM26222A = m26222A(i17);
                    int iM27752b = GravityCompat.m27752b(m26236X(layoutParams2.f34926c), iM27870F) & 7;
                    i5 = iCombineMeasuredStates;
                    if ((iM27752b == 3 && !z2) || (iM27752b == 5 && z2)) {
                        iMax = Math.max(0, (size - paddingRight) - iM26222A);
                    } else if ((iM27752b == 5 && !z2) || (iM27752b == 3 && z2)) {
                        iMax = Math.max(0, iM26222A - paddingLeft);
                    }
                    if (z3 || ViewCompat.m27864C(view)) {
                        iMakeMeasureSpec = i3;
                        iMakeMeasureSpec2 = i4;
                    } else {
                        int iM28195k = this.f34916q.m28195k() + this.f34916q.m28196l();
                        int iM28197m = this.f34916q.m28197m() + this.f34916q.m28194j();
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iM28195k, mode);
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iM28197m, mode2);
                    }
                    behaviorM26304f = layoutParams2.m26304f();
                    if (behaviorM26304f != null) {
                        layoutParams = layoutParams2;
                        i9 = i5;
                        i10 = i16;
                        i6 = i15;
                        i8 = paddingLeft;
                        i11 = i14;
                        i7 = size3;
                        if (!behaviorM26304f.mo26288s(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0)) {
                        }
                        LayoutParams layoutParams3 = layoutParams;
                        int iMax2 = Math.max(i11, i12 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin);
                        int iMax3 = Math.max(i6, i13 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i9, view.getMeasuredState());
                        i14 = iMax2;
                        i15 = iMax3;
                    } else {
                        layoutParams = layoutParams2;
                        i6 = i15;
                        i7 = size3;
                        i8 = paddingLeft;
                        i9 = i5;
                        i10 = i16;
                        i11 = i14;
                    }
                    m26251N(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                    LayoutParams layoutParams4 = layoutParams;
                    int iMax4 = Math.max(i11, i12 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin);
                    int iMax5 = Math.max(i6, i13 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i9, view.getMeasuredState());
                    i14 = iMax4;
                    i15 = iMax5;
                }
                iMax = 0;
                if (z3) {
                    iMakeMeasureSpec = i3;
                    iMakeMeasureSpec2 = i4;
                } else {
                    iMakeMeasureSpec = i3;
                    iMakeMeasureSpec2 = i4;
                }
                behaviorM26304f = layoutParams2.m26304f();
                if (behaviorM26304f != null) {
                    layoutParams = layoutParams2;
                    i9 = i5;
                    i10 = i16;
                    i6 = i15;
                    i8 = paddingLeft;
                    i11 = i14;
                    i7 = size3;
                    if (!behaviorM26304f.mo26288s(this, view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0)) {
                    }
                    LayoutParams layoutParams5 = layoutParams;
                    int iMax6 = Math.max(i11, i12 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams5).rightMargin);
                    int iMax7 = Math.max(i6, i13 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i9, view.getMeasuredState());
                    i14 = iMax6;
                    i15 = iMax7;
                } else {
                    layoutParams = layoutParams2;
                    i6 = i15;
                    i7 = size3;
                    i8 = paddingLeft;
                    i9 = i5;
                    i10 = i16;
                    i11 = i14;
                }
                m26251N(view, iMakeMeasureSpec, iMax, iMakeMeasureSpec2, 0);
                LayoutParams layoutParams6 = layoutParams;
                int iMax8 = Math.max(i11, i12 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams6).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams6).rightMargin);
                int iMax9 = Math.max(i6, i13 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i9, view.getMeasuredState());
                i14 = iMax8;
                i15 = iMax9;
            }
            i16 = i10 + 1;
            paddingLeft = i8;
            size3 = i7;
        }
        int i18 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(i14, i3, (-16777216) & i18), View.resolveSizeAndState(i15, i4, i18 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f3, float f4, boolean z2) {
        Behavior behaviorM26304f;
        int childCount = getChildCount();
        boolean zM26289t = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m26308j(0) && (behaviorM26304f = layoutParams.m26304f()) != null) {
                    zM26289t |= behaviorM26304f.m26289t(this, childAt, view, f3, f4, z2);
                }
            }
        }
        if (zM26289t) {
            m26249L(1);
        }
        return zM26289t;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f3, float f4) {
        Behavior behaviorM26304f;
        int childCount = getChildCount();
        boolean zMo26290u = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m26308j(0) && (behaviorM26304f = layoutParams.m26304f()) != null) {
                    zMo26290u |= behaviorM26304f.mo26290u(this, childAt, view, f3, f4);
                }
            }
        }
        return zMo26290u;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i3, int i4, int[] iArr) {
        mo1241l(view, i3, i4, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i3, int i4, int i5, int i6) {
        mo1239j(view, i3, i4, i5, i6, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i3) {
        mo1237h(view, view2, i3, 0);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        SparseArray sparseArray = savedState.f34943d;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            Behavior behaviorM26304f = m26246C(childAt).m26304f();
            if (id != -1 && behaviorM26304f != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                behaviorM26304f.mo26269D(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableMo26270E;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            int id = childAt.getId();
            Behavior behaviorM26304f = ((LayoutParams) childAt.getLayoutParams()).m26304f();
            if (id != -1 && behaviorM26304f != null && (parcelableMo26270E = behaviorM26304f.mo26270E(this, childAt)) != null) {
                sparseArray.append(id, parcelableMo26270E);
            }
        }
        savedState.f34943d = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i3) {
        return mo1244o(view, view2, i3, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo1238i(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
      0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM26230P;
        boolean zMo26275J;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f34912m == null) {
            zM26230P = m26230P(motionEvent, 1);
            if (!zM26230P) {
                zMo26275J = false;
            }
            motionEventObtain = null;
            if (this.f34912m == null) {
                zMo26275J |= super.onTouchEvent(motionEvent);
            } else if (zM26230P) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                m26233U(false);
            }
            return zMo26275J;
        }
        zM26230P = false;
        Behavior behaviorM26304f = ((LayoutParams) this.f34912m.getLayoutParams()).m26304f();
        if (behaviorM26304f != null) {
            zMo26275J = behaviorM26304f.mo26275J(this, this.f34912m, motionEvent);
        } else {
            zMo26275J = false;
        }
        motionEventObtain = null;
        if (this.f34912m == null) {
            zMo26275J |= super.onTouchEvent(motionEvent);
        } else if (zM26230P) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked != 1) {
            m26233U(false);
        } else {
            m26233U(false);
        }
        return zMo26275J;
    }

    /* JADX INFO: renamed from: p */
    public void m26256p(View view) {
        List listM26327g = this.f34903c.m26327g(view);
        if (listM26327g == null || listM26327g.isEmpty()) {
            return;
        }
        for (int i3 = 0; i3 < listM26327g.size(); i3++) {
            View view2 = (View) listM26327g.get(i3);
            Behavior behaviorM26304f = ((LayoutParams) view2.getLayoutParams()).m26304f();
            if (behaviorM26304f != null) {
                behaviorM26304f.mo26283n(this, view2, view);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    void m26257q() {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            if (m26224E(getChildAt(i3))) {
                z2 = true;
                break;
            }
        }
        if (z2 != this.f34915p) {
            if (z2) {
                m26255f();
            } else {
                m26253T();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        Behavior behaviorM26304f = ((LayoutParams) view.getLayoutParams()).m26304f();
        if (behaviorM26304f == null || !behaviorM26304f.mo26268C(this, view, rect, z2)) {
            return super.requestChildRectangleOnScreen(view, rect, z2);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z2) {
        super.requestDisallowInterceptTouchEvent(z2);
        if (!z2 || this.f34909j) {
            return;
        }
        m26233U(false);
        this.f34909j = true;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z2) {
        super.setFitsSystemWindows(z2);
        m26239b0();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f34919t = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f34918s;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f34918s = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f34918s.setState(getDrawableState());
                }
                DrawableCompat.m27194m(this.f34918s, ViewCompat.m27870F(this));
                this.f34918s.setVisible(getVisibility() == 0, false);
                this.f34918s.setCallback(this);
            }
            ViewCompat.m27938m0(this);
        }
    }

    public void setStatusBarBackgroundColor(@ColorInt int i3) {
        setStatusBarBackground(new ColorDrawable(i3));
    }

    public void setStatusBarBackgroundResource(@DrawableRes int i3) {
        setStatusBarBackground(i3 != 0 ? ContextCompat.getDrawable(getContext(), i3) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z2 = i3 == 0;
        Drawable drawable = this.f34918s;
        if (drawable == null || drawable.isVisible() == z2) {
            return;
        }
        this.f34918s.setVisible(z2, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: u */
    void m26261u(View view, boolean z2, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z2) {
            m26264x(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: renamed from: v */
    public List m26262v(View view) {
        List listM26328h = this.f34903c.m26328h(view);
        this.f34905f.clear();
        if (listM26328h != null) {
            this.f34905f.addAll(listM26328h);
        }
        return this.f34905f;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f34918s;
    }

    /* JADX INFO: renamed from: w */
    public List m26263w(View view) {
        List listM26327g = this.f34903c.m26327g(view);
        this.f34905f.clear();
        if (listM26327g != null) {
            this.f34905f.addAll(listM26327g);
        }
        return this.f34905f;
    }

    /* JADX INFO: renamed from: x */
    void m26264x(View view, Rect rect) {
        ViewGroupUtils.m26331a(this, view, rect);
    }

    /* JADX INFO: renamed from: y */
    void m26265y(View view, int i3, Rect rect, Rect rect2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m26244z(view, i3, rect, rect2, layoutParams, measuredWidth, measuredHeight);
        m26242k(layoutParams, rect2, measuredWidth, measuredHeight);
    }
}
