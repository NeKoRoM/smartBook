package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public abstract class MemberScopeImpl implements MemberScope {
    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: a */
    public Set mo152942a() {
        Collection collectionMo152947g = mo152947g(DescriptorKindFilter.f179328v, FunctionsKt.m157715a());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionMo152947g) {
            if (obj instanceof SimpleFunctionDescriptor) {
                Name name = ((SimpleFunctionDescriptor) obj).getName();
                Intrinsics.m151743i(name, "it.name");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: b */
    public Collection mo152943b(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: c */
    public Collection mo152944c(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: d */
    public Set mo152945d() {
        Collection collectionMo152947g = mo152947g(DescriptorKindFilter.f179329w, FunctionsKt.m157715a());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionMo152947g) {
            if (obj instanceof SimpleFunctionDescriptor) {
                Name name = ((SimpleFunctionDescriptor) obj).getName();
                Intrinsics.m151743i(name, "it.name");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: e */
    public Set mo152946e() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: f */
    public ClassifierDescriptor mo153651f(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        return CollectionsKt.m151042n();
    }
}
