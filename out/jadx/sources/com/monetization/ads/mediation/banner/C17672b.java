package com.monetization.ads.mediation.banner;

import android.content.Context;
import com.monetization.ads.mediation.base.C17678a;
import com.yandex.mobile.ads.impl.et0;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.monetization.ads.mediation.banner.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C17672b implements et0<MediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener> {
    @Override // com.yandex.mobile.ads.impl.et0
    /* JADX INFO: renamed from: a */
    public final void mo116358a(Context context, C17678a c17678a, Object obj, Map localExtras, Map serverExtras) {
        MediatedBannerAdapter mediatedAdapter = (MediatedBannerAdapter) c17678a;
        MediatedBannerAdapter.MediatedBannerAdapterListener mediatedAdapterListener = (MediatedBannerAdapter.MediatedBannerAdapterListener) obj;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
        Intrinsics.m151744j(mediatedAdapterListener, "mediatedAdapterListener");
        Intrinsics.m151744j(localExtras, "localExtras");
        Intrinsics.m151744j(serverExtras, "serverExtras");
        mediatedAdapter.loadBanner(context, mediatedAdapterListener, localExtras, serverExtras);
    }

    @Override // com.yandex.mobile.ads.impl.et0
    /* JADX INFO: renamed from: a */
    public final void mo116359a(C17678a c17678a) {
        MediatedBannerAdapter mediatedAdapter = (MediatedBannerAdapter) c17678a;
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
        mediatedAdapter.onInvalidate();
    }
}
