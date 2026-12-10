package com.yandex.mobile.ads.impl;

import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.n8 */
/* JADX INFO: loaded from: classes7.dex */
public final class C22113n8 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private ad1 f155831a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final LinkedHashMap f155832b = new LinkedHashMap();

    @JvmOverloads
    public C22113n8(@Nullable ad1 ad1Var) {
        this.f155831a = ad1Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final li0 m139072a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        li0 li0Var = (li0) this.f155832b.get(videoAd);
        return li0Var == null ? li0.f155133b : li0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m139073a() {
        this.f155832b.clear();
    }

    /* JADX INFO: renamed from: a */
    public final void m139074a(@Nullable ad1 ad1Var) {
        this.f155831a = ad1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m139075a(@NotNull tj0 videoAd, @NotNull li0 instreamAdStatus) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(instreamAdStatus, "instreamAdStatus");
        this.f155832b.put(videoAd, instreamAdStatus);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m139076b() {
        Collection collectionValues = this.f155832b.values();
        return collectionValues.contains(li0.f155135d) || collectionValues.contains(li0.f155136e);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final ad1 m139077c() {
        return this.f155831a;
    }
}
