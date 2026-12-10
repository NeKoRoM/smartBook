package com.monetization.ads.mediation.interstitial;

import android.content.Context;
import com.monetization.ads.mediation.base.C17678a;
import com.yandex.mobile.ads.impl.et0;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.monetization.ads.mediation.interstitial.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C17680b implements et0<MediatedInterstitialAdapter, MediatedInterstitialAdapter.MediatedInterstitialAdapterListener> {

    /* JADX INFO: renamed from: a */
    @Nullable
    private MediatedInterstitialAdapter f127758a;

    @Nullable
    /* JADX INFO: renamed from: a */
    public final MediatedInterstitialAdapter m116375a() {
        return this.f127758a;
    }

    @Override // com.yandex.mobile.ads.impl.et0
    /* JADX INFO: renamed from: a */
    public final void mo116358a(Context context, C17678a c17678a, Object obj, Map localExtras, Map serverExtras) {
        MediatedInterstitialAdapter mediatedAdapter = (MediatedInterstitialAdapter) c17678a;
        MediatedInterstitialAdapter.MediatedInterstitialAdapterListener mediatedAdapterListener = (MediatedInterstitialAdapter.MediatedInterstitialAdapterListener) obj;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
        Intrinsics.m151744j(mediatedAdapterListener, "mediatedAdapterListener");
        Intrinsics.m151744j(localExtras, "localExtras");
        Intrinsics.m151744j(serverExtras, "serverExtras");
        this.f127758a = mediatedAdapter;
        mediatedAdapter.loadInterstitial(context, mediatedAdapterListener, localExtras, serverExtras);
    }

    @Override // com.yandex.mobile.ads.impl.et0
    /* JADX INFO: renamed from: a */
    public final void mo116359a(C17678a c17678a) {
        MediatedInterstitialAdapter mediatedAdapter = (MediatedInterstitialAdapter) c17678a;
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
        mediatedAdapter.onInvalidate();
    }
}
