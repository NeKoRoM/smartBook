package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class sa0 implements InterfaceC21531eb {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final va0 f158275a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final xa0 f158276b;

    public /* synthetic */ sa0(Context context) {
        this(context, new va0(context), new xa0(context));
    }

    public sa0(@NotNull Context context, @NotNull va0 gmsClientAdvertisingInfoProvider, @NotNull xa0 gmsServiceAdvertisingInfoProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(gmsClientAdvertisingInfoProvider, "gmsClientAdvertisingInfoProvider");
        Intrinsics.m151744j(gmsServiceAdvertisingInfoProvider, "gmsServiceAdvertisingInfoProvider");
        this.f158275a = gmsClientAdvertisingInfoProvider;
        this.f158276b = gmsServiceAdvertisingInfoProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21531eb
    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22881za mo135737a() {
        C22881za c22881zaM141966a = this.f158275a.m141966a();
        return c22881zaM141966a == null ? this.f158276b.m142694a() : c22881zaM141966a;
    }
}
