package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class fj1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final ej1 m136204a(@NotNull ej1 ej1Var, @Nullable ej1 ej1Var2) {
        Intrinsics.m151744j(ej1Var, "<this>");
        if (ej1Var2 == null) {
            return new ej1((Map<String, ? extends Object>) ej1Var.m135832b(), ej1Var.m135827a());
        }
        C21576f c21576fM135827a = ej1Var.m135827a();
        if (c21576fM135827a == null) {
            c21576fM135827a = ej1Var2.m135827a();
        }
        return new ej1((Map<String, ? extends Object>) MapsKt.m151216u(ej1Var.m135832b(), ej1Var2.m135832b()), c21576fM135827a);
    }
}
