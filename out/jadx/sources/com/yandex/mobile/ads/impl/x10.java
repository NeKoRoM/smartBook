package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class x10 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final aw1 f160713a = new aw1();

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m142597a(@NotNull Context context, @NotNull String rawQuery) {
        String strM134104a;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(rawQuery, "rawQuery");
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        return (un1VarM142488a == null || !un1VarM142488a.m141511P() || (strM134104a = this.f160713a.m134104a(context, rawQuery)) == null) ? rawQuery : strM134104a;
    }
}
