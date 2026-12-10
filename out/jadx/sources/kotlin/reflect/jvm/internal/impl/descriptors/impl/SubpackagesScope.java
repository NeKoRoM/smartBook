package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;

/* JADX INFO: loaded from: classes9.dex */
public class SubpackagesScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: b */
    private final ModuleDescriptor f177139b;

    /* JADX INFO: renamed from: c */
    private final FqName f177140c;

    public SubpackagesScope(ModuleDescriptor moduleDescriptor, FqName fqName) {
        Intrinsics.m151744j(moduleDescriptor, "moduleDescriptor");
        Intrinsics.m151744j(fqName, "fqName");
        this.f177139b = moduleDescriptor;
        this.f177140c = fqName;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: e */
    public Set mo152946e() {
        return SetsKt.m151242e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        if (!kindFilter.m156686a(DescriptorKindFilter.f179309c.m156696f())) {
            return CollectionsKt.m151042n();
        }
        if (this.f177140c.m155633d() && kindFilter.m156687l().contains(DescriptorKindExclude.TopLevelPackages.f179308a)) {
            return CollectionsKt.m151042n();
        }
        Collection collectionMo152776p = this.f177139b.mo152776p(this.f177140c, nameFilter);
        ArrayList arrayList = new ArrayList(collectionMo152776p.size());
        Iterator it = collectionMo152776p.iterator();
        while (it.hasNext()) {
            Name nameM155636g = ((FqName) it.next()).m155636g();
            Intrinsics.m151743i(nameM155636g, "subFqName.shortName()");
            if (((Boolean) nameFilter.invoke(nameM155636g)).booleanValue()) {
                kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(arrayList, m153120h(nameM155636g));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    protected final PackageViewDescriptor m153120h(Name name) {
        Intrinsics.m151744j(name, "name");
        if (name.m155669h()) {
            return null;
        }
        ModuleDescriptor moduleDescriptor = this.f177139b;
        FqName fqNameM155632c = this.f177140c.m155632c(name);
        Intrinsics.m151743i(fqNameM155632c, "fqName.child(name)");
        PackageViewDescriptor packageViewDescriptorMo152772L = moduleDescriptor.mo152772L(fqNameM155632c);
        if (packageViewDescriptorMo152772L.isEmpty()) {
            return null;
        }
        return packageViewDescriptorMo152772L;
    }

    public String toString() {
        return "subpackages of " + this.f177140c + " from " + this.f177139b;
    }
}
