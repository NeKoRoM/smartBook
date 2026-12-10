package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures;
import androidx.privacysandbox.ads.adservices.topics.GetTopicsRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes8.dex */
public final class zzeez {
    private final Context zza;

    zzeez(Context context) {
        this.zza = context;
    }

    public final ListenableFuture zza(boolean z2) {
        try {
            GetTopicsRequest getTopicsRequestM39402a = new GetTopicsRequest.Builder().m39403b(MobileAds.ERROR_DOMAIN).m39404c(z2).m39402a();
            TopicsManagerFutures topicsManagerFuturesM39327a = TopicsManagerFutures.m39327a(this.zza);
            return topicsManagerFuturesM39327a != null ? topicsManagerFuturesM39327a.mo39328b(getTopicsRequestM39402a) : zzgei.zzg(new IllegalStateException());
        } catch (Exception e3) {
            return zzgei.zzg(e3);
        }
    }
}
