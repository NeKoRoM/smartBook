package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes14.dex */
class ActionBarBackgroundDrawable extends Drawable {

    /* JADX INFO: renamed from: a */
    final ActionBarContainer f2899a;

    @RequiresApi
    private static class Api21Impl {
        /* JADX INFO: renamed from: a */
        public static void m1213a(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public ActionBarBackgroundDrawable(ActionBarContainer actionBarContainer) {
        this.f2899a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f2899a;
        if (actionBarContainer.f2907j) {
            Drawable drawable = actionBarContainer.f2906i;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f2904g;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f2899a;
        Drawable drawable3 = actionBarContainer2.f2905h;
        if (drawable3 == null || !actionBarContainer2.f2908k) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f2899a;
        if (actionBarContainer.f2907j) {
            if (actionBarContainer.f2906i != null) {
                Api21Impl.m1213a(actionBarContainer.f2904g, outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f2904g;
            if (drawable != null) {
                Api21Impl.m1213a(drawable, outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
