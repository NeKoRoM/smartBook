package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.BiddingSettings;
import com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchAdUnit;
import com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchSettings;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z8 */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C22879z8 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final BiddingSettings f161846a;

    public C22879z8(@NotNull BiddingSettings biddingSettings) {
        Intrinsics.m151744j(biddingSettings, "biddingSettings");
        this.f161846a = biddingSettings;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final hv0 m143522a(@Nullable String str) {
        MediationPrefetchSettings mediationPrefetchSettings;
        List<MediationPrefetchAdUnit> listM116067e;
        Object next;
        MediationPrefetchSettings mediationPrefetchSettings2 = this.f161846a.getMediationPrefetchSettings();
        if (mediationPrefetchSettings2 != null && (mediationPrefetchSettings = this.f161846a.getMediationPrefetchSettings()) != null && (listM116067e = mediationPrefetchSettings.m116067e()) != null) {
            Iterator<T> it = listM116067e.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(((MediationPrefetchAdUnit) next).getAdUnitId(), str));
            MediationPrefetchAdUnit mediationPrefetchAdUnit = (MediationPrefetchAdUnit) next;
            if (mediationPrefetchAdUnit != null) {
                return new hv0(mediationPrefetchSettings2.getLoadTimeoutMillis(), mediationPrefetchAdUnit.getAdUnitId(), mediationPrefetchAdUnit.m116059e());
            }
        }
        return null;
    }
}
