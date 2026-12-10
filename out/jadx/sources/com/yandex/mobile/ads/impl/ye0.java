package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ye0 implements InterfaceC22886ze<mf0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zv1 f161404a;

    public /* synthetic */ ye0() {
        this(new zv1());
    }

    public ye0(@NotNull zv1 stringAssetValueValidator) {
        Intrinsics.m151744j(stringAssetValueValidator, "stringAssetValueValidator");
        this.f161404a = stringAssetValueValidator;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22886ze
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final boolean mo138937a(@NotNull mf0 value) {
        Intrinsics.m151744j(value, "value");
        String value2 = value.m138870e();
        if (value2 != null) {
            this.f161404a.getClass();
            Intrinsics.m151744j(value2, "value");
            if (value2.length() > 0 && !Intrinsics.m151739e("null", value2)) {
                return true;
            }
        }
        return false;
    }
}
