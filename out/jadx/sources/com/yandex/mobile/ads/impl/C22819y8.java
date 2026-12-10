package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.AdUnitIdBiddingSettings;
import com.monetization.ads.base.model.BiddingSettings;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y8 */
/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class C22819y8 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final BiddingSettings f161320a;

    public C22819y8(@NotNull BiddingSettings biddingSettings) {
        Intrinsics.m151744j(biddingSettings, "biddingSettings");
        this.f161320a = biddingSettings;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final AdUnitIdBiddingSettings m143104a(@Nullable String str) {
        Object next;
        Iterator<T> it = this.f161320a.m116045c().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.m151739e(((AdUnitIdBiddingSettings) next).m116043e(), str)) {
                return (AdUnitIdBiddingSettings) next;
            }
        }
        next = null;
        return (AdUnitIdBiddingSettings) next;
    }
}
