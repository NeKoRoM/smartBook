package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.AttachedBehavior {
    private static final int DEF_STYLE_RES = R.style.f81598n;
    private static final int INVALID_SCROLL_RANGE = -1;
    static final int PENDING_ACTION_ANIMATE_ENABLED = 4;
    static final int PENDING_ACTION_COLLAPSED = 2;
    static final int PENDING_ACTION_EXPANDED = 1;
    static final int PENDING_ACTION_FORCE = 8;
    static final int PENDING_ACTION_NONE = 0;
    private final float appBarElevation;
    private Behavior behavior;
    private int currentOffset;
    private int downPreScrollRange;
    private int downScrollRange;
    private final boolean hasLiftOnScrollColor;
    private boolean haveChildWithInterpolator;

    @Nullable
    private WindowInsetsCompat lastInsets;
    private boolean liftOnScroll;

    @Nullable
    private ValueAnimator liftOnScrollColorAnimator;
    private final long liftOnScrollColorDuration;
    private final TimeInterpolator liftOnScrollColorInterpolator;

    @Nullable
    private ValueAnimator.AnimatorUpdateListener liftOnScrollColorUpdateListener;
    private final List<LiftOnScrollListener> liftOnScrollListeners;

    @Nullable
    private WeakReference<View> liftOnScrollTargetView;

    @IdRes
    private int liftOnScrollTargetViewId;
    private boolean liftable;
    private boolean liftableOverride;
    private boolean lifted;
    private List<BaseOnOffsetChangedListener> listeners;
    private int pendingAction;

    @Nullable
    private Drawable statusBarForeground;

    @Nullable
    private Integer statusBarForegroundOriginalColor;
    private int[] tmpStatesArray;
    private int totalScrollRange;

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: loaded from: classes4.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends HeaderBehavior<T> {

        /* JADX INFO: renamed from: m */
        private int f82195m;

        /* JADX INFO: renamed from: n */
        private int f82196n;

        /* JADX INFO: renamed from: o */
        private ValueAnimator f82197o;

        /* JADX INFO: renamed from: p */
        private SavedState f82198p;

        /* JADX INFO: renamed from: q */
        private WeakReference f82199q;

        /* JADX INFO: renamed from: r */
        private BaseDragCallback f82200r;

        public static abstract class BaseDragCallback<T extends AppBarLayout> {
            /* JADX INFO: renamed from: a */
            public abstract boolean mo74815a(AppBarLayout appBarLayout);
        }

        /* JADX INFO: loaded from: classes3.dex */
        protected static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.appbar.AppBarLayout.BaseBehavior.SavedState.1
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
            boolean f82207d;

            /* JADX INFO: renamed from: f */
            boolean f82208f;

            /* JADX INFO: renamed from: g */
            int f82209g;

            /* JADX INFO: renamed from: h */
            float f82210h;

            /* JADX INFO: renamed from: i */
            boolean f82211i;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f82207d = parcel.readByte() != 0;
                this.f82208f = parcel.readByte() != 0;
                this.f82209g = parcel.readInt();
                this.f82210h = parcel.readFloat();
                this.f82211i = parcel.readByte() != 0;
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i3) {
                super.writeToParcel(parcel, i3);
                parcel.writeByte(this.f82207d ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f82208f ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f82209g);
                parcel.writeFloat(this.f82210h);
                parcel.writeByte(this.f82211i ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: renamed from: C0 */
        private boolean m74775C0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            List listM26263w = coordinatorLayout.m26263w(appBarLayout);
            int size = listM26263w.size();
            for (int i3 = 0; i3 < size; i3++) {
                CoordinatorLayout.Behavior behaviorM26304f = ((CoordinatorLayout.LayoutParams) ((View) listM26263w.get(i3)).getLayoutParams()).m26304f();
                if (behaviorM26304f instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) behaviorM26304f).m74870Q() != 0;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: D0 */
        private void m74776D0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int topInset = appBarLayout.getTopInset() + appBarLayout.getPaddingTop();
            int iMo74798S = mo74798S() - topInset;
            int iM74790k0 = m74790k0(appBarLayout, iMo74798S);
            if (iM74790k0 >= 0) {
                View childAt = appBarLayout.getChildAt(iM74790k0);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int iM74826c = layoutParams.m74826c();
                if ((iM74826c & 17) == 17) {
                    int topInset2 = -childAt.getTop();
                    int iM27872G = -childAt.getBottom();
                    if (iM74790k0 == 0 && ViewCompat.m27864C(appBarLayout) && ViewCompat.m27864C(childAt)) {
                        topInset2 -= appBarLayout.getTopInset();
                    }
                    if (m74786g0(iM74826c, 2)) {
                        iM27872G += ViewCompat.m27872G(childAt);
                    } else if (m74786g0(iM74826c, 5)) {
                        int iM27872G2 = ViewCompat.m27872G(childAt) + iM27872G;
                        if (iMo74798S < iM27872G2) {
                            topInset2 = iM27872G2;
                        } else {
                            iM27872G = iM27872G2;
                        }
                    }
                    if (m74786g0(iM74826c, 32)) {
                        topInset2 += ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        iM27872G -= ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    m74782b0(coordinatorLayout, appBarLayout, MathUtils.m27402b(m74784d0(iMo74798S, iM27872G, topInset2) + topInset, -appBarLayout.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* JADX INFO: renamed from: E0 */
        private void m74777E0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i3, int i4, boolean z2) {
            View viewM74789j0 = m74789j0(appBarLayout, i3);
            boolean zShouldLift = false;
            if (viewM74789j0 != null) {
                int iM74826c = ((LayoutParams) viewM74789j0.getLayoutParams()).m74826c();
                if ((iM74826c & 1) != 0) {
                    int iM27872G = ViewCompat.m27872G(viewM74789j0);
                    if (i4 <= 0 || (iM74826c & 12) == 0 ? !((iM74826c & 2) == 0 || (-i3) < (viewM74789j0.getBottom() - iM27872G) - appBarLayout.getTopInset()) : (-i3) >= (viewM74789j0.getBottom() - iM27872G) - appBarLayout.getTopInset()) {
                        zShouldLift = true;
                    }
                }
            }
            if (appBarLayout.isLiftOnScroll()) {
                zShouldLift = appBarLayout.shouldLift(m74788i0(coordinatorLayout));
            }
            boolean liftedState = appBarLayout.setLiftedState(zShouldLift);
            if (z2 || (liftedState && m74775C0(coordinatorLayout, appBarLayout))) {
                if (appBarLayout.getBackground() != null) {
                    appBarLayout.getBackground().jumpToCurrentState();
                }
                if (Build.VERSION.SDK_INT >= 23 && appBarLayout.getForeground() != null) {
                    appBarLayout.getForeground().jumpToCurrentState();
                }
                if (appBarLayout.getStateListAnimator() != null) {
                    appBarLayout.getStateListAnimator().jumpToCurrentState();
                }
            }
        }

        /* JADX INFO: renamed from: a0 */
        private void m74781a0(final CoordinatorLayout coordinatorLayout, final AppBarLayout appBarLayout) {
            if (ViewCompat.m27898T(coordinatorLayout)) {
                return;
            }
            ViewCompat.m27958w0(coordinatorLayout, new AccessibilityDelegateCompat() { // from class: com.google.android.material.appbar.AppBarLayout.BaseBehavior.2
                @Override // androidx.core.view.AccessibilityDelegateCompat
                /* JADX INFO: renamed from: g */
                public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    View viewM74791l0;
                    super.mo20895g(view, accessibilityNodeInfoCompat);
                    accessibilityNodeInfoCompat.m28383p0(ScrollView.class.getName());
                    if (appBarLayout.getTotalScrollRange() == 0 || (viewM74791l0 = BaseBehavior.this.m74791l0(coordinatorLayout)) == null || !BaseBehavior.this.m74787h0(appBarLayout)) {
                        return;
                    }
                    if (BaseBehavior.this.mo74798S() != (-appBarLayout.getTotalScrollRange())) {
                        accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36142q);
                        accessibilityNodeInfoCompat.m28339R0(true);
                    }
                    if (BaseBehavior.this.mo74798S() != 0) {
                        if (!viewM74791l0.canScrollVertically(-1)) {
                            accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36143r);
                            accessibilityNodeInfoCompat.m28339R0(true);
                        } else if ((-appBarLayout.getDownNestedPreScrollRange()) != 0) {
                            accessibilityNodeInfoCompat.m28358b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36143r);
                            accessibilityNodeInfoCompat.m28339R0(true);
                        }
                    }
                }

                @Override // androidx.core.view.AccessibilityDelegateCompat
                /* JADX INFO: renamed from: j */
                public boolean mo27694j(View view, int i3, Bundle bundle) {
                    if (i3 == 4096) {
                        appBarLayout.setExpanded(false);
                        return true;
                    }
                    if (i3 != 8192) {
                        return super.mo27694j(view, i3, bundle);
                    }
                    if (BaseBehavior.this.mo74798S() != 0) {
                        View viewM74791l0 = BaseBehavior.this.m74791l0(coordinatorLayout);
                        if (!viewM74791l0.canScrollVertically(-1)) {
                            appBarLayout.setExpanded(true);
                            return true;
                        }
                        int i4 = -appBarLayout.getDownNestedPreScrollRange();
                        if (i4 != 0) {
                            BaseBehavior.this.mo26292w(coordinatorLayout, appBarLayout, viewM74791l0, 0, i4, new int[]{0, 0}, 1);
                            return true;
                        }
                    }
                    return false;
                }
            });
        }

        /* JADX INFO: renamed from: b0 */
        private void m74782b0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i3, float f3) {
            int iAbs = Math.abs(mo74798S() - i3);
            float fAbs = Math.abs(f3);
            m74783c0(coordinatorLayout, appBarLayout, i3, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f));
        }

        /* JADX INFO: renamed from: c0 */
        private void m74783c0(final CoordinatorLayout coordinatorLayout, final AppBarLayout appBarLayout, int i3, int i4) {
            int iMo74798S = mo74798S();
            if (iMo74798S == i3) {
                ValueAnimator valueAnimator = this.f82197o;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f82197o.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f82197o;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f82197o = valueAnimator3;
                valueAnimator3.setInterpolator(AnimationUtils.f82175e);
                this.f82197o.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.AppBarLayout.BaseBehavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator4) {
                        BaseBehavior.this.m74866V(coordinatorLayout, appBarLayout, ((Integer) valueAnimator4.getAnimatedValue()).intValue());
                    }
                });
            } else {
                valueAnimator2.cancel();
            }
            this.f82197o.setDuration(Math.min(i4, 600));
            this.f82197o.setIntValues(iMo74798S, i3);
            this.f82197o.start();
        }

        /* JADX INFO: renamed from: d0 */
        private int m74784d0(int i3, int i4, int i5) {
            return i3 < (i4 + i5) / 2 ? i4 : i5;
        }

        /* JADX INFO: renamed from: f0 */
        private boolean m74785f0(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view) {
            return appBarLayout.hasScrollableChildren() && coordinatorLayout.getHeight() - view.getHeight() <= appBarLayout.getHeight();
        }

        /* JADX INFO: renamed from: g0 */
        private static boolean m74786g0(int i3, int i4) {
            return (i3 & i4) == i4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h0 */
        public boolean m74787h0(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (((LayoutParams) appBarLayout.getChildAt(i3).getLayoutParams()).f82214a != 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: i0 */
        private View m74788i0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if ((childAt instanceof NestedScrollingChild) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: j0 */
        private static View m74789j0(AppBarLayout appBarLayout, int i3) {
            int iAbs = Math.abs(i3);
            int childCount = appBarLayout.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = appBarLayout.getChildAt(i4);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: k0 */
        private int m74790k0(AppBarLayout appBarLayout, int i3) {
            int childCount = appBarLayout.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = appBarLayout.getChildAt(i4);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m74786g0(layoutParams.m74826c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    bottom += ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                }
                int i5 = -i3;
                if (top <= i5 && bottom >= i5) {
                    return i4;
                }
            }
            return -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l0 */
        public View m74791l0(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = coordinatorLayout.getChildAt(i3);
                if (((CoordinatorLayout.LayoutParams) childAt.getLayoutParams()).m26304f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: o0 */
        private int m74792o0(AppBarLayout appBarLayout, int i3) {
            int iAbs = Math.abs(i3);
            int childCount = appBarLayout.getChildCount();
            int topInset = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = appBarLayout.getChildAt(i4);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator interpolatorM74827d = layoutParams.m74827d();
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    if (interpolatorM74827d == null) {
                        break;
                    }
                    int iM74826c = layoutParams.m74826c();
                    if ((iM74826c & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        if ((iM74826c & 2) != 0) {
                            topInset -= ViewCompat.m27872G(childAt);
                        }
                    }
                    if (ViewCompat.m27864C(childAt)) {
                        topInset -= appBarLayout.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f3 = topInset;
                    return Integer.signum(i3) * (childAt.getTop() + Math.round(f3 * interpolatorM74827d.getInterpolation((iAbs - childAt.getTop()) / f3)));
                }
            }
            return i3;
        }

        /* JADX INFO: renamed from: A0 */
        public void mo74793A0(BaseDragCallback baseDragCallback) {
            this.f82200r = baseDragCallback;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
        public int mo74800W(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i3, int i4, int i5) {
            int iMo74798S = mo74798S();
            int i6 = 0;
            if (i4 == 0 || iMo74798S < i4 || iMo74798S > i5) {
                this.f82195m = 0;
            } else {
                int iM27402b = MathUtils.m27402b(i3, i4, i5);
                if (iMo74798S != iM27402b) {
                    int iM74792o0 = appBarLayout.hasChildWithInterpolator() ? m74792o0(appBarLayout, iM27402b) : iM27402b;
                    boolean zMo74821M = mo74821M(iM74792o0);
                    int i7 = iMo74798S - iM27402b;
                    this.f82195m = iM27402b - iM74792o0;
                    if (zMo74821M) {
                        while (i6 < appBarLayout.getChildCount()) {
                            LayoutParams layoutParams = (LayoutParams) appBarLayout.getChildAt(i6).getLayoutParams();
                            ChildScrollEffect childScrollEffectM74825b = layoutParams.m74825b();
                            if (childScrollEffectM74825b != null && (layoutParams.m74826c() & 1) != 0) {
                                childScrollEffectM74825b.mo74822a(appBarLayout, appBarLayout.getChildAt(i6), mo74820K());
                            }
                            i6++;
                        }
                    }
                    if (!zMo74821M && appBarLayout.hasChildWithInterpolator()) {
                        coordinatorLayout.m26256p(appBarLayout);
                    }
                    appBarLayout.onOffsetChanged(mo74820K());
                    m74777E0(coordinatorLayout, appBarLayout, iM27402b, iM27402b < iMo74798S ? -1 : 1, false);
                    i6 = i7;
                }
            }
            m74781a0(coordinatorLayout, appBarLayout);
            return i6;
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: S */
        int mo74798S() {
            return mo74820K() + this.f82195m;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public boolean mo74795N(AppBarLayout appBarLayout) {
            BaseDragCallback baseDragCallback = this.f82200r;
            if (baseDragCallback != null) {
                return baseDragCallback.mo74815a(appBarLayout);
            }
            WeakReference weakReference = this.f82199q;
            if (weakReference == null) {
                return true;
            }
            View view = (View) weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public int mo74796Q(AppBarLayout appBarLayout) {
            return (-appBarLayout.getDownNestedScrollRange()) + appBarLayout.getTopInset();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public int mo74797R(AppBarLayout appBarLayout) {
            return appBarLayout.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public void mo74799T(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            m74776D0(coordinatorLayout, appBarLayout);
            if (appBarLayout.isLiftOnScroll()) {
                appBarLayout.setLiftedState(appBarLayout.shouldLift(m74788i0(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public boolean mo26287r(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i3) {
            boolean zMo26287r = super.mo26287r(coordinatorLayout, appBarLayout, i3);
            int pendingAction = appBarLayout.getPendingAction();
            SavedState savedState = this.f82198p;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z2 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i4 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z2) {
                            m74782b0(coordinatorLayout, appBarLayout, i4, 0.0f);
                        } else {
                            m74866V(coordinatorLayout, appBarLayout, i4);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z2) {
                            m74782b0(coordinatorLayout, appBarLayout, 0, 0.0f);
                        } else {
                            m74866V(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (savedState.f82207d) {
                m74866V(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (savedState.f82208f) {
                m74866V(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(savedState.f82209g);
                m74866V(coordinatorLayout, appBarLayout, (-childAt.getBottom()) + (this.f82198p.f82211i ? ViewCompat.m27872G(childAt) + appBarLayout.getTopInset() : Math.round(childAt.getHeight() * this.f82198p.f82210h)));
            }
            appBarLayout.resetPendingAction();
            this.f82198p = null;
            mo74821M(MathUtils.m27402b(mo74820K(), -appBarLayout.getTotalScrollRange(), 0));
            m74777E0(coordinatorLayout, appBarLayout, mo74820K(), 0, true);
            appBarLayout.onOffsetChanged(mo74820K());
            m74781a0(coordinatorLayout, appBarLayout);
            return zMo26287r;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
        public boolean mo26288s(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i3, int i4, int i5, int i6) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) appBarLayout.getLayoutParams())).height != -2) {
                return super.mo26288s(coordinatorLayout, appBarLayout, i3, i4, i5, i6);
            }
            coordinatorLayout.m26251N(appBarLayout, i3, i4, View.MeasureSpec.makeMeasureSpec(0, 0), i6);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
        public void mo26292w(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i3, int i4, int[] iArr, int i5) {
            int i6;
            int downNestedPreScrollRange;
            if (i4 != 0) {
                if (i4 < 0) {
                    int i7 = -appBarLayout.getTotalScrollRange();
                    i6 = i7;
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i7;
                } else {
                    i6 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                if (i6 != downNestedPreScrollRange) {
                    iArr[1] = m74865U(coordinatorLayout, appBarLayout, i4, i6, downNestedPreScrollRange);
                }
            }
            if (appBarLayout.isLiftOnScroll()) {
                appBarLayout.setLiftedState(appBarLayout.shouldLift(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
        public void mo26295z(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
            if (i6 < 0) {
                iArr[1] = m74865U(coordinatorLayout, appBarLayout, i6, -appBarLayout.getDownNestedScrollRange(), 0);
            }
            if (i6 == 0) {
                m74781a0(coordinatorLayout, appBarLayout);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
        public void mo26269D(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                m74813y0((SavedState) parcelable, true);
                super.mo26269D(coordinatorLayout, appBarLayout, this.f82198p.m28827c());
            } else {
                super.mo26269D(coordinatorLayout, appBarLayout, parcelable);
                this.f82198p = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
        public Parcelable mo26270E(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            Parcelable parcelableMo26270E = super.mo26270E(coordinatorLayout, appBarLayout);
            SavedState savedStateM74814z0 = m74814z0(parcelableMo26270E, appBarLayout);
            return savedStateM74814z0 == null ? parcelableMo26270E : savedStateM74814z0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
        public boolean mo26272G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i3, int i4) {
            ValueAnimator valueAnimator;
            boolean z2 = (i3 & 2) != 0 && (appBarLayout.isLiftOnScroll() || m74785f0(coordinatorLayout, appBarLayout, view));
            if (z2 && (valueAnimator = this.f82197o) != null) {
                valueAnimator.cancel();
            }
            this.f82199q = null;
            this.f82196n = i4;
            return z2;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
        public void mo26274I(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i3) {
            if (this.f82196n == 0 || i3 == 1) {
                m74776D0(coordinatorLayout, appBarLayout);
                if (appBarLayout.isLiftOnScroll()) {
                    appBarLayout.setLiftedState(appBarLayout.shouldLift(view));
                }
            }
            this.f82199q = new WeakReference(view);
        }

        /* JADX INFO: renamed from: y0 */
        void m74813y0(SavedState savedState, boolean z2) {
            if (this.f82198p == null || z2) {
                this.f82198p = savedState;
            }
        }

        /* JADX INFO: renamed from: z0 */
        SavedState m74814z0(Parcelable parcelable, AppBarLayout appBarLayout) {
            int iMo74820K = mo74820K();
            int childCount = appBarLayout.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = appBarLayout.getChildAt(i3);
                int bottom = childAt.getBottom() + iMo74820K;
                if (childAt.getTop() + iMo74820K <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.f36311c;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z2 = iMo74820K == 0;
                    savedState.f82208f = z2;
                    savedState.f82207d = !z2 && (-iMo74820K) >= appBarLayout.getTotalScrollRange();
                    savedState.f82209g = i3;
                    savedState.f82211i = bottom == ViewCompat.m27872G(childAt) + appBarLayout.getTopInset();
                    savedState.f82210h = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface BaseOnOffsetChangedListener<T extends AppBarLayout> {
        /* JADX INFO: renamed from: a */
        void mo74819a(AppBarLayout appBarLayout, int i3);
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {

        public static abstract class DragCallback extends BaseBehavior.BaseDragCallback<AppBarLayout> {
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: A0 */
        public /* bridge */ /* synthetic */ void mo74793A0(BaseBehavior.BaseDragCallback baseDragCallback) {
            super.mo74793A0(baseDragCallback);
        }

        @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: J */
        public /* bridge */ /* synthetic */ boolean mo26275J(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo26275J(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* JADX INFO: renamed from: K */
        public /* bridge */ /* synthetic */ int mo74820K() {
            return super.mo74820K();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* JADX INFO: renamed from: M */
        public /* bridge */ /* synthetic */ boolean mo74821M(int i3) {
            return super.mo74821M(i3);
        }

        @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: q */
        public /* bridge */ /* synthetic */ boolean mo26286q(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.mo26286q(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: q0 */
        public /* bridge */ /* synthetic */ boolean mo26287r(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i3) {
            return super.mo26287r(coordinatorLayout, appBarLayout, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: r0 */
        public /* bridge */ /* synthetic */ boolean mo26288s(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i3, int i4, int i5, int i6) {
            return super.mo26288s(coordinatorLayout, appBarLayout, i3, i4, i5, i6);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: s0 */
        public /* bridge */ /* synthetic */ void mo26292w(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i3, int i4, int[] iArr, int i5) {
            super.mo26292w(coordinatorLayout, appBarLayout, view, i3, i4, iArr, i5);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: t0 */
        public /* bridge */ /* synthetic */ void mo26295z(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
            super.mo26295z(coordinatorLayout, appBarLayout, view, i3, i4, i5, i6, i7, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: u0 */
        public /* bridge */ /* synthetic */ void mo26269D(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo26269D(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: v0 */
        public /* bridge */ /* synthetic */ Parcelable mo26270E(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo26270E(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: w0 */
        public /* bridge */ /* synthetic */ boolean mo26272G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i3, int i4) {
            return super.mo26272G(coordinatorLayout, appBarLayout, view, view2, i3, i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* JADX INFO: renamed from: x0 */
        public /* bridge */ /* synthetic */ void mo26274I(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i3) {
            super.mo26274I(coordinatorLayout, appBarLayout, view, i3);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class ChildScrollEffect {
        /* JADX INFO: renamed from: a */
        public abstract void mo74822a(AppBarLayout appBarLayout, View view, float f3);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class CompressChildScrollEffect extends ChildScrollEffect {

        /* JADX INFO: renamed from: a */
        private final Rect f82212a = new Rect();

        /* JADX INFO: renamed from: b */
        private final Rect f82213b = new Rect();

        /* JADX INFO: renamed from: b */
        private static void m74823b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ChildScrollEffect
        /* JADX INFO: renamed from: a */
        public void mo74822a(AppBarLayout appBarLayout, View view, float f3) {
            m74823b(this.f82212a, appBarLayout, view);
            float fAbs = this.f82212a.top - Math.abs(f3);
            if (fAbs > 0.0f) {
                ViewCompat.m27867D0(view, null);
                view.setTranslationY(0.0f);
                view.setVisibility(0);
                return;
            }
            float fM27401a = 1.0f - MathUtils.m27401a(Math.abs(fAbs / this.f82212a.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.f82212a.height() * 0.3f) * (1.0f - (fM27401a * fM27401a)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.f82213b);
            this.f82213b.offset(0, (int) (-fHeight));
            if (fHeight >= this.f82213b.height()) {
                view.setVisibility(4);
            } else {
                view.setVisibility(0);
            }
            ViewCompat.m27867D0(view, this.f82213b);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a */
        int f82214a;

        /* JADX INFO: renamed from: b */
        private ChildScrollEffect f82215b;

        /* JADX INFO: renamed from: c */
        Interpolator f82216c;

        /* JADX INFO: loaded from: classes8.dex */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface ScrollEffect {
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface ScrollFlags {
        }

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f82214a = 1;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f82214a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f82116v);
            this.f82214a = typedArrayObtainStyledAttributes.getInt(R.styleable.f82138x, 0);
            m74829f(typedArrayObtainStyledAttributes.getInt(R.styleable.f82127w, 0));
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f82149y)) {
                this.f82216c = android.view.animation.AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f82149y, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f82214a = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f82214a = 1;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f82214a = 1;
        }

        /* JADX INFO: renamed from: a */
        private ChildScrollEffect m74824a(int i3) {
            if (i3 != 1) {
                return null;
            }
            return new CompressChildScrollEffect();
        }

        /* JADX INFO: renamed from: b */
        public ChildScrollEffect m74825b() {
            return this.f82215b;
        }

        /* JADX INFO: renamed from: c */
        public int m74826c() {
            return this.f82214a;
        }

        /* JADX INFO: renamed from: d */
        public Interpolator m74827d() {
            return this.f82216c;
        }

        /* JADX INFO: renamed from: e */
        boolean m74828e() {
            int i3 = this.f82214a;
            return (i3 & 1) == 1 && (i3 & 10) != 0;
        }

        /* JADX INFO: renamed from: f */
        public void m74829f(int i3) {
            this.f82215b = m74824a(i3);
        }

        /* JADX INFO: renamed from: g */
        public void m74830g(int i3) {
            this.f82214a = i3;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface LiftOnScrollListener {
        /* JADX INFO: renamed from: a */
        void m74831a(float f3, int i3);
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface OnOffsetChangedListener extends BaseOnOffsetChangedListener<AppBarLayout> {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f81947f6);
            m74872U(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81958g6, 0));
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: X */
        private static int m74832X(AppBarLayout appBarLayout) {
            CoordinatorLayout.Behavior behaviorM26304f = ((CoordinatorLayout.LayoutParams) appBarLayout.getLayoutParams()).m26304f();
            if (behaviorM26304f instanceof BaseBehavior) {
                return ((BaseBehavior) behaviorM26304f).mo74798S();
            }
            return 0;
        }

        /* JADX INFO: renamed from: Y */
        private void m74833Y(View view, View view2) {
            CoordinatorLayout.Behavior behaviorM26304f = ((CoordinatorLayout.LayoutParams) view2.getLayoutParams()).m26304f();
            if (behaviorM26304f instanceof BaseBehavior) {
                ViewCompat.m27926g0(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) behaviorM26304f).f82195m) + m74871S()) - m74869O(view2));
            }
        }

        /* JADX INFO: renamed from: Z */
        private void m74834Z(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.isLiftOnScroll()) {
                    appBarLayout.setLiftedState(appBarLayout.shouldLift(view));
                }
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: C */
        public boolean mo26268C(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z2) {
            AppBarLayout appBarLayoutMo74835N = mo74835N(coordinatorLayout.m26262v(view));
            if (appBarLayoutMo74835N != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.f82264f;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    appBarLayoutMo74835N.setExpanded(false, !z2);
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* JADX INFO: renamed from: P */
        float mo74836P(View view) {
            int i3;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iM74832X = m74832X(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iM74832X > downNestedPreScrollRange) && (i3 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iM74832X / i3) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* JADX INFO: renamed from: R */
        int mo74837R(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.mo74837R(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public AppBarLayout mo74835N(List list) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view = (View) list.get(i3);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: k */
        public boolean mo26280k(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: n */
        public boolean mo26283n(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m74833Y(view, view2);
            m74834Z(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: o */
        public void mo26284o(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                ViewCompat.m27958w0(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: r */
        public /* bridge */ /* synthetic */ boolean mo26287r(CoordinatorLayout coordinatorLayout, View view, int i3) {
            return super.mo26287r(coordinatorLayout, view, i3);
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: s */
        public /* bridge */ /* synthetic */ boolean mo26288s(CoordinatorLayout coordinatorLayout, View view, int i3, int i4, int i5, int i6) {
            return super.mo26288s(coordinatorLayout, view, i3, i4, i5, i6);
        }
    }

    public AppBarLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81200b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBarLayout(Context context, AttributeSet attributeSet, int i3) {
        int i4 = DEF_STYLE_RES;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        this.totalScrollRange = -1;
        this.downPreScrollRange = -1;
        this.downScrollRange = -1;
        this.pendingAction = 0;
        this.liftOnScrollListeners = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        int i5 = Build.VERSION.SDK_INT;
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            ViewUtilsLollipop.m74886a(this);
        }
        ViewUtilsLollipop.m74888c(this, attributeSet, i3, i4);
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context2, attributeSet, R.styleable.f81995k, i3, i4, new int[0]);
        ViewCompat.m27861A0(this, typedArrayM77018i.getDrawable(R.styleable.f82006l));
        ColorStateList colorStateListM77339a = MaterialResources.m77339a(context2, typedArrayM77018i, R.styleable.f82072r);
        this.hasLiftOnScrollColor = colorStateListM77339a != null;
        ColorStateList colorStateListM76552g = DrawableUtils.m76552g(getBackground());
        if (colorStateListM76552g != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.m77560a0(colorStateListM76552g);
            if (colorStateListM77339a != null) {
                m74763g(materialShapeDrawable, colorStateListM76552g, colorStateListM77339a);
            } else {
                m74764h(context2, materialShapeDrawable);
            }
        }
        this.liftOnScrollColorDuration = MotionUtils.m77123f(context2, R.attr.f81195X, getResources().getInteger(R.integer.f81467a));
        this.liftOnScrollColorInterpolator = MotionUtils.m77124g(context2, R.attr.f81217j0, AnimationUtils.f82171a);
        if (typedArrayM77018i.hasValue(R.styleable.f82050p)) {
            m74769m(typedArrayM77018i.getBoolean(R.styleable.f82050p, false), false, false);
        }
        if (typedArrayM77018i.hasValue(R.styleable.f82039o)) {
            ViewUtilsLollipop.m74887b(this, typedArrayM77018i.getDimensionPixelSize(R.styleable.f82039o, 0));
        }
        if (i5 >= 26) {
            if (typedArrayM77018i.hasValue(R.styleable.f82028n)) {
                setKeyboardNavigationCluster(typedArrayM77018i.getBoolean(R.styleable.f82028n, false));
            }
            if (typedArrayM77018i.hasValue(R.styleable.f82017m)) {
                setTouchscreenBlocksFocus(typedArrayM77018i.getBoolean(R.styleable.f82017m, false));
            }
        }
        this.appBarElevation = getResources().getDimension(R.dimen.f81343a);
        this.liftOnScroll = typedArrayM77018i.getBoolean(R.styleable.f82061q, false);
        this.liftOnScrollTargetViewId = typedArrayM77018i.getResourceId(R.styleable.f82083s, -1);
        setStatusBarForeground(typedArrayM77018i.getDrawable(R.styleable.f82094t));
        typedArrayM77018i.recycle();
        ViewCompat.m27887N0(this, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.appbar.AppBarLayout.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* JADX INFO: renamed from: a */
            public WindowInsetsCompat mo721a(View view, WindowInsetsCompat windowInsetsCompat) {
                return AppBarLayout.this.onWindowInsetChanged(windowInsetsCompat);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private void m74759c() {
        WeakReference<View> weakReference = this.liftOnScrollTargetView;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.liftOnScrollTargetView = null;
    }

    /* JADX INFO: renamed from: d */
    private Integer m74760d() {
        Drawable drawable = this.statusBarForeground;
        if (drawable instanceof MaterialShapeDrawable) {
            return Integer.valueOf(((MaterialShapeDrawable) drawable).m77542A());
        }
        ColorStateList colorStateListM76552g = DrawableUtils.m76552g(drawable);
        if (colorStateListM76552g != null) {
            return Integer.valueOf(colorStateListM76552g.getDefaultColor());
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private View m74761e(View view) {
        int i3;
        if (this.liftOnScrollTargetView == null && (i3 = this.liftOnScrollTargetViewId) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i3) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.liftOnScrollTargetViewId);
            }
            if (viewFindViewById != null) {
                this.liftOnScrollTargetView = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.liftOnScrollTargetView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private boolean m74762f() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (((LayoutParams) getChildAt(i3).getLayoutParams()).m74828e()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private void m74763g(final MaterialShapeDrawable materialShapeDrawable, final ColorStateList colorStateList, final ColorStateList colorStateList2) {
        final Integer numM75903f = MaterialColors.m75903f(getContext(), R.attr.f81238u);
        this.liftOnScrollColorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f82286a.m74767k(colorStateList, colorStateList2, materialShapeDrawable, numM75903f, valueAnimator);
            }
        };
        ViewCompat.m27861A0(this, materialShapeDrawable);
    }

    /* JADX INFO: renamed from: h */
    private void m74764h(Context context, final MaterialShapeDrawable materialShapeDrawable) {
        materialShapeDrawable.m77553P(context);
        this.liftOnScrollColorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f82291a.m74768l(materialShapeDrawable, valueAnimator);
            }
        };
        ViewCompat.m27861A0(this, materialShapeDrawable);
    }

    /* JADX INFO: renamed from: i */
    private void m74765i() {
        Behavior behavior = this.behavior;
        BaseBehavior.SavedState savedStateM74814z0 = (behavior == null || this.totalScrollRange == -1 || this.pendingAction != 0) ? null : behavior.m74814z0(AbsSavedState.f36311c, this);
        this.totalScrollRange = -1;
        this.downPreScrollRange = -1;
        this.downScrollRange = -1;
        if (savedStateM74814z0 != null) {
            this.behavior.m74813y0(savedStateM74814z0, false);
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m74766j() {
        return getBackground() instanceof MaterialShapeDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void m74767k(ColorStateList colorStateList, ColorStateList colorStateList2, MaterialShapeDrawable materialShapeDrawable, Integer num, ValueAnimator valueAnimator) {
        Integer num2;
        int iM75909l = MaterialColors.m75909l(colorStateList.getDefaultColor(), colorStateList2.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
        materialShapeDrawable.m77560a0(ColorStateList.valueOf(iM75909l));
        if (this.statusBarForeground != null && (num2 = this.statusBarForegroundOriginalColor) != null && num2.equals(num)) {
            DrawableCompat.m27195n(this.statusBarForeground, iM75909l);
        }
        if (this.liftOnScrollListeners.isEmpty()) {
            return;
        }
        for (LiftOnScrollListener liftOnScrollListener : this.liftOnScrollListeners) {
            if (materialShapeDrawable.m77581x() != null) {
                liftOnScrollListener.m74831a(0.0f, iM75909l);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void m74768l(MaterialShapeDrawable materialShapeDrawable, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        materialShapeDrawable.m77559Z(fFloatValue);
        Drawable drawable = this.statusBarForeground;
        if (drawable instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) drawable).m77559Z(fFloatValue);
        }
        Iterator<LiftOnScrollListener> it = this.liftOnScrollListeners.iterator();
        while (it.hasNext()) {
            it.next().m74831a(fFloatValue, materialShapeDrawable.m77542A());
        }
    }

    /* JADX INFO: renamed from: m */
    private void m74769m(boolean z2, boolean z3, boolean z4) {
        this.pendingAction = (z2 ? 1 : 2) | (z3 ? 4 : 0) | (z4 ? 8 : 0);
        requestLayout();
    }

    /* JADX INFO: renamed from: n */
    private boolean m74770n(boolean z2) {
        if (this.liftable == z2) {
            return false;
        }
        this.liftable = z2;
        refreshDrawableState();
        return true;
    }

    /* JADX INFO: renamed from: o */
    private boolean m74771o() {
        return this.statusBarForeground != null && getTopInset() > 0;
    }

    /* JADX INFO: renamed from: p */
    private boolean m74772p() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        return (childAt.getVisibility() == 8 || ViewCompat.m27864C(childAt)) ? false : true;
    }

    /* JADX INFO: renamed from: q */
    private void m74773q(float f3, float f4) {
        ValueAnimator valueAnimator = this.liftOnScrollColorAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f3, f4);
        this.liftOnScrollColorAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.liftOnScrollColorDuration);
        this.liftOnScrollColorAnimator.setInterpolator(this.liftOnScrollColorInterpolator);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.liftOnScrollColorUpdateListener;
        if (animatorUpdateListener != null) {
            this.liftOnScrollColorAnimator.addUpdateListener(animatorUpdateListener);
        }
        this.liftOnScrollColorAnimator.start();
    }

    /* JADX INFO: renamed from: r */
    private void m74774r() {
        setWillNotDraw(!m74771o());
    }

    public void addLiftOnScrollListener(@NonNull LiftOnScrollListener liftOnScrollListener) {
        this.liftOnScrollListeners.add(liftOnScrollListener);
    }

    public void addOnOffsetChangedListener(@Nullable BaseOnOffsetChangedListener baseOnOffsetChangedListener) {
        if (this.listeners == null) {
            this.listeners = new ArrayList();
        }
        if (baseOnOffsetChangedListener == null || this.listeners.contains(baseOnOffsetChangedListener)) {
            return;
        }
        this.listeners.add(baseOnOffsetChangedListener);
    }

    public void addOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        addOnOffsetChangedListener((BaseOnOffsetChangedListener) onOffsetChangedListener);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void clearLiftOnScrollListener() {
        this.liftOnScrollListeners.clear();
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (m74771o()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.currentOffset);
            this.statusBarForeground.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.statusBarForeground;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new LayoutParams((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.Behavior<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.behavior = behavior;
        return behavior;
    }

    int getDownNestedPreScrollRange() {
        int iMin;
        int iM27872G;
        int i3 = this.downPreScrollRange;
        if (i3 != -1) {
            return i3;
        }
        int i4 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i5 = layoutParams.f82214a;
                if ((i5 & 5) != 5) {
                    if (i4 > 0) {
                        break;
                    }
                } else {
                    int i6 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    if ((i5 & 8) != 0) {
                        iM27872G = ViewCompat.m27872G(childAt);
                    } else {
                        if ((i5 & 2) != 0) {
                            iM27872G = measuredHeight - ViewCompat.m27872G(childAt);
                        } else {
                            iMin = i6 + measuredHeight;
                        }
                        if (childCount == 0 && ViewCompat.m27864C(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                        i4 += iMin;
                    }
                    iMin = i6 + iM27872G;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i4 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i4);
        this.downPreScrollRange = iMax;
        return iMax;
    }

    int getDownNestedScrollRange() {
        int i3 = this.downScrollRange;
        if (i3 != -1) {
            return i3;
        }
        int childCount = getChildCount();
        int iM27872G = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                int i5 = layoutParams.f82214a;
                if ((i5 & 1) == 0) {
                    break;
                }
                iM27872G += measuredHeight;
                if ((i5 & 2) != 0) {
                    iM27872G -= ViewCompat.m27872G(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iM27872G);
        this.downScrollRange = iMax;
        return iMax;
    }

    @IdRes
    public int getLiftOnScrollTargetViewId() {
        return this.liftOnScrollTargetViewId;
    }

    @Nullable
    public MaterialShapeDrawable getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof MaterialShapeDrawable) {
            return (MaterialShapeDrawable) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iM27872G = ViewCompat.m27872G(this);
        if (iM27872G == 0) {
            int childCount = getChildCount();
            iM27872G = childCount >= 1 ? ViewCompat.m27872G(getChildAt(childCount - 1)) : 0;
            if (iM27872G == 0) {
                return getHeight() / 3;
            }
        }
        return (iM27872G * 2) + topInset;
    }

    int getPendingAction() {
        return this.pendingAction;
    }

    @Nullable
    public Drawable getStatusBarForeground() {
        return this.statusBarForeground;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    @VisibleForTesting
    final int getTopInset() {
        WindowInsetsCompat windowInsetsCompat = this.lastInsets;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.m28197m();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i3 = this.totalScrollRange;
        if (i3 != -1) {
            return i3;
        }
        int childCount = getChildCount();
        int iM27872G = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i5 = layoutParams.f82214a;
                if ((i5 & 1) == 0) {
                    break;
                }
                iM27872G += measuredHeight + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                if (i4 == 0 && ViewCompat.m27864C(childAt)) {
                    iM27872G -= getTopInset();
                }
                if ((i5 & 2) != 0) {
                    iM27872G -= ViewCompat.m27872G(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, iM27872G);
        this.totalScrollRange = iMax;
        return iMax;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    boolean hasChildWithInterpolator() {
        return this.haveChildWithInterpolator;
    }

    boolean hasScrollableChildren() {
        return getTotalScrollRange() != 0;
    }

    public boolean isLiftOnScroll() {
        return this.liftOnScroll;
    }

    public boolean isLifted() {
        return this.lifted;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m77590e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i3) {
        if (this.tmpStatesArray == null) {
            this.tmpStatesArray = new int[4];
        }
        int[] iArr = this.tmpStatesArray;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + iArr.length);
        boolean z2 = this.liftable;
        int i4 = R.attr.f81243w0;
        if (!z2) {
            i4 = -i4;
        }
        iArr[0] = i4;
        iArr[1] = (z2 && this.lifted) ? R.attr.f81245x0 : -R.attr.f81245x0;
        int i5 = R.attr.f81235s0;
        if (!z2) {
            i5 = -i5;
        }
        iArr[2] = i5;
        iArr[3] = (z2 && this.lifted) ? R.attr.f81233r0 : -R.attr.f81233r0;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m74759c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        boolean z3 = true;
        if (ViewCompat.m27864C(this) && m74772p()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                ViewCompat.m27926g0(getChildAt(childCount), topInset);
            }
        }
        m74765i();
        this.haveChildWithInterpolator = false;
        int childCount2 = getChildCount();
        for (int i7 = 0; i7 < childCount2; i7++) {
            if (((LayoutParams) getChildAt(i7).getLayoutParams()).m74827d() != null) {
                this.haveChildWithInterpolator = true;
                break;
            }
        }
        Drawable drawable = this.statusBarForeground;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.liftableOverride) {
            return;
        }
        if (!this.liftOnScroll && !m74762f()) {
            z3 = false;
        }
        m74770n(z3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        int mode = View.MeasureSpec.getMode(i4);
        if (mode != 1073741824 && ViewCompat.m27864C(this) && m74772p()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = MathUtils.m27402b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i4));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m74765i();
    }

    void onOffsetChanged(int i3) {
        this.currentOffset = i3;
        if (!willNotDraw()) {
            ViewCompat.m27938m0(this);
        }
        List<BaseOnOffsetChangedListener> list = this.listeners;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                BaseOnOffsetChangedListener baseOnOffsetChangedListener = this.listeners.get(i4);
                if (baseOnOffsetChangedListener != null) {
                    baseOnOffsetChangedListener.mo74819a(this, i3);
                }
            }
        }
    }

    WindowInsetsCompat onWindowInsetChanged(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.m27864C(this) ? windowInsetsCompat : null;
        if (!ObjectsCompat.m27654a(this.lastInsets, windowInsetsCompat2)) {
            this.lastInsets = windowInsetsCompat2;
            m74774r();
            requestLayout();
        }
        return windowInsetsCompat;
    }

    public boolean removeLiftOnScrollListener(@NonNull LiftOnScrollListener liftOnScrollListener) {
        return this.liftOnScrollListeners.remove(liftOnScrollListener);
    }

    public void removeOnOffsetChangedListener(@Nullable BaseOnOffsetChangedListener baseOnOffsetChangedListener) {
        List<BaseOnOffsetChangedListener> list = this.listeners;
        if (list == null || baseOnOffsetChangedListener == null) {
            return;
        }
        list.remove(baseOnOffsetChangedListener);
    }

    public void removeOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        removeOnOffsetChangedListener((BaseOnOffsetChangedListener) onOffsetChangedListener);
    }

    void resetPendingAction() {
        this.pendingAction = 0;
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f3) {
        super.setElevation(f3);
        MaterialShapeUtils.m77589d(this, f3);
    }

    public void setExpanded(boolean z2) {
        setExpanded(z2, ViewCompat.m27910Z(this));
    }

    public void setExpanded(boolean z2, boolean z3) {
        m74769m(z2, z3, true);
    }

    public void setLiftOnScroll(boolean z2) {
        this.liftOnScroll = z2;
    }

    public void setLiftOnScrollTargetView(@Nullable View view) {
        this.liftOnScrollTargetViewId = -1;
        if (view == null) {
            m74759c();
        } else {
            this.liftOnScrollTargetView = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(@IdRes int i3) {
        this.liftOnScrollTargetViewId = i3;
        m74759c();
    }

    public boolean setLiftable(boolean z2) {
        this.liftableOverride = true;
        return m74770n(z2);
    }

    public void setLiftableOverrideEnabled(boolean z2) {
        this.liftableOverride = z2;
    }

    public boolean setLifted(boolean z2) {
        return setLiftedState(z2, true);
    }

    boolean setLiftedState(boolean z2) {
        return setLiftedState(z2, !this.liftableOverride);
    }

    boolean setLiftedState(boolean z2, boolean z3) {
        if (!z3 || this.lifted == z2) {
            return false;
        }
        this.lifted = z2;
        refreshDrawableState();
        if (!m74766j()) {
            return true;
        }
        if (this.hasLiftOnScrollColor) {
            m74773q(z2 ? 0.0f : 1.0f, z2 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.liftOnScroll) {
            return true;
        }
        m74773q(z2 ? 0.0f : this.appBarElevation, z2 ? this.appBarElevation : 0.0f);
        return true;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i3) {
        if (i3 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i3);
    }

    public void setStatusBarForeground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.statusBarForeground;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.statusBarForeground = drawable != null ? drawable.mutate() : null;
            this.statusBarForegroundOriginalColor = m74760d();
            Drawable drawable3 = this.statusBarForeground;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.statusBarForeground.setState(getDrawableState());
                }
                DrawableCompat.m27194m(this.statusBarForeground, ViewCompat.m27870F(this));
                this.statusBarForeground.setVisible(getVisibility() == 0, false);
                this.statusBarForeground.setCallback(this);
            }
            m74774r();
            ViewCompat.m27938m0(this);
        }
    }

    public void setStatusBarForegroundColor(@ColorInt int i3) {
        setStatusBarForeground(new ColorDrawable(i3));
    }

    public void setStatusBarForegroundResource(@DrawableRes int i3) {
        setStatusBarForeground(AppCompatResources.m875b(getContext(), i3));
    }

    @Deprecated
    public void setTargetElevation(float f3) {
        ViewUtilsLollipop.m74887b(this, f3);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z2 = i3 == 0;
        Drawable drawable = this.statusBarForeground;
        if (drawable != null) {
            drawable.setVisible(z2, false);
        }
    }

    boolean shouldLift(@Nullable View view) {
        View viewM74761e = m74761e(view);
        if (viewM74761e != null) {
            view = viewM74761e;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.statusBarForeground;
    }
}
