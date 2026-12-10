package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class CompositePackageFragmentProvider implements PackageFragmentProviderOptimized {

    /* JADX INFO: renamed from: a */
    private final List f176966a;

    /* JADX INFO: renamed from: b */
    private final String f176967b;

    public CompositePackageFragmentProvider(List providers, String debugName) {
        Intrinsics.m151744j(providers, "providers");
        Intrinsics.m151744j(debugName, "debugName");
        this.f176966a = providers;
        this.f176967b = debugName;
        providers.size();
        CollectionsKt.m151147t1(providers).size();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    /* JADX INFO: renamed from: a */
    public List mo152791a(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f176966a.iterator();
        while (it.hasNext()) {
            PackageFragmentProviderKt.m152797a((PackageFragmentProvider) it.next(), fqName, arrayList);
        }
        return CollectionsKt.m151137o1(arrayList);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* JADX INFO: renamed from: b */
    public void mo152793b(FqName fqName, Collection packageFragments) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(packageFragments, "packageFragments");
        Iterator it = this.f176966a.iterator();
        while (it.hasNext()) {
            PackageFragmentProviderKt.m152797a((PackageFragmentProvider) it.next(), fqName, packageFragments);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* JADX INFO: renamed from: c */
    public boolean mo152794c(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        List list = this.f176966a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!PackageFragmentProviderKt.m152798b((PackageFragmentProvider) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    /* JADX INFO: renamed from: p */
    public Collection mo152792p(FqName fqName, Function1 nameFilter) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator it = this.f176966a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((PackageFragmentProvider) it.next()).mo152792p(fqName, nameFilter));
        }
        return hashSet;
    }

    public String toString() {
        return this.f176967b;
    }
}
