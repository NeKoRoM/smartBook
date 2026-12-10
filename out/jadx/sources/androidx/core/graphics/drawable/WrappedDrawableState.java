package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes5.dex */
final class WrappedDrawableState extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a */
    int f35571a;

    /* JADX INFO: renamed from: b */
    Drawable.ConstantState f35572b;

    /* JADX INFO: renamed from: c */
    ColorStateList f35573c;

    /* JADX INFO: renamed from: d */
    PorterDuff.Mode f35574d;

    WrappedDrawableState(WrappedDrawableState wrappedDrawableState) {
        this.f35573c = null;
        this.f35574d = WrappedDrawableApi14.f35563i;
        if (wrappedDrawableState != null) {
            this.f35571a = wrappedDrawableState.f35571a;
            this.f35572b = wrappedDrawableState.f35572b;
            this.f35573c = wrappedDrawableState.f35573c;
            this.f35574d = wrappedDrawableState.f35574d;
        }
    }

    /* JADX INFO: renamed from: a */
    boolean m27265a() {
        return this.f35572b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i3 = this.f35571a;
        Drawable.ConstantState constantState = this.f35572b;
        return i3 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new WrappedDrawableApi21(this, resources);
    }
}
