package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gs */
/* JADX INFO: loaded from: classes10.dex */
public final class C21686gs {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static List m136795a(@NotNull C21625fs creative) {
        an0 an0VarM137585b;
        Intrinsics.m151744j(creative, "creative");
        C21813is c21813isM136443c = creative.m136443c();
        List<C22061me<?>> listM134031a = (c21813isM136443c == null || (an0VarM137585b = c21813isM136443c.m137585b()) == null) ? null : an0VarM137585b.m134031a();
        return listM134031a == null ? CollectionsKt.m151042n() : listM134031a;
    }
}
