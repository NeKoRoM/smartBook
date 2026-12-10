package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s9 */
/* JADX INFO: loaded from: classes9.dex */
public final class C22429s9 implements bb1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final dj1.EnumC21484c f158268a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f158269b;

    public C22429s9(@NotNull dj1.EnumC21484c status, @Nullable String str) {
        Intrinsics.m151744j(status, "status");
        this.f158268a = status;
        this.f158269b = str;
    }

    @Override // com.yandex.mobile.ads.impl.bb1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> mo133901a(long j3) {
        ej1 ej1Var = new ej1((Map) null, 3);
        ej1Var.m135833b(this.f158269b, "adapter");
        ej1Var.m135833b(this.f158268a.m135480a(), "status");
        ej1Var.m135833b(Long.valueOf(j3), IronSourceConstants.EVENTS_DURATION);
        return ej1Var.m135832b();
    }
}
