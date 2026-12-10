package com.yandex.mobile.ads.impl;

import com.json.C13293am;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class vd0 {
    @JvmStatic
    /* JADX INFO: renamed from: a */
    public static final boolean m141986a(@NotNull String method) {
        Intrinsics.m151744j(method, "method");
        return (Intrinsics.m151739e(method, C13293am.f99294a) || Intrinsics.m151739e(method, "HEAD")) ? false : true;
    }

    @JvmStatic
    /* JADX INFO: renamed from: b */
    public static final boolean m141987b(@NotNull String method) {
        Intrinsics.m151744j(method, "method");
        return Intrinsics.m151739e(method, C13293am.f99295b) || Intrinsics.m151739e(method, "PUT") || Intrinsics.m151739e(method, "PATCH") || Intrinsics.m151739e(method, "PROPPATCH") || Intrinsics.m151739e(method, "REPORT");
    }
}
