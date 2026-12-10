package com.yandex.mobile.ads.impl;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c40 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<b40> f150765a;

    public /* synthetic */ c40(d42 d42Var) {
        this(d42Var, d42Var.m135226a());
    }

    public c40(@NotNull d42 videoAdExtensions, @NotNull List<b40> extensions) {
        Intrinsics.m151744j(videoAdExtensions, "videoAdExtensions");
        Intrinsics.m151744j(extensions, "extensions");
        this.f150765a = extensions;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m134709a() {
        Intrinsics.m151744j("ad_system", "type");
        Intrinsics.m151744j("adfox", "value");
        List<b40> list = this.f150765a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (b40 b40Var : list) {
                if (Intrinsics.m151739e(b40Var.m134195a(), "ad_system") && Intrinsics.m151739e(b40Var.m134196b(), "adfox")) {
                    return true;
                }
            }
        }
        return false;
    }
}
