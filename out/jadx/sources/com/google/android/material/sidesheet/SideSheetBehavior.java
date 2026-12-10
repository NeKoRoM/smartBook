package com.google.android.material.sidesheet;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import androidx.view.BackEventCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.motion.MaterialSideContainerBackHelper;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements Sheet<SideSheetCallback> {

    /* JADX INFO: renamed from: B */
    private static final int f84432B = R.string.f81540e0;

    /* JADX INFO: renamed from: C */
    private static final int f84433C = R.style.f81562A;

    /* JADX INFO: renamed from: A */
    private final ViewDragHelper.Callback f84434A;

    /* JADX INFO: renamed from: b */
    private SheetDelegate f84435b;

    /* JADX INFO: renamed from: c */
    private float f84436c;

    /* JADX INFO: renamed from: d */
    private MaterialShapeDrawable f84437d;

    /* JADX INFO: renamed from: f */
    private ColorStateList f84438f;

    /* JADX INFO: renamed from: g */
    private ShapeAppearanceModel f84439g;

    /* JADX INFO: renamed from: h */
    private final StateSettlingTracker f84440h;

    /* JADX INFO: renamed from: i */
    private float f84441i;

    /* JADX INFO: renamed from: j */
    private boolean f84442j;

    /* JADX INFO: renamed from: k */
    private int f84443k;

    /* JADX INFO: renamed from: l */
    private int f84444l;

    /* JADX INFO: renamed from: m */
    private ViewDragHelper f84445m;

    /* JADX INFO: renamed from: n */
    private boolean f84446n;

    /* JADX INFO: renamed from: o */
    private float f84447o;

    /* JADX INFO: renamed from: p */
    private int f84448p;

    /* JADX INFO: renamed from: q */
    private int f84449q;

    /* JADX INFO: renamed from: r */
    private int f84450r;

    /* JADX INFO: renamed from: s */
    private int f84451s;

    /* JADX INFO: renamed from: t */
    private WeakReference f84452t;

    /* JADX INFO: renamed from: u */
    private WeakReference f84453u;

    /* JADX INFO: renamed from: v */
    private int f84454v;

    /* JADX INFO: renamed from: w */
    private VelocityTracker f84455w;

    /* JADX INFO: renamed from: x */
    private MaterialSideContainerBackHelper f84456x;

    /* JADX INFO: renamed from: y */
    private int f84457y;

    /* JADX INFO: renamed from: z */
    private final Set f84458z;

    /* JADX INFO: loaded from: classes13.dex */
    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.sidesheet.SideSheetBehavior.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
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
        final int f84461d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f84461d = parcel.readInt();
        }

        public SavedState(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.f84461d = sideSheetBehavior.f84443k;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f84461d);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class StateSettlingTracker {

        /* JADX INFO: renamed from: a */
        private int f84462a;

        /* JADX INFO: renamed from: b */
        private boolean f84463b;

        /* JADX INFO: renamed from: c */
        private final Runnable f84464c = new Runnable() { // from class: com.google.android.material.sidesheet.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f84478b.m77845c();
            }
        };

        StateSettlingTracker() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void m77845c() {
            this.f84463b = false;
            if (SideSheetBehavior.this.f84445m != null && SideSheetBehavior.this.f84445m.m28931n(true)) {
                m77846b(this.f84462a);
            } else if (SideSheetBehavior.this.f84443k == 2) {
                SideSheetBehavior.this.m77826M0(this.f84462a);
            }
        }

        /* JADX INFO: renamed from: b */
        void m77846b(int i3) {
            if (SideSheetBehavior.this.f84452t == null || SideSheetBehavior.this.f84452t.get() == null) {
                return;
            }
            this.f84462a = i3;
            if (this.f84463b) {
                return;
            }
            ViewCompat.m27940n0((View) SideSheetBehavior.this.f84452t.get(), this.f84464c);
            this.f84463b = true;
        }
    }

    public SideSheetBehavior() {
        this.f84440h = new StateSettlingTracker();
        this.f84442j = true;
        this.f84443k = 5;
        this.f84444l = 5;
        this.f84447o = 0.1f;
        this.f84454v = -1;
        this.f84458z = new LinkedHashSet();
        this.f84434A = new ViewDragHelper.Callback() { // from class: com.google.android.material.sidesheet.SideSheetBehavior.1
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: a */
            public int mo28936a(View view, int i3, int i4) {
                return MathUtils.m27402b(i3, SideSheetBehavior.this.f84435b.mo77748g(), SideSheetBehavior.this.f84435b.mo77747f());
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: b */
            public int mo28937b(View view, int i3, int i4) {
                return view.getTop();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: d */
            public int mo28939d(View view) {
                return SideSheetBehavior.this.f84448p + SideSheetBehavior.this.m77835o0();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: j */
            public void mo28945j(int i3) {
                if (i3 == 1 && SideSheetBehavior.this.f84442j) {
                    SideSheetBehavior.this.m77826M0(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: k */
            public void mo28946k(View view, int i3, int i4, int i5, int i6) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                View viewM77831j0 = SideSheetBehavior.this.m77831j0();
                if (viewM77831j0 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM77831j0.getLayoutParams()) != null) {
                    SideSheetBehavior.this.f84435b.mo77757p(marginLayoutParams, view.getLeft(), view.getRight());
                    viewM77831j0.setLayoutParams(marginLayoutParams);
                }
                SideSheetBehavior.this.m77812d0(view, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: l */
            public void mo28947l(View view, float f3, float f4) {
                int iM77808Z = SideSheetBehavior.this.m77808Z(view, f3, f4);
                SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                sideSheetBehavior.m77797R0(view, iM77808Z, sideSheetBehavior.m77828Q0());
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: m */
            public boolean mo28948m(View view, int i3) {
                return (SideSheetBehavior.this.f84443k == 1 || SideSheetBehavior.this.f84452t == null || SideSheetBehavior.this.f84452t.get() != view) ? false : true;
            }
        };
    }

    public SideSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f84440h = new StateSettlingTracker();
        this.f84442j = true;
        this.f84443k = 5;
        this.f84444l = 5;
        this.f84447o = 0.1f;
        this.f84454v = -1;
        this.f84458z = new LinkedHashSet();
        this.f84434A = new ViewDragHelper.Callback() { // from class: com.google.android.material.sidesheet.SideSheetBehavior.1
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: a */
            public int mo28936a(View view, int i3, int i4) {
                return MathUtils.m27402b(i3, SideSheetBehavior.this.f84435b.mo77748g(), SideSheetBehavior.this.f84435b.mo77747f());
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: b */
            public int mo28937b(View view, int i3, int i4) {
                return view.getTop();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: d */
            public int mo28939d(View view) {
                return SideSheetBehavior.this.f84448p + SideSheetBehavior.this.m77835o0();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: j */
            public void mo28945j(int i3) {
                if (i3 == 1 && SideSheetBehavior.this.f84442j) {
                    SideSheetBehavior.this.m77826M0(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: k */
            public void mo28946k(View view, int i3, int i4, int i5, int i6) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                View viewM77831j0 = SideSheetBehavior.this.m77831j0();
                if (viewM77831j0 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM77831j0.getLayoutParams()) != null) {
                    SideSheetBehavior.this.f84435b.mo77757p(marginLayoutParams, view.getLeft(), view.getRight());
                    viewM77831j0.setLayoutParams(marginLayoutParams);
                }
                SideSheetBehavior.this.m77812d0(view, i3);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: l */
            public void mo28947l(View view, float f3, float f4) {
                int iM77808Z = SideSheetBehavior.this.m77808Z(view, f3, f4);
                SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                sideSheetBehavior.m77797R0(view, iM77808Z, sideSheetBehavior.m77828Q0());
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: m */
            public boolean mo28948m(View view, int i3) {
                return (SideSheetBehavior.this.f84443k == 1 || SideSheetBehavior.this.f84452t == null || SideSheetBehavior.this.f84452t.get() != view) ? false : true;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f81662E6);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f81684G6)) {
            this.f84438f = MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f81684G6);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f81717J6)) {
            this.f84439g = ShapeAppearanceModel.m77598e(context, attributeSet, 0, f84433C).m77641m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f81706I6)) {
            m77824I0(typedArrayObtainStyledAttributes.getResourceId(R.styleable.f81706I6, -1));
        }
        m77811c0(context);
        this.f84441i = typedArrayObtainStyledAttributes.getDimension(R.styleable.f81673F6, -1.0f);
        m77825J0(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81695H6, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f84436c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: renamed from: A0 */
    private boolean m77777A0(View view, int i3, boolean z2) {
        int iM77836p0 = m77836p0(i3);
        ViewDragHelper viewDragHelperM77840t0 = m77840t0();
        return viewDragHelperM77840t0 != null && (!z2 ? !viewDragHelperM77840t0.m28924S(view, iM77836p0, view.getTop()) : !viewDragHelperM77840t0.m28922Q(iM77836p0, view.getTop()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public /* synthetic */ boolean m77778B0(int i3, View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        mo77759f(i3);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public /* synthetic */ void m77779C0(ViewGroup.MarginLayoutParams marginLayoutParams, int i3, View view, ValueAnimator valueAnimator) {
        this.f84435b.mo77756o(marginLayoutParams, AnimationUtils.m74723c(i3, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public /* synthetic */ void m77780D0(int i3) {
        View view = (View) this.f84452t.get();
        if (view != null) {
            m77797R0(view, i3, false);
        }
    }

    /* JADX INFO: renamed from: E0 */
    private void m77781E0(CoordinatorLayout coordinatorLayout) {
        int i3;
        View viewFindViewById;
        if (this.f84453u != null || (i3 = this.f84454v) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i3)) == null) {
            return;
        }
        this.f84453u = new WeakReference(viewFindViewById);
    }

    /* JADX INFO: renamed from: F0 */
    private void m77782F0(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, int i3) {
        ViewCompat.m27948r0(view, accessibilityActionCompat, null, m77810b0(i3));
    }

    /* JADX INFO: renamed from: G0 */
    private void m77783G0() {
        VelocityTracker velocityTracker = this.f84455w;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f84455w = null;
        }
    }

    /* JADX INFO: renamed from: H0 */
    private void m77784H0(View view, Runnable runnable) {
        if (m77823z0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: K0 */
    private void m77786K0(int i3) {
        SheetDelegate sheetDelegate = this.f84435b;
        if (sheetDelegate == null || sheetDelegate.mo77751j() != i3) {
            if (i3 == 0) {
                this.f84435b = new RightSheetDelegate(this);
                if (this.f84439g == null || m77820w0()) {
                    return;
                }
                ShapeAppearanceModel.Builder builderM77615v = this.f84439g.m77615v();
                builderM77615v.m77639H(0.0f).m77653z(0.0f);
                m77803U0(builderM77615v.m77641m());
                return;
            }
            if (i3 == 1) {
                this.f84435b = new LeftSheetDelegate(this);
                if (this.f84439g == null || m77819v0()) {
                    return;
                }
                ShapeAppearanceModel.Builder builderM77615v2 = this.f84439g.m77615v();
                builderM77615v2.m77635D(0.0f).m77649v(0.0f);
                m77803U0(builderM77615v2.m77641m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i3 + ". Must be 0 or 1.");
        }
    }

    /* JADX INFO: renamed from: L0 */
    private void m77788L0(View view, int i3) {
        m77786K0(GravityCompat.m27752b(((CoordinatorLayout.LayoutParams) view.getLayoutParams()).f34926c, i3) == 3 ? 1 : 0);
    }

    /* JADX INFO: renamed from: N0 */
    private boolean m77791N0() {
        return this.f84445m != null && (this.f84442j || this.f84443k == 1);
    }

    /* JADX INFO: renamed from: P0 */
    private boolean m77794P0(View view) {
        return (view.isShown() || ViewCompat.m27951t(view) != null) && this.f84442j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public void m77797R0(View view, int i3, boolean z2) {
        if (!m77777A0(view, i3, z2)) {
            m77826M0(i3);
        } else {
            m77826M0(2);
            this.f84440h.m77846b(i3);
        }
    }

    /* JADX INFO: renamed from: S0 */
    private void m77799S0() {
        View view;
        WeakReference weakReference = this.f84452t;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        ViewCompat.m27944p0(view, 262144);
        ViewCompat.m27944p0(view, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        if (this.f84443k != 5) {
            m77782F0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36150y, 5);
        }
        if (this.f84443k != 3) {
            m77782F0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36148w, 3);
        }
    }

    /* JADX INFO: renamed from: T0 */
    private void m77801T0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference weakReference = this.f84452t;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f84452t.get();
        View viewM77831j0 = m77831j0();
        if (viewM77831j0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM77831j0.getLayoutParams()) == null) {
            return;
        }
        this.f84435b.mo77756o(marginLayoutParams, (int) ((this.f84448p * view.getScaleX()) + this.f84451s));
        viewM77831j0.requestLayout();
    }

    /* JADX INFO: renamed from: U0 */
    private void m77803U0(ShapeAppearanceModel shapeAppearanceModel) {
        MaterialShapeDrawable materialShapeDrawable = this.f84437d;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        }
    }

    /* JADX INFO: renamed from: V0 */
    private void m77805V0(View view) {
        int i3 = this.f84443k == 5 ? 4 : 0;
        if (view.getVisibility() != i3) {
            view.setVisibility(i3);
        }
    }

    /* JADX INFO: renamed from: X */
    private int m77806X(int i3, View view) {
        int i4 = this.f84443k;
        if (i4 == 1 || i4 == 2) {
            return i3 - this.f84435b.mo77749h(view);
        }
        if (i4 == 3) {
            return 0;
        }
        if (i4 == 5) {
            return this.f84435b.mo77746e();
        }
        throw new IllegalStateException("Unexpected value: " + this.f84443k);
    }

    /* JADX INFO: renamed from: Y */
    private float m77807Y(float f3, float f4) {
        return Math.abs(f3 - f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public int m77808Z(View view, float f3, float f4) {
        if (m77822y0(f3)) {
            return 3;
        }
        if (m77827O0(view, f3)) {
            if (!this.f84435b.mo77754m(f3, f4) && !this.f84435b.mo77753l(view)) {
                return 3;
            }
        } else if (f3 == 0.0f || !SheetUtils.m77776a(f3, f4)) {
            int left = view.getLeft();
            if (Math.abs(left - m77832k0()) < Math.abs(left - this.f84435b.mo77746e())) {
                return 3;
            }
        }
        return 5;
    }

    /* JADX INFO: renamed from: a0 */
    private void m77809a0() {
        WeakReference weakReference = this.f84453u;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f84453u = null;
    }

    /* JADX INFO: renamed from: b0 */
    private AccessibilityViewCommand m77810b0(final int i3) {
        return new AccessibilityViewCommand() { // from class: com.google.android.material.sidesheet.c
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            /* JADX INFO: renamed from: a */
            public final boolean mo28441a(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                return this.f84472a.m77778B0(i3, view, commandArguments);
            }
        };
    }

    /* JADX INFO: renamed from: c0 */
    private void m77811c0(Context context) {
        if (this.f84439g == null) {
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f84439g);
        this.f84437d = materialShapeDrawable;
        materialShapeDrawable.m77553P(context);
        ColorStateList colorStateList = this.f84438f;
        if (colorStateList != null) {
            this.f84437d.m77560a0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
        this.f84437d.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public void m77812d0(View view, int i3) {
        if (this.f84458z.isEmpty()) {
            return;
        }
        float fMo77743b = this.f84435b.mo77743b(i3);
        Iterator it = this.f84458z.iterator();
        while (it.hasNext()) {
            ((SheetCallback) it.next()).mo77761b(view, fMo77743b);
        }
    }

    /* JADX INFO: renamed from: e0 */
    private void m77813e0(View view) {
        if (ViewCompat.m27951t(view) == null) {
            ViewCompat.m27964z0(view, view.getResources().getString(f84432B));
        }
    }

    /* JADX INFO: renamed from: f0 */
    public static SideSheetBehavior m77814f0(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.LayoutParams)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behaviorM26304f = ((CoordinatorLayout.LayoutParams) layoutParams).m26304f();
        if (behaviorM26304f instanceof SideSheetBehavior) {
            return (SideSheetBehavior) behaviorM26304f;
        }
        throw new IllegalArgumentException("The view is not associated with SideSheetBehavior");
    }

    /* JADX INFO: renamed from: g0 */
    private int m77815g0(int i3, int i4, int i5, int i6) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, i4, i6);
        if (i5 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i5), 1073741824);
        }
        if (size != 0) {
            i5 = Math.min(size, i5);
        }
        return View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: i0 */
    private ValueAnimator.AnimatorUpdateListener m77816i0() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewM77831j0 = m77831j0();
        if (viewM77831j0 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM77831j0.getLayoutParams()) == null) {
            return null;
        }
        final int iMo77744c = this.f84435b.mo77744c(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.sidesheet.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f84474a.m77779C0(marginLayoutParams, iMo77744c, viewM77831j0, valueAnimator);
            }
        };
    }

    /* JADX INFO: renamed from: l0 */
    private int m77817l0() {
        SheetDelegate sheetDelegate = this.f84435b;
        return (sheetDelegate == null || sheetDelegate.mo77751j() == 0) ? 5 : 3;
    }

    /* JADX INFO: renamed from: u0 */
    private CoordinatorLayout.LayoutParams m77818u0() {
        View view;
        WeakReference weakReference = this.f84452t;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !(view.getLayoutParams() instanceof CoordinatorLayout.LayoutParams)) {
            return null;
        }
        return (CoordinatorLayout.LayoutParams) view.getLayoutParams();
    }

    /* JADX INFO: renamed from: v0 */
    private boolean m77819v0() {
        CoordinatorLayout.LayoutParams layoutParamsM77818u0 = m77818u0();
        return layoutParamsM77818u0 != null && ((ViewGroup.MarginLayoutParams) layoutParamsM77818u0).leftMargin > 0;
    }

    /* JADX INFO: renamed from: w0 */
    private boolean m77820w0() {
        CoordinatorLayout.LayoutParams layoutParamsM77818u0 = m77818u0();
        return layoutParamsM77818u0 != null && ((ViewGroup.MarginLayoutParams) layoutParamsM77818u0).rightMargin > 0;
    }

    /* JADX INFO: renamed from: x0 */
    private boolean m77821x0(MotionEvent motionEvent) {
        return m77791N0() && m77807Y((float) this.f84457y, motionEvent.getX()) > ((float) this.f84445m.m28912B());
    }

    /* JADX INFO: renamed from: y0 */
    private boolean m77822y0(float f3) {
        return this.f84435b.mo77752k(f3);
    }

    /* JADX INFO: renamed from: z0 */
    private boolean m77823z0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && ViewCompat.m27908Y(view);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: D */
    public void mo26269D(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.m28827c() != null) {
            super.mo26269D(coordinatorLayout, view, savedState.m28827c());
        }
        int i3 = savedState.f84461d;
        if (i3 == 1 || i3 == 2) {
            i3 = 5;
        }
        this.f84443k = i3;
        this.f84444l = i3;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: E */
    public Parcelable mo26270E(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.mo26270E(coordinatorLayout, view), this);
    }

    /* JADX INFO: renamed from: I0 */
    public void m77824I0(int i3) {
        this.f84454v = i3;
        m77809a0();
        WeakReference weakReference = this.f84452t;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i3 == -1 || !ViewCompat.m27910Z(view)) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: J */
    public boolean mo26275J(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f84443k == 1 && actionMasked == 0) {
            return true;
        }
        if (m77791N0()) {
            this.f84445m.m28917H(motionEvent);
        }
        if (actionMasked == 0) {
            m77783G0();
        }
        if (this.f84455w == null) {
            this.f84455w = VelocityTracker.obtain();
        }
        this.f84455w.addMovement(motionEvent);
        if (m77791N0() && actionMasked == 2 && !this.f84446n && m77821x0(motionEvent)) {
            this.f84445m.m28928c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f84446n;
    }

    /* JADX INFO: renamed from: J0 */
    public void m77825J0(boolean z2) {
        this.f84442j = z2;
    }

    /* JADX INFO: renamed from: M0 */
    void m77826M0(int i3) {
        View view;
        if (this.f84443k == i3) {
            return;
        }
        this.f84443k = i3;
        if (i3 == 3 || i3 == 5) {
            this.f84444l = i3;
        }
        WeakReference weakReference = this.f84452t;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        m77805V0(view);
        Iterator it = this.f84458z.iterator();
        while (it.hasNext()) {
            ((SheetCallback) it.next()).mo77760a(view, i3);
        }
        m77799S0();
    }

    /* JADX INFO: renamed from: O0 */
    boolean m77827O0(View view, float f3) {
        return this.f84435b.mo77755n(view, f3);
    }

    /* JADX INFO: renamed from: Q0 */
    public boolean m77828Q0() {
        return true;
    }

    @Override // com.google.android.material.sidesheet.Sheet
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public void mo77758a(SideSheetCallback sideSheetCallback) {
        this.f84458z.add(sideSheetCallback);
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: b */
    public void mo75244b(BackEventCompat backEventCompat) {
        MaterialSideContainerBackHelper materialSideContainerBackHelper = this.f84456x;
        if (materialSideContainerBackHelper == null) {
            return;
        }
        materialSideContainerBackHelper.m77115j(backEventCompat);
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: c */
    public void mo75245c(BackEventCompat backEventCompat) {
        MaterialSideContainerBackHelper materialSideContainerBackHelper = this.f84456x;
        if (materialSideContainerBackHelper == null) {
            return;
        }
        materialSideContainerBackHelper.m77117l(backEventCompat, m77817l0());
        m77801T0();
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: d */
    public void mo75247d() {
        MaterialSideContainerBackHelper materialSideContainerBackHelper = this.f84456x;
        if (materialSideContainerBackHelper == null) {
            return;
        }
        BackEventCompat backEventCompatM77074c = materialSideContainerBackHelper.m77074c();
        if (backEventCompatM77074c == null || Build.VERSION.SDK_INT < 34) {
            mo77759f(5);
        } else {
            this.f84456x.m77114h(backEventCompatM77074c, m77817l0(), new AnimatorListenerAdapter() { // from class: com.google.android.material.sidesheet.SideSheetBehavior.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    SideSheetBehavior.this.m77826M0(5);
                    if (SideSheetBehavior.this.f84452t == null || SideSheetBehavior.this.f84452t.get() == null) {
                        return;
                    }
                    ((View) SideSheetBehavior.this.f84452t.get()).requestLayout();
                }
            }, m77816i0());
        }
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: e */
    public void mo75248e() {
        MaterialSideContainerBackHelper materialSideContainerBackHelper = this.f84456x;
        if (materialSideContainerBackHelper == null) {
            return;
        }
        materialSideContainerBackHelper.m77113f();
    }

    @Override // com.google.android.material.sidesheet.Sheet
    /* JADX INFO: renamed from: f */
    public void mo77759f(final int i3) {
        if (i3 == 1 || i3 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i3 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference weakReference = this.f84452t;
        if (weakReference == null || weakReference.get() == null) {
            m77826M0(i3);
        } else {
            m77784H0((View) this.f84452t.get(), new Runnable() { // from class: com.google.android.material.sidesheet.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f84470b.m77780D0(i3);
                }
            });
        }
    }

    @Override // com.google.android.material.sidesheet.Sheet
    public int getState() {
        return this.f84443k;
    }

    /* JADX INFO: renamed from: h0 */
    int m77830h0() {
        return this.f84448p;
    }

    /* JADX INFO: renamed from: j0 */
    public View m77831j0() {
        WeakReference weakReference = this.f84453u;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public int m77832k0() {
        return this.f84435b.mo77745d();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: m */
    public void mo26282m(CoordinatorLayout.LayoutParams layoutParams) {
        super.mo26282m(layoutParams);
        this.f84452t = null;
        this.f84445m = null;
        this.f84456x = null;
    }

    /* JADX INFO: renamed from: m0 */
    public float m77833m0() {
        return this.f84447o;
    }

    /* JADX INFO: renamed from: n0 */
    float m77834n0() {
        return 0.5f;
    }

    /* JADX INFO: renamed from: o0 */
    int m77835o0() {
        return this.f84451s;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: p */
    public void mo26285p() {
        super.mo26285p();
        this.f84452t = null;
        this.f84445m = null;
        this.f84456x = null;
    }

    /* JADX INFO: renamed from: p0 */
    int m77836p0(int i3) {
        if (i3 == 3) {
            return m77832k0();
        }
        if (i3 == 5) {
            return this.f84435b.mo77746e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i3);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: q */
    public boolean mo26286q(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        ViewDragHelper viewDragHelper;
        if (!m77794P0(view)) {
            this.f84446n = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m77783G0();
        }
        if (this.f84455w == null) {
            this.f84455w = VelocityTracker.obtain();
        }
        this.f84455w.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f84457y = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f84446n) {
            this.f84446n = false;
            return false;
        }
        return (this.f84446n || (viewDragHelper = this.f84445m) == null || !viewDragHelper.m28923R(motionEvent)) ? false : true;
    }

    /* JADX INFO: renamed from: q0 */
    int m77837q0() {
        return this.f84450r;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: r */
    public boolean mo26287r(CoordinatorLayout coordinatorLayout, View view, int i3) {
        if (ViewCompat.m27864C(coordinatorLayout) && !ViewCompat.m27864C(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f84452t == null) {
            this.f84452t = new WeakReference(view);
            this.f84456x = new MaterialSideContainerBackHelper(view);
            MaterialShapeDrawable materialShapeDrawable = this.f84437d;
            if (materialShapeDrawable != null) {
                ViewCompat.m27861A0(view, materialShapeDrawable);
                MaterialShapeDrawable materialShapeDrawable2 = this.f84437d;
                float fM27963z = this.f84441i;
                if (fM27963z == -1.0f) {
                    fM27963z = ViewCompat.m27963z(view);
                }
                materialShapeDrawable2.m77559Z(fM27963z);
            } else {
                ColorStateList colorStateList = this.f84438f;
                if (colorStateList != null) {
                    ViewCompat.m27863B0(view, colorStateList);
                }
            }
            m77805V0(view);
            m77799S0();
            if (ViewCompat.m27866D(view) == 0) {
                ViewCompat.m27873G0(view, 1);
            }
            m77813e0(view);
        }
        m77788L0(view, i3);
        if (this.f84445m == null) {
            this.f84445m = ViewDragHelper.m28904p(coordinatorLayout, this.f84434A);
        }
        int iMo77749h = this.f84435b.mo77749h(view);
        coordinatorLayout.m26250M(view, i3);
        this.f84449q = coordinatorLayout.getWidth();
        this.f84450r = this.f84435b.mo77750i(coordinatorLayout);
        this.f84448p = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f84451s = marginLayoutParams != null ? this.f84435b.mo77742a(marginLayoutParams) : 0;
        ViewCompat.m27924f0(view, m77806X(iMo77749h, view));
        m77781E0(coordinatorLayout);
        for (SheetCallback sheetCallback : this.f84458z) {
            if (sheetCallback instanceof SideSheetCallback) {
                ((SideSheetCallback) sheetCallback).m77847c(view);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r0 */
    int m77838r0() {
        return this.f84449q;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: s */
    public boolean mo26288s(CoordinatorLayout coordinatorLayout, View view, int i3, int i4, int i5, int i6) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m77815g0(i3, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i4, -1, marginLayoutParams.width), m77815g0(i5, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i6, -1, marginLayoutParams.height));
        return true;
    }

    /* JADX INFO: renamed from: s0 */
    int m77839s0() {
        return UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
    }

    /* JADX INFO: renamed from: t0 */
    ViewDragHelper m77840t0() {
        return this.f84445m;
    }
}
