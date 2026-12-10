package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatImageHelper;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.TintableBackgroundView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TintableImageSourceView;
import com.google.android.material.R;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.animation.TransformationCallback;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.expandable.ExpandableTransformationWidget;
import com.google.android.material.expandable.ExpandableWidgetHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shadow.ShadowViewDelegate;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.stateful.ExtendableSavedState;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements TintableBackgroundView, TintableImageSourceView, ExpandableTransformationWidget, Shapeable, CoordinatorLayout.AttachedBehavior {

    /* JADX INFO: renamed from: t */
    private static final int f83439t = R.style.f81602r;

    /* JADX INFO: renamed from: c */
    private ColorStateList f83440c;

    /* JADX INFO: renamed from: d */
    private PorterDuff.Mode f83441d;

    /* JADX INFO: renamed from: f */
    private ColorStateList f83442f;

    /* JADX INFO: renamed from: g */
    private PorterDuff.Mode f83443g;

    /* JADX INFO: renamed from: h */
    private ColorStateList f83444h;

    /* JADX INFO: renamed from: i */
    private int f83445i;

    /* JADX INFO: renamed from: j */
    private int f83446j;

    /* JADX INFO: renamed from: k */
    private int f83447k;

    /* JADX INFO: renamed from: l */
    private int f83448l;

    /* JADX INFO: renamed from: m */
    private int f83449m;

    /* JADX INFO: renamed from: n */
    boolean f83450n;

    /* JADX INFO: renamed from: o */
    final Rect f83451o;

    /* JADX INFO: renamed from: p */
    private final Rect f83452p;

    /* JADX INFO: renamed from: q */
    private final AppCompatImageHelper f83453q;

    /* JADX INFO: renamed from: r */
    private final ExpandableWidgetHelper f83454r;

    /* JADX INFO: renamed from: s */
    private FloatingActionButtonImpl f83455s;

    /* JADX INFO: loaded from: classes4.dex */
    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* JADX INFO: renamed from: b */
        private Rect f83458b;

        /* JADX INFO: renamed from: c */
        private OnVisibilityChangedListener f83459c;

        /* JADX INFO: renamed from: d */
        private boolean f83460d;

        public BaseBehavior() {
            this.f83460d = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f81680G2);
            this.f83460d = typedArrayObtainStyledAttributes.getBoolean(R.styleable.f81691H2, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: L */
        private static boolean m76667L(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                return ((CoordinatorLayout.LayoutParams) layoutParams).m26304f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* JADX INFO: renamed from: M */
        private void m76668M(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            int i3;
            Rect rect = floatingActionButton.f83451o;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams();
            int i4 = 0;
            if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) {
                i3 = rect.right;
            } else {
                i3 = floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin ? -rect.left : 0;
            }
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) {
                i4 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) {
                i4 = -rect.top;
            }
            if (i4 != 0) {
                ViewCompat.m27926g0(floatingActionButton, i4);
            }
            if (i3 != 0) {
                ViewCompat.m27924f0(floatingActionButton, i3);
            }
        }

        /* JADX INFO: renamed from: P */
        private boolean m76669P(View view, FloatingActionButton floatingActionButton) {
            return this.f83460d && ((CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams()).m26303e() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* JADX INFO: renamed from: Q */
        private boolean m76670Q(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m76669P(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f83458b == null) {
                this.f83458b = new Rect();
            }
            Rect rect = this.f83458b;
            DescendantOffsetUtils.m76878a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m76660n(this.f83459c, false);
                return true;
            }
            floatingActionButton.m76664t(this.f83459c, false);
            return true;
        }

        /* JADX INFO: renamed from: R */
        private boolean m76671R(View view, FloatingActionButton floatingActionButton) {
            if (!m76669P(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m76660n(this.f83459c, false);
                return true;
            }
            floatingActionButton.m76664t(this.f83459c, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public boolean mo26277h(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.f83451o;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public boolean mo26283n(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m76670Q(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!m76667L(view)) {
                return false;
            }
            m76671R(view, floatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public boolean mo26287r(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i3) {
            List listM26262v = coordinatorLayout.m26262v(floatingActionButton);
            int size = listM26262v.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = (View) listM26262v.get(i4);
                if (!(view instanceof AppBarLayout)) {
                    if (m76667L(view) && m76671R(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (m76670Q(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m26250M(floatingActionButton, i3);
            m76668M(coordinatorLayout, floatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: m */
        public void mo26282m(CoordinatorLayout.LayoutParams layoutParams) {
            if (layoutParams.f34931h == 0) {
                layoutParams.f34931h = 80;
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: K */
        public /* bridge */ /* synthetic */ boolean mo26277h(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo26277h(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: N */
        public /* bridge */ /* synthetic */ boolean mo26283n(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo26283n(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: O */
        public /* bridge */ /* synthetic */ boolean mo26287r(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i3) {
            return super.mo26287r(coordinatorLayout, floatingActionButton, i3);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: m */
        public /* bridge */ /* synthetic */ void mo26282m(CoordinatorLayout.LayoutParams layoutParams) {
            super.mo26282m(layoutParams);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static abstract class OnVisibilityChangedListener {
        /* JADX INFO: renamed from: a */
        public void mo75141a(FloatingActionButton floatingActionButton) {
        }

        /* JADX INFO: renamed from: b */
        public void mo75142b(FloatingActionButton floatingActionButton) {
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private class ShadowDelegateImpl implements ShadowViewDelegate {
        ShadowDelegateImpl() {
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        /* JADX INFO: renamed from: a */
        public void mo76675a(int i3, int i4, int i5, int i6) {
            FloatingActionButton.this.f83451o.set(i3, i4, i5, i6);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i3 + floatingActionButton.f83448l, i4 + FloatingActionButton.this.f83448l, i5 + FloatingActionButton.this.f83448l, i6 + FloatingActionButton.this.f83448l);
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        /* JADX INFO: renamed from: b */
        public boolean mo76676b() {
            return FloatingActionButton.this.f83450n;
        }

        @Override // com.google.android.material.shadow.ShadowViewDelegate
        /* JADX INFO: renamed from: c */
        public void mo76677c(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Size {
    }

    /* JADX INFO: loaded from: classes8.dex */
    class TransformationCallbackWrapper<T extends FloatingActionButton> implements FloatingActionButtonImpl.InternalTransformationCallback {

        /* JADX INFO: renamed from: a */
        private final TransformationCallback f83462a;

        TransformationCallbackWrapper(TransformationCallback transformationCallback) {
            this.f83462a = transformationCallback;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.InternalTransformationCallback
        /* JADX INFO: renamed from: a */
        public void mo76678a() {
            this.f83462a.mo74755a(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.InternalTransformationCallback
        /* JADX INFO: renamed from: b */
        public void mo76679b() {
            this.f83462a.mo74756b(FloatingActionButton.this);
        }

        public boolean equals(Object obj) {
            return (obj instanceof TransformationCallbackWrapper) && ((TransformationCallbackWrapper) obj).f83462a.equals(this.f83462a);
        }

        public int hashCode() {
            return this.f83462a.hashCode();
        }
    }

    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81170D);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f83439t;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        this.f83451o = new Rect();
        this.f83452p = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context2, attributeSet, R.styleable.f82064q2, i3, i4, new int[0]);
        this.f83440c = MaterialResources.m77339a(context2, typedArrayM77018i, R.styleable.f82086s2);
        this.f83441d = ViewUtils.m77052q(typedArrayM77018i.getInt(R.styleable.f82097t2, -1), null);
        this.f83444h = MaterialResources.m77339a(context2, typedArrayM77018i, R.styleable.f81647D2);
        this.f83446j = typedArrayM77018i.getInt(R.styleable.f82152y2, -1);
        this.f83447k = typedArrayM77018i.getDimensionPixelSize(R.styleable.f82141x2, 0);
        this.f83445i = typedArrayM77018i.getDimensionPixelSize(R.styleable.f82108u2, 0);
        float dimension = typedArrayM77018i.getDimension(R.styleable.f82119v2, 0.0f);
        float dimension2 = typedArrayM77018i.getDimension(R.styleable.f81614A2, 0.0f);
        float dimension3 = typedArrayM77018i.getDimension(R.styleable.f81636C2, 0.0f);
        this.f83450n = typedArrayM77018i.getBoolean(R.styleable.f81669F2, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.f81304A0);
        setMaxImageSize(typedArrayM77018i.getDimensionPixelSize(R.styleable.f81625B2, 0));
        MotionSpec motionSpecM74736c = MotionSpec.m74736c(context2, typedArrayM77018i, R.styleable.f81658E2);
        MotionSpec motionSpecM74736c2 = MotionSpec.m74736c(context2, typedArrayM77018i, R.styleable.f82163z2);
        ShapeAppearanceModel shapeAppearanceModelM77641m = ShapeAppearanceModel.m77600g(context2, attributeSet, i3, i4, ShapeAppearanceModel.f84323m).m77641m();
        boolean z2 = typedArrayM77018i.getBoolean(R.styleable.f82130w2, false);
        setEnabled(typedArrayM77018i.getBoolean(R.styleable.f82075r2, true));
        typedArrayM77018i.recycle();
        AppCompatImageHelper appCompatImageHelper = new AppCompatImageHelper(this);
        this.f83453q = appCompatImageHelper;
        appCompatImageHelper.m1403g(attributeSet, i3);
        this.f83454r = new ExpandableWidgetHelper(this);
        getImpl().m76715Y(shapeAppearanceModelM77641m);
        getImpl().mo76739y(this.f83440c, this.f83441d, this.f83444h, this.f83445i);
        getImpl().m76711U(dimensionPixelSize);
        getImpl().m76705O(dimension);
        getImpl().m76708R(dimension2);
        getImpl().m76712V(dimension3);
        getImpl().m76716Z(motionSpecM74736c);
        getImpl().m76707Q(motionSpecM74736c2);
        getImpl().m76706P(z2);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private FloatingActionButtonImpl getImpl() {
        if (this.f83455s == null) {
            this.f83455s = m76648h();
        }
        return this.f83455s;
    }

    /* JADX INFO: renamed from: h */
    private FloatingActionButtonImpl m76648h() {
        return new FloatingActionButtonImplLollipop(this, new ShadowDelegateImpl());
    }

    /* JADX INFO: renamed from: k */
    private int m76649k(int i3) {
        int i4 = this.f83447k;
        if (i4 != 0) {
            return i4;
        }
        Resources resources = getResources();
        if (i3 != -1) {
            return i3 != 1 ? resources.getDimensionPixelSize(R.dimen.f81361j) : resources.getDimensionPixelSize(R.dimen.f81359i);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m76649k(1) : m76649k(0);
    }

    /* JADX INFO: renamed from: l */
    private void m76650l(Rect rect) {
        m76658j(rect);
        int i3 = -this.f83455s.m76737w();
        rect.inset(i3, i3);
    }

    /* JADX INFO: renamed from: q */
    private void m76651q(Rect rect) {
        int i3 = rect.left;
        Rect rect2 = this.f83451o;
        rect.left = i3 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* JADX INFO: renamed from: r */
    private void m76652r() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f83442f;
        if (colorStateList == null) {
            DrawableCompat.m27184c(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f83443g;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(AppCompatDrawableManager.m1358e(colorForState, mode));
    }

    /* JADX INFO: renamed from: u */
    private FloatingActionButtonImpl.InternalVisibilityChangedListener m76653u(final OnVisibilityChangedListener onVisibilityChangedListener) {
        if (onVisibilityChangedListener == null) {
            return null;
        }
        return new FloatingActionButtonImpl.InternalVisibilityChangedListener() { // from class: com.google.android.material.floatingactionbutton.FloatingActionButton.1
            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.InternalVisibilityChangedListener
            /* JADX INFO: renamed from: a */
            public void mo76665a() {
                onVisibilityChangedListener.mo75142b(FloatingActionButton.this);
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButtonImpl.InternalVisibilityChangedListener
            /* JADX INFO: renamed from: b */
            public void mo76666b() {
                onVisibilityChangedListener.mo75141a(FloatingActionButton.this);
            }
        };
    }

    @Override // com.google.android.material.expandable.ExpandableWidget
    /* JADX INFO: renamed from: a */
    public boolean mo76574a() {
        return this.f83454r.m76577c();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo76696F(getDrawableState());
    }

    /* JADX INFO: renamed from: e */
    public void m76654e(Animator.AnimatorListener animatorListener) {
        getImpl().m76720e(animatorListener);
    }

    /* JADX INFO: renamed from: f */
    public void m76655f(Animator.AnimatorListener animatorListener) {
        getImpl().m76722f(animatorListener);
    }

    /* JADX INFO: renamed from: g */
    public void m76656g(TransformationCallback transformationCallback) {
        getImpl().m76724g(new TransformationCallbackWrapper(transformationCallback));
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.f83440c;
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f83441d;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.Behavior<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo76729n();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m76732q();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m76734t();
    }

    @Nullable
    public Drawable getContentBackground() {
        return getImpl().m76728m();
    }

    @Px
    public int getCustomSize() {
        return this.f83447k;
    }

    public int getExpandedComponentIdHint() {
        return this.f83454r.m76576b();
    }

    @Nullable
    public MotionSpec getHideMotionSpec() {
        return getImpl().m76731p();
    }

    @ColorInt
    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f83444h;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.f83444h;
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return (ShapeAppearanceModel) Preconditions.m27670h(getImpl().m76735u());
    }

    @Nullable
    public MotionSpec getShowMotionSpec() {
        return getImpl().m76736v();
    }

    public int getSize() {
        return this.f83446j;
    }

    int getSizeDimension() {
        return m76649k(this.f83446j);
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.f83442f;
    }

    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f83443g;
    }

    public boolean getUseCompatPadding() {
        return this.f83450n;
    }

    /* JADX INFO: renamed from: i */
    public boolean m76657i(Rect rect) {
        if (!ViewCompat.m27910Z(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        m76651q(rect);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public void m76658j(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m76651q(rect);
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo76692B();
    }

    /* JADX INFO: renamed from: m */
    public void m76659m(OnVisibilityChangedListener onVisibilityChangedListener) {
        m76660n(onVisibilityChangedListener, true);
    }

    /* JADX INFO: renamed from: n */
    void m76660n(OnVisibilityChangedListener onVisibilityChangedListener, boolean z2) {
        getImpl().m76738x(m76653u(onVisibilityChangedListener), z2);
    }

    /* JADX INFO: renamed from: o */
    public boolean m76661o() {
        return getImpl().m76740z();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m76693C();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m76695E();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i3, int i4) {
        int sizeDimension = getSizeDimension();
        this.f83448l = (sizeDimension - this.f83449m) / 2;
        getImpl().m76725g0();
        int iMin = Math.min(View.resolveSize(sizeDimension, i3), View.resolveSize(sizeDimension, i4));
        Rect rect = this.f83451o;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.m28827c());
        this.f83454r.m76578d((Bundle) Preconditions.m27670h((Bundle) extendableSavedState.f84663d.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        extendableSavedState.f84663d.put("expandableWidgetHelper", this.f83454r.m76579e());
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            m76650l(this.f83452p);
            if (!this.f83452p.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p */
    public boolean m76662p() {
        return getImpl().m76691A();
    }

    /* JADX INFO: renamed from: s */
    public void m76663s(OnVisibilityChangedListener onVisibilityChangedListener) {
        m76664t(onVisibilityChangedListener, true);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (this.f83440c != colorStateList) {
            this.f83440c = colorStateList;
            getImpl().m76703M(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f83441d != mode) {
            this.f83441d = mode;
            getImpl().m76704N(mode);
        }
    }

    public void setCompatElevation(float f3) {
        getImpl().m76705O(f3);
    }

    public void setCompatElevationResource(@DimenRes int i3) {
        setCompatElevation(getResources().getDimension(i3));
    }

    public void setCompatHoveredFocusedTranslationZ(float f3) {
        getImpl().m76708R(f3);
    }

    public void setCompatHoveredFocusedTranslationZResource(@DimenRes int i3) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i3));
    }

    public void setCompatPressedTranslationZ(float f3) {
        getImpl().m76712V(f3);
    }

    public void setCompatPressedTranslationZResource(@DimenRes int i3) {
        setCompatPressedTranslationZ(getResources().getDimension(i3));
    }

    public void setCustomSize(@Px int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i3 != this.f83447k) {
            this.f83447k = i3;
            requestLayout();
        }
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f3) {
        super.setElevation(f3);
        getImpl().m76726h0(f3);
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        if (z2 != getImpl().m76730o()) {
            getImpl().m76706P(z2);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(@IdRes int i3) {
        this.f83454r.m76580f(i3);
    }

    public void setHideMotionSpec(@Nullable MotionSpec motionSpec) {
        getImpl().m76707Q(motionSpec);
    }

    public void setHideMotionSpecResource(@AnimatorRes int i3) {
        setHideMotionSpec(MotionSpec.m74737d(getContext(), i3));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().m76723f0();
            if (this.f83442f != null) {
                m76652r();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i3) {
        this.f83453q.m1405i(i3);
        m76652r();
    }

    public void setMaxImageSize(int i3) {
        this.f83449m = i3;
        getImpl().m76710T(i3);
    }

    public void setRippleColor(@ColorInt int i3) {
        setRippleColor(ColorStateList.valueOf(i3));
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f83444h != colorStateList) {
            this.f83444h = colorStateList;
            getImpl().mo76713W(this.f83444h);
        }
    }

    @Override // android.view.View
    public void setScaleX(float f3) {
        super.setScaleX(f3);
        getImpl().m76700J();
    }

    @Override // android.view.View
    public void setScaleY(float f3) {
        super.setScaleY(f3);
        getImpl().m76700J();
    }

    @RestrictTo
    @VisibleForTesting
    public void setShadowPaddingEnabled(boolean z2) {
        getImpl().m76714X(z2);
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        getImpl().m76715Y(shapeAppearanceModel);
    }

    public void setShowMotionSpec(@Nullable MotionSpec motionSpec) {
        getImpl().m76716Z(motionSpec);
    }

    public void setShowMotionSpecResource(@AnimatorRes int i3) {
        setShowMotionSpec(MotionSpec.m74737d(getContext(), i3));
    }

    public void setSize(int i3) {
        this.f83447k = 0;
        if (i3 != this.f83446j) {
            this.f83446j = i3;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        if (this.f83442f != colorStateList) {
            this.f83442f = colorStateList;
            m76652r();
        }
    }

    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f83443g != mode) {
            this.f83443g = mode;
            m76652r();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f3) {
        super.setTranslationX(f3);
        getImpl().m76701K();
    }

    @Override // android.view.View
    public void setTranslationY(float f3) {
        super.setTranslationY(f3);
        getImpl().m76701K();
    }

    @Override // android.view.View
    public void setTranslationZ(float f3) {
        super.setTranslationZ(f3);
        getImpl().m76701K();
    }

    public void setUseCompatPadding(boolean z2) {
        if (this.f83450n != z2) {
            this.f83450n = z2;
            getImpl().mo76694D();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
    }

    /* JADX INFO: renamed from: t */
    void m76664t(OnVisibilityChangedListener onVisibilityChangedListener, boolean z2) {
        getImpl().m76719d0(m76653u(onVisibilityChangedListener), z2);
    }
}
