package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.div.core.DivConfiguration;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class lt1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static DivConfiguration m138652a(@NotNull Context context, @NotNull kt1 divExtensionHandler) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(divExtensionHandler, "divExtensionHandler");
        DivConfiguration divConfigurationM120006b = new DivConfiguration.Builder(new C22281pz(context)).m120007c(new C21508dz(new C21632fz(), new C21892jz(), new C21824iz(), new C21575ez(), new C21961kz(), new C21707gz())).m120009e(new o00(context)).m120008d(divExtensionHandler).m120006b();
        Intrinsics.m151743i(divConfigurationM120006b, "build(...)");
        return divConfigurationM120006b;
    }
}
