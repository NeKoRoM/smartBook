package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AnimatorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.AttachedBehavior {

    /* JADX INFO: renamed from: N */
    private static final int f83395N = R.style.f81573L;

    /* JADX INFO: renamed from: O */
    static final Property f83396O;

    /* JADX INFO: renamed from: P */
    static final Property f83397P;

    /* JADX INFO: renamed from: Q */
    static final Property f83398Q;

    /* JADX INFO: renamed from: R */
    static final Property f83399R;

    /* JADX INFO: renamed from: A */
    private final MotionStrategy f83400A;

    /* JADX INFO: renamed from: B */
    private final MotionStrategy f83401B;

    /* JADX INFO: renamed from: C */
    private final int f83402C;

    /* JADX INFO: renamed from: D */
    private int f83403D;

    /* JADX INFO: renamed from: E */
    private int f83404E;

    /* JADX INFO: renamed from: F */
    private final CoordinatorLayout.Behavior f83405F;

    /* JADX INFO: renamed from: G */
    private boolean f83406G;

    /* JADX INFO: renamed from: H */
    private boolean f83407H;

    /* JADX INFO: renamed from: I */
    private boolean f83408I;

    /* JADX INFO: renamed from: J */
    protected ColorStateList f83409J;

    /* JADX INFO: renamed from: K */
    private int f83410K;

    /* JADX INFO: renamed from: L */
    private int f83411L;

    /* JADX INFO: renamed from: M */
    private final int f83412M;

    /* JADX INFO: renamed from: w */
    private int f83413w;

    /* JADX INFO: renamed from: x */
    private final AnimatorTracker f83414x;

    /* JADX INFO: renamed from: y */
    private final MotionStrategy f83415y;

    /* JADX INFO: renamed from: z */
    private final MotionStrategy f83416z;

    /* JADX INFO: loaded from: classes6.dex */
    class ChangeSizeStrategy extends BaseMotionStrategy {

        /* JADX INFO: renamed from: g */
        private final Size f83428g;

        /* JADX INFO: renamed from: h */
        private final boolean f83429h;

        ChangeSizeStrategy(AnimatorTracker animatorTracker, Size size, boolean z2) {
            super(ExtendedFloatingActionButton.this, animatorTracker);
            this.f83428g = size;
            this.f83429h = z2;
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: b */
        public boolean mo76629b() {
            return this.f83429h == ExtendedFloatingActionButton.this.f83406G || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: c */
        public int mo76630c() {
            return this.f83429h ? R.animator.f81157b : R.animator.f81156a;
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: d */
        public AnimatorSet mo76586d() {
            MotionSpec motionSpecM76592m = m76592m();
            if (motionSpecM76592m.m74743j("width")) {
                PropertyValuesHolder[] propertyValuesHolderArrM74740g = motionSpecM76592m.m74740g("width");
                propertyValuesHolderArrM74740g[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.f83428g.getWidth());
                motionSpecM76592m.m74745l("width", propertyValuesHolderArrM74740g);
            }
            if (motionSpecM76592m.m74743j("height")) {
                PropertyValuesHolder[] propertyValuesHolderArrM74740g2 = motionSpecM76592m.m74740g("height");
                propertyValuesHolderArrM74740g2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.f83428g.getHeight());
                motionSpecM76592m.m74745l("height", propertyValuesHolderArrM74740g2);
            }
            if (motionSpecM76592m.m74743j("paddingStart")) {
                PropertyValuesHolder[] propertyValuesHolderArrM74740g3 = motionSpecM76592m.m74740g("paddingStart");
                propertyValuesHolderArrM74740g3[0].setFloatValues(ViewCompat.m27880K(ExtendedFloatingActionButton.this), this.f83428g.getPaddingStart());
                motionSpecM76592m.m74745l("paddingStart", propertyValuesHolderArrM74740g3);
            }
            if (motionSpecM76592m.m74743j("paddingEnd")) {
                PropertyValuesHolder[] propertyValuesHolderArrM74740g4 = motionSpecM76592m.m74740g("paddingEnd");
                propertyValuesHolderArrM74740g4[0].setFloatValues(ViewCompat.m27878J(ExtendedFloatingActionButton.this), this.f83428g.getPaddingEnd());
                motionSpecM76592m.m74745l("paddingEnd", propertyValuesHolderArrM74740g4);
            }
            if (motionSpecM76592m.m74743j("labelOpacity")) {
                PropertyValuesHolder[] propertyValuesHolderArrM74740g5 = motionSpecM76592m.m74740g("labelOpacity");
                boolean z2 = this.f83429h;
                propertyValuesHolderArrM74740g5[0].setFloatValues(z2 ? 0.0f : 1.0f, z2 ? 1.0f : 0.0f);
                motionSpecM76592m.m74745l("labelOpacity", propertyValuesHolderArrM74740g5);
            }
            return super.m76591l(motionSpecM76592m);
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: e */
        public void mo76631e(OnChangedCallback onChangedCallback) {
            if (onChangedCallback == null) {
                return;
            }
            if (this.f83429h) {
                onChangedCallback.m76642a(ExtendedFloatingActionButton.this);
            } else {
                onChangedCallback.m76645d(ExtendedFloatingActionButton.this);
            }
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: f */
        public void mo76632f() {
            ExtendedFloatingActionButton.this.f83406G = this.f83429h;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (!this.f83429h) {
                ExtendedFloatingActionButton.this.f83410K = layoutParams.width;
                ExtendedFloatingActionButton.this.f83411L = layoutParams.height;
            }
            layoutParams.width = this.f83428g.getLayoutParams().width;
            layoutParams.height = this.f83428g.getLayoutParams().height;
            ViewCompat.m27889O0(ExtendedFloatingActionButton.this, this.f83428g.getPaddingStart(), ExtendedFloatingActionButton.this.getPaddingTop(), this.f83428g.getPaddingEnd(), ExtendedFloatingActionButton.this.getPaddingBottom());
            ExtendedFloatingActionButton.this.requestLayout();
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: h */
        public void mo76588h() {
            super.mo76588h();
            ExtendedFloatingActionButton.this.f83407H = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.f83428g.getLayoutParams().width;
            layoutParams.height = this.f83428g.getLayoutParams().height;
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.f83406G = this.f83429h;
            ExtendedFloatingActionButton.this.f83407H = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    protected static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* JADX INFO: renamed from: b */
        private Rect f83431b;

        /* JADX INFO: renamed from: c */
        private OnChangedCallback f83432c;

        /* JADX INFO: renamed from: d */
        private OnChangedCallback f83433d;

        /* JADX INFO: renamed from: f */
        private boolean f83434f;

        /* JADX INFO: renamed from: g */
        private boolean f83435g;

        public ExtendedFloatingActionButtonBehavior() {
            this.f83434f = false;
            this.f83435g = true;
        }

        public ExtendedFloatingActionButtonBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f82031n2);
            this.f83434f = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f82042o2, false);
            this.f83435g = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f82053p2, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: M */
        private static boolean m76633M(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                return ((CoordinatorLayout.LayoutParams) layoutParams).m26304f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* JADX INFO: renamed from: P */
        private boolean m76634P(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f83434f || this.f83435g) && ((CoordinatorLayout.LayoutParams) extendedFloatingActionButton.getLayoutParams()).m26303e() == view.getId();
        }

        /* JADX INFO: renamed from: R */
        private boolean m76635R(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m76634P(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f83431b == null) {
                this.f83431b = new Rect();
            }
            Rect rect = this.f83431b;
            DescendantOffsetUtils.m76878a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                m76641Q(extendedFloatingActionButton);
                return true;
            }
            m76637K(extendedFloatingActionButton);
            return true;
        }

        /* JADX INFO: renamed from: S */
        private boolean m76636S(View view, ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!m76634P(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                m76641Q(extendedFloatingActionButton);
                return true;
            }
            m76637K(extendedFloatingActionButton);
            return true;
        }

        /* JADX INFO: renamed from: K */
        protected void m76637K(ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z2 = this.f83435g;
            extendedFloatingActionButton.m76619z(z2 ? 3 : 0, z2 ? this.f83433d : this.f83432c);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public boolean mo26277h(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, Rect rect) {
            return super.mo26277h(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public boolean mo26283n(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m76635R(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!m76633M(view)) {
                return false;
            }
            m76636S(view, extendedFloatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public boolean mo26287r(CoordinatorLayout coordinatorLayout, ExtendedFloatingActionButton extendedFloatingActionButton, int i3) {
            List listM26262v = coordinatorLayout.m26262v(extendedFloatingActionButton);
            int size = listM26262v.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) listM26262v.get(i4);
                if (!(view instanceof AppBarLayout)) {
                    if (m76633M(view) && m76636S(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (m76635R(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m26250M(extendedFloatingActionButton, i3);
            return true;
        }

        /* JADX INFO: renamed from: Q */
        protected void m76641Q(ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z2 = this.f83435g;
            extendedFloatingActionButton.m76619z(z2 ? 2 : 1, z2 ? this.f83433d : this.f83432c);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: m */
        public void mo26282m(CoordinatorLayout.LayoutParams layoutParams) {
            if (layoutParams.f34931h == 0) {
                layoutParams.f34931h = 80;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class HideStrategy extends BaseMotionStrategy {

        /* JADX INFO: renamed from: g */
        private boolean f83436g;

        public HideStrategy(AnimatorTracker animatorTracker) {
            super(ExtendedFloatingActionButton.this, animatorTracker);
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: b */
        public boolean mo76629b() {
            return ExtendedFloatingActionButton.this.m76617x();
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: c */
        public int mo76630c() {
            return R.animator.f81158c;
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: e */
        public void mo76631e(OnChangedCallback onChangedCallback) {
            if (onChangedCallback != null) {
                onChangedCallback.m76643b(ExtendedFloatingActionButton.this);
            }
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: f */
        public void mo76632f() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: g */
        public void mo76587g() {
            super.mo76587g();
            this.f83436g = true;
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: h */
        public void mo76588h() {
            super.mo76588h();
            ExtendedFloatingActionButton.this.f83413w = 0;
            if (this.f83436g) {
                return;
            }
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f83436g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f83413w = 1;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class OnChangedCallback {
        /* JADX INFO: renamed from: a */
        public void m76642a(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        /* JADX INFO: renamed from: b */
        public void m76643b(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        /* JADX INFO: renamed from: c */
        public void m76644c(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        /* JADX INFO: renamed from: d */
        public void m76645d(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    class ShowStrategy extends BaseMotionStrategy {
        public ShowStrategy(AnimatorTracker animatorTracker) {
            super(ExtendedFloatingActionButton.this, animatorTracker);
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: b */
        public boolean mo76629b() {
            return ExtendedFloatingActionButton.this.m76618y();
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: c */
        public int mo76630c() {
            return R.animator.f81159d;
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: e */
        public void mo76631e(OnChangedCallback onChangedCallback) {
            if (onChangedCallback != null) {
                onChangedCallback.m76644c(ExtendedFloatingActionButton.this);
            }
        }

        @Override // com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: f */
        public void mo76632f() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        /* JADX INFO: renamed from: h */
        public void mo76588h() {
            super.mo76588h();
            ExtendedFloatingActionButton.this.f83413w = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.BaseMotionStrategy, com.google.android.material.floatingactionbutton.MotionStrategy
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.f83413w = 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    interface Size {
        int getHeight();

        ViewGroup.LayoutParams getLayoutParams();

        int getPaddingEnd();

        int getPaddingStart();

        int getWidth();
    }

    static {
        Class<Float> cls = Float.class;
        f83396O = new Property<View, Float>(cls, "width") { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.6
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(View view) {
                return Float.valueOf(view.getLayoutParams().width);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(View view, Float f3) {
                view.getLayoutParams().width = f3.intValue();
                view.requestLayout();
            }
        };
        f83397P = new Property<View, Float>(cls, "height") { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.7
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(View view) {
                return Float.valueOf(view.getLayoutParams().height);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(View view, Float f3) {
                view.getLayoutParams().height = f3.intValue();
                view.requestLayout();
            }
        };
        f83398Q = new Property<View, Float>(cls, "paddingStart") { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.8
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(View view) {
                return Float.valueOf(ViewCompat.m27880K(view));
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(View view, Float f3) {
                ViewCompat.m27889O0(view, f3.intValue(), view.getPaddingTop(), ViewCompat.m27878J(view), view.getPaddingBottom());
            }
        };
        f83399R = new Property<View, Float>(cls, "paddingEnd") { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.9
            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float get(View view) {
                return Float.valueOf(ViewCompat.m27878J(view));
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void set(View view, Float f3) {
                ViewCompat.m27889O0(view, ViewCompat.m27880K(view), view.getPaddingTop(), f3.intValue(), view.getPaddingBottom());
            }
        };
    }

    public ExtendedFloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81168C);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExtendedFloatingActionButton(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f83395N;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        this.f83413w = 0;
        AnimatorTracker animatorTracker = new AnimatorTracker();
        this.f83414x = animatorTracker;
        ShowStrategy showStrategy = new ShowStrategy(animatorTracker);
        this.f83400A = showStrategy;
        HideStrategy hideStrategy = new HideStrategy(animatorTracker);
        this.f83401B = hideStrategy;
        this.f83406G = true;
        this.f83407H = false;
        this.f83408I = false;
        Context context2 = getContext();
        this.f83405F = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context2, attributeSet, R.styleable.f81954g2, i3, i4, new int[0]);
        MotionSpec motionSpecM74736c = MotionSpec.m74736c(context2, typedArrayM77018i, R.styleable.f82009l2);
        MotionSpec motionSpecM74736c2 = MotionSpec.m74736c(context2, typedArrayM77018i, R.styleable.f81998k2);
        MotionSpec motionSpecM74736c3 = MotionSpec.m74736c(context2, typedArrayM77018i, R.styleable.f81976i2);
        MotionSpec motionSpecM74736c4 = MotionSpec.m74736c(context2, typedArrayM77018i, R.styleable.f82020m2);
        this.f83402C = typedArrayM77018i.getDimensionPixelSize(R.styleable.f81965h2, -1);
        int i5 = typedArrayM77018i.getInt(R.styleable.f81987j2, 1);
        this.f83412M = i5;
        this.f83403D = ViewCompat.m27880K(this);
        this.f83404E = ViewCompat.m27878J(this);
        AnimatorTracker animatorTracker2 = new AnimatorTracker();
        ChangeSizeStrategy changeSizeStrategy = new ChangeSizeStrategy(animatorTracker2, m76616w(i5), true);
        this.f83416z = changeSizeStrategy;
        ChangeSizeStrategy changeSizeStrategy2 = new ChangeSizeStrategy(animatorTracker2, new Size() { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.1
            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getHeight() {
                return ExtendedFloatingActionButton.this.getCollapsedSize();
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public ViewGroup.LayoutParams getLayoutParams() {
                return new ViewGroup.LayoutParams(getWidth(), getHeight());
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getPaddingEnd() {
                return ExtendedFloatingActionButton.this.getCollapsedPadding();
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getPaddingStart() {
                return ExtendedFloatingActionButton.this.getCollapsedPadding();
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getWidth() {
                return ExtendedFloatingActionButton.this.getCollapsedSize();
            }
        }, false);
        this.f83415y = changeSizeStrategy2;
        showStrategy.mo76589i(motionSpecM74736c);
        hideStrategy.mo76589i(motionSpecM74736c2);
        changeSizeStrategy.mo76589i(motionSpecM74736c3);
        changeSizeStrategy2.mo76589i(motionSpecM74736c4);
        typedArrayM77018i.recycle();
        setShapeAppearanceModel(ShapeAppearanceModel.m77600g(context2, attributeSet, i3, i4, ShapeAppearanceModel.f84323m).m77641m());
        m76601A();
    }

    /* JADX INFO: renamed from: A */
    private void m76601A() {
        this.f83409J = getTextColors();
    }

    /* JADX INFO: renamed from: B */
    private boolean m76602B() {
        return (ViewCompat.m27910Z(this) || (!m76618y() && this.f83408I)) && !isInEditMode();
    }

    /* JADX INFO: renamed from: w */
    private Size m76616w(int i3) {
        final Size size = new Size() { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.2
            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getHeight() {
                return ExtendedFloatingActionButton.this.getMeasuredHeight();
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public ViewGroup.LayoutParams getLayoutParams() {
                return new ViewGroup.LayoutParams(-2, -2);
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getPaddingEnd() {
                return ExtendedFloatingActionButton.this.f83404E;
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getPaddingStart() {
                return ExtendedFloatingActionButton.this.f83403D;
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getWidth() {
                return (ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2)) + ExtendedFloatingActionButton.this.f83403D + ExtendedFloatingActionButton.this.f83404E;
            }
        };
        final Size size2 = new Size() { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.3
            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getHeight() {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                if (ExtendedFloatingActionButton.this.f83411L != -1) {
                    return (ExtendedFloatingActionButton.this.f83411L == 0 || ExtendedFloatingActionButton.this.f83411L == -2) ? size.getHeight() : ExtendedFloatingActionButton.this.f83411L;
                }
                if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                    return size.getHeight();
                }
                View view = (View) ExtendedFloatingActionButton.this.getParent();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null || layoutParams.height != -2) {
                    return (view.getHeight() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingTop() + view.getPaddingBottom());
                }
                return size.getHeight();
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public ViewGroup.LayoutParams getLayoutParams() {
                return new ViewGroup.LayoutParams(-1, ExtendedFloatingActionButton.this.f83411L == 0 ? -2 : ExtendedFloatingActionButton.this.f83411L);
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getPaddingEnd() {
                return ExtendedFloatingActionButton.this.f83404E;
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getPaddingStart() {
                return ExtendedFloatingActionButton.this.f83403D;
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getWidth() {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                    return size.getWidth();
                }
                View view = (View) ExtendedFloatingActionButton.this.getParent();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null || layoutParams.width != -2) {
                    return (view.getWidth() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingLeft() + view.getPaddingRight());
                }
                return size.getWidth();
            }
        };
        Size size3 = new Size() { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.4
            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getHeight() {
                if (ExtendedFloatingActionButton.this.f83411L == -1) {
                    return size2.getHeight();
                }
                return (ExtendedFloatingActionButton.this.f83411L == 0 || ExtendedFloatingActionButton.this.f83411L == -2) ? size.getHeight() : ExtendedFloatingActionButton.this.f83411L;
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public ViewGroup.LayoutParams getLayoutParams() {
                return new ViewGroup.LayoutParams(ExtendedFloatingActionButton.this.f83410K == 0 ? -2 : ExtendedFloatingActionButton.this.f83410K, ExtendedFloatingActionButton.this.f83411L != 0 ? ExtendedFloatingActionButton.this.f83411L : -2);
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getPaddingEnd() {
                return ExtendedFloatingActionButton.this.f83404E;
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getPaddingStart() {
                return ExtendedFloatingActionButton.this.f83403D;
            }

            @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.Size
            public int getWidth() {
                if (ExtendedFloatingActionButton.this.f83410K == -1) {
                    return size2.getWidth();
                }
                return (ExtendedFloatingActionButton.this.f83410K == 0 || ExtendedFloatingActionButton.this.f83410K == -2) ? size.getWidth() : ExtendedFloatingActionButton.this.f83410K;
            }
        };
        if (i3 != 1) {
            return i3 != 2 ? size3 : size2;
        }
        return size;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public boolean m76617x() {
        if (getVisibility() == 0) {
            return this.f83413w == 1;
        }
        return this.f83413w != 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public boolean m76618y() {
        if (getVisibility() != 0) {
            return this.f83413w == 2;
        }
        return this.f83413w != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m76619z(int i3, final OnChangedCallback onChangedCallback) {
        final MotionStrategy motionStrategy;
        if (i3 == 0) {
            motionStrategy = this.f83400A;
        } else if (i3 == 1) {
            motionStrategy = this.f83401B;
        } else if (i3 == 2) {
            motionStrategy = this.f83415y;
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("Unknown strategy type: " + i3);
            }
            motionStrategy = this.f83416z;
        }
        if (motionStrategy.mo76629b()) {
            return;
        }
        if (!m76602B()) {
            motionStrategy.mo76632f();
            motionStrategy.mo76631e(onChangedCallback);
            return;
        }
        if (i3 == 2) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                this.f83410K = layoutParams.width;
                this.f83411L = layoutParams.height;
            } else {
                this.f83410K = getWidth();
                this.f83411L = getHeight();
            }
        }
        measure(0, 0);
        AnimatorSet animatorSetMo76586d = motionStrategy.mo76586d();
        animatorSetMo76586d.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.5

            /* JADX INFO: renamed from: a */
            private boolean f83424a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.f83424a = true;
                motionStrategy.mo76587g();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                motionStrategy.mo76588h();
                if (this.f83424a) {
                    return;
                }
                motionStrategy.mo76631e(onChangedCallback);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                motionStrategy.onAnimationStart(animator);
                this.f83424a = false;
            }
        });
        Iterator it = motionStrategy.mo76590j().iterator();
        while (it.hasNext()) {
            animatorSetMo76586d.addListener((Animator.AnimatorListener) it.next());
        }
        animatorSetMo76586d.start();
    }

    /* JADX INFO: renamed from: C */
    protected void m76620C(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.Behavior<ExtendedFloatingActionButton> getBehavior() {
        return this.f83405F;
    }

    int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    @VisibleForTesting
    int getCollapsedSize() {
        int i3 = this.f83402C;
        return i3 < 0 ? (Math.min(ViewCompat.m27880K(this), ViewCompat.m27878J(this)) * 2) + getIconSize() : i3;
    }

    @Nullable
    public MotionSpec getExtendMotionSpec() {
        return this.f83416z.mo76585a();
    }

    @Nullable
    public MotionSpec getHideMotionSpec() {
        return this.f83401B.mo76585a();
    }

    @Nullable
    public MotionSpec getShowMotionSpec() {
        return this.f83400A.mo76585a();
    }

    @Nullable
    public MotionSpec getShrinkMotionSpec() {
        return this.f83415y.mo76585a();
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f83406G && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.f83406G = false;
            this.f83415y.mo76632f();
        }
    }

    public void setAnimateShowBeforeLayout(boolean z2) {
        this.f83408I = z2;
    }

    public void setExtendMotionSpec(@Nullable MotionSpec motionSpec) {
        this.f83416z.mo76589i(motionSpec);
    }

    public void setExtendMotionSpecResource(@AnimatorRes int i3) {
        setExtendMotionSpec(MotionSpec.m74737d(getContext(), i3));
    }

    public void setExtended(boolean z2) {
        if (this.f83406G == z2) {
            return;
        }
        MotionStrategy motionStrategy = z2 ? this.f83416z : this.f83415y;
        if (motionStrategy.mo76629b()) {
            return;
        }
        motionStrategy.mo76632f();
    }

    public void setHideMotionSpec(@Nullable MotionSpec motionSpec) {
        this.f83401B.mo76589i(motionSpec);
    }

    public void setHideMotionSpecResource(@AnimatorRes int i3) {
        setHideMotionSpec(MotionSpec.m74737d(getContext(), i3));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i3, int i4, int i5, int i6) {
        super.setPadding(i3, i4, i5, i6);
        if (!this.f83406G || this.f83407H) {
            return;
        }
        this.f83403D = ViewCompat.m27880K(this);
        this.f83404E = ViewCompat.m27878J(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i3, int i4, int i5, int i6) {
        super.setPaddingRelative(i3, i4, i5, i6);
        if (!this.f83406G || this.f83407H) {
            return;
        }
        this.f83403D = i3;
        this.f83404E = i5;
    }

    public void setShowMotionSpec(@Nullable MotionSpec motionSpec) {
        this.f83400A.mo76589i(motionSpec);
    }

    public void setShowMotionSpecResource(@AnimatorRes int i3) {
        setShowMotionSpec(MotionSpec.m74737d(getContext(), i3));
    }

    public void setShrinkMotionSpec(@Nullable MotionSpec motionSpec) {
        this.f83415y.mo76589i(motionSpec);
    }

    public void setShrinkMotionSpecResource(@AnimatorRes int i3) {
        setShrinkMotionSpec(MotionSpec.m74737d(getContext(), i3));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i3) {
        super.setTextColor(i3);
        m76601A();
    }

    @Override // android.widget.TextView
    public void setTextColor(@NonNull ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        m76601A();
    }
}
