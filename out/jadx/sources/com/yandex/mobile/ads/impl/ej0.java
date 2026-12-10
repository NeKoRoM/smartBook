package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ej0 implements j91 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f151982a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jj0 f151983b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final n12 f151984c;

    public ej0(@NotNull Context context, @NotNull jj0 instreamInteractionTracker, @NotNull n12 urlViewerLauncher) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(instreamInteractionTracker, "instreamInteractionTracker");
        Intrinsics.m151744j(urlViewerLauncher, "urlViewerLauncher");
        this.f151982a = context;
        this.f151983b = instreamInteractionTracker;
        this.f151984c = urlViewerLauncher;
    }

    @Override // com.yandex.mobile.ads.impl.j91
    /* JADX INFO: renamed from: a */
    public final void mo135475a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        if (this.f151984c.m139011a(this.f151982a, url)) {
            this.f151983b.m137789a();
        }
    }
}
