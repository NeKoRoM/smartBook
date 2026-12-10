package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q4 */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class C22291q4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final String f157101a = "yandex_ad_info";

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m139949a(@NotNull d42 videoAdExtensions) {
        Object next;
        Intrinsics.m151744j(videoAdExtensions, "videoAdExtensions");
        Iterator<T> it = videoAdExtensions.m135226a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(((b40) next).m134195a(), f157101a));
        b40 b40Var = (b40) next;
        if (b40Var != null) {
            return b40Var.m134196b();
        }
        return null;
    }
}
