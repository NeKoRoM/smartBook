package com.yandex.mobile.ads.impl;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class sj0 implements u42<tj0>, hj0.InterfaceC21738a {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final u42<tj0> f158377a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final AtomicInteger f158378b;

    public sj0(@NotNull u42<tj0> listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f158377a = listener;
        this.f158378b = new AtomicInteger(2);
    }

    /* JADX INFO: renamed from: m */
    private final void m140753m(i42<tj0> i42Var) {
        if (this.f158378b.decrementAndGet() == 0) {
            this.f158377a.mo134187d(i42Var);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m140754a() {
        this.f158378b.set(2);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: a */
    public final void mo134181a(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f158377a.mo134181a(videoAdInfo);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: a */
    public final void mo134182a(@NotNull i42<tj0> videoAdInfo, float f3) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f158377a.mo134182a(videoAdInfo, f3);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: a */
    public final void mo134183a(@NotNull i42<tj0> videoAdInfo, @NotNull c52 videoAdPlayerError) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoAdPlayerError, "videoAdPlayerError");
        this.f158377a.mo134183a(videoAdInfo, videoAdPlayerError);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: b */
    public final void mo134185b(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f158377a.mo134185b(videoAdInfo);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: c */
    public final void mo134186c(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f158377a.mo134186c(videoAdInfo);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: d */
    public final void mo134187d(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        m140753m(videoAdInfo);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: e */
    public final void mo134188e(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f158377a.mo134188e(videoAdInfo);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: f */
    public final void mo134189f(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f158377a.mo134189f(videoAdInfo);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: g */
    public final void mo134190g(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f158377a.mo134190g(videoAdInfo);
    }

    @Override // com.yandex.mobile.ads.impl.hj0.InterfaceC21738a
    /* JADX INFO: renamed from: h */
    public final void mo137039h(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        m140753m(videoAdInfo);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: i */
    public final void mo134191i(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f158377a.mo134191i(videoAdInfo);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: j */
    public final void mo134192j(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f158377a.mo134192j(videoAdInfo);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: k */
    public final void mo134193k(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f158377a.mo134193k(videoAdInfo);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: l */
    public final void mo134194l(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f158377a.mo134194l(videoAdInfo);
    }
}
