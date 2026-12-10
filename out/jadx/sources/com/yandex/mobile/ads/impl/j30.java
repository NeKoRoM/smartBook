package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class j30 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22792xy f154060a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final tr1 f154061b;

    public /* synthetic */ j30() {
        this(new C22792xy(), new tr1());
    }

    public j30(@NotNull C22792xy diskCacheProvider, @NotNull tr1 simpleCacheFactory) {
        Intrinsics.m151744j(diskCacheProvider, "diskCacheProvider");
        Intrinsics.m151744j(simpleCacheFactory, "simpleCacheFactory");
        this.f154060a = diskCacheProvider;
        this.f154061b = simpleCacheFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final sr1 m137679a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f154060a.getClass();
        File cacheDir = C22792xy.m142886a(context, "mobileads-video-cache");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        ym0 cacheEvictor = new ym0(jv0.C21887a.m137862a(context, 41943040L, (un1VarM142488a == null || un1VarM142488a.m141562x() == 0) ? 52428800L : un1VarM142488a.m141562x()));
        s20 databaseProvider = new s20(context);
        this.f154061b.getClass();
        Intrinsics.m151744j(cacheDir, "cacheDir");
        Intrinsics.m151744j(cacheEvictor, "cacheEvictor");
        Intrinsics.m151744j(databaseProvider, "databaseProvider");
        return new sr1(cacheDir, cacheEvictor, databaseProvider);
    }
}
