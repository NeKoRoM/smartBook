package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.K2 */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC23576K2 implements ModulePreferences {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24531vk f163479a;

    public AbstractC23576K2(@NotNull InterfaceC24531vk interfaceC24531vk) {
        this.f163479a = interfaceC24531vk;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract String mo144217a(@NotNull String str);

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final boolean getBoolean(@NotNull String str, boolean z2) {
        return ((AbstractC23997bd) this.f163479a).m144934c(str, z2);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final int getInt(@NotNull String str, int i3) {
        return ((AbstractC23997bd) this.f163479a).m144931c(str, i3);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final long getLong(@NotNull String str, long j3) {
        return ((AbstractC23997bd) this.f163479a).m144932c(mo144217a(str), j3);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    @Nullable
    public final String getString(@NotNull String str, @Nullable String str2) {
        return ((AbstractC23997bd) this.f163479a).m144933c(mo144217a(str), str2);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putBoolean(@NotNull String str, boolean z2) {
        AbstractC23997bd abstractC23997bd = (AbstractC23997bd) this.f163479a;
        ((AbstractC24343oe) ((InterfaceC24531vk) abstractC23997bd.m145628b(abstractC23997bd.mo144940f(mo144217a(str)), z2))).m145629b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putInt(@NotNull String str, int i3) {
        AbstractC23997bd abstractC23997bd = (AbstractC23997bd) this.f163479a;
        ((AbstractC24343oe) ((InterfaceC24531vk) abstractC23997bd.m145625b(abstractC23997bd.mo144940f(str), i3))).m145629b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putLong(@NotNull String str, long j3) {
        AbstractC23997bd abstractC23997bd = (AbstractC23997bd) this.f163479a;
        ((AbstractC24343oe) ((InterfaceC24531vk) abstractC23997bd.m145626b(abstractC23997bd.mo144940f(mo144217a(str)), j3))).m145629b();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences
    public final void putString(@NotNull String str, @Nullable String str2) {
        AbstractC23997bd abstractC23997bd = (AbstractC23997bd) this.f163479a;
        ((AbstractC24343oe) ((InterfaceC24531vk) abstractC23997bd.m145627b(abstractC23997bd.mo144940f(mo144217a(str)), str2))).m145629b();
    }
}
