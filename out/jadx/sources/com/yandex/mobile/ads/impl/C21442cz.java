package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.div.core.DivConfiguration;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cz */
/* JADX INFO: loaded from: classes.dex */
public final class C21442cz {

    /* JADX INFO: renamed from: a */
    @Nullable
    private DivConfiguration f151219a;

    @NotNull
    /* JADX INFO: renamed from: a */
    public final DivConfiguration m135164a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        DivConfiguration divConfigurationM120006b = this.f151219a;
        if (divConfigurationM120006b == null) {
            synchronized (this) {
                Intrinsics.m151744j(context, "context");
                divConfigurationM120006b = new DivConfiguration.Builder(new C22281pz(context)).m120007c(new C21508dz(new C21632fz(), new C21892jz(), new C21824iz(), new C21575ez(), new C21961kz(), new C21707gz())).m120009e(new o00(context)).m120006b();
                Intrinsics.m151743i(divConfigurationM120006b, "build(...)");
                this.f151219a = divConfigurationM120006b;
            }
        }
        return divConfigurationM120006b;
    }
}
