package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class qt0 extends rt0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt0(@NotNull C21645g3 adConfiguration) {
        super(adConfiguration);
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
    }

    @Override // com.yandex.mobile.ads.impl.rt0, com.yandex.mobile.ads.impl.l40
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> mo138379a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        Map<String, Object> mapF = MapsKt.m151205F(super.mo138379a(context));
        ms1 ms1VarM136574r = m140494a().m136574r();
        if (ms1VarM136574r != null) {
            mapF.put("width", Integer.valueOf(ms1VarM136574r.mo138967c(context)));
            mapF.put("height", Integer.valueOf(ms1VarM136574r.mo138964a(context)));
        }
        return mapF;
    }
}
