package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class NavigationBarView extends FrameLayout {

    /* JADX INFO: renamed from: b */
    private final NavigationBarMenu f83926b;

    /* JADX INFO: renamed from: c */
    private final NavigationBarMenuView f83927c;

    /* JADX INFO: renamed from: d */
    private final NavigationBarPresenter f83928d;

    /* JADX INFO: renamed from: f */
    private MenuInflater f83929f;

    /* JADX INFO: renamed from: g */
    private OnItemSelectedListener f83930g;

    /* JADX INFO: renamed from: h */
    private OnItemReselectedListener f83931h;

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface LabelVisibility {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface OnItemReselectedListener {
        /* JADX INFO: renamed from: a */
        void m77177a(MenuItem menuItem);
    }

    public interface OnItemSelectedListener {
        /* JADX INFO: renamed from: a */
        boolean mo77178a(MenuItem menuItem);
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.navigation.NavigationBarView.SavedState.1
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
        Bundle f83933d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m77179d(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* JADX INFO: renamed from: d */
        private void m77179d(Parcel parcel, ClassLoader classLoader) {
            this.f83933d = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeBundle(this.f83933d);
        }
    }

    public NavigationBarView(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        NavigationBarPresenter navigationBarPresenter = new NavigationBarPresenter();
        this.f83928d = navigationBarPresenter;
        Context context2 = getContext();
        TintTypedArray tintTypedArrayM77019j = ThemeEnforcement.m77019j(context2, attributeSet, R.styleable.f81617A5, i3, i4, R.styleable.f81760N5, R.styleable.f81738L5);
        NavigationBarMenu navigationBarMenu = new NavigationBarMenu(context2, getClass(), getMaxItemCount());
        this.f83926b = navigationBarMenu;
        NavigationBarMenuView navigationBarMenuViewMo75172c = mo75172c(context2);
        this.f83927c = navigationBarMenuViewMo75172c;
        navigationBarPresenter.m77170j(navigationBarMenuViewMo75172c);
        navigationBarPresenter.m77169a(1);
        navigationBarMenuViewMo75172c.setPresenter(navigationBarPresenter);
        navigationBarMenu.m1119b(navigationBarPresenter);
        navigationBarPresenter.mo1026h(getContext(), navigationBarMenu);
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81694H5)) {
            navigationBarMenuViewMo75172c.setIconTintList(tintTypedArrayM77019j.m1833c(R.styleable.f81694H5));
        } else {
            navigationBarMenuViewMo75172c.setIconTintList(navigationBarMenuViewMo75172c.m77164e(android.R.attr.textColorSecondary));
        }
        setItemIconSize(tintTypedArrayM77019j.m1836f(R.styleable.f81683G5, getResources().getDimensionPixelSize(R.dimen.f81308C0)));
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81760N5)) {
            setItemTextAppearanceInactive(tintTypedArrayM77019j.m1844n(R.styleable.f81760N5, 0));
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81738L5)) {
            setItemTextAppearanceActive(tintTypedArrayM77019j.m1844n(R.styleable.f81738L5, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(tintTypedArrayM77019j.m1831a(R.styleable.f81749M5, true));
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81771O5)) {
            setItemTextColor(tintTypedArrayM77019j.m1833c(R.styleable.f81771O5));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListM76552g = DrawableUtils.m76552g(background);
        if (background == null || colorStateListM76552g != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(ShapeAppearanceModel.m77598e(context2, attributeSet, i3, i4).m77641m());
            if (colorStateListM76552g != null) {
                materialShapeDrawable.m77560a0(colorStateListM76552g);
            }
            materialShapeDrawable.m77553P(context2);
            ViewCompat.m27861A0(this, materialShapeDrawable);
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81716J5)) {
            setItemPaddingTop(tintTypedArrayM77019j.m1836f(R.styleable.f81716J5, 0));
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81705I5)) {
            setItemPaddingBottom(tintTypedArrayM77019j.m1836f(R.styleable.f81705I5, 0));
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81628B5)) {
            setActiveIndicatorLabelPadding(tintTypedArrayM77019j.m1836f(R.styleable.f81628B5, 0));
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81650D5)) {
            setElevation(tintTypedArrayM77019j.m1836f(R.styleable.f81650D5, 0));
        }
        DrawableCompat.m27196o(getBackground().mutate(), MaterialResources.m77340b(context2, tintTypedArrayM77019j, R.styleable.f81639C5));
        setLabelVisibilityMode(tintTypedArrayM77019j.m1842l(R.styleable.f81781P5, -1));
        int iM1844n = tintTypedArrayM77019j.m1844n(R.styleable.f81672F5, 0);
        if (iM1844n != 0) {
            navigationBarMenuViewMo75172c.setItemBackgroundRes(iM1844n);
        } else {
            setItemRippleColor(MaterialResources.m77340b(context2, tintTypedArrayM77019j, R.styleable.f81727K5));
        }
        int iM1844n2 = tintTypedArrayM77019j.m1844n(R.styleable.f81661E5, 0);
        if (iM1844n2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iM1844n2, R.styleable.f82111u5);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f82133w5, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f82122v5, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.f82155y5, 0));
            setItemActiveIndicatorColor(MaterialResources.m77339a(context2, typedArrayObtainStyledAttributes, R.styleable.f82144x5));
            setItemActiveIndicatorShapeAppearance(ShapeAppearanceModel.m77595b(context2, typedArrayObtainStyledAttributes.getResourceId(R.styleable.f82166z5, 0), 0).m77641m());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81791Q5)) {
            m77176d(tintTypedArrayM77019j.m1844n(R.styleable.f81791Q5, 0));
        }
        tintTypedArrayM77019j.m1850w();
        addView(navigationBarMenuViewMo75172c);
        navigationBarMenu.mo1113V(new MenuBuilder.Callback() { // from class: com.google.android.material.navigation.NavigationBarView.1
            @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
            /* JADX INFO: renamed from: a */
            public boolean mo699a(MenuBuilder menuBuilder, MenuItem menuItem) {
                if (NavigationBarView.this.f83931h == null || menuItem.getItemId() != NavigationBarView.this.getSelectedItemId()) {
                    return (NavigationBarView.this.f83930g == null || NavigationBarView.this.f83930g.mo77178a(menuItem)) ? false : true;
                }
                NavigationBarView.this.f83931h.m77177a(menuItem);
                return true;
            }

            @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
            /* JADX INFO: renamed from: b */
            public void mo700b(MenuBuilder menuBuilder) {
            }
        });
    }

    private MenuInflater getMenuInflater() {
        if (this.f83929f == null) {
            this.f83929f = new SupportMenuInflater(getContext());
        }
        return this.f83929f;
    }

    /* JADX INFO: renamed from: c */
    protected abstract NavigationBarMenuView mo75172c(Context context);

    /* JADX INFO: renamed from: d */
    public void m77176d(int i3) {
        this.f83928d.m77171m(true);
        getMenuInflater().inflate(i3, this.f83926b);
        this.f83928d.m77171m(false);
        this.f83928d.mo1023e(true);
    }

    @Px
    public int getActiveIndicatorLabelPadding() {
        return this.f83927c.getActiveIndicatorLabelPadding();
    }

    @Nullable
    public ColorStateList getItemActiveIndicatorColor() {
        return this.f83927c.getItemActiveIndicatorColor();
    }

    @Px
    public int getItemActiveIndicatorHeight() {
        return this.f83927c.getItemActiveIndicatorHeight();
    }

    @Px
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f83927c.getItemActiveIndicatorMarginHorizontal();
    }

    @Nullable
    public ShapeAppearanceModel getItemActiveIndicatorShapeAppearance() {
        return this.f83927c.getItemActiveIndicatorShapeAppearance();
    }

    @Px
    public int getItemActiveIndicatorWidth() {
        return this.f83927c.getItemActiveIndicatorWidth();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f83927c.getItemBackground();
    }

    @DrawableRes
    @Deprecated
    public int getItemBackgroundResource() {
        return this.f83927c.getItemBackgroundRes();
    }

    @Dimension
    public int getItemIconSize() {
        return this.f83927c.getItemIconSize();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f83927c.getIconTintList();
    }

    @Px
    public int getItemPaddingBottom() {
        return this.f83927c.getItemPaddingBottom();
    }

    @Px
    public int getItemPaddingTop() {
        return this.f83927c.getItemPaddingTop();
    }

    @Nullable
    public ColorStateList getItemRippleColor() {
        return this.f83927c.getItemRippleColor();
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f83927c.getItemTextAppearanceActive();
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f83927c.getItemTextAppearanceInactive();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f83927c.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f83927c.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    @NonNull
    public Menu getMenu() {
        return this.f83926b;
    }

    @NonNull
    @RestrictTo
    public MenuView getMenuView() {
        return this.f83927c;
    }

    @NonNull
    @RestrictTo
    public NavigationBarPresenter getPresenter() {
        return this.f83928d;
    }

    @IdRes
    public int getSelectedItemId() {
        return this.f83927c.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m77590e(this);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        this.f83926b.m1110S(savedState.f83933d);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f83933d = bundle;
        this.f83926b.m1112U(bundle);
        return savedState;
    }

    public void setActiveIndicatorLabelPadding(@Px int i3) {
        this.f83927c.setActiveIndicatorLabelPadding(i3);
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        MaterialShapeUtils.m77589d(this, f3);
    }

    public void setItemActiveIndicatorColor(@Nullable ColorStateList colorStateList) {
        this.f83927c.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z2) {
        this.f83927c.setItemActiveIndicatorEnabled(z2);
    }

    public void setItemActiveIndicatorHeight(@Px int i3) {
        this.f83927c.setItemActiveIndicatorHeight(i3);
    }

    public void setItemActiveIndicatorMarginHorizontal(@Px int i3) {
        this.f83927c.setItemActiveIndicatorMarginHorizontal(i3);
    }

    public void setItemActiveIndicatorShapeAppearance(@Nullable ShapeAppearanceModel shapeAppearanceModel) {
        this.f83927c.setItemActiveIndicatorShapeAppearance(shapeAppearanceModel);
    }

    public void setItemActiveIndicatorWidth(@Px int i3) {
        this.f83927c.setItemActiveIndicatorWidth(i3);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f83927c.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(@DrawableRes int i3) {
        this.f83927c.setItemBackgroundRes(i3);
    }

    public void setItemIconSize(@Dimension int i3) {
        this.f83927c.setItemIconSize(i3);
    }

    public void setItemIconSizeRes(@DimenRes int i3) {
        setItemIconSize(getResources().getDimensionPixelSize(i3));
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f83927c.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(@Px int i3) {
        this.f83927c.setItemPaddingBottom(i3);
    }

    public void setItemPaddingTop(@Px int i3) {
        this.f83927c.setItemPaddingTop(i3);
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.f83927c.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(@StyleRes int i3) {
        this.f83927c.setItemTextAppearanceActive(i3);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z2) {
        this.f83927c.setItemTextAppearanceActiveBoldEnabled(z2);
    }

    public void setItemTextAppearanceInactive(@StyleRes int i3) {
        this.f83927c.setItemTextAppearanceInactive(i3);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f83927c.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i3) {
        if (this.f83927c.getLabelVisibilityMode() != i3) {
            this.f83927c.setLabelVisibilityMode(i3);
            this.f83928d.mo1023e(false);
        }
    }

    public void setOnItemReselectedListener(@Nullable OnItemReselectedListener onItemReselectedListener) {
        this.f83931h = onItemReselectedListener;
    }

    public void setOnItemSelectedListener(@Nullable OnItemSelectedListener onItemSelectedListener) {
        this.f83930g = onItemSelectedListener;
    }

    public void setSelectedItemId(@IdRes int i3) {
        MenuItem menuItemFindItem = this.f83926b.findItem(i3);
        if (menuItemFindItem == null || this.f83926b.m1107O(menuItemFindItem, this.f83928d, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
