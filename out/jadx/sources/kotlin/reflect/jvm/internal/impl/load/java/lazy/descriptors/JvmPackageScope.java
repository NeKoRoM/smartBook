package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeKt;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class JvmPackageScope implements MemberScope {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ KProperty[] f177563f = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(JvmPackageScope.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};

    /* JADX INFO: renamed from: b */
    private final LazyJavaResolverContext f177564b;

    /* JADX INFO: renamed from: c */
    private final LazyJavaPackageFragment f177565c;

    /* JADX INFO: renamed from: d */
    private final LazyJavaPackageScope f177566d;

    /* JADX INFO: renamed from: e */
    private final NotNullLazyValue f177567e;

    public JvmPackageScope(LazyJavaResolverContext c3, JavaPackage jPackage, LazyJavaPackageFragment packageFragment) {
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(jPackage, "jPackage");
        Intrinsics.m151744j(packageFragment, "packageFragment");
        this.f177564b = c3;
        this.f177565c = packageFragment;
        this.f177566d = new LazyJavaPackageScope(c3, jPackage, packageFragment);
        this.f177567e = c3.m153626e().mo157058e(new Function0<MemberScope[]>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.JvmPackageScope$kotlinScopes$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final MemberScope[] invoke() {
                Collection collectionValues = this.f177568g.f177565c.m153762J0().values();
                JvmPackageScope jvmPackageScope = this.f177568g;
                ArrayList arrayList = new ArrayList();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    MemberScope memberScopeM154133b = jvmPackageScope.f177564b.m153622a().m153587b().m154133b(jvmPackageScope.f177565c, (KotlinJvmBinaryClass) it.next());
                    if (memberScopeM154133b != null) {
                        arrayList.add(memberScopeM154133b);
                    }
                }
                return (MemberScope[]) ScopeUtilsKt.m157694b(arrayList).toArray(new MemberScope[0]);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    private final MemberScope[] m153650k() {
        return (MemberScope[]) StorageKt.m157096a(this.f177567e, this, f177563f[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: a */
    public Set mo152942a() {
        MemberScope[] memberScopeArrM153650k = m153650k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArrM153650k) {
            CollectionsKt.m151060E(linkedHashSet, memberScope.mo152942a());
        }
        linkedHashSet.addAll(this.f177566d.mo152942a());
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: b */
    public Collection mo152943b(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        m153653l(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f177566d;
        MemberScope[] memberScopeArrM153650k = m153650k();
        Collection collectionMo152943b = lazyJavaPackageScope.mo152943b(name, location);
        for (MemberScope memberScope : memberScopeArrM153650k) {
            collectionMo152943b = ScopeUtilsKt.m157693a(collectionMo152943b, memberScope.mo152943b(name, location));
        }
        return collectionMo152943b == null ? SetsKt.m151242e() : collectionMo152943b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: c */
    public Collection mo152944c(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        m153653l(name, location);
        LazyJavaPackageScope lazyJavaPackageScope = this.f177566d;
        MemberScope[] memberScopeArrM153650k = m153650k();
        Collection collectionMo152944c = lazyJavaPackageScope.mo152944c(name, location);
        for (MemberScope memberScope : memberScopeArrM153650k) {
            collectionMo152944c = ScopeUtilsKt.m157693a(collectionMo152944c, memberScope.mo152944c(name, location));
        }
        return collectionMo152944c == null ? SetsKt.m151242e() : collectionMo152944c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: d */
    public Set mo152945d() {
        MemberScope[] memberScopeArrM153650k = m153650k();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArrM153650k) {
            CollectionsKt.m151060E(linkedHashSet, memberScope.mo152945d());
        }
        linkedHashSet.addAll(this.f177566d.mo152945d());
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: e */
    public Set mo152946e() {
        Set setM156710a = MemberScopeKt.m156710a(ArraysKt.m150966b0(m153650k()));
        if (setM156710a == null) {
            return null;
        }
        setM156710a.addAll(this.f177566d.mo152946e());
        return setM156710a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: f */
    public ClassifierDescriptor mo153651f(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        m153653l(name, location);
        ClassDescriptor classDescriptorM153773Q = this.f177566d.mo153651f(name, location);
        if (classDescriptorM153773Q != null) {
            return classDescriptorM153773Q;
        }
        ClassifierDescriptor classifierDescriptor = null;
        for (MemberScope memberScope : m153650k()) {
            ClassifierDescriptor classifierDescriptorMo153651f = memberScope.mo153651f(name, location);
            if (classifierDescriptorMo153651f != null) {
                if (!(classifierDescriptorMo153651f instanceof ClassifierDescriptorWithTypeParameters) || !((ClassifierDescriptorWithTypeParameters) classifierDescriptorMo153651f).mo152531q0()) {
                    return classifierDescriptorMo153651f;
                }
                if (classifierDescriptor == null) {
                    classifierDescriptor = classifierDescriptorMo153651f;
                }
            }
        }
        return classifierDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        LazyJavaPackageScope lazyJavaPackageScope = this.f177566d;
        MemberScope[] memberScopeArrM153650k = m153650k();
        Collection collectionMo152947g = lazyJavaPackageScope.mo152947g(kindFilter, nameFilter);
        for (MemberScope memberScope : memberScopeArrM153650k) {
            collectionMo152947g = ScopeUtilsKt.m157693a(collectionMo152947g, memberScope.mo152947g(kindFilter, nameFilter));
        }
        return collectionMo152947g == null ? SetsKt.m151242e() : collectionMo152947g;
    }

    /* JADX INFO: renamed from: j */
    public final LazyJavaPackageScope m153652j() {
        return this.f177566d;
    }

    /* JADX INFO: renamed from: l */
    public void m153653l(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        UtilsKt.m153311b(this.f177564b.m153622a().m153597l(), location, this.f177565c, name);
    }

    public String toString() {
        return "scope for " + this.f177565c;
    }
}
