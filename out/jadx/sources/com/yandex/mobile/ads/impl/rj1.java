package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class rj1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static String m140351a(@NotNull be0 url) {
        Intrinsics.m151744j(url, "url");
        String strM134362c = url.m134362c();
        String strM134364e = url.m134364e();
        if (strM134364e == null) {
            return strM134362c;
        }
        return strM134362c + "?" + strM134364e;
    }
}
