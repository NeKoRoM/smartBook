package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class PackageFragmentProviderImpl implements PackageFragmentProviderOptimized {

    /* JADX INFO: renamed from: a */
    private final Collection f176785a;

    public PackageFragmentProviderImpl(Collection packageFragments) {
        Intrinsics.m151744j(packageFragments, "packageFragments");
        this.f176785a = packageFragments;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    /* JADX INFO: renamed from: a */
    public List mo152791a(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        Collection collection = this.f176785a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (Intrinsics.m151739e(((PackageFragmentDescriptor) obj).mo152790d(), fqName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* JADX INFO: renamed from: b */
    public void mo152793b(FqName fqName, Collection packageFragments) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(packageFragments, "packageFragments");
        for (Object obj : this.f176785a) {
            if (Intrinsics.m151739e(((PackageFragmentDescriptor) obj).mo152790d(), fqName)) {
                packageFragments.add(obj);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* JADX INFO: renamed from: c */
    public boolean mo152794c(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        Collection collection = this.f176785a;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m151739e(((PackageFragmentDescriptor) it.next()).mo152790d(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    /* JADX INFO: renamed from: p */
    public Collection mo152792p(final FqName fqName, Function1 nameFilter) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        return SequencesKt.m157807O(SequencesKt.m157815r(SequencesKt.m157796D(CollectionsKt.m151120g0(this.f176785a), new Function1<PackageFragmentDescriptor, FqName>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl$getSubPackagesOf$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final FqName invoke(PackageFragmentDescriptor it) {
                Intrinsics.m151744j(it, "it");
                return it.mo152790d();
            }
        }), new Function1<FqName, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl$getSubPackagesOf$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(FqName it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(!it.m155633d() && Intrinsics.m151739e(it.m155634e(), fqName));
            }
        }));
    }
}
