package com.yandex.mobile.ads.impl;

import java.io.IOException;
import java.net.URL;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class m71 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static URL m138812a(@NotNull kj1 request, @Nullable j12 j12Var) throws IOException {
        Intrinsics.m151744j(request, "request");
        String strMo138256l = request.mo138256l();
        if (j12Var != null) {
            String strMo134659a = j12Var.mo134659a(strMo138256l);
            if (strMo134659a == null) {
                throw new IOException("URL blocked by rewriter: " + strMo138256l);
            }
            strMo138256l = strMo134659a;
        }
        return new URL(strMo138256l);
    }
}
