package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qo */
/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class C22333qo implements InterfaceC21891jy {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21891jy[] f157375a;

    public C22333qo(@NotNull InterfaceC21891jy... designConstraints) {
        Intrinsics.m151744j(designConstraints, "designConstraints");
        this.f157375a = designConstraints;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21891jy
    /* JADX INFO: renamed from: a */
    public final boolean mo136505a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        for (InterfaceC21891jy interfaceC21891jy : this.f157375a) {
            if (!interfaceC21891jy.mo136505a(context)) {
                return false;
            }
        }
        return true;
    }
}
