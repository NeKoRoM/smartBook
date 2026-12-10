package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class IndeterminateDrawable<S extends BaseProgressIndicatorSpec> extends DrawableWithAnimatedVisibilityChange {

    /* JADX INFO: renamed from: r */
    private DrawingDelegate f84047r;

    /* JADX INFO: renamed from: s */
    private IndeterminateAnimatorDelegate f84048s;

    /* JADX INFO: renamed from: t */
    private Drawable f84049t;

    /* JADX INFO: renamed from: v */
    private boolean m77298v() {
        AnimatorDurationScaleProvider animatorDurationScaleProvider = this.f84026d;
        return animatorDurationScaleProvider != null && animatorDurationScaleProvider.m77212a(this.f84024b.getContentResolver()) == 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            if (m77298v() && (drawable = this.f84049t) != null) {
                drawable.setBounds(getBounds());
                DrawableCompat.m27195n(this.f84049t, this.f84025c.f83988c[0]);
                this.f84049t.draw(canvas);
                return;
            }
            canvas.save();
            this.f84047r.m77295g(canvas, getBounds(), m77291h(), mo77272k(), mo77271j());
            int i3 = this.f84025c.f83992g;
            int alpha = getAlpha();
            if (i3 == 0) {
                this.f84047r.mo77239d(canvas, this.f84036o, 0.0f, 1.0f, this.f84025c.f83989d, alpha, 0);
            } else {
                DrawingDelegate.ActiveIndicator activeIndicator = (DrawingDelegate.ActiveIndicator) this.f84048s.f84046b.get(0);
                List list = this.f84048s.f84046b;
                DrawingDelegate.ActiveIndicator activeIndicator2 = (DrawingDelegate.ActiveIndicator) list.get(list.size() - 1);
                DrawingDelegate drawingDelegate = this.f84047r;
                if (drawingDelegate instanceof LinearDrawingDelegate) {
                    drawingDelegate.mo77239d(canvas, this.f84036o, 0.0f, activeIndicator.f84041a, this.f84025c.f83989d, alpha, i3);
                    this.f84047r.mo77239d(canvas, this.f84036o, activeIndicator2.f84042b, 1.0f, this.f84025c.f83989d, alpha, i3);
                } else {
                    alpha = 0;
                    drawingDelegate.mo77239d(canvas, this.f84036o, activeIndicator2.f84042b, 1.0f + activeIndicator.f84041a, this.f84025c.f83989d, 0, i3);
                }
            }
            for (int i4 = 0; i4 < this.f84048s.f84046b.size(); i4++) {
                DrawingDelegate.ActiveIndicator activeIndicator3 = (DrawingDelegate.ActiveIndicator) this.f84048s.f84046b.get(i4);
                this.f84047r.mo77238c(canvas, this.f84036o, activeIndicator3, getAlpha());
                if (i4 > 0 && i3 > 0) {
                    this.f84047r.mo77239d(canvas, this.f84036o, ((DrawingDelegate.ActiveIndicator) this.f84048s.f84046b.get(i4 - 1)).f84042b, activeIndicator3.f84041a, this.f84025c.f83989d, alpha, i3);
                }
            }
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f84047r.mo77240e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f84047r.mo77241f();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ boolean mo77270i() {
        return super.mo77270i();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo77271j() {
        return super.mo77271j();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ boolean mo77272k() {
        return super.mo77272k();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* JADX INFO: renamed from: m */
    public /* bridge */ /* synthetic */ void mo77273m(Animatable2Compat.AnimationCallback animationCallback) {
        super.mo77273m(animationCallback);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* JADX INFO: renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo77274q(boolean z2, boolean z3, boolean z4) {
        return super.mo77274q(z2, z3, z4);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* JADX INFO: renamed from: r */
    boolean mo77275r(boolean z2, boolean z3, boolean z4) {
        Drawable drawable;
        boolean zMo77275r = super.mo77275r(z2, z3, z4);
        if (m77298v() && (drawable = this.f84049t) != null) {
            return drawable.setVisible(z2, z3);
        }
        if (!isRunning()) {
            this.f84048s.mo77254a();
        }
        if (z2 && (z4 || (Build.VERSION.SDK_INT <= 22 && !m77298v()))) {
            this.f84048s.mo77258g();
        }
        return zMo77275r;
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* JADX INFO: renamed from: s */
    public /* bridge */ /* synthetic */ boolean mo77276s(Animatable2Compat.AnimationCallback animationCallback) {
        return super.mo77276s(animationCallback);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i3) {
        super.setAlpha(i3);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z2, boolean z3) {
        return super.setVisible(z2, z3);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    /* JADX INFO: renamed from: t */
    IndeterminateAnimatorDelegate m77299t() {
        return this.f84048s;
    }

    /* JADX INFO: renamed from: u */
    DrawingDelegate m77300u() {
        return this.f84047r;
    }

    /* JADX INFO: renamed from: w */
    void m77301w(IndeterminateAnimatorDelegate indeterminateAnimatorDelegate) {
        this.f84048s = indeterminateAnimatorDelegate;
        indeterminateAnimatorDelegate.m77297e(this);
    }
}
