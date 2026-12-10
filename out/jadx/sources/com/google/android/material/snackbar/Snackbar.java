package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes5.dex */
public class Snackbar extends BaseTransientBottomBar<Snackbar> {

    /* JADX INFO: renamed from: J */
    private static final int[] f84646J;

    /* JADX INFO: renamed from: K */
    private static final int[] f84647K;

    /* JADX INFO: renamed from: H */
    private final AccessibilityManager f84648H;

    /* JADX INFO: renamed from: I */
    private boolean f84649I;

    /* JADX INFO: loaded from: classes12.dex */
    public static class Callback extends BaseTransientBottomBar.BaseCallback<Snackbar> {
        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo78007a(Snackbar snackbar, int i3) {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.BaseCallback
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo78008b(Snackbar snackbar) {
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @RestrictTo
    public static final class SnackbarLayout extends BaseTransientBottomBar.SnackbarBaseLayout {
        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i3, int i4) {
            super.onMeasure(i3, i4);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                }
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(@Nullable Drawable drawable) {
            super.setBackground(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(@Nullable Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.SnackbarBaseLayout, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }
    }

    static {
        int i3 = R.attr.f81227o0;
        f84646J = new int[]{i3};
        f84647K = new int[]{i3, R.attr.f81231q0};
    }

    private Snackbar(Context context, ViewGroup viewGroup, View view, ContentViewCallback contentViewCallback) {
        super(context, viewGroup, view, contentViewCallback);
        this.f84648H = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    /* JADX INFO: renamed from: h0 */
    private static ViewGroup m78021h0(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    /* JADX INFO: renamed from: i0 */
    private SnackbarContentLayout m78022i0() {
        return (SnackbarContentLayout) this.f84592i.getChildAt(0);
    }

    /* JADX INFO: renamed from: j0 */
    private TextView m78023j0() {
        return m78022i0().getMessageView();
    }

    /* JADX INFO: renamed from: k0 */
    private static boolean m78024k0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f84647K);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == -1 || resourceId2 == -1) ? false : true;
    }

    /* JADX INFO: renamed from: l0 */
    public static Snackbar m78025l0(View view, CharSequence charSequence, int i3) {
        return m78026m0(null, view, charSequence, i3);
    }

    /* JADX INFO: renamed from: m0 */
    private static Snackbar m78026m0(Context context, View view, CharSequence charSequence, int i3) {
        ViewGroup viewGroupM78021h0 = m78021h0(view);
        if (viewGroupM78021h0 == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        if (context == null) {
            context = viewGroupM78021h0.getContext();
        }
        SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) LayoutInflater.from(context).inflate(m78024k0(context) ? R.layout.f81472C : R.layout.f81481d, viewGroupM78021h0, false);
        Snackbar snackbar = new Snackbar(context, viewGroupM78021h0, snackbarContentLayout, snackbarContentLayout);
        snackbar.m78029p0(charSequence);
        snackbar.m77997V(i3);
        return snackbar;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* JADX INFO: renamed from: E */
    public int mo77985E() {
        int iMo77985E = super.mo77985E();
        if (iMo77985E == -2) {
            return -2;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return this.f84648H.getRecommendedTimeoutMillis(iMo77985E, (this.f84649I ? 4 : 0) | 3);
        }
        if (this.f84649I && this.f84648H.isTouchExplorationEnabled()) {
            return -2;
        }
        return iMo77985E;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* JADX INFO: renamed from: Z */
    public void mo77999Z() {
        super.mo77999Z();
    }

    /* JADX INFO: renamed from: n0 */
    public Snackbar m78027n0(int i3) {
        return m78028o0(ColorStateList.valueOf(i3));
    }

    /* JADX INFO: renamed from: o0 */
    public Snackbar m78028o0(ColorStateList colorStateList) {
        this.f84592i.setBackgroundTintList(colorStateList);
        return this;
    }

    /* JADX INFO: renamed from: p0 */
    public Snackbar m78029p0(CharSequence charSequence) {
        m78023j0().setText(charSequence);
        return this;
    }

    /* JADX INFO: renamed from: q0 */
    public Snackbar m78030q0(int i3) {
        m78023j0().setTextColor(i3);
        return this;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* JADX INFO: renamed from: z */
    public void mo78002z() {
        super.mo78002z();
    }
}
