package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d41 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22827ye f151291a;

    public d41(@NotNull C22827ye assetValueProvider) {
        Intrinsics.m151744j(assetValueProvider, "assetValueProvider");
        this.f151291a = assetValueProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final c41 m135225a() {
        t61 t61Var;
        ms0 ms0VarM143183a = this.f151291a.m143183a();
        p51 p51Var = null;
        if (ms0VarM143183a != null) {
            p51 p51Var2 = ms0VarM143183a.m138963c() != null ? new p51() : null;
            t61Var = ms0VarM143183a.m138962b() != null ? new t61() : null;
            p51Var = p51Var2;
        } else {
            t61Var = null;
        }
        return new c41(p51Var, t61Var);
    }
}
