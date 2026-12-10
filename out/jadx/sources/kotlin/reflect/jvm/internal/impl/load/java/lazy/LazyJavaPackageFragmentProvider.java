package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Collection;
import java.util.List;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder$$Util;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;

/* JADX INFO: loaded from: classes9.dex */
public final class LazyJavaPackageFragmentProvider implements PackageFragmentProviderOptimized {

    /* JADX INFO: renamed from: a */
    private final LazyJavaResolverContext f177538a;

    /* JADX INFO: renamed from: b */
    private final CacheWithNotNullValues f177539b;

    public LazyJavaPackageFragmentProvider(JavaResolverComponents components) {
        Intrinsics.m151744j(components, "components");
        LazyJavaResolverContext lazyJavaResolverContext = new LazyJavaResolverContext(components, TypeParameterResolver.EMPTY.f177554a, LazyKt.m150667c(null));
        this.f177538a = lazyJavaResolverContext;
        this.f177539b = lazyJavaResolverContext.m153626e().mo157057d();
    }

    /* JADX INFO: renamed from: e */
    private final LazyJavaPackageFragment m153619e(FqName fqName) {
        final JavaPackage javaPackageM153390a = JavaClassFinder$$Util.m153390a(this.f177538a.m153622a().m153589d(), fqName, false, 2, null);
        if (javaPackageM153390a == null) {
            return null;
        }
        return (LazyJavaPackageFragment) this.f177539b.mo157047b(fqName, new Function0<LazyJavaPackageFragment>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider$getPackageFragment$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final LazyJavaPackageFragment invoke() {
                return new LazyJavaPackageFragment(this.f177540g.f177538a, javaPackageM153390a);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    /* JADX INFO: renamed from: a */
    public List mo152791a(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        return CollectionsKt.m151046r(m153619e(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* JADX INFO: renamed from: b */
    public void mo152793b(FqName fqName, Collection packageFragments) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(packageFragments, "packageFragments");
        kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(packageFragments, m153619e(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* JADX INFO: renamed from: c */
    public boolean mo152794c(FqName fqName) {
        Intrinsics.m151744j(fqName, "fqName");
        return JavaClassFinder$$Util.m153390a(this.f177538a.m153622a().m153589d(), fqName, false, 2, null) == null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public List mo152792p(FqName fqName, Function1 nameFilter) {
        Intrinsics.m151744j(fqName, "fqName");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        LazyJavaPackageFragment lazyJavaPackageFragmentM153619e = m153619e(fqName);
        List listM153764L0 = lazyJavaPackageFragmentM153619e != null ? lazyJavaPackageFragmentM153619e.m153764L0() : null;
        return listM153764L0 == null ? CollectionsKt.m151042n() : listM153764L0;
    }

    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f177538a.m153622a().m153598m();
    }
}
