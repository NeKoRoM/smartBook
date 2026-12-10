package com.google.android.material.progressindicator;

import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes13.dex */
public class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {

    /* JADX INFO: renamed from: q */
    public static final int f84013q = R.style.f81569H;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IndicatorDirection {
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.f83969b).f84016j;
    }

    @Px
    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.f83969b).f84015i;
    }

    @Px
    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.f83969b).f84014h;
    }

    public void setIndicatorDirection(int i3) {
        ((CircularProgressIndicatorSpec) this.f83969b).f84016j = i3;
        invalidate();
    }

    public void setIndicatorInset(@Px int i3) {
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f83969b;
        if (((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).f84015i != i3) {
            ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).f84015i = i3;
            invalidate();
        }
    }

    public void setIndicatorSize(@Px int i3) {
        int iMax = Math.max(i3, getTrackThickness() * 2);
        BaseProgressIndicatorSpec baseProgressIndicatorSpec = this.f83969b;
        if (((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).f84014h != iMax) {
            ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).f84014h = iMax;
            ((CircularProgressIndicatorSpec) baseProgressIndicatorSpec).mo77231c();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i3) {
        super.setTrackThickness(i3);
        ((CircularProgressIndicatorSpec) this.f83969b).mo77231c();
    }
}
