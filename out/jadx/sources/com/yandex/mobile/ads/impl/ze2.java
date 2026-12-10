package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class ze2 implements lo1 {

    /* JADX INFO: renamed from: a */
    private final Context f161871a;

    public ze2(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f161871a = context.getApplicationContext();
    }

    @Override // com.yandex.mobile.ads.impl.lo1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final gf2 mo138624a() {
        return new gf2(new a91());
    }

    @Override // com.yandex.mobile.ads.impl.lo1
    @NotNull
    /* JADX INFO: renamed from: b */
    public final tv0 mo138625b() {
        Context context = this.f161871a;
        Intrinsics.m151743i(context, "context");
        return C22622vb.m141970a(context, ef2.f151931a, kd2.f154614a);
    }

    @Override // com.yandex.mobile.ads.impl.lo1
    @NotNull
    /* JADX INFO: renamed from: c */
    public final jf2 mo138626c() {
        return new jf2(new a91());
    }

    @Override // com.yandex.mobile.ads.impl.lo1
    @NotNull
    /* JADX INFO: renamed from: d */
    public final af2 mo138627d() {
        return new af2();
    }

    @Override // com.yandex.mobile.ads.impl.lo1
    @NotNull
    /* JADX INFO: renamed from: e */
    public final void mo138628e() {
        ef2 ef2Var = ef2.f151931a;
    }
}
