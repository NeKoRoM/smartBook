package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.core.math.MathUtils;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;

/* JADX INFO: loaded from: classes8.dex */
public final class DeterminateDrawable<S extends BaseProgressIndicatorSpec> extends DrawableWithAnimatedVisibilityChange {

    /* JADX INFO: renamed from: w */
    private static final FloatPropertyCompat f84017w = new FloatPropertyCompat<DeterminateDrawable<?>>("indicatorLevel") { // from class: com.google.android.material.progressindicator.DeterminateDrawable.1
        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo30344a(DeterminateDrawable determinateDrawable) {
            return determinateDrawable.m77268w() * 10000.0f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo30345b(DeterminateDrawable determinateDrawable, float f3) {
            determinateDrawable.m77269x(f3 / 10000.0f);
        }
    };

    /* JADX INFO: renamed from: r */
    private DrawingDelegate f84018r;

    /* JADX INFO: renamed from: s */
    private final SpringForce f84019s;

    /* JADX INFO: renamed from: t */
    private final SpringAnimation f84020t;

    /* JADX INFO: renamed from: u */
    private final DrawingDelegate.ActiveIndicator f84021u;

    /* JADX INFO: renamed from: v */
    private boolean f84022v;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public float m77268w() {
        return this.f84021u.f84042b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public void m77269x(float f3) {
        this.f84021u.f84042b = f3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.f84018r.m77295g(canvas, getBounds(), m77291h(), mo77272k(), mo77271j());
            this.f84036o.setStyle(Paint.Style.FILL);
            this.f84036o.setAntiAlias(true);
            DrawingDelegate.ActiveIndicator activeIndicator = this.f84021u;
            BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f84025c;
            activeIndicator.f84043c = baseProgressIndicatorSpec.f83988c[0];
            int iM27401a = baseProgressIndicatorSpec.f83992g;
            if (iM27401a > 0) {
                if (!(this.f84018r instanceof LinearDrawingDelegate)) {
                    iM27401a = (int) ((iM27401a * MathUtils.m27401a(m77268w(), 0.0f, 0.01f)) / 0.01f);
                }
                this.f84018r.mo77239d(canvas, this.f84036o, m77268w(), 1.0f, this.f84025c.f83989d, getAlpha(), iM27401a);
            } else {
                this.f84018r.mo77239d(canvas, this.f84036o, 0.0f, 1.0f, baseProgressIndicatorSpec.f83989d, getAlpha(), 0);
            }
            this.f84018r.mo77238c(canvas, this.f84036o, this.f84021u, getAlpha());
            this.f84018r.mo77237b(canvas, this.f84036o, this.f84025c.f83988c[0], getAlpha());
            canvas.restore();
        }
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f84018r.mo77240e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f84018r.mo77241f();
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

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f84020t.m30385p();
        m77269x(getLevel() / 10000.0f);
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

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i3) {
        if (this.f84022v) {
            this.f84020t.m30385p();
            m77269x(i3 / 10000.0f);
            return true;
        }
        this.f84020t.m30341h(m77268w() * 10000.0f);
        this.f84020t.m30382l(i3);
        return true;
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* JADX INFO: renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo77274q(boolean z2, boolean z3, boolean z4) {
        return super.mo77274q(z2, z3, z4);
    }

    @Override // com.google.android.material.progressindicator.DrawableWithAnimatedVisibilityChange
    /* JADX INFO: renamed from: r */
    boolean mo77275r(boolean z2, boolean z3, boolean z4) {
        boolean zMo77275r = super.mo77275r(z2, z3, z4);
        float fM77212a = this.f84026d.m77212a(this.f84024b.getContentResolver());
        if (fM77212a == 0.0f) {
            this.f84022v = true;
        } else {
            this.f84022v = false;
            this.f84019s.m30390e(50.0f / fM77212a);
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

    /* JADX INFO: renamed from: v */
    DrawingDelegate m77277v() {
        return this.f84018r;
    }

    /* JADX INFO: renamed from: y */
    void m77278y(float f3) {
        setLevel((int) (f3 * 10000.0f));
    }
}
