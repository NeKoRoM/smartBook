package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Jc */
/* JADX INFO: loaded from: classes.dex */
public final class C23562Jc implements ModuleSelfReporter {

    /* JADX INFO: renamed from: a */
    public final C24110fj f163457a = AbstractC24226k1.m145354a();

    /* JADX INFO: renamed from: b */
    public final int f163458b = 4;

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportError(@NotNull String str, @Nullable String str2) {
        this.f163457a.reportError(str, str2);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportError(@NotNull String str, @Nullable Throwable th) {
        C24110fj c24110fj = this.f163457a;
        c24110fj.getClass();
        c24110fj.m145146a(new C24083ej(str, th));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(int i3, @NotNull String str, @Nullable String str2) {
        C24110fj c24110fj = this.f163457a;
        ModuleEvent moduleEventBuild = ModuleEvent.newBuilder(i3).withName(str).withValue(str2).build();
        c24110fj.getClass();
        c24110fj.m145146a(new C23831Ui(moduleEventBuild));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(@NotNull String str) {
        C24110fj c24110fj = this.f163457a;
        ModuleEvent moduleEventBuild = ModuleEvent.newBuilder(this.f163458b).withName(str).build();
        c24110fj.getClass();
        c24110fj.m145146a(new C23831Ui(moduleEventBuild));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(@NotNull String str, @Nullable String str2) {
        C24110fj c24110fj = this.f163457a;
        ModuleEvent moduleEventBuild = ModuleEvent.newBuilder(this.f163458b).withName(str).withValue(str2).build();
        c24110fj.getClass();
        c24110fj.m145146a(new C23831Ui(moduleEventBuild));
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter
    public final void reportEvent(@NotNull String str, @Nullable Map<String, ? extends Object> map) {
        C24110fj c24110fj = this.f163457a;
        ModuleEvent moduleEventBuild = ModuleEvent.newBuilder(this.f163458b).withName(str).withAttributes(map).build();
        c24110fj.getClass();
        c24110fj.m145146a(new C23831Ui(moduleEventBuild));
    }
}
