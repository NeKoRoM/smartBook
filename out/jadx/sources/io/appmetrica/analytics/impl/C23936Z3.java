package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.modulesapi.internal.client.ClientStorageProvider;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Z3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C23936Z3 implements InterfaceC23603L5 {

    /* JADX INFO: renamed from: a */
    public final Context f164238a;

    /* JADX INFO: renamed from: b */
    public final C23675O5 f164239b = new C23675O5(new C24511v0(), new C24360p5());

    /* JADX INFO: renamed from: c */
    public final C24411r4 f164240c = new C24411r4(C24385q4.m145682i().m145686b(getContext()));

    public C23936Z3(@NotNull Context context) {
        this.f164238a = context;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.ClientContext
    @NotNull
    public final ClientStorageProvider getClientStorageProvider() {
        return this.f164240c;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.ClientContext
    @NotNull
    public final Context getContext() {
        return this.f164238a;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23603L5, io.appmetrica.analytics.modulesapi.internal.client.ClientContext
    @NotNull
    public final InterfaceC23651N5 getModuleAdRevenueContext() {
        return this.f164239b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.ClientContext
    public final ModuleAdRevenueContext getModuleAdRevenueContext() {
        return this.f164239b;
    }
}
