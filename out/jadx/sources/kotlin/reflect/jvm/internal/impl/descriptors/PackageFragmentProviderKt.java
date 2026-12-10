package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes13.dex */
public final class PackageFragmentProviderKt {
    /* JADX INFO: renamed from: a */
    public static final void m152797a(PackageFragmentProvider packageFragmentProvider, FqName fqName, Collection packageFragments) {
        Intrinsics.m151744j(packageFragmentProvider, "<this>");
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(packageFragments, "packageFragments");
        if (packageFragmentProvider instanceof PackageFragmentProviderOptimized) {
            ((PackageFragmentProviderOptimized) packageFragmentProvider).mo152793b(fqName, packageFragments);
        } else {
            packageFragments.addAll(packageFragmentProvider.mo152791a(fqName));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m152798b(PackageFragmentProvider packageFragmentProvider, FqName fqName) {
        Intrinsics.m151744j(packageFragmentProvider, "<this>");
        Intrinsics.m151744j(fqName, "fqName");
        return packageFragmentProvider instanceof PackageFragmentProviderOptimized ? ((PackageFragmentProviderOptimized) packageFragmentProvider).mo152794c(fqName) : m152799c(packageFragmentProvider, fqName).isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public static final List m152799c(PackageFragmentProvider packageFragmentProvider, FqName fqName) {
        Intrinsics.m151744j(packageFragmentProvider, "<this>");
        Intrinsics.m151744j(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        m152797a(packageFragmentProvider, fqName, arrayList);
        return arrayList;
    }
}
