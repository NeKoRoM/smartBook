package com.yandex.mobile.ads.impl;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class m00 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final k12 f155295a;

    public m00(@NotNull mb1 tracker) {
        Intrinsics.m151744j(tracker, "tracker");
        this.f155295a = tracker;
    }

    /* JADX INFO: renamed from: a */
    public final void m138694a(@NotNull Uri uri) {
        Intrinsics.m151744j(uri, "uri");
        String queryParameter = uri.getQueryParameter("trackingUrl");
        if (queryParameter == null || queryParameter.length() <= 0) {
            return;
        }
        this.f155295a.mo135443a(queryParameter);
    }
}
