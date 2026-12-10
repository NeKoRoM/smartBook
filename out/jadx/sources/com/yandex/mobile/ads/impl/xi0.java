package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class xi0 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final List<C22061me<?>> f160962a;

    /* JADX WARN: Multi-variable type inference failed */
    public xi0(@Nullable List<? extends C22061me<?>> list) {
        this.f160962a = list;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22061me<?> m142789a(@NotNull String assetName) {
        Intrinsics.m151744j(assetName, "assetName");
        List<C22061me<?>> list = this.f160962a;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.m151739e(((C22061me) obj2).m138845b(), assetName)) {
                obj = obj2;
                break;
            }
        }
        return (C22061me) obj;
    }
}
