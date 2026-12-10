package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class ct0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final WeakHashMap<k01, Object> f151137a = new WeakHashMap<>();

    /* JADX INFO: renamed from: a */
    public final void m135067a() {
        Iterator<k01> it = this.f151137a.keySet().iterator();
        while (it.hasNext()) {
            it.next().m137892b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135068a(@Nullable AdImpressionData adImpressionData) {
        Iterator<k01> it = this.f151137a.keySet().iterator();
        while (it.hasNext()) {
            it.next().mo135790a(adImpressionData);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m135069a(@NotNull k01 nativeAdEventController) {
        Intrinsics.m151744j(nativeAdEventController, "nativeAdEventController");
        this.f151137a.put(nativeAdEventController, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m135070b() {
        Iterator<k01> it = this.f151137a.keySet().iterator();
        while (it.hasNext()) {
            it.next().m137893c();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m135071c() {
        Iterator<k01> it = this.f151137a.keySet().iterator();
        while (it.hasNext()) {
            it.next().m137894d();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m135072d() {
        Iterator<k01> it = this.f151137a.keySet().iterator();
        while (it.hasNext()) {
            it.next().m137895e();
        }
    }
}
