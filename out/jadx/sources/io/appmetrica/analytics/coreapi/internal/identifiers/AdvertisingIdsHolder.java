package io.appmetrica.analytics.coreapi.internal.identifiers;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public class AdvertisingIdsHolder {

    /* JADX INFO: renamed from: a */
    private final AdTrackingInfoResult f162733a;

    /* JADX INFO: renamed from: b */
    private final AdTrackingInfoResult f162734b;

    /* JADX INFO: renamed from: c */
    private final AdTrackingInfoResult f162735c;

    public AdvertisingIdsHolder() {
        this(new AdTrackingInfoResult(), new AdTrackingInfoResult(), new AdTrackingInfoResult());
    }

    public AdvertisingIdsHolder(@NonNull AdTrackingInfoResult adTrackingInfoResult, @NonNull AdTrackingInfoResult adTrackingInfoResult2, @NonNull AdTrackingInfoResult adTrackingInfoResult3) {
        this.f162733a = adTrackingInfoResult;
        this.f162734b = adTrackingInfoResult2;
        this.f162735c = adTrackingInfoResult3;
    }

    @NonNull
    public AdTrackingInfoResult getGoogle() {
        return this.f162733a;
    }

    @NonNull
    public AdTrackingInfoResult getHuawei() {
        return this.f162734b;
    }

    @NonNull
    public AdTrackingInfoResult getYandex() {
        return this.f162735c;
    }

    public String toString() {
        return "AdvertisingIdsHolder{mGoogle=" + this.f162733a + ", mHuawei=" + this.f162734b + ", yandex=" + this.f162735c + '}';
    }
}
