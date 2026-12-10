package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ca2 implements dm0 {

    /* JADX INFO: renamed from: b */
    private final boolean f150865b;

    public ca2(boolean z2) {
        this.f150865b = z2;
    }

    @Override // com.yandex.mobile.ads.impl.dm0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo134789a() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        return C22666w0.m142272a(new Object[]{Boolean.valueOf(this.f150865b)}, 1, "viewable: %s", "format(...)");
    }
}
