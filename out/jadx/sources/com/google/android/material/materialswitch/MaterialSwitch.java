package com.google.android.material.materialswitch;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import com.google.android.material.R;
import com.google.android.material.drawable.DrawableUtils;

/* JADX INFO: loaded from: classes12.dex */
public class MaterialSwitch extends SwitchCompat {

    /* JADX INFO: renamed from: p */
    private static final int f83795p = R.style.f81608x;

    /* JADX INFO: renamed from: q */
    private static final int[] f83796q = {R.attr.f81247y0};

    /* JADX INFO: renamed from: b */
    private Drawable f83797b;

    /* JADX INFO: renamed from: c */
    private Drawable f83798c;

    /* JADX INFO: renamed from: d */
    private int f83799d;

    /* JADX INFO: renamed from: f */
    private Drawable f83800f;

    /* JADX INFO: renamed from: g */
    private Drawable f83801g;

    /* JADX INFO: renamed from: h */
    private ColorStateList f83802h;

    /* JADX INFO: renamed from: i */
    private ColorStateList f83803i;

    /* JADX INFO: renamed from: j */
    private PorterDuff.Mode f83804j;

    /* JADX INFO: renamed from: k */
    private ColorStateList f83805k;

    /* JADX INFO: renamed from: l */
    private ColorStateList f83806l;

    /* JADX INFO: renamed from: m */
    private PorterDuff.Mode f83807m;

    /* JADX INFO: renamed from: n */
    private int[] f83808n;

    /* JADX INFO: renamed from: o */
    private int[] f83809o;

    /* JADX INFO: renamed from: o */
    private void m77063o() {
        this.f83797b = DrawableUtils.m76548c(this.f83797b, this.f83802h, getThumbTintMode());
        this.f83798c = DrawableUtils.m76548c(this.f83798c, this.f83803i, this.f83804j);
        m77066r();
        Drawable drawable = this.f83797b;
        Drawable drawable2 = this.f83798c;
        int i3 = this.f83799d;
        super.setThumbDrawable(DrawableUtils.m76547b(drawable, drawable2, i3, i3));
        refreshDrawableState();
    }

    /* JADX INFO: renamed from: p */
    private void m77064p() {
        this.f83800f = DrawableUtils.m76548c(this.f83800f, this.f83805k, getTrackTintMode());
        this.f83801g = DrawableUtils.m76548c(this.f83801g, this.f83806l, this.f83807m);
        m77066r();
        Drawable layerDrawable = this.f83800f;
        if (layerDrawable != null && this.f83801g != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.f83800f, this.f83801g});
        } else if (layerDrawable == null) {
            layerDrawable = this.f83801g;
        }
        if (layerDrawable != null) {
            setSwitchMinWidth(layerDrawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(layerDrawable);
    }

    /* JADX INFO: renamed from: q */
    private static void m77065q(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f3) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        DrawableCompat.m27195n(drawable, ColorUtils.m27078e(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f3));
    }

    /* JADX INFO: renamed from: r */
    private void m77066r() {
        if (this.f83802h == null && this.f83803i == null && this.f83805k == null && this.f83806l == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.f83802h;
        if (colorStateList != null) {
            m77065q(this.f83797b, colorStateList, this.f83808n, this.f83809o, thumbPosition);
        }
        ColorStateList colorStateList2 = this.f83803i;
        if (colorStateList2 != null) {
            m77065q(this.f83798c, colorStateList2, this.f83808n, this.f83809o, thumbPosition);
        }
        ColorStateList colorStateList3 = this.f83805k;
        if (colorStateList3 != null) {
            m77065q(this.f83800f, colorStateList3, this.f83808n, this.f83809o, thumbPosition);
        }
        ColorStateList colorStateList4 = this.f83806l;
        if (colorStateList4 != null) {
            m77065q(this.f83801g, colorStateList4, this.f83808n, this.f83809o, thumbPosition);
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public Drawable getThumbDrawable() {
        return this.f83797b;
    }

    @Nullable
    public Drawable getThumbIconDrawable() {
        return this.f83798c;
    }

    @Px
    public int getThumbIconSize() {
        return this.f83799d;
    }

    @Nullable
    public ColorStateList getThumbIconTintList() {
        return this.f83803i;
    }

    @NonNull
    public PorterDuff.Mode getThumbIconTintMode() {
        return this.f83804j;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public ColorStateList getThumbTintList() {
        return this.f83802h;
    }

    @Nullable
    public Drawable getTrackDecorationDrawable() {
        return this.f83801g;
    }

    @Nullable
    public ColorStateList getTrackDecorationTintList() {
        return this.f83806l;
    }

    @NonNull
    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.f83807m;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public Drawable getTrackDrawable() {
        return this.f83800f;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    @Nullable
    public ColorStateList getTrackTintList() {
        return this.f83805k;
    }

    @Override // android.view.View
    public void invalidate() {
        m77066r();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        if (this.f83798c != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f83796q);
        }
        this.f83808n = DrawableUtils.m76555j(iArrOnCreateDrawableState);
        this.f83809o = DrawableUtils.m76551f(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(@Nullable Drawable drawable) {
        this.f83797b = drawable;
        m77063o();
    }

    public void setThumbIconDrawable(@Nullable Drawable drawable) {
        this.f83798c = drawable;
        m77063o();
    }

    public void setThumbIconResource(@DrawableRes int i3) {
        setThumbIconDrawable(AppCompatResources.m875b(getContext(), i3));
    }

    public void setThumbIconSize(@Px int i3) {
        if (this.f83799d != i3) {
            this.f83799d = i3;
            m77063o();
        }
    }

    public void setThumbIconTintList(@Nullable ColorStateList colorStateList) {
        this.f83803i = colorStateList;
        m77063o();
    }

    public void setThumbIconTintMode(@NonNull PorterDuff.Mode mode) {
        this.f83804j = mode;
        m77063o();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(@Nullable ColorStateList colorStateList) {
        this.f83802h = colorStateList;
        m77063o();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(@Nullable PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        m77063o();
    }

    public void setTrackDecorationDrawable(@Nullable Drawable drawable) {
        this.f83801g = drawable;
        m77064p();
    }

    public void setTrackDecorationResource(@DrawableRes int i3) {
        setTrackDecorationDrawable(AppCompatResources.m875b(getContext(), i3));
    }

    public void setTrackDecorationTintList(@Nullable ColorStateList colorStateList) {
        this.f83806l = colorStateList;
        m77064p();
    }

    public void setTrackDecorationTintMode(@NonNull PorterDuff.Mode mode) {
        this.f83807m = mode;
        m77064p();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(@Nullable Drawable drawable) {
        this.f83800f = drawable;
        m77064p();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(@Nullable ColorStateList colorStateList) {
        this.f83805k = colorStateList;
        m77064p();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(@Nullable PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        m77064p();
    }
}
