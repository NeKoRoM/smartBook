package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.C14170v8;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cf */
/* JADX INFO: loaded from: classes7.dex */
public final class C21404cf {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f150950a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lo1 f150951b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i42<tj0> f150952c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22577uq f150953d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final n82 f150954e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final yj0 f150955f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final hf0 f150956g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final xi0 f150957h;

    public C21404cf(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull i42 videoAdInfo, @NotNull C22577uq adBreak, @NotNull n82 videoTracker, @NotNull w32 playbackListener, @NotNull we1 imageProvider, @NotNull xi0 assetsWrapper) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(playbackListener, "playbackListener");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(assetsWrapper, "assetsWrapper");
        this.f150950a = context;
        this.f150951b = sdkEnvironmentModule;
        this.f150952c = videoAdInfo;
        this.f150953d = adBreak;
        this.f150954e = videoTracker;
        this.f150955f = playbackListener;
        this.f150956g = imageProvider;
        this.f150957h = assetsWrapper;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<vi0> m134896a() {
        Context context = this.f150950a;
        lo1 sdkEnvironmentModule = this.f150951b;
        i42<tj0> videoAdInfo = this.f150952c;
        C22577uq adBreak = this.f150953d;
        n82 videoTracker = this.f150954e;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        C22313qe c22313qe = new C22313qe(videoAdInfo, new mj0(context, sdkEnvironmentModule, adBreak, videoAdInfo).m138899a(), videoTracker);
        C22061me<?> c22061meM142789a = this.f150957h.m142789a("call_to_action");
        i42<tj0> videoAdInfo2 = this.f150952c;
        Context context2 = this.f150950a;
        lo1 sdkEnvironmentModule2 = this.f150951b;
        C22577uq adBreak2 = this.f150953d;
        n82 videoTracker2 = this.f150954e;
        yj0 playbackListener = this.f150955f;
        Intrinsics.m151744j(videoAdInfo2, "videoAdInfo");
        Intrinsics.m151744j(context2, "context");
        Intrinsics.m151744j(sdkEnvironmentModule2, "sdkEnvironmentModule");
        Intrinsics.m151744j(adBreak2, "adBreak");
        Intrinsics.m151744j(videoTracker2, "videoTracker");
        Intrinsics.m151744j(playbackListener, "playbackListener");
        j62 j62VarM134008a = new ak0(new C21686gs()).m134008a(videoAdInfo2.m137220b(), c22061meM142789a != null ? c22061meM142789a.m138845b() : null);
        C22195ol c22195ol = new C22195ol(c22061meM142789a, new C22196om(context2, sdkEnvironmentModule2, adBreak2, videoAdInfo2, videoTracker2, playbackListener, j62VarM134008a, new pi0(context2, sdkEnvironmentModule2, adBreak2, videoAdInfo2, videoTracker2, playbackListener, j62VarM134008a), new C22470sy()));
        C22254pl c22254pl = new C22254pl();
        i42<tj0> i42Var = this.f150952c;
        InterfaceC22548ua interfaceC22548uaM141965a = new C22621va(i42Var, new C22680wa(i42Var.m137225g())).m141965a();
        z40 z40Var = new z40(this.f150956g, this.f150957h.m142789a("favicon"), c22313qe);
        u00 u00Var = new u00(this.f150957h.m142789a(C14170v8.i.f104218D), c22313qe);
        zu1 zu1Var = new zu1(this.f150957h.m142789a("sponsored"), this.f150952c.m137219a(), c22313qe, new av1());
        C21772i6 c21772i6 = new C21772i6(this.f150952c.m137222d().m141110b().m135698a(), this.f150952c.m137222d().m141110b().m135699b());
        tz1 tz1Var = new tz1(this.f150956g, this.f150957h.m142789a("trademark"), c22313qe);
        rh0 rh0Var = new rh0();
        j91 j91VarM138899a = new mj0(this.f150950a, this.f150951b, this.f150953d, this.f150952c).m138899a();
        C22061me<?> c22061meM142789a2 = this.f150957h.m142789a("feedback");
        C22048ma c22048ma = new C22048ma(rh0Var, j91VarM138899a, new C21894k0());
        C22529ty c22529ty = new C22529ty();
        C22596uz c22596uz = new C22596uz(c22529ty);
        return CollectionsKt.m151045q(c22195ol, interfaceC22548uaM141965a, z40Var, u00Var, zu1Var, c21772i6, tz1Var, c22254pl, new z60(c22061meM142789a2, c22313qe, this.f150954e, c22048ma, new C22794xz(c22529ty, c22596uz, new C22722wz(c22596uz, new p00()))), new ib2(this.f150957h.m142789a("warning"), c22313qe));
    }
}
