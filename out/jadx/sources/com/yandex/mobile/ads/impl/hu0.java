package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.mediation.base.C17678a;
import com.monetization.ads.mediation.rewarded.MediatedRewardedAdapter;
import com.monetization.ads.mediation.rewarded.MediatedRewardedAdapterListener;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class hu0 implements et0<MediatedRewardedAdapter, MediatedRewardedAdapterListener> {

    /* JADX INFO: renamed from: a */
    @Nullable
    private MediatedRewardedAdapter f153325a;

    @Nullable
    /* JADX INFO: renamed from: a */
    public final MediatedRewardedAdapter m137092a() {
        return this.f153325a;
    }

    @Override // com.yandex.mobile.ads.impl.et0
    /* JADX INFO: renamed from: a */
    public final void mo116358a(Context context, C17678a c17678a, Object obj, Map localExtras, Map serverExtras) {
        MediatedRewardedAdapter mediatedAdapter = (MediatedRewardedAdapter) c17678a;
        MediatedRewardedAdapterListener mediatedAdapterListener = (MediatedRewardedAdapterListener) obj;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
        Intrinsics.m151744j(mediatedAdapterListener, "mediatedAdapterListener");
        Intrinsics.m151744j(localExtras, "localExtras");
        Intrinsics.m151744j(serverExtras, "serverExtras");
        this.f153325a = mediatedAdapter;
        mediatedAdapter.loadRewardedAd(context, mediatedAdapterListener, localExtras, serverExtras);
    }

    @Override // com.yandex.mobile.ads.impl.et0
    /* JADX INFO: renamed from: a */
    public final void mo116359a(C17678a c17678a) {
        MediatedRewardedAdapter mediatedAdapter = (MediatedRewardedAdapter) c17678a;
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
        mediatedAdapter.onInvalidate();
    }
}
