package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class s12 implements r12 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final q12 f158178a;

    public s12(@NotNull q12 userAgentCreator) {
        Intrinsics.m151744j(userAgentCreator, "userAgentCreator");
        this.f158178a = userAgentCreator;
    }

    @Override // com.yandex.mobile.ads.impl.r12
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo140218a() {
        return this.f158178a.mo134120a();
    }
}
