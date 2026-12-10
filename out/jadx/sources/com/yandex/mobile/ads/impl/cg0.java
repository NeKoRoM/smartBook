package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class cg0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zs0<?, ?> f150997a;

    public cg0(@NotNull zs0<?, ?> mediatedAdController) {
        Intrinsics.m151744j(mediatedAdController, "mediatedAdController");
        this.f150997a = mediatedAdController;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final AdImpressionData m134919a() {
        MediationNetwork mediationNetworkM143334b;
        ys0<T> ys0VarM143606a = this.f150997a.m143606a();
        if (ys0VarM143606a == 0 || (mediationNetworkM143334b = ys0VarM143606a.m143334b()) == null) {
            return null;
        }
        return mediationNetworkM143334b.getAdImpressionData();
    }
}
