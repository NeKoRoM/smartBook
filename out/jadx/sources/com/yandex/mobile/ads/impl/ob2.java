package com.yandex.mobile.ads.impl;

import com.monetization.ads.exo.offline.C17653b;
import com.monetization.ads.exo.offline.C17654c;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ob2 implements C17654c.c {

    /* JADX INFO: renamed from: c */
    static final /* synthetic */ KProperty<Object>[] f156231c = {C22170o9.m139387a(ob2.class, "cacheListener", "getCacheListener()Lcom/monetization/ads/nativeads/video/cache/VideoCacheListener;", 0)};

    /* JADX INFO: renamed from: d */
    @NotNull
    private static final List<Integer> f156232d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private static final List<Integer> f156233e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private static final List<Integer> f156234f;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f156235a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vh1 f156236b;

    static {
        List<Integer> listQ = CollectionsKt.m151045q(3, 4);
        f156232d = listQ;
        List<Integer> listQ2 = CollectionsKt.m151045q(1, 5);
        f156233e = listQ2;
        f156234f = CollectionsKt.m151106T0(listQ, listQ2);
    }

    public ob2(@NotNull String requestId, @NotNull g62 videoCacheListener) {
        Intrinsics.m151744j(requestId, "requestId");
        Intrinsics.m151744j(videoCacheListener, "videoCacheListener");
        this.f156235a = requestId;
        this.f156236b = wh1.m142438a(videoCacheListener);
    }

    @Override // com.monetization.ads.exo.offline.C17654c.c
    /* JADX INFO: renamed from: a */
    public final void mo116322a(@NotNull C17654c downloadManager, @NotNull C17653b download) {
        g62 g62Var;
        g62 g62Var2;
        Intrinsics.m151744j(downloadManager, "downloadManager");
        Intrinsics.m151744j(download, "download");
        if (Intrinsics.m151739e(download.f127637a.f127613b, this.f156235a)) {
            if (f156232d.contains(Integer.valueOf(download.f127638b)) && (g62Var2 = (g62) this.f156236b.getValue(this, f156231c[0])) != null) {
                g62Var2.mo136612a();
            }
            if (f156233e.contains(Integer.valueOf(download.f127638b)) && (g62Var = (g62) this.f156236b.getValue(this, f156231c[0])) != null) {
                g62Var.mo136614c();
            }
            if (f156234f.contains(Integer.valueOf(download.f127638b))) {
                downloadManager.m116310a((C17654c.c) this);
            }
        }
    }
}
