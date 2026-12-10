package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class de1 implements k12 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ij1 f151493a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final cx1 f151494b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i12 f151495c;

    /* JADX INFO: renamed from: d */
    private String f151496d;

    public de1(@NotNull Context context, @NotNull ij1 reporter, @NotNull cx1 targetUrlHandler, @NotNull i12 urlModifier) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(targetUrlHandler, "targetUrlHandler");
        Intrinsics.m151744j(urlModifier, "urlModifier");
        this.f151493a = reporter;
        this.f151494b = targetUrlHandler;
        this.f151495c = urlModifier;
    }

    @Override // com.yandex.mobile.ads.impl.k12
    /* JADX INFO: renamed from: a */
    public final void mo135443a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        String strM137182a = this.f151495c.m137182a(url);
        if (url.length() != 0) {
            url = strM137182a;
        }
        this.f151496d = url;
        String str = null;
        if (url == null) {
            Intrinsics.m151734B("targetUrl");
            url = null;
        }
        if (url.length() == 0) {
            dl0.m135497b(new Object[0]);
            return;
        }
        cx1 cx1Var = this.f151494b;
        ij1 ij1Var = this.f151493a;
        String str2 = this.f151496d;
        if (str2 == null) {
            Intrinsics.m151734B("targetUrl");
        } else {
            str = str2;
        }
        cx1Var.mo135114a(ij1Var, str);
    }
}
