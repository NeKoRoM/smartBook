package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.internal.WindowUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* JADX INFO: renamed from: a */
    private final int f84584a;

    /* JADX INFO: renamed from: b */
    private final int f84585b;

    /* JADX INFO: renamed from: c */
    private final int f84586c;

    /* JADX INFO: renamed from: d */
    private final TimeInterpolator f84587d;

    /* JADX INFO: renamed from: e */
    private final TimeInterpolator f84588e;

    /* JADX INFO: renamed from: f */
    private final TimeInterpolator f84589f;

    /* JADX INFO: renamed from: g */
    private final ViewGroup f84590g;

    /* JADX INFO: renamed from: h */
    private final Context f84591h;

    /* JADX INFO: renamed from: i */
    protected final SnackbarBaseLayout f84592i;

    /* JADX INFO: renamed from: j */
    private final com.google.android.material.snackbar.ContentViewCallback f84593j;

    /* JADX INFO: renamed from: k */
    private int f84594k;

    /* JADX INFO: renamed from: l */
    private boolean f84595l;

    /* JADX INFO: renamed from: m */
    private Anchor f84596m;

    /* JADX INFO: renamed from: p */
    private int f84599p;

    /* JADX INFO: renamed from: q */
    private int f84600q;

    /* JADX INFO: renamed from: r */
    private int f84601r;

    /* JADX INFO: renamed from: s */
    private int f84602s;

    /* JADX INFO: renamed from: t */
    private int f84603t;

    /* JADX INFO: renamed from: u */
    private int f84604u;

    /* JADX INFO: renamed from: v */
    private boolean f84605v;

    /* JADX INFO: renamed from: w */
    private List f84606w;

    /* JADX INFO: renamed from: x */
    private Behavior f84607x;

    /* JADX INFO: renamed from: y */
    private final AccessibilityManager f84608y;

    /* JADX INFO: renamed from: A */
    private static final TimeInterpolator f84577A = AnimationUtils.f82172b;

    /* JADX INFO: renamed from: B */
    private static final TimeInterpolator f84578B = AnimationUtils.f82171a;

    /* JADX INFO: renamed from: C */
    private static final TimeInterpolator f84579C = AnimationUtils.f82174d;

    /* JADX INFO: renamed from: E */
    private static final boolean f84581E = false;

    /* JADX INFO: renamed from: F */
    private static final int[] f84582F = {R.attr.f81229p0};

    /* JADX INFO: renamed from: G */
    private static final String f84583G = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: D */
    static final Handler f84580D = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 0) {
                ((BaseTransientBottomBar) message.obj).m78000a0();
                return true;
            }
            if (i3 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).m77990M(message.arg1);
            return true;
        }
    });

    /* JADX INFO: renamed from: n */
    private boolean f84597n = false;

    /* JADX INFO: renamed from: o */
    private final Runnable f84598o = new Runnable() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.2
        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f84592i == null || baseTransientBottomBar.f84591h == null) {
                return;
            }
            int iHeight = (WindowUtils.m77060a(BaseTransientBottomBar.this.f84591h).height() - BaseTransientBottomBar.this.m77947K()) + ((int) BaseTransientBottomBar.this.f84592i.getTranslationY());
            if (iHeight >= BaseTransientBottomBar.this.f84603t) {
                BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                baseTransientBottomBar2.f84604u = baseTransientBottomBar2.f84603t;
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f84592i.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.f84583G, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            baseTransientBottomBar3.f84604u = baseTransientBottomBar3.f84603t;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f84603t - iHeight;
            BaseTransientBottomBar.this.f84592i.requestLayout();
        }
    };

    /* JADX INFO: renamed from: z */
    SnackbarManager.Callback f84609z = new SnackbarManager.Callback() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.5
        @Override // com.google.android.material.snackbar.SnackbarManager.Callback
        /* JADX INFO: renamed from: a */
        public void mo78003a(int i3) {
            Handler handler = BaseTransientBottomBar.f84580D;
            handler.sendMessage(handler.obtainMessage(1, i3, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.SnackbarManager.Callback
        public void show() {
            Handler handler = BaseTransientBottomBar.f84580D;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    };

    /* JADX INFO: loaded from: classes10.dex */
    static class Anchor implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: b */
        private final WeakReference f84630b;

        /* JADX INFO: renamed from: c */
        private final WeakReference f84631c;

        /* JADX INFO: renamed from: c */
        private boolean m78004c() {
            if (this.f84630b.get() != null) {
                return false;
            }
            m78006b();
            return true;
        }

        /* JADX INFO: renamed from: a */
        View m78005a() {
            return (View) this.f84631c.get();
        }

        /* JADX INFO: renamed from: b */
        void m78006b() {
            if (this.f84631c.get() != null) {
                ((View) this.f84631c.get()).removeOnAttachStateChangeListener(this);
                ViewUtils.m77053r((View) this.f84631c.get(), this);
            }
            this.f84631c.clear();
            this.f84630b.clear();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (m78004c() || !((BaseTransientBottomBar) this.f84630b.get()).f84597n) {
                return;
            }
            ((BaseTransientBottomBar) this.f84630b.get()).m77949U();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (m78004c()) {
                return;
            }
            ViewUtils.m77037b(view, this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (m78004c()) {
                return;
            }
            ViewUtils.m77053r(view, this);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface AnimationMode {
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static abstract class BaseCallback<B> {

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface DismissEvent {
        }

        /* JADX INFO: renamed from: a */
        public void mo78007a(Object obj, int i3) {
        }

        /* JADX INFO: renamed from: b */
        public void mo78008b(Object obj) {
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: n */
        private final BehaviorDelegate f84632n = new BehaviorDelegate(this);

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: W */
        public void m78010W(BaseTransientBottomBar baseTransientBottomBar) {
            this.f84632n.m78013c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* JADX INFO: renamed from: L */
        public boolean mo75069L(View view) {
            return this.f84632n.m78011a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: q */
        public boolean mo26286q(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f84632n.m78012b(coordinatorLayout, view, motionEvent);
            return super.mo26286q(coordinatorLayout, view, motionEvent);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @RestrictTo
    public static class BehaviorDelegate {

        /* JADX INFO: renamed from: a */
        private SnackbarManager.Callback f84633a;

        public BehaviorDelegate(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.m75072S(0.1f);
            swipeDismissBehavior.m75070Q(0.6f);
            swipeDismissBehavior.m75073T(0);
        }

        /* JADX INFO: renamed from: a */
        public boolean m78011a(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        /* JADX INFO: renamed from: b */
        public void m78012b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.m26247F(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    SnackbarManager.m78037c().m78047j(this.f84633a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                SnackbarManager.m78037c().m78048k(this.f84633a);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m78013c(BaseTransientBottomBar baseTransientBottomBar) {
            this.f84633a = baseTransientBottomBar.f84609z;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Deprecated
    public interface ContentViewCallback extends com.google.android.material.snackbar.ContentViewCallback {
    }

    /* JADX INFO: loaded from: classes13.dex */
    @IntRange
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Duration {
    }

    /* JADX INFO: loaded from: classes7.dex */
    @RestrictTo
    protected static class SnackbarBaseLayout extends FrameLayout {

        /* JADX INFO: renamed from: n */
        private static final View.OnTouchListener f84634n = new View.OnTouchListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        };

        /* JADX INFO: renamed from: b */
        private BaseTransientBottomBar f84635b;

        /* JADX INFO: renamed from: c */
        ShapeAppearanceModel f84636c;

        /* JADX INFO: renamed from: d */
        private int f84637d;

        /* JADX INFO: renamed from: f */
        private final float f84638f;

        /* JADX INFO: renamed from: g */
        private final float f84639g;

        /* JADX INFO: renamed from: h */
        private final int f84640h;

        /* JADX INFO: renamed from: i */
        private final int f84641i;

        /* JADX INFO: renamed from: j */
        private ColorStateList f84642j;

        /* JADX INFO: renamed from: k */
        private PorterDuff.Mode f84643k;

        /* JADX INFO: renamed from: l */
        private Rect f84644l;

        /* JADX INFO: renamed from: m */
        private boolean f84645m;

        protected SnackbarBaseLayout(Context context, AttributeSet attributeSet) {
            super(MaterialThemeOverlay.m78534c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R.styleable.f81750M6);
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f81822T6)) {
                ViewCompat.m27869E0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81822T6, 0));
            }
            this.f84637d = typedArrayObtainStyledAttributes.getInt(R.styleable.f81782P6, 0);
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f81842V6) || typedArrayObtainStyledAttributes.hasValue(R.styleable.f81852W6)) {
                this.f84636c = ShapeAppearanceModel.m77598e(context2, attributeSet, 0, 0).m77641m();
            }
            this.f84638f = typedArrayObtainStyledAttributes.getFloat(R.styleable.f81792Q6, 1.0f);
            setBackgroundTintList(MaterialResources.m77339a(context2, typedArrayObtainStyledAttributes, R.styleable.f81802R6));
            setBackgroundTintMode(ViewUtils.m77052q(typedArrayObtainStyledAttributes.getInt(R.styleable.f81812S6, -1), PorterDuff.Mode.SRC_IN));
            this.f84639g = typedArrayObtainStyledAttributes.getFloat(R.styleable.f81772O6, 1.0f);
            this.f84640h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81761N6, -1);
            this.f84641i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f81832U6, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f84634n);
            setFocusable(true);
            if (getBackground() == null) {
                ViewCompat.m27861A0(this, m78016d());
            }
        }

        /* JADX INFO: renamed from: d */
        private Drawable m78016d() {
            int iM75910m = MaterialColors.m75910m(this, R.attr.f81238u, R.attr.f81230q, getBackgroundOverlayColorAlpha());
            ShapeAppearanceModel shapeAppearanceModel = this.f84636c;
            Drawable drawableM77981y = shapeAppearanceModel != null ? BaseTransientBottomBar.m77981y(iM75910m, shapeAppearanceModel) : BaseTransientBottomBar.m77980x(iM75910m, getResources());
            if (this.f84642j == null) {
                return DrawableCompat.m27199r(drawableM77981y);
            }
            Drawable drawableM27199r = DrawableCompat.m27199r(drawableM77981y);
            DrawableCompat.m27196o(drawableM27199r, this.f84642j);
            return drawableM27199r;
        }

        /* JADX INFO: renamed from: e */
        private void m78017e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f84644l = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f84635b = baseTransientBottomBar;
        }

        /* JADX INFO: renamed from: c */
        void m78018c(ViewGroup viewGroup) {
            this.f84645m = true;
            viewGroup.addView(this);
            this.f84645m = false;
        }

        float getActionTextColorAlpha() {
            return this.f84639g;
        }

        int getAnimationMode() {
            return this.f84637d;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f84638f;
        }

        int getMaxInlineActionWidth() {
            return this.f84641i;
        }

        int getMaxWidth() {
            return this.f84640h;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar baseTransientBottomBar = this.f84635b;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m77992P();
            }
            ViewCompat.m27950s0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar baseTransientBottomBar = this.f84635b;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m77993Q();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
            super.onLayout(z2, i3, i4, i5, i6);
            BaseTransientBottomBar baseTransientBottomBar = this.f84635b;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m77994R();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i3, int i4) {
            super.onMeasure(i3, i4);
            if (this.f84640h > 0) {
                int measuredWidth = getMeasuredWidth();
                int i5 = this.f84640h;
                if (measuredWidth > i5) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), i4);
                }
            }
        }

        void setAnimationMode(int i3) {
            this.f84637d = i3;
        }

        @Override // android.view.View
        public void setBackground(@Nullable Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(@Nullable Drawable drawable) {
            if (drawable != null && this.f84642j != null) {
                drawable = DrawableCompat.m27199r(drawable.mutate());
                DrawableCompat.m27196o(drawable, this.f84642j);
                DrawableCompat.m27197p(drawable, this.f84643k);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
            this.f84642j = colorStateList;
            if (getBackground() != null) {
                Drawable drawableM27199r = DrawableCompat.m27199r(getBackground().mutate());
                DrawableCompat.m27196o(drawableM27199r, colorStateList);
                DrawableCompat.m27197p(drawableM27199r, this.f84643k);
                if (drawableM27199r != getBackground()) {
                    super.setBackgroundDrawable(drawableM27199r);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
            this.f84643k = mode;
            if (getBackground() != null) {
                Drawable drawableM27199r = DrawableCompat.m27199r(getBackground().mutate());
                DrawableCompat.m27197p(drawableM27199r, mode);
                if (drawableM27199r != getBackground()) {
                    super.setBackgroundDrawable(drawableM27199r);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f84645m || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            m78017e((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar baseTransientBottomBar = this.f84635b;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m77964g0();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f84634n);
            super.setOnClickListener(onClickListener);
        }
    }

    protected BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, com.google.android.material.snackbar.ContentViewCallback contentViewCallback) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (contentViewCallback == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f84590g = viewGroup;
        this.f84593j = contentViewCallback;
        this.f84591h = context;
        ThemeEnforcement.m77010a(context);
        SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(m77987H(), viewGroup, false);
        this.f84592i = snackbarBaseLayout;
        snackbarBaseLayout.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.m78035c(snackbarBaseLayout.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(snackbarBaseLayout.getMaxInlineActionWidth());
        }
        snackbarBaseLayout.addView(view);
        ViewCompat.m27962y0(snackbarBaseLayout, 1);
        ViewCompat.m27873G0(snackbarBaseLayout, 1);
        ViewCompat.m27871F0(snackbarBaseLayout, true);
        ViewCompat.m27887N0(snackbarBaseLayout, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* JADX INFO: renamed from: a */
            public WindowInsetsCompat mo721a(View view2, WindowInsetsCompat windowInsetsCompat) {
                BaseTransientBottomBar.this.f84599p = windowInsetsCompat.m28194j();
                BaseTransientBottomBar.this.f84600q = windowInsetsCompat.m28195k();
                BaseTransientBottomBar.this.f84601r = windowInsetsCompat.m28196l();
                BaseTransientBottomBar.this.m77964g0();
                return windowInsetsCompat;
            }
        });
        ViewCompat.m27958w0(snackbarBaseLayout, new AccessibilityDelegateCompat() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.4
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m28356a(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
                accessibilityNodeInfoCompat.m28394v0(true);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: j */
            public boolean mo27694j(View view2, int i3, Bundle bundle) {
                if (i3 != 1048576) {
                    return super.mo27694j(view2, i3, bundle);
                }
                BaseTransientBottomBar.this.mo78002z();
                return true;
            }
        });
        this.f84608y = (AccessibilityManager) context.getSystemService("accessibility");
        this.f84586c = MotionUtils.m77123f(context, R.attr.f81193V, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
        this.f84584a = MotionUtils.m77123f(context, R.attr.f81193V, IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED);
        this.f84585b = MotionUtils.m77123f(context, R.attr.f81194W, 75);
        this.f84587d = MotionUtils.m77124g(context, R.attr.f81209f0, f84578B);
        this.f84589f = MotionUtils.m77124g(context, R.attr.f81209f0, f84579C);
        this.f84588e = MotionUtils.m77124g(context, R.attr.f81209f0, f84577A);
    }

    /* JADX INFO: renamed from: B */
    private ValueAnimator m77944B(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f84587d);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.11
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseTransientBottomBar.this.f84592i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: G */
    private ValueAnimator m77945G(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f84589f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.12
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BaseTransientBottomBar.this.f84592i.setScaleX(fFloatValue);
                BaseTransientBottomBar.this.f84592i.setScaleY(fFloatValue);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: I */
    private int m77946I() {
        int height = this.f84592i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f84592i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public int m77947K() {
        int[] iArr = new int[2];
        this.f84592i.getLocationInWindow(iArr);
        return iArr[1] + this.f84592i.getHeight();
    }

    /* JADX INFO: renamed from: O */
    private boolean m77948O() {
        ViewGroup.LayoutParams layoutParams = this.f84592i.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.LayoutParams) && (((CoordinatorLayout.LayoutParams) layoutParams).m26304f() instanceof SwipeDismissBehavior);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m77949U() {
        this.f84602s = m77979w();
        m77964g0();
    }

    /* JADX INFO: renamed from: W */
    private void m77950W(CoordinatorLayout.LayoutParams layoutParams) {
        SwipeDismissBehavior swipeDismissBehaviorM77986F = this.f84607x;
        if (swipeDismissBehaviorM77986F == null) {
            swipeDismissBehaviorM77986F = m77986F();
        }
        if (swipeDismissBehaviorM77986F instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorM77986F).m78010W(this);
        }
        swipeDismissBehaviorM77986F.m75071R(new SwipeDismissBehavior.OnDismissListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.7
            @Override // com.google.android.material.behavior.SwipeDismissBehavior.OnDismissListener
            /* JADX INFO: renamed from: a */
            public void mo75075a(View view) {
                if (view.getParent() != null) {
                    view.setVisibility(8);
                }
                BaseTransientBottomBar.this.m77982A(0);
            }

            @Override // com.google.android.material.behavior.SwipeDismissBehavior.OnDismissListener
            /* JADX INFO: renamed from: b */
            public void mo75076b(int i3) {
                if (i3 == 0) {
                    SnackbarManager.m78037c().m78048k(BaseTransientBottomBar.this.f84609z);
                } else if (i3 == 1 || i3 == 2) {
                    SnackbarManager.m78037c().m78047j(BaseTransientBottomBar.this.f84609z);
                }
            }
        });
        layoutParams.m26312o(swipeDismissBehaviorM77986F);
        if (m77983C() == null) {
            layoutParams.f34930g = 80;
        }
    }

    /* JADX INFO: renamed from: Y */
    private boolean m77951Y() {
        return this.f84603t > 0 && !this.f84595l && m77948O();
    }

    /* JADX INFO: renamed from: b0 */
    private void m77954b0() {
        if (m77998X()) {
            m78001u();
            return;
        }
        if (this.f84592i.getParent() != null) {
            this.f84592i.setVisibility(0);
        }
        m77996T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public void m77956c0() {
        ValueAnimator valueAnimatorM77944B = m77944B(0.0f, 1.0f);
        ValueAnimator valueAnimatorM77945G = m77945G(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorM77944B, valueAnimatorM77945G);
        animatorSet.setDuration(this.f84584a);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.9
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m77996T();
            }
        });
        animatorSet.start();
    }

    /* JADX INFO: renamed from: d0 */
    private void m77958d0(final int i3) {
        ValueAnimator valueAnimatorM77944B = m77944B(1.0f, 0.0f);
        valueAnimatorM77944B.setDuration(this.f84585b);
        valueAnimatorM77944B.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.10
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m77995S(i3);
            }
        });
        valueAnimatorM77944B.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public void m77960e0() {
        int iM77946I = m77946I();
        if (f84581E) {
            ViewCompat.m27926g0(this.f84592i, iM77946I);
        } else {
            this.f84592i.setTranslationY(iM77946I);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iM77946I, 0);
        valueAnimator.setInterpolator(this.f84588e);
        valueAnimator.setDuration(this.f84586c);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.13
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m77996T();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.f84593j.mo78019a(BaseTransientBottomBar.this.f84586c - BaseTransientBottomBar.this.f84584a, BaseTransientBottomBar.this.f84584a);
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(iM77946I) { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.14

            /* JADX INFO: renamed from: a */
            private int f84615a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ int f84616b;

            {
                this.f84616b = iM77946I;
                this.f84615a = iM77946I;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int iIntValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f84581E) {
                    ViewCompat.m27926g0(BaseTransientBottomBar.this.f84592i, iIntValue - this.f84615a);
                } else {
                    BaseTransientBottomBar.this.f84592i.setTranslationY(iIntValue);
                }
                this.f84615a = iIntValue;
            }
        });
        valueAnimator.start();
    }

    /* JADX INFO: renamed from: f0 */
    private void m77962f0(final int i3) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m77946I());
        valueAnimator.setInterpolator(this.f84588e);
        valueAnimator.setDuration(this.f84586c);
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.15
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BaseTransientBottomBar.this.m77995S(i3);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BaseTransientBottomBar.this.f84593j.mo78020b(0, BaseTransientBottomBar.this.f84585b);
            }
        });
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.16

            /* JADX INFO: renamed from: a */
            private int f84620a = 0;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int iIntValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                if (BaseTransientBottomBar.f84581E) {
                    ViewCompat.m27926g0(BaseTransientBottomBar.this.f84592i, iIntValue - this.f84620a);
                } else {
                    BaseTransientBottomBar.this.f84592i.setTranslationY(iIntValue);
                }
                this.f84620a = iIntValue;
            }
        });
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public void m77964g0() {
        ViewGroup.LayoutParams layoutParams = this.f84592i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(f84583G, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (this.f84592i.f84644l == null) {
            Log.w(f84583G, "Unable to update margins because original view margins are not set");
            return;
        }
        if (this.f84592i.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i3 = this.f84592i.f84644l.bottom + (m77983C() != null ? this.f84602s : this.f84599p);
        int i4 = this.f84592i.f84644l.left + this.f84600q;
        int i5 = this.f84592i.f84644l.right + this.f84601r;
        int i6 = this.f84592i.f84644l.top;
        boolean z2 = (marginLayoutParams.bottomMargin == i3 && marginLayoutParams.leftMargin == i4 && marginLayoutParams.rightMargin == i5 && marginLayoutParams.topMargin == i6) ? false : true;
        if (z2) {
            marginLayoutParams.bottomMargin = i3;
            marginLayoutParams.leftMargin = i4;
            marginLayoutParams.rightMargin = i5;
            marginLayoutParams.topMargin = i6;
            this.f84592i.requestLayout();
        }
        if ((z2 || this.f84604u != this.f84603t) && Build.VERSION.SDK_INT >= 29 && m77951Y()) {
            this.f84592i.removeCallbacks(this.f84598o);
            this.f84592i.post(this.f84598o);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m77978v(int i3) {
        if (this.f84592i.getAnimationMode() == 1) {
            m77958d0(i3);
        } else {
            m77962f0(i3);
        }
    }

    /* JADX INFO: renamed from: w */
    private int m77979w() {
        if (m77983C() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        m77983C().getLocationOnScreen(iArr);
        int i3 = iArr[1];
        int[] iArr2 = new int[2];
        this.f84590g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f84590g.getHeight()) - i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static GradientDrawable m77980x(int i3, Resources resources) {
        float dimension = resources.getDimension(R.dimen.f81316G0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i3);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static MaterialShapeDrawable m77981y(int i3, ShapeAppearanceModel shapeAppearanceModel) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(shapeAppearanceModel);
        materialShapeDrawable.m77560a0(ColorStateList.valueOf(i3));
        return materialShapeDrawable;
    }

    /* JADX INFO: renamed from: A */
    protected void m77982A(int i3) {
        SnackbarManager.m78037c().m78042b(this.f84609z, i3);
    }

    /* JADX INFO: renamed from: C */
    public View m77983C() {
        Anchor anchor = this.f84596m;
        if (anchor == null) {
            return null;
        }
        return anchor.m78005a();
    }

    /* JADX INFO: renamed from: D */
    public Context m77984D() {
        return this.f84591h;
    }

    /* JADX INFO: renamed from: E */
    public int mo77985E() {
        return this.f84594k;
    }

    /* JADX INFO: renamed from: F */
    protected SwipeDismissBehavior m77986F() {
        return new Behavior();
    }

    /* JADX INFO: renamed from: H */
    protected int m77987H() {
        return m77989L() ? R.layout.f81471B : R.layout.f81480c;
    }

    /* JADX INFO: renamed from: J */
    public View m77988J() {
        return this.f84592i;
    }

    /* JADX INFO: renamed from: L */
    protected boolean m77989L() {
        TypedArray typedArrayObtainStyledAttributes = this.f84591h.obtainStyledAttributes(f84582F);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    /* JADX INFO: renamed from: M */
    final void m77990M(int i3) {
        if (m77998X() && this.f84592i.getVisibility() == 0) {
            m77978v(i3);
        } else {
            m77995S(i3);
        }
    }

    /* JADX INFO: renamed from: N */
    public boolean m77991N() {
        return SnackbarManager.m78037c().m78044e(this.f84609z);
    }

    /* JADX INFO: renamed from: P */
    void m77992P() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f84592i.getRootWindowInsets()) == null) {
            return;
        }
        this.f84603t = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        m77964g0();
    }

    /* JADX INFO: renamed from: Q */
    void m77993Q() {
        if (m77991N()) {
            f84580D.post(new Runnable() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.6
                @Override // java.lang.Runnable
                public void run() {
                    BaseTransientBottomBar.this.m77995S(3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: R */
    void m77994R() {
        if (this.f84605v) {
            m77954b0();
            this.f84605v = false;
        }
    }

    /* JADX INFO: renamed from: S */
    void m77995S(int i3) {
        SnackbarManager.m78037c().m78045h(this.f84609z);
        List list = this.f84606w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((BaseCallback) this.f84606w.get(size)).mo78007a(this, i3);
            }
        }
        ViewParent parent = this.f84592i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f84592i);
        }
    }

    /* JADX INFO: renamed from: T */
    void m77996T() {
        SnackbarManager.m78037c().m78046i(this.f84609z);
        List list = this.f84606w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((BaseCallback) this.f84606w.get(size)).mo78008b(this);
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public BaseTransientBottomBar m77997V(int i3) {
        this.f84594k = i3;
        return this;
    }

    /* JADX INFO: renamed from: X */
    boolean m77998X() {
        AccessibilityManager accessibilityManager = this.f84608y;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* JADX INFO: renamed from: Z */
    public void mo77999Z() {
        SnackbarManager.m78037c().m78049m(mo77985E(), this.f84609z);
    }

    /* JADX INFO: renamed from: a0 */
    final void m78000a0() {
        if (this.f84592i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f84592i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                m77950W((CoordinatorLayout.LayoutParams) layoutParams);
            }
            this.f84592i.m78018c(this.f84590g);
            m77949U();
            this.f84592i.setVisibility(4);
        }
        if (ViewCompat.m27910Z(this.f84592i)) {
            m77954b0();
        } else {
            this.f84605v = true;
        }
    }

    /* JADX INFO: renamed from: u */
    void m78001u() {
        this.f84592i.post(new Runnable() { // from class: com.google.android.material.snackbar.BaseTransientBottomBar.8
            @Override // java.lang.Runnable
            public void run() {
                SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.f84592i;
                if (snackbarBaseLayout == null) {
                    return;
                }
                if (snackbarBaseLayout.getParent() != null) {
                    BaseTransientBottomBar.this.f84592i.setVisibility(0);
                }
                if (BaseTransientBottomBar.this.f84592i.getAnimationMode() == 1) {
                    BaseTransientBottomBar.this.m77956c0();
                } else {
                    BaseTransientBottomBar.this.m77960e0();
                }
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public void mo78002z() {
        m77982A(3);
    }
}
