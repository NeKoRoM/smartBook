package io.appmetrica.analytics.impl;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Hc */
/* JADX INFO: loaded from: classes.dex */
public final class C23514Hc extends AbstractC23576K2 {

    /* JADX INFO: renamed from: b */
    public final String f163344b;

    public C23514Hc(@NotNull String str, @NotNull InterfaceC24531vk interfaceC24531vk) {
        super(interfaceC24531vk);
        this.f163344b = str;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC23576K2
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo144217a(@NotNull String str) {
        return str + '-' + this.f163344b;
    }
}
