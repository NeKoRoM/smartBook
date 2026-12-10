package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import com.monetization.ads.exo.offline.C17654c;
import com.monetization.ads.exo.offline.DownloadRequest;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class l51 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final C17654c f154890a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ConcurrentHashMap<String, g62> f154891b;

    public l51(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Context appContext = context.getApplicationContext();
        int i3 = p62.f156620c;
        Intrinsics.m151743i(appContext, "appContext");
        this.f154890a = p62.m139751b(appContext);
        this.f154891b = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m138383a() {
        Iterator<Map.Entry<String, g62>> it = this.f154891b.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            C17654c c17654c = this.f154890a;
            if (c17654c != null) {
                c17654c.m116312a(key);
            }
        }
        this.f154891b.clear();
    }

    /* JADX INFO: renamed from: a */
    public final void m138384a(@NotNull String requestId) {
        Intrinsics.m151744j(requestId, "requestId");
        C17654c c17654c = this.f154890a;
        if (c17654c != null) {
            c17654c.m116312a(requestId);
        }
        this.f154891b.remove(requestId);
    }

    /* JADX INFO: renamed from: a */
    public final void m138385a(@NotNull String url, @NotNull g62 videoCacheListener, @NotNull String requestId) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(videoCacheListener, "videoCacheListener");
        Intrinsics.m151744j(requestId, "requestId");
        if (this.f154890a == null) {
            videoCacheListener.mo136613b();
            m138383a();
            return;
        }
        DownloadRequest downloadRequestM116281a = new DownloadRequest.C17650b(Uri.parse(url), requestId).m116281a();
        this.f154891b.put(requestId, videoCacheListener);
        this.f154890a.m116311a(new ob2(requestId, videoCacheListener));
        this.f154890a.m116309a(downloadRequestM116281a);
        this.f154890a.m116308a();
    }
}
