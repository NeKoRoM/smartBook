package com.yandex.mobile.ads.impl;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class dq1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ww0 f151643a;

    public /* synthetic */ dq1() {
        this(new ww0());
    }

    public dq1(@NotNull ww0 mobileAdsVersionInfoProvider) {
        Intrinsics.m151744j(mobileAdsVersionInfoProvider, "mobileAdsVersionInfoProvider");
        this.f151643a = mobileAdsVersionInfoProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m135535a() {
        this.f151643a.getClass();
        p32 p32VarM142574a = ww0.m142574a();
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format(Locale.US, "%d.%d%d", Arrays.copyOf(new Object[]{Integer.valueOf(p32VarM142574a.m139739a()), Integer.valueOf(p32VarM142574a.m139740b()), Integer.valueOf(p32VarM142574a.m139741c())}, 3));
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m135536b() {
        this.f151643a.getClass();
        p32 p32VarM142574a = ww0.m142574a();
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format(Locale.US, "%d.%d.%d", Arrays.copyOf(new Object[]{Integer.valueOf(p32VarM142574a.m139739a()), Integer.valueOf(p32VarM142574a.m139740b()), Integer.valueOf(p32VarM142574a.m139741c())}, 3));
        Intrinsics.m151743i(str, "format(...)");
        return str;
    }
}
