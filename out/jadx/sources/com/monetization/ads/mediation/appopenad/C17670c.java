package com.monetization.ads.mediation.appopenad;

import android.content.Context;
import com.monetization.ads.mediation.base.C17678a;
import com.yandex.mobile.ads.impl.et0;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.monetization.ads.mediation.appopenad.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C17670c implements et0<MediatedAppOpenAdAdapter, MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener> {

    /* JADX INFO: renamed from: a */
    @Nullable
    private MediatedAppOpenAdAdapter f127717a;

    @Nullable
    /* JADX INFO: renamed from: a */
    public final MediatedAppOpenAdAdapter m116357a() {
        return this.f127717a;
    }

    @Override // com.yandex.mobile.ads.impl.et0
    /* JADX INFO: renamed from: a */
    public final void mo116358a(Context context, C17678a c17678a, Object obj, Map localExtras, Map serverExtras) {
        MediatedAppOpenAdAdapter mediatedAdapter = (MediatedAppOpenAdAdapter) c17678a;
        MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener mediatedAdapterListener = (MediatedAppOpenAdAdapter.MediatedAppOpenAdAdapterListener) obj;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
        Intrinsics.m151744j(mediatedAdapterListener, "mediatedAdapterListener");
        Intrinsics.m151744j(localExtras, "localExtras");
        Intrinsics.m151744j(serverExtras, "serverExtras");
        this.f127717a = mediatedAdapter;
        mediatedAdapter.loadAppOpenAd(context, mediatedAdapterListener, localExtras, serverExtras);
    }

    @Override // com.yandex.mobile.ads.impl.et0
    /* JADX INFO: renamed from: a */
    public final void mo116359a(C17678a c17678a) {
        MediatedAppOpenAdAdapter mediatedAdapter = (MediatedAppOpenAdAdapter) c17678a;
        Intrinsics.m151744j(mediatedAdapter, "mediatedAdapter");
        mediatedAdapter.onInvalidate();
    }
}
