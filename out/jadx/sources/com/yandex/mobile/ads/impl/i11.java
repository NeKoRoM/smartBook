package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i11 implements i71<s11> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vj1<s11> f153425a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ab2<s11> f153426b;

    public /* synthetic */ i11(vj1 vj1Var) {
        this(vj1Var, new t11(vj1Var));
    }

    public i11(@NotNull vj1<s11> requestPolicy, @NotNull ab2<s11> responseBodyParser) {
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        Intrinsics.m151744j(responseBodyParser, "responseBodyParser");
        this.f153425a = requestPolicy;
        this.f153426b = responseBodyParser;
    }

    @Override // com.yandex.mobile.ads.impl.i71
    @NotNull
    /* JADX INFO: renamed from: a */
    public final xa2 mo137180a(@NotNull Context context, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        return c71.m134735a(adConfiguration, this.f153426b);
    }
}
