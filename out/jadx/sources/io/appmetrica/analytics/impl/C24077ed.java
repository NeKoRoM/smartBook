package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.reflection.ReflectionUtils;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientModule;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientModuleDummy;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ed */
/* JADX INFO: loaded from: classes10.dex */
public final class C24077ed {

    /* JADX INFO: renamed from: a */
    public final C23755Re f164703a;

    /* JADX INFO: renamed from: b */
    public final NativeCrashClientModule f164704b;

    /* JADX INFO: renamed from: c */
    public final C24589y0 f164705c;

    /* JADX INFO: renamed from: d */
    public C24563x0 f164706d;

    public C24077ed(C23755Re c23755Re) {
        this.f164703a = c23755Re;
        NativeCrashClientModule nativeCrashClientModule = (NativeCrashClientModule) ReflectionUtils.loadAndInstantiateClassWithDefaultConstructor("io.appmetrica.analytics.ndkcrashes.NativeCrashClientModuleImpl", NativeCrashClientModule.class);
        this.f164704b = nativeCrashClientModule == null ? new NativeCrashClientModuleDummy() : nativeCrashClientModule;
        this.f164705c = new C24589y0();
    }
}
