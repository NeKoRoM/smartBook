package com.google.android.material.bottomsheet;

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
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.Insets;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import androidx.view.BackEventCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MaterialBackHandler;
import com.google.android.material.motion.MaterialBottomContainerBackHelper;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.unity3d.services.UnityAdsConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements MaterialBackHandler {

    /* JADX INFO: renamed from: k0 */
    private static final int f82458k0 = R.style.f81600p;

    /* JADX INFO: renamed from: A */
    private boolean f82459A;

    /* JADX INFO: renamed from: B */
    private ShapeAppearanceModel f82460B;

    /* JADX INFO: renamed from: C */
    private boolean f82461C;

    /* JADX INFO: renamed from: D */
    private final StateSettlingTracker f82462D;

    /* JADX INFO: renamed from: E */
    private ValueAnimator f82463E;

    /* JADX INFO: renamed from: F */
    int f82464F;

    /* JADX INFO: renamed from: G */
    int f82465G;

    /* JADX INFO: renamed from: H */
    int f82466H;

    /* JADX INFO: renamed from: I */
    float f82467I;

    /* JADX INFO: renamed from: J */
    int f82468J;

    /* JADX INFO: renamed from: K */
    float f82469K;

    /* JADX INFO: renamed from: L */
    boolean f82470L;

    /* JADX INFO: renamed from: M */
    private boolean f82471M;

    /* JADX INFO: renamed from: N */
    private boolean f82472N;

    /* JADX INFO: renamed from: O */
    int f82473O;

    /* JADX INFO: renamed from: P */
    int f82474P;

    /* JADX INFO: renamed from: Q */
    ViewDragHelper f82475Q;

    /* JADX INFO: renamed from: R */
    private boolean f82476R;

    /* JADX INFO: renamed from: S */
    private int f82477S;

    /* JADX INFO: renamed from: T */
    private boolean f82478T;

    /* JADX INFO: renamed from: U */
    private float f82479U;

    /* JADX INFO: renamed from: V */
    private int f82480V;

    /* JADX INFO: renamed from: W */
    int f82481W;

    /* JADX INFO: renamed from: X */
    int f82482X;

    /* JADX INFO: renamed from: Y */
    WeakReference f82483Y;

    /* JADX INFO: renamed from: Z */
    WeakReference f82484Z;

    /* JADX INFO: renamed from: a0 */
    WeakReference f82485a0;

    /* JADX INFO: renamed from: b */
    private int f82486b;

    /* JADX INFO: renamed from: b0 */
    private final ArrayList f82487b0;

    /* JADX INFO: renamed from: c */
    private boolean f82488c;

    /* JADX INFO: renamed from: c0 */
    private VelocityTracker f82489c0;

    /* JADX INFO: renamed from: d */
    private boolean f82490d;

    /* JADX INFO: renamed from: d0 */
    MaterialBottomContainerBackHelper f82491d0;

    /* JADX INFO: renamed from: e0 */
    int f82492e0;

    /* JADX INFO: renamed from: f */
    private float f82493f;

    /* JADX INFO: renamed from: f0 */
    private int f82494f0;

    /* JADX INFO: renamed from: g */
    private int f82495g;

    /* JADX INFO: renamed from: g0 */
    boolean f82496g0;

    /* JADX INFO: renamed from: h */
    private int f82497h;

    /* JADX INFO: renamed from: h0 */
    private Map f82498h0;

    /* JADX INFO: renamed from: i */
    private boolean f82499i;

    /* JADX INFO: renamed from: i0 */
    final SparseIntArray f82500i0;

    /* JADX INFO: renamed from: j */
    private int f82501j;

    /* JADX INFO: renamed from: j0 */
    private final ViewDragHelper.Callback f82502j0;

    /* JADX INFO: renamed from: k */
    private int f82503k;

    /* JADX INFO: renamed from: l */
    private MaterialShapeDrawable f82504l;

    /* JADX INFO: renamed from: m */
    private ColorStateList f82505m;

    /* JADX INFO: renamed from: n */
    private int f82506n;

    /* JADX INFO: renamed from: o */
    private int f82507o;

    /* JADX INFO: renamed from: p */
    private int f82508p;

    /* JADX INFO: renamed from: q */
    private boolean f82509q;

    /* JADX INFO: renamed from: r */
    private boolean f82510r;

    /* JADX INFO: renamed from: s */
    private boolean f82511s;

    /* JADX INFO: renamed from: t */
    private boolean f82512t;

    /* JADX INFO: renamed from: u */
    private boolean f82513u;

    /* JADX INFO: renamed from: v */
    private boolean f82514v;

    /* JADX INFO: renamed from: w */
    private boolean f82515w;

    /* JADX INFO: renamed from: x */
    private boolean f82516x;

    /* JADX INFO: renamed from: y */
    private int f82517y;

    /* JADX INFO: renamed from: z */
    private int f82518z;

    /* JADX INFO: loaded from: classes8.dex */
    public static abstract class BottomSheetCallback {
        void onLayout(@NonNull View view) {
        }

        public abstract void onSlide(View view, float f3);

        public abstract void onStateChanged(View view, int i3);
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface SaveFlags {
    }

    /* JADX INFO: loaded from: classes8.dex */
    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.SavedState.1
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
        final int f82530d;

        /* JADX INFO: renamed from: f */
        int f82531f;

        /* JADX INFO: renamed from: g */
        boolean f82532g;

        /* JADX INFO: renamed from: h */
        boolean f82533h;

        /* JADX INFO: renamed from: i */
        boolean f82534i;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f82530d = parcel.readInt();
            this.f82531f = parcel.readInt();
            this.f82532g = parcel.readInt() == 1;
            this.f82533h = parcel.readInt() == 1;
            this.f82534i = parcel.readInt() == 1;
        }

        public SavedState(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f82530d = bottomSheetBehavior.f82473O;
            this.f82531f = bottomSheetBehavior.f82497h;
            this.f82532g = bottomSheetBehavior.f82488c;
            this.f82533h = bottomSheetBehavior.f82470L;
            this.f82534i = bottomSheetBehavior.f82471M;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f82530d);
            parcel.writeInt(this.f82531f);
            parcel.writeInt(this.f82532g ? 1 : 0);
            parcel.writeInt(this.f82533h ? 1 : 0);
            parcel.writeInt(this.f82534i ? 1 : 0);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface StableState {
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface State {
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class StateSettlingTracker {

        /* JADX INFO: renamed from: a */
        private int f82535a;

        /* JADX INFO: renamed from: b */
        private boolean f82536b;

        /* JADX INFO: renamed from: c */
        private final Runnable f82537c;

        private StateSettlingTracker() {
            this.f82537c = new Runnable() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.StateSettlingTracker.1
                @Override // java.lang.Runnable
                public void run() {
                    StateSettlingTracker.this.f82536b = false;
                    ViewDragHelper viewDragHelper = BottomSheetBehavior.this.f82475Q;
                    if (viewDragHelper != null && viewDragHelper.m28931n(true)) {
                        StateSettlingTracker stateSettlingTracker = StateSettlingTracker.this;
                        stateSettlingTracker.m75265c(stateSettlingTracker.f82535a);
                        return;
                    }
                    StateSettlingTracker stateSettlingTracker2 = StateSettlingTracker.this;
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    if (bottomSheetBehavior.f82473O == 2) {
                        bottomSheetBehavior.m75243a1(stateSettlingTracker2.f82535a);
                    }
                }
            };
        }

        /* JADX INFO: renamed from: c */
        void m75265c(int i3) {
            WeakReference weakReference = BottomSheetBehavior.this.f82483Y;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f82535a = i3;
            if (this.f82536b) {
                return;
            }
            ViewCompat.m27940n0((View) BottomSheetBehavior.this.f82483Y.get(), this.f82537c);
            this.f82536b = true;
        }
    }

    public BottomSheetBehavior() {
        this.f82486b = 0;
        this.f82488c = true;
        this.f82490d = false;
        this.f82506n = -1;
        this.f82507o = -1;
        this.f82462D = new StateSettlingTracker();
        this.f82467I = 0.5f;
        this.f82469K = -1.0f;
        this.f82472N = true;
        this.f82473O = 4;
        this.f82474P = 4;
        this.f82479U = 0.1f;
        this.f82487b0 = new ArrayList();
        this.f82494f0 = -1;
        this.f82500i0 = new SparseIntArray();
        this.f82502j0 = new ViewDragHelper.Callback() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.5

            /* JADX INFO: renamed from: a */
            private long f82526a;

            /* JADX INFO: renamed from: n */
            private boolean m75259n(View view) {
                int top = view.getTop();
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                return top > (bottomSheetBehavior.f82482X + bottomSheetBehavior.m75256u0()) / 2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: a */
            public int mo28936a(View view, int i3, int i4) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: b */
            public int mo28937b(View view, int i3, int i4) {
                return MathUtils.m27402b(i3, BottomSheetBehavior.this.m75256u0(), mo28940e(view));
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: e */
            public int mo28940e(View view) {
                return BottomSheetBehavior.this.m75211l0() ? BottomSheetBehavior.this.f82482X : BottomSheetBehavior.this.f82468J;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: j */
            public void mo28945j(int i3) {
                if (i3 == 1 && BottomSheetBehavior.this.f82472N) {
                    BottomSheetBehavior.this.m75243a1(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: k */
            public void mo28946k(View view, int i3, int i4, int i5, int i6) {
                BottomSheetBehavior.this.m75254q0(i4);
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:6:0x0010  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: l */
            public void mo28947l(View view, float f3, float f4) {
                int i3 = 6;
                if (f4 >= 0.0f) {
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    if (bottomSheetBehavior.f82470L && bottomSheetBehavior.m75250e1(view, f4)) {
                        if ((Math.abs(f3) < Math.abs(f4) && f4 > BottomSheetBehavior.this.f82495g) || m75259n(view)) {
                            i3 = 5;
                        } else if (BottomSheetBehavior.this.f82488c || Math.abs(view.getTop() - BottomSheetBehavior.this.m75256u0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f82466H)) {
                            i3 = 3;
                        }
                    } else if (f4 == 0.0f || Math.abs(f3) > Math.abs(f4)) {
                        int top = view.getTop();
                        if (!BottomSheetBehavior.this.f82488c) {
                            BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                            int i4 = bottomSheetBehavior2.f82466H;
                            if (top < i4) {
                                if (top < Math.abs(top - bottomSheetBehavior2.f82468J)) {
                                    i3 = 3;
                                } else if (BottomSheetBehavior.this.m75252f1()) {
                                    i3 = 4;
                                }
                            } else if (Math.abs(top - i4) >= Math.abs(top - BottomSheetBehavior.this.f82468J) || BottomSheetBehavior.this.m75252f1()) {
                                i3 = 4;
                            }
                        } else if (Math.abs(top - BottomSheetBehavior.this.f82465G) < Math.abs(top - BottomSheetBehavior.this.f82468J)) {
                            i3 = 3;
                        } else {
                            i3 = 4;
                        }
                    } else if (BottomSheetBehavior.this.f82488c) {
                        i3 = 4;
                    } else {
                        int top2 = view.getTop();
                        if (Math.abs(top2 - BottomSheetBehavior.this.f82466H) >= Math.abs(top2 - BottomSheetBehavior.this.f82468J) || BottomSheetBehavior.this.m75252f1()) {
                            i3 = 4;
                        }
                    }
                } else if (BottomSheetBehavior.this.f82488c) {
                    i3 = 3;
                } else {
                    int top3 = view.getTop();
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.f82526a;
                    if (BottomSheetBehavior.this.m75252f1()) {
                        BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                        if (!bottomSheetBehavior3.m75246c1(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.f82482X)) {
                            i3 = 4;
                        }
                    } else if (top3 <= BottomSheetBehavior.this.f82466H) {
                    }
                    i3 = 3;
                }
                BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
                bottomSheetBehavior4.m75204h1(view, i3, bottomSheetBehavior4.m75253g1());
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: m */
            public boolean mo28948m(View view, int i3) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                int i4 = bottomSheetBehavior.f82473O;
                if (i4 == 1 || bottomSheetBehavior.f82496g0) {
                    return false;
                }
                if (i4 == 3 && bottomSheetBehavior.f82492e0 == i3) {
                    WeakReference weakReference = bottomSheetBehavior.f82485a0;
                    View view2 = weakReference != null ? (View) weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                this.f82526a = System.currentTimeMillis();
                WeakReference weakReference2 = BottomSheetBehavior.this.f82483Y;
                return weakReference2 != null && weakReference2.get() == view;
            }
        };
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int i3;
        super(context, attributeSet);
        this.f82486b = 0;
        this.f82488c = true;
        this.f82490d = false;
        this.f82506n = -1;
        this.f82507o = -1;
        this.f82462D = new StateSettlingTracker();
        this.f82467I = 0.5f;
        this.f82469K = -1.0f;
        this.f82472N = true;
        this.f82473O = 4;
        this.f82474P = 4;
        this.f82479U = 0.1f;
        this.f82487b0 = new ArrayList();
        this.f82494f0 = -1;
        this.f82500i0 = new SparseIntArray();
        this.f82502j0 = new ViewDragHelper.Callback() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.5

            /* JADX INFO: renamed from: a */
            private long f82526a;

            /* JADX INFO: renamed from: n */
            private boolean m75259n(View view) {
                int top = view.getTop();
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                return top > (bottomSheetBehavior.f82482X + bottomSheetBehavior.m75256u0()) / 2;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: a */
            public int mo28936a(View view, int i4, int i5) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: b */
            public int mo28937b(View view, int i4, int i5) {
                return MathUtils.m27402b(i4, BottomSheetBehavior.this.m75256u0(), mo28940e(view));
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: e */
            public int mo28940e(View view) {
                return BottomSheetBehavior.this.m75211l0() ? BottomSheetBehavior.this.f82482X : BottomSheetBehavior.this.f82468J;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: j */
            public void mo28945j(int i4) {
                if (i4 == 1 && BottomSheetBehavior.this.f82472N) {
                    BottomSheetBehavior.this.m75243a1(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: k */
            public void mo28946k(View view, int i4, int i5, int i6, int i7) {
                BottomSheetBehavior.this.m75254q0(i5);
            }

            /* JADX WARN: Code duplicated, block: B:39:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:6:0x0010  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: l */
            public void mo28947l(View view, float f3, float f4) {
                int i4 = 6;
                if (f4 >= 0.0f) {
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    if (bottomSheetBehavior.f82470L && bottomSheetBehavior.m75250e1(view, f4)) {
                        if ((Math.abs(f3) < Math.abs(f4) && f4 > BottomSheetBehavior.this.f82495g) || m75259n(view)) {
                            i4 = 5;
                        } else if (BottomSheetBehavior.this.f82488c || Math.abs(view.getTop() - BottomSheetBehavior.this.m75256u0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f82466H)) {
                            i4 = 3;
                        }
                    } else if (f4 == 0.0f || Math.abs(f3) > Math.abs(f4)) {
                        int top = view.getTop();
                        if (!BottomSheetBehavior.this.f82488c) {
                            BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                            int i5 = bottomSheetBehavior2.f82466H;
                            if (top < i5) {
                                if (top < Math.abs(top - bottomSheetBehavior2.f82468J)) {
                                    i4 = 3;
                                } else if (BottomSheetBehavior.this.m75252f1()) {
                                    i4 = 4;
                                }
                            } else if (Math.abs(top - i5) >= Math.abs(top - BottomSheetBehavior.this.f82468J) || BottomSheetBehavior.this.m75252f1()) {
                                i4 = 4;
                            }
                        } else if (Math.abs(top - BottomSheetBehavior.this.f82465G) < Math.abs(top - BottomSheetBehavior.this.f82468J)) {
                            i4 = 3;
                        } else {
                            i4 = 4;
                        }
                    } else if (BottomSheetBehavior.this.f82488c) {
                        i4 = 4;
                    } else {
                        int top2 = view.getTop();
                        if (Math.abs(top2 - BottomSheetBehavior.this.f82466H) >= Math.abs(top2 - BottomSheetBehavior.this.f82468J) || BottomSheetBehavior.this.m75252f1()) {
                            i4 = 4;
                        }
                    }
                } else if (BottomSheetBehavior.this.f82488c) {
                    i4 = 3;
                } else {
                    int top3 = view.getTop();
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.f82526a;
                    if (BottomSheetBehavior.this.m75252f1()) {
                        BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                        if (!bottomSheetBehavior3.m75246c1(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.f82482X)) {
                            i4 = 4;
                        }
                    } else if (top3 <= BottomSheetBehavior.this.f82466H) {
                    }
                    i4 = 3;
                }
                BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
                bottomSheetBehavior4.m75204h1(view, i4, bottomSheetBehavior4.m75253g1());
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: m */
            public boolean mo28948m(View view, int i4) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                int i5 = bottomSheetBehavior.f82473O;
                if (i5 == 1 || bottomSheetBehavior.f82496g0) {
                    return false;
                }
                if (i5 == 3 && bottomSheetBehavior.f82492e0 == i4) {
                    WeakReference weakReference = bottomSheetBehavior.f82485a0;
                    View view2 = weakReference != null ? (View) weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                this.f82526a = System.currentTimeMillis();
                WeakReference weakReference2 = BottomSheetBehavior.this.f82483Y;
                return weakReference2 != null && weakReference2.get() == view;
            }
        };
        this.f82503k = context.getResources().getDimensionPixelSize(R.dimen.f81306B0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f82029n0);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f82073r0)) {
            this.f82505m = MaterialResources.m77339a(context, typedArrayObtainStyledAttributes, R.styleable.f82073r0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f81711J0)) {
            this.f82460B = ShapeAppearanceModel.m77598e(context, attributeSet, R.attr.f81210g, f82458k0).m77641m();
        }
        m75216o0(context);
        m75217p0();
        this.f82469K = typedArrayObtainStyledAttributes.getDimension(R.styleable.f82062q0, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f82040o0)) {
            m75237U0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f82040o0, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f82051p0)) {
            m75236T0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f82051p0, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(R.styleable.f82139x0);
        if (typedValuePeekValue == null || (i3 = typedValuePeekValue.data) != -1) {
            m75238V0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f82139x0, -1));
        } else {
            m75238V0(i3);
        }
        m75235S0(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f82128w0, false));
        m75233Q0(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81623B0, false));
        m75232P0(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f82106u0, true));
        m75242Z0(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81612A0, false));
        m75230N0(typedArrayObtainStyledAttributes.getBoolean(R.styleable.f82084s0, true));
        m75240X0(typedArrayObtainStyledAttributes.getInt(R.styleable.f82150y0, 0));
        m75234R0(typedArrayObtainStyledAttributes.getFloat(R.styleable.f82117v0, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(R.styleable.f82095t0);
        if (typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) {
            m75231O0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.f82095t0, 0));
        } else {
            m75231O0(typedValuePeekValue2.data);
        }
        m75241Y0(typedArrayObtainStyledAttributes.getInt(R.styleable.f82161z0, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE));
        this.f82510r = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81667F0, false);
        this.f82511s = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81678G0, false);
        this.f82512t = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81689H0, false);
        this.f82513u = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81700I0, true);
        this.f82514v = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81634C0, false);
        this.f82515w = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81645D0, false);
        this.f82516x = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81656E0, false);
        this.f82459A = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81722K0, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f82493f = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* JADX INFO: renamed from: A0 */
    private boolean m75173A0() {
        return this.f82473O == 3 && (this.f82459A || m75222z0());
    }

    /* JADX INFO: renamed from: F0 */
    private boolean m75174F0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && ViewCompat.m27908Y(view);
    }

    /* JADX INFO: renamed from: I0 */
    private void m75175I0(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, int i3) {
        ViewCompat.m27948r0(view, accessibilityActionCompat, null, m75215n0(i3));
    }

    /* JADX INFO: renamed from: J0 */
    private void m75176J0() {
        this.f82492e0 = -1;
        this.f82494f0 = -1;
        VelocityTracker velocityTracker = this.f82489c0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f82489c0 = null;
        }
    }

    /* JADX INFO: renamed from: K0 */
    private void m75178K0(SavedState savedState) {
        int i3 = this.f82486b;
        if (i3 == 0) {
            return;
        }
        if (i3 == -1 || (i3 & 1) == 1) {
            this.f82497h = savedState.f82531f;
        }
        if (i3 == -1 || (i3 & 2) == 2) {
            this.f82488c = savedState.f82532g;
        }
        if (i3 == -1 || (i3 & 4) == 4) {
            this.f82470L = savedState.f82533h;
        }
        if (i3 == -1 || (i3 & 8) == 8) {
            this.f82471M = savedState.f82534i;
        }
    }

    /* JADX INFO: renamed from: L0 */
    private void m75180L0(View view, Runnable runnable) {
        if (m75174F0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: b1 */
    private void m75197b1(View view) {
        final boolean z2 = (Build.VERSION.SDK_INT < 29 || m75224C0() || this.f82499i) ? false : true;
        if (this.f82510r || this.f82511s || this.f82512t || this.f82514v || this.f82515w || this.f82516x || z2) {
            ViewUtils.m77041f(view, new ViewUtils.OnApplyWindowInsetsListener() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.4
                /* JADX WARN: Code duplicated, block: B:22:0x0080  */
                /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
                @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
                /* JADX INFO: renamed from: a */
                public WindowInsetsCompat mo75140a(View view2, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
                    boolean z3;
                    Insets insetsM28190f = windowInsetsCompat.m28190f(WindowInsetsCompat.Type.m28256h());
                    Insets insetsM28190f2 = windowInsetsCompat.m28190f(WindowInsetsCompat.Type.m28253e());
                    BottomSheetBehavior.this.f82518z = insetsM28190f.f35485b;
                    boolean zM77050o = ViewUtils.m77050o(view2);
                    int paddingBottom = view2.getPaddingBottom();
                    int paddingLeft = view2.getPaddingLeft();
                    int paddingRight = view2.getPaddingRight();
                    if (BottomSheetBehavior.this.f82510r) {
                        BottomSheetBehavior.this.f82517y = windowInsetsCompat.m28194j();
                        paddingBottom = relativePadding.f83791d + BottomSheetBehavior.this.f82517y;
                    }
                    if (BottomSheetBehavior.this.f82511s) {
                        paddingLeft = (zM77050o ? relativePadding.f83790c : relativePadding.f83788a) + insetsM28190f.f35484a;
                    }
                    if (BottomSheetBehavior.this.f82512t) {
                        paddingRight = (zM77050o ? relativePadding.f83788a : relativePadding.f83790c) + insetsM28190f.f35486c;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                    boolean z4 = true;
                    if (BottomSheetBehavior.this.f82514v) {
                        int i3 = marginLayoutParams.leftMargin;
                        int i4 = insetsM28190f.f35484a;
                        if (i3 != i4) {
                            marginLayoutParams.leftMargin = i4;
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                    if (BottomSheetBehavior.this.f82515w) {
                        int i5 = marginLayoutParams.rightMargin;
                        int i6 = insetsM28190f.f35486c;
                        if (i5 != i6) {
                            marginLayoutParams.rightMargin = i6;
                            z3 = true;
                        }
                    }
                    if (BottomSheetBehavior.this.f82516x) {
                        int i7 = marginLayoutParams.topMargin;
                        int i8 = insetsM28190f.f35485b;
                        if (i7 != i8) {
                            marginLayoutParams.topMargin = i8;
                        } else {
                            z4 = z3;
                        }
                    } else {
                        z4 = z3;
                    }
                    if (z4) {
                        view2.setLayoutParams(marginLayoutParams);
                    }
                    view2.setPadding(paddingLeft, view2.getPaddingTop(), paddingRight, paddingBottom);
                    if (z2) {
                        BottomSheetBehavior.this.f82508p = insetsM28190f2.f35487d;
                    }
                    if (BottomSheetBehavior.this.f82510r || z2) {
                        BottomSheetBehavior.this.m75214m1(false);
                    }
                    return windowInsetsCompat;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d0 */
    private int m75199d0(View view, int i3, int i4) {
        return ViewCompat.m27917c(view, view.getResources().getString(i3), m75215n0(i4));
    }

    /* JADX INFO: renamed from: d1 */
    private boolean m75200d1() {
        return this.f82475Q != null && (this.f82472N || this.f82473O == 1);
    }

    /* JADX INFO: renamed from: f0 */
    private void m75201f0() {
        int iM75207j0 = m75207j0();
        if (this.f82488c) {
            this.f82468J = Math.max(this.f82482X - iM75207j0, this.f82465G);
        } else {
            this.f82468J = this.f82482X - iM75207j0;
        }
    }

    /* JADX INFO: renamed from: g0 */
    private float m75202g0(float f3, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f3 > 0.0f) {
                return radius / f3;
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: h0 */
    private void m75203h0() {
        this.f82466H = (int) (this.f82482X * (1.0f - this.f82467I));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public void m75204h1(View view, int i3, boolean z2) {
        int iM75220x0 = m75220x0(i3);
        ViewDragHelper viewDragHelper = this.f82475Q;
        if (viewDragHelper == null || (!z2 ? viewDragHelper.m28924S(view, view.getLeft(), iM75220x0) : viewDragHelper.m28922Q(view.getLeft(), iM75220x0))) {
            m75243a1(i3);
            return;
        }
        m75243a1(2);
        m75210k1(i3, true);
        this.f82462D.m75265c(i3);
    }

    /* JADX INFO: renamed from: i0 */
    private float m75205i0() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        if (this.f82504l == null || (weakReference = this.f82483Y) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        View view = (View) this.f82483Y.get();
        if (!m75222z0() || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(m75202g0(this.f82504l.m77549I(), rootWindowInsets.getRoundedCorner(0)), m75202g0(this.f82504l.m77550J(), rootWindowInsets.getRoundedCorner(1)));
    }

    /* JADX INFO: renamed from: i1 */
    private void m75206i1() {
        WeakReference weakReference = this.f82483Y;
        if (weakReference != null) {
            m75208j1((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.f82484Z;
        if (weakReference2 != null) {
            m75208j1((View) weakReference2.get(), 1);
        }
    }

    /* JADX INFO: renamed from: j0 */
    private int m75207j0() {
        int i3;
        if (this.f82499i) {
            return Math.min(Math.max(this.f82501j, this.f82482X - ((this.f82481W * 9) / 16)), this.f82480V) + this.f82517y;
        }
        return (this.f82509q || this.f82510r || (i3 = this.f82508p) <= 0) ? this.f82497h + this.f82517y : Math.max(this.f82497h, i3 + this.f82503k);
    }

    /* JADX INFO: renamed from: j1 */
    private void m75208j1(View view, int i3) {
        if (view == null) {
            return;
        }
        m75213m0(view, i3);
        if (!this.f82488c && this.f82473O != 6) {
            this.f82500i0.put(i3, m75199d0(view, R.string.f81531a, 6));
        }
        if (this.f82470L && m75226E0() && this.f82473O != 5) {
            m75175I0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36150y, 5);
        }
        int i4 = this.f82473O;
        if (i4 == 3) {
            m75175I0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36149x, this.f82488c ? 4 : 6);
            return;
        }
        if (i4 == 4) {
            m75175I0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36148w, this.f82488c ? 3 : 6);
        } else {
            if (i4 != 6) {
                return;
            }
            m75175I0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36149x, 4);
            m75175I0(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36148w, 3);
        }
    }

    /* JADX INFO: renamed from: k0 */
    private float m75209k0(int i3) {
        float f3;
        float fM75256u0;
        int i4 = this.f82468J;
        if (i3 > i4 || i4 == m75256u0()) {
            int i5 = this.f82468J;
            f3 = i5 - i3;
            fM75256u0 = this.f82482X - i5;
        } else {
            int i6 = this.f82468J;
            f3 = i6 - i3;
            fM75256u0 = i6 - m75256u0();
        }
        return f3 / fM75256u0;
    }

    /* JADX INFO: renamed from: k1 */
    private void m75210k1(int i3, boolean z2) {
        boolean zM75173A0;
        ValueAnimator valueAnimator;
        if (i3 == 2 || this.f82461C == (zM75173A0 = m75173A0()) || this.f82504l == null) {
            return;
        }
        this.f82461C = zM75173A0;
        if (!z2 || (valueAnimator = this.f82463E) == null) {
            ValueAnimator valueAnimator2 = this.f82463E;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f82463E.cancel();
            }
            this.f82504l.m77561b0(this.f82461C ? m75205i0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f82463E.reverse();
        } else {
            this.f82463E.setFloatValues(this.f82504l.m77582y(), zM75173A0 ? m75205i0() : 1.0f);
            this.f82463E.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public boolean m75211l0() {
        return m75225D0() && m75226E0();
    }

    /* JADX INFO: renamed from: l1 */
    private void m75212l1(boolean z2) {
        Map map;
        WeakReference weakReference = this.f82483Y;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z2) {
                if (this.f82498h0 != null) {
                    return;
                } else {
                    this.f82498h0 = new HashMap(childCount);
                }
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if (childAt != this.f82483Y.get()) {
                    if (z2) {
                        this.f82498h0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f82490d) {
                            ViewCompat.m27873G0(childAt, 4);
                        }
                    } else if (this.f82490d && (map = this.f82498h0) != null && map.containsKey(childAt)) {
                        ViewCompat.m27873G0(childAt, ((Integer) this.f82498h0.get(childAt)).intValue());
                    }
                }
            }
            if (!z2) {
                this.f82498h0 = null;
            } else if (this.f82490d) {
                ((View) this.f82483Y.get()).sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    private void m75213m0(View view, int i3) {
        if (view == null) {
            return;
        }
        ViewCompat.m27944p0(view, 524288);
        ViewCompat.m27944p0(view, 262144);
        ViewCompat.m27944p0(view, ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
        int i4 = this.f82500i0.get(i3, -1);
        if (i4 != -1) {
            ViewCompat.m27944p0(view, i4);
            this.f82500i0.delete(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public void m75214m1(boolean z2) {
        View view;
        if (this.f82483Y != null) {
            m75201f0();
            if (this.f82473O != 4 || (view = (View) this.f82483Y.get()) == null) {
                return;
            }
            if (z2) {
                m75251f(4);
            } else {
                view.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: n0 */
    private AccessibilityViewCommand m75215n0(final int i3) {
        return new AccessibilityViewCommand() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.6
            @Override // androidx.core.view.accessibility.AccessibilityViewCommand
            /* JADX INFO: renamed from: a */
            public boolean mo28441a(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
                BottomSheetBehavior.this.m75251f(i3);
                return true;
            }
        };
    }

    /* JADX INFO: renamed from: o0 */
    private void m75216o0(Context context) {
        if (this.f82460B == null) {
            return;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f82460B);
        this.f82504l = materialShapeDrawable;
        materialShapeDrawable.m77553P(context);
        ColorStateList colorStateList = this.f82505m;
        if (colorStateList != null) {
            this.f82504l.m77560a0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
        this.f82504l.setTint(typedValue.data);
    }

    /* JADX INFO: renamed from: p0 */
    private void m75217p0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m75205i0(), 1.0f);
        this.f82463E = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f82463E.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (BottomSheetBehavior.this.f82504l != null) {
                    BottomSheetBehavior.this.f82504l.m77561b0(fFloatValue);
                }
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    public static BottomSheetBehavior m75218s0(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.LayoutParams)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behaviorM26304f = ((CoordinatorLayout.LayoutParams) layoutParams).m26304f();
        if (behaviorM26304f instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behaviorM26304f;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    /* JADX INFO: renamed from: t0 */
    private int m75219t0(int i3, int i4, int i5, int i6) {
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

    /* JADX INFO: renamed from: x0 */
    private int m75220x0(int i3) {
        if (i3 == 3) {
            return m75256u0();
        }
        if (i3 == 4) {
            return this.f82468J;
        }
        if (i3 == 5) {
            return this.f82482X;
        }
        if (i3 == 6) {
            return this.f82466H;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i3);
    }

    /* JADX INFO: renamed from: y0 */
    private float m75221y0() {
        VelocityTracker velocityTracker = this.f82489c0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f82493f);
        return this.f82489c0.getYVelocity(this.f82492e0);
    }

    /* JADX INFO: renamed from: z0 */
    private boolean m75222z0() {
        WeakReference weakReference = this.f82483Y;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        int[] iArr = new int[2];
        ((View) this.f82483Y.get()).getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    /* JADX INFO: renamed from: B0 */
    public boolean m75223B0() {
        return this.f82488c;
    }

    /* JADX INFO: renamed from: C0 */
    public boolean m75224C0() {
        return this.f82509q;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: D */
    public void mo26269D(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.mo26269D(coordinatorLayout, view, savedState.m28827c());
        m75178K0(savedState);
        int i3 = savedState.f82530d;
        if (i3 == 1 || i3 == 2) {
            this.f82473O = 4;
            this.f82474P = 4;
        } else {
            this.f82473O = i3;
            this.f82474P = i3;
        }
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m75225D0() {
        return this.f82470L;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: E */
    public Parcelable mo26270E(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.mo26270E(coordinatorLayout, view), this);
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m75226E0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: G */
    public boolean mo26272G(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i3, int i4) {
        this.f82477S = 0;
        this.f82478T = false;
        return (i3 & 2) != 0;
    }

    /* JADX INFO: renamed from: G0 */
    public boolean m75227G0() {
        return true;
    }

    /* JADX INFO: renamed from: H0 */
    public void m75228H0(BottomSheetCallback bottomSheetCallback) {
        this.f82487b0.remove(bottomSheetCallback);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: I */
    public void mo26274I(CoordinatorLayout coordinatorLayout, View view, View view2, int i3) {
        WeakReference weakReference;
        int i4 = 3;
        if (view.getTop() == m75256u0()) {
            m75243a1(3);
            return;
        }
        if (!m75227G0() || ((weakReference = this.f82485a0) != null && view2 == weakReference.get() && this.f82478T)) {
            if (this.f82477S > 0) {
                if (!this.f82488c && view.getTop() > this.f82466H) {
                    i4 = 6;
                }
            } else if (this.f82470L && m75250e1(view, m75221y0())) {
                i4 = 5;
            } else if (this.f82477S == 0) {
                int top = view.getTop();
                if (!this.f82488c) {
                    int i5 = this.f82466H;
                    if (top < i5) {
                        if (top >= Math.abs(top - this.f82468J)) {
                            if (m75252f1()) {
                                i4 = 4;
                            } else {
                                i4 = 6;
                            }
                        }
                    } else if (Math.abs(top - i5) < Math.abs(top - this.f82468J)) {
                        i4 = 6;
                    } else {
                        i4 = 4;
                    }
                } else if (Math.abs(top - this.f82465G) >= Math.abs(top - this.f82468J)) {
                    i4 = 4;
                }
            } else {
                if (!this.f82488c) {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - this.f82466H) < Math.abs(top2 - this.f82468J)) {
                        i4 = 6;
                    }
                }
                i4 = 4;
            }
            m75204h1(view, i4, false);
            this.f82478T = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: J */
    public boolean mo26275J(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f82473O == 1 && actionMasked == 0) {
            return true;
        }
        if (m75200d1()) {
            this.f82475Q.m28917H(motionEvent);
        }
        if (actionMasked == 0) {
            m75176J0();
        }
        if (this.f82489c0 == null) {
            this.f82489c0 = VelocityTracker.obtain();
        }
        this.f82489c0.addMovement(motionEvent);
        if (m75200d1() && actionMasked == 2 && !this.f82476R && Math.abs(this.f82494f0 - motionEvent.getY()) > this.f82475Q.m28912B()) {
            this.f82475Q.m28928c(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f82476R;
    }

    /* JADX INFO: renamed from: M0 */
    void m75229M0(View view) {
        WeakReference weakReference;
        if (view != null || (weakReference = this.f82484Z) == null) {
            this.f82484Z = new WeakReference(view);
            m75208j1(view, 1);
        } else {
            m75213m0((View) weakReference.get(), 1);
            this.f82484Z = null;
        }
    }

    /* JADX INFO: renamed from: N0 */
    public void m75230N0(boolean z2) {
        this.f82472N = z2;
    }

    /* JADX INFO: renamed from: O0 */
    public void m75231O0(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f82464F = i3;
        m75210k1(this.f82473O, true);
    }

    /* JADX INFO: renamed from: P0 */
    public void m75232P0(boolean z2) {
        if (this.f82488c == z2) {
            return;
        }
        this.f82488c = z2;
        if (this.f82483Y != null) {
            m75201f0();
        }
        m75243a1((this.f82488c && this.f82473O == 6) ? 3 : this.f82473O);
        m75210k1(this.f82473O, true);
        m75206i1();
    }

    /* JADX INFO: renamed from: Q0 */
    public void m75233Q0(boolean z2) {
        this.f82509q = z2;
    }

    /* JADX INFO: renamed from: R0 */
    public void m75234R0(float f3) {
        if (f3 <= 0.0f || f3 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f82467I = f3;
        if (this.f82483Y != null) {
            m75203h0();
        }
    }

    /* JADX INFO: renamed from: S0 */
    public void m75235S0(boolean z2) {
        if (this.f82470L != z2) {
            this.f82470L = z2;
            if (!z2 && this.f82473O == 5) {
                m75251f(4);
            }
            m75206i1();
        }
    }

    /* JADX INFO: renamed from: T0 */
    public void m75236T0(int i3) {
        this.f82507o = i3;
    }

    /* JADX INFO: renamed from: U0 */
    public void m75237U0(int i3) {
        this.f82506n = i3;
    }

    /* JADX INFO: renamed from: V0 */
    public void m75238V0(int i3) {
        m75239W0(i3, false);
    }

    /* JADX INFO: renamed from: W0 */
    public final void m75239W0(int i3, boolean z2) {
        if (i3 == -1) {
            if (this.f82499i) {
                return;
            } else {
                this.f82499i = true;
            }
        } else {
            if (!this.f82499i && this.f82497h == i3) {
                return;
            }
            this.f82499i = false;
            this.f82497h = Math.max(0, i3);
        }
        m75214m1(z2);
    }

    /* JADX INFO: renamed from: X0 */
    public void m75240X0(int i3) {
        this.f82486b = i3;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m75241Y0(int i3) {
        this.f82495g = i3;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m75242Z0(boolean z2) {
        this.f82471M = z2;
    }

    /* JADX INFO: renamed from: a1 */
    void m75243a1(int i3) {
        View view;
        if (this.f82473O == i3) {
            return;
        }
        this.f82473O = i3;
        if (i3 == 4 || i3 == 3 || i3 == 6 || (this.f82470L && i3 == 5)) {
            this.f82474P = i3;
        }
        WeakReference weakReference = this.f82483Y;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        if (i3 == 3) {
            m75212l1(true);
        } else if (i3 == 6 || i3 == 5 || i3 == 4) {
            m75212l1(false);
        }
        m75210k1(i3, true);
        for (int i4 = 0; i4 < this.f82487b0.size(); i4++) {
            ((BottomSheetCallback) this.f82487b0.get(i4)).onStateChanged(view, i3);
        }
        m75206i1();
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: b */
    public void mo75244b(BackEventCompat backEventCompat) {
        MaterialBottomContainerBackHelper materialBottomContainerBackHelper = this.f82491d0;
        if (materialBottomContainerBackHelper == null) {
            return;
        }
        materialBottomContainerBackHelper.m77091j(backEventCompat);
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: c */
    public void mo75245c(BackEventCompat backEventCompat) {
        MaterialBottomContainerBackHelper materialBottomContainerBackHelper = this.f82491d0;
        if (materialBottomContainerBackHelper == null) {
            return;
        }
        materialBottomContainerBackHelper.m77093l(backEventCompat);
    }

    /* JADX INFO: renamed from: c1 */
    public boolean m75246c1(long j3, float f3) {
        return false;
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: d */
    public void mo75247d() {
        MaterialBottomContainerBackHelper materialBottomContainerBackHelper = this.f82491d0;
        if (materialBottomContainerBackHelper == null) {
            return;
        }
        BackEventCompat backEventCompatM77074c = materialBottomContainerBackHelper.m77074c();
        if (backEventCompatM77074c == null || Build.VERSION.SDK_INT < 34) {
            m75251f(this.f82470L ? 5 : 4);
        } else if (this.f82470L) {
            this.f82491d0.m77089h(backEventCompatM77074c, new AnimatorListenerAdapter() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    BottomSheetBehavior.this.m75243a1(5);
                    WeakReference weakReference = BottomSheetBehavior.this.f82483Y;
                    if (weakReference == null || weakReference.get() == null) {
                        return;
                    }
                    ((View) BottomSheetBehavior.this.f82483Y.get()).requestLayout();
                }
            });
        } else {
            this.f82491d0.m77090i(backEventCompatM77074c, null);
            m75251f(4);
        }
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: e */
    public void mo75248e() {
        MaterialBottomContainerBackHelper materialBottomContainerBackHelper = this.f82491d0;
        if (materialBottomContainerBackHelper == null) {
            return;
        }
        materialBottomContainerBackHelper.m77088f();
    }

    /* JADX INFO: renamed from: e0 */
    public void m75249e0(BottomSheetCallback bottomSheetCallback) {
        if (this.f82487b0.contains(bottomSheetCallback)) {
            return;
        }
        this.f82487b0.add(bottomSheetCallback);
    }

    /* JADX INFO: renamed from: e1 */
    boolean m75250e1(View view, float f3) {
        if (this.f82471M) {
            return true;
        }
        if (m75226E0() && view.getTop() >= this.f82468J) {
            return Math.abs((((float) view.getTop()) + (f3 * this.f82479U)) - ((float) this.f82468J)) / ((float) m75207j0()) > 0.5f;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public void m75251f(int i3) {
        if (i3 == 1 || i3 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i3 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.f82470L && i3 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i3);
            return;
        }
        final int i4 = (i3 == 6 && this.f82488c && m75220x0(i3) <= this.f82465G) ? 3 : i3;
        WeakReference weakReference = this.f82483Y;
        if (weakReference == null || weakReference.get() == null) {
            m75243a1(i3);
        } else {
            final View view = (View) this.f82483Y.get();
            m75180L0(view, new Runnable() { // from class: com.google.android.material.bottomsheet.BottomSheetBehavior.1
                @Override // java.lang.Runnable
                public void run() {
                    BottomSheetBehavior.this.m75204h1(view, i4, false);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f1 */
    public boolean m75252f1() {
        return false;
    }

    /* JADX INFO: renamed from: g1 */
    public boolean m75253g1() {
        return true;
    }

    public int getState() {
        return this.f82473O;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: m */
    public void mo26282m(CoordinatorLayout.LayoutParams layoutParams) {
        super.mo26282m(layoutParams);
        this.f82483Y = null;
        this.f82475Q = null;
        this.f82491d0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: p */
    public void mo26285p() {
        super.mo26285p();
        this.f82483Y = null;
        this.f82475Q = null;
        this.f82491d0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: q */
    public boolean mo26286q(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i3;
        ViewDragHelper viewDragHelper;
        if (!view.isShown() || !this.f82472N) {
            this.f82476R = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m75176J0();
        }
        if (this.f82489c0 == null) {
            this.f82489c0 = VelocityTracker.obtain();
        }
        this.f82489c0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x2 = (int) motionEvent.getX();
            this.f82494f0 = (int) motionEvent.getY();
            if (this.f82473O != 2) {
                WeakReference weakReference = this.f82485a0;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.m26247F(view2, x2, this.f82494f0)) {
                    this.f82492e0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f82496g0 = true;
                }
            }
            this.f82476R = this.f82492e0 == -1 && !coordinatorLayout.m26247F(view, x2, this.f82494f0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f82496g0 = false;
            this.f82492e0 = -1;
            if (this.f82476R) {
                this.f82476R = false;
                return false;
            }
        }
        if (!this.f82476R && (viewDragHelper = this.f82475Q) != null && viewDragHelper.m28923R(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.f82485a0;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.f82476R || this.f82473O == 1 || coordinatorLayout.m26247F(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f82475Q == null || (i3 = this.f82494f0) == -1 || Math.abs(((float) i3) - motionEvent.getY()) <= ((float) this.f82475Q.m28912B())) ? false : true;
    }

    /* JADX INFO: renamed from: q0 */
    void m75254q0(int i3) {
        View view = (View) this.f82483Y.get();
        if (view == null || this.f82487b0.isEmpty()) {
            return;
        }
        float fM75209k0 = m75209k0(i3);
        for (int i4 = 0; i4 < this.f82487b0.size(); i4++) {
            ((BottomSheetCallback) this.f82487b0.get(i4)).onSlide(view, fM75209k0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: r */
    public boolean mo26287r(CoordinatorLayout coordinatorLayout, View view, int i3) {
        if (ViewCompat.m27864C(coordinatorLayout) && !ViewCompat.m27864C(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.f82483Y == null) {
            this.f82501j = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.f81357h);
            m75197b1(view);
            ViewCompat.m27903V0(view, new InsetsAnimationCallback(view));
            this.f82483Y = new WeakReference(view);
            this.f82491d0 = new MaterialBottomContainerBackHelper(view);
            MaterialShapeDrawable materialShapeDrawable = this.f82504l;
            if (materialShapeDrawable != null) {
                ViewCompat.m27861A0(view, materialShapeDrawable);
                MaterialShapeDrawable materialShapeDrawable2 = this.f82504l;
                float fM27963z = this.f82469K;
                if (fM27963z == -1.0f) {
                    fM27963z = ViewCompat.m27963z(view);
                }
                materialShapeDrawable2.m77559Z(fM27963z);
            } else {
                ColorStateList colorStateList = this.f82505m;
                if (colorStateList != null) {
                    ViewCompat.m27863B0(view, colorStateList);
                }
            }
            m75206i1();
            if (ViewCompat.m27866D(view) == 0) {
                ViewCompat.m27873G0(view, 1);
            }
        }
        if (this.f82475Q == null) {
            this.f82475Q = ViewDragHelper.m28904p(coordinatorLayout, this.f82502j0);
        }
        int top = view.getTop();
        coordinatorLayout.m26250M(view, i3);
        this.f82481W = coordinatorLayout.getWidth();
        this.f82482X = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f82480V = height;
        int iMin = this.f82482X;
        int i4 = iMin - height;
        int i5 = this.f82518z;
        if (i4 < i5) {
            if (this.f82513u) {
                int i6 = this.f82507o;
                if (i6 != -1) {
                    iMin = Math.min(iMin, i6);
                }
                this.f82480V = iMin;
            } else {
                int iMin2 = iMin - i5;
                int i7 = this.f82507o;
                if (i7 != -1) {
                    iMin2 = Math.min(iMin2, i7);
                }
                this.f82480V = iMin2;
            }
        }
        this.f82465G = Math.max(0, this.f82482X - this.f82480V);
        m75203h0();
        m75201f0();
        int i8 = this.f82473O;
        if (i8 == 3) {
            ViewCompat.m27926g0(view, m75256u0());
        } else if (i8 == 6) {
            ViewCompat.m27926g0(view, this.f82466H);
        } else if (this.f82470L && i8 == 5) {
            ViewCompat.m27926g0(view, this.f82482X);
        } else if (i8 == 4) {
            ViewCompat.m27926g0(view, this.f82468J);
        } else if (i8 == 1 || i8 == 2) {
            ViewCompat.m27926g0(view, top - view.getTop());
        }
        m75210k1(this.f82473O, false);
        this.f82485a0 = new WeakReference(m75255r0(view));
        for (int i9 = 0; i9 < this.f82487b0.size(); i9++) {
            ((BottomSheetCallback) this.f82487b0.get(i9)).onLayout(view);
        }
        return true;
    }

    /* JADX INFO: renamed from: r0 */
    View m75255r0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (ViewCompat.m27913a0(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View viewM75255r0 = m75255r0(viewGroup.getChildAt(i3));
                if (viewM75255r0 != null) {
                    return viewM75255r0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: s */
    public boolean mo26288s(CoordinatorLayout coordinatorLayout, View view, int i3, int i4, int i5, int i6) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m75219t0(i3, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i4, this.f82506n, marginLayoutParams.width), m75219t0(i5, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i6, this.f82507o, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: u */
    public boolean mo26290u(CoordinatorLayout coordinatorLayout, View view, View view2, float f3, float f4) {
        WeakReference weakReference;
        if (m75227G0() && (weakReference = this.f82485a0) != null && view2 == weakReference.get()) {
            return this.f82473O != 3 || super.mo26290u(coordinatorLayout, view, view2, f3, f4);
        }
        return false;
    }

    /* JADX INFO: renamed from: u0 */
    public int m75256u0() {
        if (this.f82488c) {
            return this.f82465G;
        }
        return Math.max(this.f82464F, this.f82513u ? 0 : this.f82518z);
    }

    /* JADX INFO: renamed from: v0 */
    MaterialShapeDrawable m75257v0() {
        return this.f82504l;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: w */
    public void mo26292w(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i4, int[] iArr, int i5) {
        if (i5 == 1) {
            return;
        }
        WeakReference weakReference = this.f82485a0;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (!m75227G0() || view2 == view3) {
            int top = view.getTop();
            int i6 = top - i4;
            if (i4 > 0) {
                if (i6 < m75256u0()) {
                    int iM75256u0 = top - m75256u0();
                    iArr[1] = iM75256u0;
                    ViewCompat.m27926g0(view, -iM75256u0);
                    m75243a1(3);
                } else {
                    if (!this.f82472N) {
                        return;
                    }
                    iArr[1] = i4;
                    ViewCompat.m27926g0(view, -i4);
                    m75243a1(1);
                }
            } else if (i4 < 0 && !view2.canScrollVertically(-1)) {
                if (i6 > this.f82468J && !m75211l0()) {
                    int i7 = top - this.f82468J;
                    iArr[1] = i7;
                    ViewCompat.m27926g0(view, -i7);
                    m75243a1(4);
                } else {
                    if (!this.f82472N) {
                        return;
                    }
                    iArr[1] = i4;
                    ViewCompat.m27926g0(view, -i4);
                    m75243a1(1);
                }
            }
            m75254q0(view.getTop());
            this.f82477S = i4;
            this.f82478T = true;
        }
    }

    /* JADX INFO: renamed from: w0 */
    public int m75258w0() {
        if (this.f82499i) {
            return -1;
        }
        return this.f82497h;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: z */
    public void mo26295z(CoordinatorLayout coordinatorLayout, View view, View view2, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
    }
}
