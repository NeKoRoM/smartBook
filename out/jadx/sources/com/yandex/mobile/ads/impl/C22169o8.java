package com.yandex.mobile.ads.impl;

import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o8 */
/* JADX INFO: loaded from: classes7.dex */
public final class C22169o8 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private bd1 f156200a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final LinkedHashMap f156201b = new LinkedHashMap();

    @JvmOverloads
    public C22169o8(@Nullable bd1 bd1Var) {
        this.f156200a = bd1Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final mi0 m139378a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        mi0 mi0Var = (mi0) this.f156201b.get(videoAd);
        return mi0Var == null ? mi0.f155540b : mi0Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m139379a() {
        this.f156201b.clear();
    }

    /* JADX INFO: renamed from: a */
    public final void m139380a(@Nullable bd1 bd1Var) {
        this.f156200a = bd1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m139381a(@NotNull tj0 videoAd, @NotNull mi0 instreamAdStatus) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(instreamAdStatus, "instreamAdStatus");
        this.f156201b.put(videoAd, instreamAdStatus);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m139382b() {
        Collection collectionValues = this.f156201b.values();
        return collectionValues.contains(mi0.f155542d) || collectionValues.contains(mi0.f155543e);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final bd1 m139383c() {
        return this.f156200a;
    }
}
