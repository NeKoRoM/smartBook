package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.mediation.base.C17678a;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdapter;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdapterListener;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
public final class zt0 implements et0<MediatedNativeAdapter, MediatedNativeAdapterListener> {
    @Override // com.yandex.mobile.ads.impl.et0
    /* JADX INFO: renamed from: a */
    public final void mo116358a(Context context, C17678a c17678a, Object obj, Map localExtras, Map serverExtras) {
        MediatedNativeAdapter mediatedAdapter = (MediatedNativeAdapter) c17678a;
        MediatedNativeAdapterListener mediatedAdapterListener = (MediatedNativeAdapterListener) obj;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
        Intrinsics.m151744j(mediatedAdapterListener, "mediatedAdapterListener");
        Intrinsics.m151744j(localExtras, "localExtras");
        Intrinsics.m151744j(serverExtras, "serverExtras");
        mediatedAdapter.loadAd(context, mediatedAdapterListener, localExtras, serverExtras);
    }

    @Override // com.yandex.mobile.ads.impl.et0
    /* JADX INFO: renamed from: a */
    public final void mo116359a(C17678a c17678a) {
        MediatedNativeAdapter mediatedAdapter = (MediatedNativeAdapter) c17678a;
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
    }
}
