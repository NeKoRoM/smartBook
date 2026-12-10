package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class is0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hs0 f153901a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Context f153902b;

    public is0(@NotNull Context context, @NotNull hs0 mediaSourcePathProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediaSourcePathProvider, "mediaSourcePathProvider");
        this.f153901a = mediaSourcePathProvider;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f153902b = applicationContext;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final zf1 m137591a(@NotNull w42 videoAdPlaybackInfo) {
        Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
        C22861yw.a aVar = new C22861yw.a(this.f153902b, new mo1(om1.m139494a()).m138922a(this.f153902b));
        int i3 = k30.f154384e;
        C22376rk.a aVarM140358a = new C22376rk.a().m140357a(k30.C21899a.m137921a().m137920a(this.f153902b)).m140358a(aVar);
        Intrinsics.m151743i(aVarM140358a, "setUpstreamDataSourceFactory(...)");
        zf1.C22890a c22890a = new zf1.C22890a(aVarM140358a, new C21505dx());
        this.f153901a.getClass();
        Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
        zf1 zf1VarM143555a = c22890a.m143555a(rr0.m140445a(videoAdPlaybackInfo.getUrl()));
        Intrinsics.m151743i(zf1VarM143555a, "createMediaSource(...)");
        return zf1VarM143555a;
    }
}
