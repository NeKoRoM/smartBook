package com.applovin.impl.mediation.nativeAds;

import android.view.View;
import androidx.annotation.Nullable;
import com.applovin.impl.mediation.ads.C4641b;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class MaxNativeAdImpl {
    private C4641b adViewTracker;
    private List<View> clickableViews;

    @Nullable
    public C4641b getAdViewTracker() {
        return this.adViewTracker;
    }

    @Nullable
    public List<View> getClickableViews() {
        return this.clickableViews;
    }

    public void setAdViewTracker(C4641b c4641b) {
        this.adViewTracker = c4641b;
    }

    public void setClickableViews(List<View> list) {
        this.clickableViews = list;
    }
}
