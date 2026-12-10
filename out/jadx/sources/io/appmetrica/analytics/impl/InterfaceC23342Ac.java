package io.appmetrica.analytics.impl;

import android.location.Location;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleLocationSourcesServiceController;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServicesDatabase;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ac */
/* JADX INFO: loaded from: classes10.dex */
public interface InterfaceC23342Ac extends InterfaceC23777Sc {
    @NotNull
    /* JADX INFO: renamed from: a */
    List<ModuleServicesDatabase> mo143939a();

    @NotNull
    /* JADX INFO: renamed from: b */
    /* synthetic */ Map mo143940b();

    @NotNull
    /* JADX INFO: renamed from: c */
    /* synthetic */ Map mo143941c();

    @NotNull
    /* JADX INFO: renamed from: d */
    List<Consumer<Location>> mo143942d();

    @Nullable
    /* JADX INFO: renamed from: e */
    ModuleLocationSourcesServiceController mo143943e();

    @Nullable
    /* JADX INFO: renamed from: f */
    Toggle mo143944f();

    @NotNull
    /* JADX INFO: renamed from: g */
    /* synthetic */ List mo143945g();
}
