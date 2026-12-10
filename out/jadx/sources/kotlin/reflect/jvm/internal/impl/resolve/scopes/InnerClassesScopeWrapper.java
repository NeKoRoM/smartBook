package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class InnerClassesScopeWrapper extends MemberScopeImpl {

    /* JADX INFO: renamed from: b */
    private final MemberScope f179343b;

    public InnerClassesScopeWrapper(MemberScope workerScope) {
        Intrinsics.m151744j(workerScope, "workerScope");
        this.f179343b = workerScope;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: a */
    public Set mo152942a() {
        return this.f179343b.mo152942a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: d */
    public Set mo152945d() {
        return this.f179343b.mo152945d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: e */
    public Set mo152946e() {
        return this.f179343b.mo152946e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: f */
    public ClassifierDescriptor mo153651f(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        ClassifierDescriptor classifierDescriptorMo153651f = this.f179343b.mo153651f(name, location);
        if (classifierDescriptorMo153651f == null) {
            return null;
        }
        ClassDescriptor classDescriptor = classifierDescriptorMo153651f instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo153651f : null;
        if (classDescriptor != null) {
            return classDescriptor;
        }
        if (classifierDescriptorMo153651f instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorMo153651f;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        DescriptorKindFilter descriptorKindFilterM156689n = kindFilter.m156689n(DescriptorKindFilter.f179309c.m156693c());
        if (descriptorKindFilterM156689n == null) {
            return CollectionsKt.m151042n();
        }
        Collection collectionMo152947g = this.f179343b.mo152947g(descriptorKindFilterM156689n, nameFilter);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo152947g) {
            if (obj instanceof ClassifierDescriptorWithTypeParameters) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        return "Classes from " + this.f179343b;
    }
}
