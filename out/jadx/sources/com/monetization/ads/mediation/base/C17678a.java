package com.monetization.ads.mediation.base;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.monetization.ads.mediation.base.a */
/* JADX INFO: loaded from: classes12.dex */
public class C17678a {
    @NotNull
    public MediatedAdapterInfo getAdapterInfo() {
        return new MediatedAdapterInfo.Builder().build();
    }

    public boolean getShouldTrackImpressionAutomatically() {
        return true;
    }
}
