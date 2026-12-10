package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class mc0 implements i71<String> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ab2<String> f155441a;

    public /* synthetic */ mc0() {
        this(new pc0());
    }

    @JvmOverloads
    public mc0(@NotNull ab2<String> responseBodyParser) {
        Intrinsics.m151744j(responseBodyParser, "responseBodyParser");
        this.f155441a = responseBodyParser;
    }

    @Override // com.yandex.mobile.ads.impl.i71
    @NotNull
    /* JADX INFO: renamed from: a */
    public final xa2 mo137180a(@NotNull Context context, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        return c71.m134735a(adConfiguration, this.f155441a);
    }
}
