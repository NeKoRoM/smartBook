package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class CliSealedClassInheritorsProvider extends SealedClassInheritorsProvider {

    /* JADX INFO: renamed from: a */
    public static final CliSealedClassInheritorsProvider f179173a = new CliSealedClassInheritorsProvider();

    private CliSealedClassInheritorsProvider() {
    }

    /* JADX INFO: renamed from: b */
    private static final void m156304b(ClassDescriptor classDescriptor, LinkedHashSet linkedHashSet, MemberScope memberScope, boolean z2) {
        for (DeclarationDescriptor declarationDescriptor : ResolutionScope.DefaultImpls.m156711a(memberScope, DescriptorKindFilter.f179326t, null, 2, null)) {
            if (declarationDescriptor instanceof ClassDescriptor) {
                ClassDescriptor classDescriptorMo152823k = (ClassDescriptor) declarationDescriptor;
                if (classDescriptorMo152823k.mo152531q0()) {
                    Name name = classDescriptorMo152823k.getName();
                    Intrinsics.m151743i(name, "descriptor.name");
                    ClassifierDescriptor classifierDescriptorMo153651f = memberScope.mo153651f(name, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS);
                    classDescriptorMo152823k = classifierDescriptorMo153651f instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo153651f : classifierDescriptorMo153651f instanceof TypeAliasDescriptor ? ((TypeAliasDescriptor) classifierDescriptorMo153651f).mo152823k() : null;
                }
                if (classDescriptorMo152823k != null) {
                    if (DescriptorUtils.m156378z(classDescriptorMo152823k, classDescriptor)) {
                        linkedHashSet.add(classDescriptorMo152823k);
                    }
                    if (z2) {
                        MemberScope memberScopeMo152681F = classDescriptorMo152823k.mo152681F();
                        Intrinsics.m151743i(memberScopeMo152681F, "refinedDescriptor.unsubstitutedInnerClassesScope");
                        m156304b(classDescriptor, linkedHashSet, memberScopeMo152681F, z2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public Collection m156305a(ClassDescriptor sealedClass, boolean z2) {
        Object next;
        DeclarationDescriptor declarationDescriptorMo152520b;
        Intrinsics.m151744j(sealedClass, "sealedClass");
        if (sealedClass.mo152525i() != Modality.SEALED) {
            return CollectionsKt.m151042n();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z2) {
            Iterator f180295a = DescriptorUtilsKt.m156628q(sealedClass).getF180295a();
            do {
                if (!f180295a.hasNext()) {
                    next = null;
                    break;
                }
                next = f180295a.next();
            } while (!(((DeclarationDescriptor) next) instanceof PackageFragmentDescriptor));
            declarationDescriptorMo152520b = (DeclarationDescriptor) next;
        } else {
            declarationDescriptorMo152520b = sealedClass.mo152520b();
        }
        if (declarationDescriptorMo152520b instanceof PackageFragmentDescriptor) {
            m156304b(sealedClass, linkedHashSet, ((PackageFragmentDescriptor) declarationDescriptorMo152520b).mo152642q(), z2);
        }
        MemberScope memberScopeMo152681F = sealedClass.mo152681F();
        Intrinsics.m151743i(memberScopeMo152681F, "sealedClass.unsubstitutedInnerClassesScope");
        m156304b(sealedClass, linkedHashSet, memberScopeMo152681F, true);
        return CollectionsKt.m151116d1(linkedHashSet, new Comparator() { // from class: kotlin.reflect.jvm.internal.impl.resolve.CliSealedClassInheritorsProvider$computeSealedSubclasses$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(DescriptorUtilsKt.m156623l((ClassDescriptor) obj).m155631b(), DescriptorUtilsKt.m156623l((ClassDescriptor) obj2).m155631b());
            }
        });
    }
}
