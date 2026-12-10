package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityManagerCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ToolbarUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;

/* JADX INFO: loaded from: classes7.dex */
public class SearchBar extends Toolbar {

    /* JADX INFO: renamed from: o0 */
    private static final int f84127o0 = R.style.f81609y;

    /* JADX INFO: renamed from: W */
    private final TextView f84128W;

    /* JADX INFO: renamed from: a0 */
    private final boolean f84129a0;

    /* JADX INFO: renamed from: b0 */
    private final boolean f84130b0;

    /* JADX INFO: renamed from: c0 */
    private final SearchBarAnimationHelper f84131c0;

    /* JADX INFO: renamed from: d0 */
    private final Drawable f84132d0;

    /* JADX INFO: renamed from: e0 */
    private final boolean f84133e0;

    /* JADX INFO: renamed from: f0 */
    private final boolean f84134f0;

    /* JADX INFO: renamed from: g0 */
    private View f84135g0;

    /* JADX INFO: renamed from: h0 */
    private Integer f84136h0;

    /* JADX INFO: renamed from: i0 */
    private Drawable f84137i0;

    /* JADX INFO: renamed from: j0 */
    private int f84138j0;

    /* JADX INFO: renamed from: k0 */
    private boolean f84139k0;

    /* JADX INFO: renamed from: l0 */
    private MaterialShapeDrawable f84140l0;

    /* JADX INFO: renamed from: m0 */
    private final AccessibilityManager f84141m0;

    /* JADX INFO: renamed from: n0 */
    private final AccessibilityManagerCompat.TouchExplorationStateChangeListener f84142n0;

    /* JADX INFO: renamed from: com.google.android.material.search.SearchBar$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class ViewOnAttachStateChangeListenerC107541 implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SearchBar f84143b;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AccessibilityManagerCompat.m28287a(this.f84143b.f84141m0, this.f84143b.f84142n0);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AccessibilityManagerCompat.m28288b(this.f84143b.f84141m0, this.f84143b.f84142n0);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class OnLoadAnimationCallback {
        /* JADX INFO: renamed from: a */
        public void m77392a() {
        }
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.search.SearchBar.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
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
        String f84144d;

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f84144d = parcel.readString();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeString(this.f84144d);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* JADX INFO: renamed from: j */
        private boolean f84145j;

        public ScrollingViewBehavior() {
            this.f84145j = false;
        }

