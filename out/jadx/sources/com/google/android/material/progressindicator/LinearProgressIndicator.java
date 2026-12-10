package com.google.android.material.progressindicator;

import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes13.dex */
public class LinearProgressIndicator extends BaseProgressIndicator<LinearProgressIndicatorSpec> {

    /* JADX INFO: renamed from: q */
    public static final int f84076q = R.style.f81574M;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IndeterminateAnimationType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IndicatorDirection {
    }

    public int getIndeterminateAnimationType() {
        return ((LinearProgressIndicatorSpec) this.f83969b).f84077h;
    }

    public int getIndicatorDirection() {
        return ((LinearProgressIndicatorSpec) this.f83969b).f84078i;
    }

    @Px
    public int getTrackStopIndicatorSize() {
        return ((LinearProgressIndicatorSpec) this.f83969b).f84080k;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* JADX INFO: renamed from: n */
    public void mo77227n(int i3, boolean z2) {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f83969b;
        if (baseProgressIndicatorSpec != null && ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f84077h == 0 && isIndeterminate()) {
            return;
        }
        super.mo77227n(i3, z2);
    }

    @Override // android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f83969b;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) baseProgressIndicatorSpec;
        boolean z3 = true;
        if (((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f84078i != 1 && ((ViewCompat.m27870F(this) != 1 || ((LinearProgressIndicatorSpec) this.f83969b).f84078i != 2) && (ViewCompat.m27870F(this) != 0 || ((LinearProgressIndicatorSpec) this.f83969b).f84078i != 3))) {
            z3 = false;
        }
        linearProgressIndicatorSpec.f84079j = z3;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        int paddingLeft = i3 - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i4 - (getPaddingTop() + getPaddingBottom());
        IndeterminateDrawable<LinearProgressIndicatorSpec> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        DeterminateDrawable<LinearProgressIndicatorSpec> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    public void setIndeterminateAnimationType(int i3) {
        if (((LinearProgressIndicatorSpec) this.f83969b).f84077h == i3) {
            return;
        }
        if (m77228p() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f83969b;
        ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f84077h = i3;
        ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).mo77231c();
        if (i3 == 0) {
            getIndeterminateDrawable().m77301w(new LinearIndeterminateContiguousAnimatorDelegate((LinearProgressIndicatorSpec) this.f83969b));
        } else {
            getIndeterminateDrawable().m77301w(new LinearIndeterminateDisjointAnimatorDelegate(getContext(), (LinearProgressIndicatorSpec) this.f83969b));
        }
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(@NonNull int... iArr) {
        super.setIndicatorColor(iArr);
        ((LinearProgressIndicatorSpec) this.f83969b).mo77231c();
    }

    public void setIndicatorDirection(int i3) {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f83969b;
        ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f84078i = i3;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) baseProgressIndicatorSpec;
        boolean z2 = true;
        if (i3 != 1 && ((ViewCompat.m27870F(this) != 1 || ((LinearProgressIndicatorSpec) this.f83969b).f84078i != 2) && (ViewCompat.m27870F(this) != 0 || i3 != 3))) {
            z2 = false;
        }
        linearProgressIndicatorSpec.f84079j = z2;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i3) {
        super.setTrackCornerRadius(i3);
        ((LinearProgressIndicatorSpec) this.f83969b).mo77231c();
        invalidate();
    }

    public void setTrackStopIndicatorSize(@Px int i3) {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f83969b;
        if (((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f84080k != i3) {
            ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f84080k = Math.min(i3, ((LinearProgressIndicatorSpec) baseProgressIndicatorSpec).f83986a);
            ((LinearProgressIndicatorSpec) this.f83969b).mo77231c();
            invalidate();
        }
    }
}
