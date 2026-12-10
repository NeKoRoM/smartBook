package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class ModuleDependenciesImpl implements ModuleDependencies {

    /* JADX INFO: renamed from: a */
    private final List f177061a;

    /* JADX INFO: renamed from: b */
    private final Set f177062b;

    /* JADX INFO: renamed from: c */
    private final List f177063c;

    /* JADX INFO: renamed from: d */
    private final Set f177064d;

    public ModuleDependenciesImpl(List allDependencies, Set modulesWhoseInternalsAreVisible, List directExpectedByDependencies, Set allExpectedByDependencies) {
        Intrinsics.m151744j(allDependencies, "allDependencies");
        Intrinsics.m151744j(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        Intrinsics.m151744j(directExpectedByDependencies, "directExpectedByDependencies");
        Intrinsics.m151744j(allExpectedByDependencies, "allExpectedByDependencies");
        this.f177061a = allDependencies;
        this.f177062b = modulesWhoseInternalsAreVisible;
        this.f177063c = directExpectedByDependencies;
        this.f177064d = allExpectedByDependencies;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    /* JADX INFO: renamed from: a */
    public List mo153025a() {
        return this.f177063c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    /* JADX INFO: renamed from: b */
    public Set mo153026b() {
        return this.f177062b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    /* JADX INFO: renamed from: c */
    public List mo153027c() {
        return this.f177061a;
    }
}