        public ScrollingViewBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f84145j = false;
        }

        /* JADX INFO: renamed from: a0 */
        private void m77396a0(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            if (Build.VERSION.SDK_INT == 21) {
                appBarLayout.setOutlineProvider(null);
            } else {
                appBarLayout.setTargetElevation(0.0f);
            }
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* JADX INFO: renamed from: V */
        protected boolean mo74873V() {
            return true;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: n */
        public boolean mo26283n(CoordinatorLayout coordinatorLayout, View view, View view2) {
            boolean zMo26283n = super.mo26283n(coordinatorLayout, view, view2);
            if (!this.f84145j && (view2 instanceof AppBarLayout)) {
                this.f84145j = true;
                m77396a0((AppBarLayout) view2);
            }
            return zMo26283n;
        }
    }

    /* JADX INFO: renamed from: U */
    private int m77383U(int i3, int i4) {
        return i3 == 0 ? i4 : i3;
    }

    /* JADX INFO: renamed from: V */
    private void m77384V() {
        View view = this.f84135g0;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i3 = measuredWidth2 + measuredWidth;
        int measuredHeight = this.f84135g0.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        m77385W(this.f84135g0, measuredWidth2, measuredHeight2, i3, measuredHeight2 + measuredHeight);
    }

    /* JADX INFO: renamed from: W */
    private void m77385W(View view, int i3, int i4, int i5, int i6) {
        if (ViewCompat.m27870F(this) == 1) {
            view.layout(getMeasuredWidth() - i5, i4, getMeasuredWidth() - i3, i6);
        } else {
            view.layout(i3, i4, i5, i6);
        }
    }

    /* JADX INFO: renamed from: X */
    private Drawable m77386X(Drawable drawable) {
        int iM75901d;
        if (!this.f84133e0 || drawable == null) {
            return drawable;
        }
        Integer num = this.f84136h0;
        if (num != null) {
            iM75901d = num.intValue();
        } else {
            iM75901d = MaterialColors.m75901d(this, drawable == this.f84132d0 ? R.attr.f81232r : R.attr.f81230q);
        }
        Drawable drawableM27199r = DrawableCompat.m27199r(drawable.mutate());
        DrawableCompat.m27195n(drawableM27199r, iM75901d);
        return drawableM27199r;
    }

    /* JADX INFO: renamed from: Y */
    private void m77387Y(int i3, int i4) {
        View view = this.f84135g0;
        if (view != null) {
            view.measure(i3, i4);
        }
    }

    /* JADX INFO: renamed from: Z */
    private void m77388Z() {
        if (this.f84130b0 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.f81315G);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = m77383U(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = m77383U(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = m77383U(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = m77383U(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m77389a0() {
        int width;
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        int right = 0;
        boolean z2 = getLayoutDirection() == 1;
        ImageButton imageButtonM77024e = ToolbarUtils.m77024e(this);
        if (imageButtonM77024e == null || !imageButtonM77024e.isClickable()) {
            width = 0;
        } else {
            width = z2 ? getWidth() - imageButtonM77024e.getLeft() : imageButtonM77024e.getRight();
        }
        ActionMenuView actionMenuViewM77021b = ToolbarUtils.m77021b(this);
        if (actionMenuViewM77021b != null) {
            right = z2 ? actionMenuViewM77021b.getRight() : getWidth() - actionMenuViewM77021b.getLeft();
        }
        float f3 = -(z2 ? right : width);
        if (!z2) {
            width = right;
        }
        setHandwritingBoundsOffsets(f3, 0.0f, -width, 0.0f);
    }

    /* JADX INFO: renamed from: b0 */
    private void m77390b0() {
        if (getLayoutParams() instanceof AppBarLayout.LayoutParams) {
            AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) getLayoutParams();
            if (this.f84139k0) {
                if (layoutParams.m74826c() == 0) {
                    layoutParams.m74830g(53);
                }
            } else if (layoutParams.m74826c() == 53) {
                layoutParams.m74830g(0);
            }
        }
    }

    private void setNavigationIconDecorative(boolean z2) {
        ImageButton imageButtonM77024e = ToolbarUtils.m77024e(this);
        if (imageButtonM77024e == null) {
            return;
        }
        imageButtonM77024e.setClickable(!z2);
        imageButtonM77024e.setFocusable(!z2);
        Drawable background = imageButtonM77024e.getBackground();
        if (background != null) {
            this.f84137i0 = background;
        }
        imageButtonM77024e.setBackgroundDrawable(z2 ? null : this.f84137i0);
        m77389a0();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (this.f84129a0 && this.f84135g0 == null && !(view instanceof ActionMenuView)) {
            this.f84135g0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i3, layoutParams);
    }

    /* JADX INFO: renamed from: c0 */
    public void m77391c0() {
        this.f84131c0.m77403g(this);
    }

    @Nullable
    public View getCenterView() {
        return this.f84135g0;
    }

    float getCompatElevation() {
        MaterialShapeDrawable materialShapeDrawable = this.f84140l0;
        return materialShapeDrawable != null ? materialShapeDrawable.m77580w() : ViewCompat.m27963z(this);
    }

    public float getCornerSize() {
        return this.f84140l0.m77549I();
    }

    @DimenRes
    @RestrictTo
    protected int getDefaultMarginVerticalResource() {
        return R.dimen.f81317H;
    }

    @DrawableRes
    @RestrictTo
    protected int getDefaultNavigationIconResource() {
        return R.drawable.ic_search_black_24;
    }

    @Nullable
    public CharSequence getHint() {
        return this.f84128W.getHint();
    }

    int getMenuResId() {
        return this.f84138j0;
    }

    @ColorInt
    public int getStrokeColor() {
        return this.f84140l0.m77546E().getDefaultColor();
    }

    @Dimension
    public float getStrokeWidth() {
        return this.f84140l0.m77547G();
    }

    @NonNull
    public CharSequence getText() {
        return this.f84128W.getText();
    }

    @NonNull
    public TextView getTextView() {
        return this.f84128W;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m77591f(this, this.f84140l0);
        m77388Z();
        m77390b0();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        int i3 = Build.VERSION.SDK_INT;
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (i3 >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        m77384V();
        m77389a0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        m77387Y(i3, i4);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        setText(savedState.f84144d);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.f84144d = text == null ? null : text.toString();
        return savedState;
    }

    public void setCenterView(@Nullable View view) {
        View view2 = this.f84135g0;
        if (view2 != null) {
            removeView(view2);
            this.f84135g0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z2) {
        this.f84139k0 = z2;
        m77390b0();
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f3) {
        super.setElevation(f3);
        MaterialShapeDrawable materialShapeDrawable = this.f84140l0;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m77559Z(f3);
        }
    }

    public void setHint(@StringRes int i3) {
        this.f84128W.setHint(i3);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        this.f84128W.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(m77386X(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f84134f0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z2) {
        this.f84131c0.m77402f(z2);
    }

    public void setStrokeColor(@ColorInt int i3) {
        if (getStrokeColor() != i3) {
            this.f84140l0.m77573l0(ColorStateList.valueOf(i3));
        }
    }

    public void setStrokeWidth(@Dimension float f3) {
        if (getStrokeWidth() != f3) {
            this.f84140l0.m77574m0(f3);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(@StringRes int i3) {
        this.f84128W.setText(i3);
    }

    public void setText(@Nullable CharSequence charSequence) {
        this.f84128W.setText(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* JADX INFO: renamed from: x */
    public void mo1895x(int i3) {
        Menu menu = getMenu();
        boolean z2 = menu instanceof MenuBuilder;
        if (z2) {
            ((MenuBuilder) menu).m1130h0();
        }
        super.mo1895x(i3);
        this.f84138j0 = i3;
        if (z2) {
            ((MenuBuilder) menu).m1128g0();
        }
    }
}
