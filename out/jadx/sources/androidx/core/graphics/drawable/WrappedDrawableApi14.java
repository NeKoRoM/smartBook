package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes9.dex */
class WrappedDrawableApi14 extends Drawable implements Drawable.Callback, WrappedDrawable, TintAwareDrawable {

    /* JADX INFO: renamed from: i */
    static final PorterDuff.Mode f35563i = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    private int f35564b;

    /* JADX INFO: renamed from: c */
    private PorterDuff.Mode f35565c;

    /* JADX INFO: renamed from: d */
    private boolean f35566d;

    /* JADX INFO: renamed from: f */
    WrappedDrawableState f35567f;

    /* JADX INFO: renamed from: g */
    private boolean f35568g;

    /* JADX INFO: renamed from: h */
    Drawable f35569h;

    WrappedDrawableApi14(Drawable drawable) {
        this.f35567f = m27260d();
        mo27258a(drawable);
    }

    WrappedDrawableApi14(WrappedDrawableState wrappedDrawableState, Resources resources) {
        this.f35567f = wrappedDrawableState;
        m27261e(resources);
    }

    /* JADX INFO: renamed from: d */
    private WrappedDrawableState m27260d() {
        return new WrappedDrawableState(this.f35567f);
    }

    /* JADX INFO: renamed from: e */
    private void m27261e(Resources resources) {
        Drawable.ConstantState constantState;
        WrappedDrawableState wrappedDrawableState = this.f35567f;
        if (wrappedDrawableState == null || (constantState = wrappedDrawableState.f35572b) == null) {
            return;
        }
        mo27258a(constantState.newDrawable(resources));
    }

    /* JADX INFO: renamed from: f */
    private boolean m27262f(int[] iArr) {
        if (!mo27263c()) {
            return false;
        }
        WrappedDrawableState wrappedDrawableState = this.f35567f;
        ColorStateList colorStateList = wrappedDrawableState.f35573c;
        PorterDuff.Mode mode = wrappedDrawableState.f35574d;
        if (colorStateList == null || mode == null) {
            this.f35566d = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f35566d || colorForState != this.f35564b || mode != this.f35565c) {
                setColorFilter(colorForState, mode);
                this.f35564b = colorForState;
                this.f35565c = mode;
                this.f35566d = true;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    /* JADX INFO: renamed from: a */
    public final void mo27258a(Drawable drawable) {
        Drawable drawable2 = this.f35569h;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f35569h = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            WrappedDrawableState wrappedDrawableState = this.f35567f;
            if (wrappedDrawableState != null) {
                wrappedDrawableState.f35572b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // androidx.core.graphics.drawable.WrappedDrawable
    /* JADX INFO: renamed from: b */
    public final Drawable mo27259b() {
        return this.f35569h;
    }

    /* JADX INFO: renamed from: c */
    protected boolean mo27263c() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f35569h.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        WrappedDrawableState wrappedDrawableState = this.f35567f;
        return changingConfigurations | (wrappedDrawableState != null ? wrappedDrawableState.getChangingConfigurations() : 0) | this.f35569h.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        WrappedDrawableState wrappedDrawableState = this.f35567f;
        if (wrappedDrawableState == null || !wrappedDrawableState.m27265a()) {
            return null;
        }
        this.f35567f.f35571a = getChangingConfigurations();
        return this.f35567f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f35569h.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f35569h.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f35569h.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getLayoutDirection() {
        return DrawableCompat.m27187f(this.f35569h);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f35569h.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f35569h.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f35569h.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f35569h.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f35569h.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f35569h.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return DrawableCompat.m27189h(this.f35569h);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        WrappedDrawableState wrappedDrawableState;
        ColorStateList colorStateList = (!mo27263c() || (wrappedDrawableState = this.f35567f) == null) ? null : wrappedDrawableState.f35573c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f35569h.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f35569h.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f35568g && super.mutate() == this) {
            this.f35567f = m27260d();
            Drawable drawable = this.f35569h;
            if (drawable != null) {
                drawable.mutate();
            }
            WrappedDrawableState wrappedDrawableState = this.f35567f;
            if (wrappedDrawableState != null) {
                Drawable drawable2 = this.f35569h;
                wrappedDrawableState.f35572b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f35568g = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f35569h;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i3) {
        return DrawableCompat.m27194m(this.f35569h, i3);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i3) {
        return this.f35569h.setLevel(i3);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
        scheduleSelf(runnable, j3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        this.f35569h.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z2) {
        DrawableCompat.m27191j(this.f35569h, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i3) {
        this.f35569h.setChangingConfigurations(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f35569h.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z2) {
        this.f35569h.setDither(z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z2) {
        this.f35569h.setFilterBitmap(z2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return m27262f(iArr) || this.f35569h.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i3) {
        setTintList(ColorStateList.valueOf(i3));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f35567f.f35573c = colorStateList;
        m27262f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f35567f.f35574d = mode;
        m27262f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z2, boolean z3) {
        return super.setVisible(z2, z3) || this.f35569h.setVisible(z2, z3);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
