package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseProgressIndicator<S extends BaseProgressIndicatorSpec> extends ProgressBar {

    /* JADX INFO: renamed from: p */
    static final int f83968p = R.style.f81578Q;

    /* JADX INFO: renamed from: b */
    BaseProgressIndicatorSpec f83969b;

    /* JADX INFO: renamed from: c */
    private int f83970c;

    /* JADX INFO: renamed from: d */
    private boolean f83971d;

    /* JADX INFO: renamed from: f */
    private boolean f83972f;

    /* JADX INFO: renamed from: g */
    private final int f83973g;

    /* JADX INFO: renamed from: h */
    private long f83974h;

    /* JADX INFO: renamed from: i */
    AnimatorDurationScaleProvider f83975i;

    /* JADX INFO: renamed from: j */
    private boolean f83976j;

    /* JADX INFO: renamed from: k */
    private int f83977k;

    /* JADX INFO: renamed from: l */
    private final Runnable f83978l;

    /* JADX INFO: renamed from: m */
    private final Runnable f83979m;

    /* JADX INFO: renamed from: n */
    private final Animatable2Compat.AnimationCallback f83980n;

    /* JADX INFO: renamed from: o */
    private final Animatable2Compat.AnimationCallback f83981o;

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$1 */
    class RunnableC107321 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BaseProgressIndicator f83982b;

        @Override // java.lang.Runnable
        public void run() {
            this.f83982b.m77221j();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$2 */
    /* JADX INFO: loaded from: classes3.dex */
    class RunnableC107332 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BaseProgressIndicator f83983b;

        @Override // java.lang.Runnable
        public void run() {
            this.f83983b.m77220i();
            this.f83983b.f83974h = -1L;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$3 */
    /* JADX INFO: loaded from: classes8.dex */
    class C107343 extends Animatable2Compat.AnimationCallback {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BaseProgressIndicator f83984b;

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        /* JADX INFO: renamed from: b */
        public void mo41135b(Drawable drawable) {
            this.f83984b.setIndeterminate(false);
            BaseProgressIndicator baseProgressIndicator = this.f83984b;
            baseProgressIndicator.mo77227n(baseProgressIndicator.f83970c, this.f83984b.f83971d);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.progressindicator.BaseProgressIndicator$4 */
    class C107354 extends Animatable2Compat.AnimationCallback {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ BaseProgressIndicator f83985b;

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        /* JADX INFO: renamed from: b */
        public void mo41135b(Drawable drawable) {
            super.mo41135b(drawable);
            if (this.f83985b.f83976j) {
                return;
            }
            BaseProgressIndicator baseProgressIndicator = this.f83985b;
            baseProgressIndicator.setVisibility(baseProgressIndicator.f83977k);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface HideAnimationBehavior {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ShowAnimationBehavior {
    }

    @Nullable
    private DrawingDelegate<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().m77300u();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().m77277v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m77220i() {
        ((DrawableWithAnimatedVisibilityChange) getCurrentDrawable()).mo77274q(false, false, true);
        if (m77222l()) {
            setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m77221j() {
        if (this.f83973g > 0) {
            this.f83974h = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    /* JADX INFO: renamed from: l */
    private boolean m77222l() {
        return (getProgressDrawable() == null || !getProgressDrawable().isVisible()) && (getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible());
    }

    /* JADX INFO: renamed from: m */
    private void m77223m() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().m77299t().mo77256d(this.f83980n);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo77273m(this.f83981o);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo77273m(this.f83981o);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m77224o() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().mo77276s(this.f83981o);
            getIndeterminateDrawable().m77299t().mo77259h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().mo77276s(this.f83981o);
        }
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f83969b.f83991f;
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public IndeterminateDrawable<S> getIndeterminateDrawable() {
        return (IndeterminateDrawable) super.getIndeterminateDrawable();
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.f83969b.f83988c;
    }

    @Px
    public int getIndicatorTrackGapSize() {
        return this.f83969b.f83992g;
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public DeterminateDrawable<S> getProgressDrawable() {
        return (DeterminateDrawable) super.getProgressDrawable();
    }

    public int getShowAnimationBehavior() {
        return this.f83969b.f83990e;
    }

    @ColorInt
    public int getTrackColor() {
        return this.f83969b.f83989d;
    }

    @Px
    public int getTrackCornerRadius() {
        return this.f83969b.f83987b;
    }

    @Px
    public int getTrackThickness() {
        return this.f83969b.f83986a;
    }

    /* JADX INFO: renamed from: h */
    protected void m77225h(boolean z2) {
        if (this.f83972f) {
            ((DrawableWithAnimatedVisibilityChange) getCurrentDrawable()).mo77274q(m77228p(), false, z2);
        }
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: k */
    boolean m77226k() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public void mo77227n(int i3, boolean z2) {
        if (!isIndeterminate()) {
            super.setProgress(i3);
            if (getProgressDrawable() == null || z2) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f83970c = i3;
            this.f83971d = z2;
            this.f83976j = true;
            if (!getIndeterminateDrawable().isVisible() || this.f83975i.m77212a(getContext().getContentResolver()) == 0.0f) {
                this.f83980n.mo41135b(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().m77299t().mo77257f();
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m77223m();
        if (m77228p()) {
            m77221j();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f83979m);
        removeCallbacks(this.f83978l);
        ((DrawableWithAnimatedVisibilityChange) getCurrentDrawable()).mo77270i();
        m77224o();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i3, int i4) {
        try {
            DrawingDelegate<S> currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.mo77241f() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i3) : currentDrawingDelegate.mo77241f() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.mo77240e() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i4) : currentDrawingDelegate.mo77240e() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        m77225h(i3 == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        m77225h(false);
    }

    /* JADX INFO: renamed from: p */
    boolean m77228p() {
        return ViewCompat.m27908Y(this) && getWindowVisibility() == 0 && m77226k();
    }

    @RestrictTo
    @VisibleForTesting
    public void setAnimatorDurationScaleProvider(@NonNull AnimatorDurationScaleProvider animatorDurationScaleProvider) {
        this.f83975i = animatorDurationScaleProvider;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f84026d = animatorDurationScaleProvider;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f84026d = animatorDurationScaleProvider;
        }
    }

    public void setHideAnimationBehavior(int i3) {
        this.f83969b.f83991f = i3;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z2) {
        try {
            if (z2 == isIndeterminate()) {
                return;
            }
            DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange = (DrawableWithAnimatedVisibilityChange) getCurrentDrawable();
            if (drawableWithAnimatedVisibilityChange != null) {
                drawableWithAnimatedVisibilityChange.mo77270i();
            }
            super.setIndeterminate(z2);
            DrawableWithAnimatedVisibilityChange drawableWithAnimatedVisibilityChange2 = (DrawableWithAnimatedVisibilityChange) getCurrentDrawable();
            if (drawableWithAnimatedVisibilityChange2 != null) {
                drawableWithAnimatedVisibilityChange2.mo77274q(m77228p(), false, false);
            }
            if ((drawableWithAnimatedVisibilityChange2 instanceof IndeterminateDrawable) && m77228p()) {
                ((IndeterminateDrawable) drawableWithAnimatedVisibilityChange2).m77299t().mo77258g();
            }
            this.f83976j = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof IndeterminateDrawable)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((DrawableWithAnimatedVisibilityChange) drawable).mo77270i();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(@ColorInt int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{MaterialColors.m75899b(getContext(), R.attr.f81234s, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f83969b.f83988c = iArr;
        getIndeterminateDrawable().m77299t().mo77255c();
        invalidate();
    }

    public void setIndicatorTrackGapSize(@Px int i3) {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f83969b;
        if (baseProgressIndicatorSpec.f83992g != i3) {
            baseProgressIndicatorSpec.f83992g = i3;
            baseProgressIndicatorSpec.mo77231c();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i3) {
        if (isIndeterminate()) {
            return;
        }
        mo77227n(i3, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof DeterminateDrawable)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            DeterminateDrawable determinateDrawable = (DeterminateDrawable) drawable;
            determinateDrawable.mo77270i();
            super.setProgressDrawable(determinateDrawable);
            determinateDrawable.m77278y(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i3) {
        this.f83969b.f83990e = i3;
        invalidate();
    }

    public void setTrackColor(@ColorInt int i3) {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f83969b;
        if (baseProgressIndicatorSpec.f83989d != i3) {
            baseProgressIndicatorSpec.f83989d = i3;
            invalidate();
        }
    }

    public void setTrackCornerRadius(@Px int i3) {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f83969b;
        if (baseProgressIndicatorSpec.f83987b != i3) {
            baseProgressIndicatorSpec.f83987b = Math.min(i3, baseProgressIndicatorSpec.f83986a / 2);
            invalidate();
        }
    }

    public void setTrackThickness(@Px int i3) {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f83969b;
        if (baseProgressIndicatorSpec.f83986a != i3) {
            baseProgressIndicatorSpec.f83986a = i3;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i3) {
        if (i3 != 0 && i3 != 4 && i3 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f83977k = i3;
    }
}
