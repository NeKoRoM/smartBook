package com.yandex.mobile.ads.impl;

import com.json.C14170v8;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zo */
/* JADX INFO: loaded from: classes2.dex */
public final class C22902zo {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final r91 f161976a;

    public /* synthetic */ C22902zo() {
        this(new r91());
    }

    public C22902zo(@NotNull r91 orientationNameProvider) {
        Intrinsics.m151744j(orientationNameProvider, "orientationNameProvider");
        this.f161976a = orientationNameProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 m143601a(@NotNull C21645g3 adConfiguration) {
        String str;
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1Var = new ej1(new LinkedHashMap(), 2);
        r91 r91Var = this.f161976a;
        int iM136571o = adConfiguration.m136571o();
        r91Var.getClass();
        if (iM136571o != 1) {
            str = iM136571o != 2 ? "undefined" : C14170v8.h.f104129C;
        } else {
            str = C14170v8.h.f104131D;
        }
        ej1Var.m135833b(str, "orientation");
        return ej1Var;
    }
}
