package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ResolutionAnchorProviderKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class FindClassInModuleKt {
    /* JADX INFO: renamed from: a */
    public static final ClassDescriptor m152733a(ModuleDescriptor moduleDescriptor, ClassId classId) {
        Intrinsics.m151744j(moduleDescriptor, "<this>");
        Intrinsics.m151744j(classId, "classId");
        ClassifierDescriptor classifierDescriptorM152734b = m152734b(moduleDescriptor, classId);
        if (classifierDescriptorM152734b instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorM152734b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final ClassifierDescriptor m152734b(ModuleDescriptor moduleDescriptor, ClassId classId) {
        ClassifierDescriptor classifierDescriptorMo153651f;
        Intrinsics.m151744j(moduleDescriptor, "<this>");
        Intrinsics.m151744j(classId, "classId");
        ModuleDescriptor moduleDescriptorM156535a = ResolutionAnchorProviderKt.m156535a(moduleDescriptor);
        if (moduleDescriptorM156535a == null) {
            FqName fqNameM155624h = classId.m155624h();
            Intrinsics.m151743i(fqNameM155624h, "classId.packageFqName");
            PackageViewDescriptor packageViewDescriptorMo152772L = moduleDescriptor.mo152772L(fqNameM155624h);
            List listM155635f = classId.m155625i().m155635f();
            Intrinsics.m151743i(listM155635f, "classId.relativeClassName.pathSegments()");
            MemberScope memberScopeMo152803q = packageViewDescriptorMo152772L.mo152803q();
            Object objU0 = CollectionsKt.m151148u0(listM155635f);
            Intrinsics.m151743i(objU0, "segments.first()");
            classifierDescriptorMo153651f = memberScopeMo152803q.mo153651f((Name) objU0, NoLookupLocation.FROM_DESERIALIZATION);
            if (classifierDescriptorMo153651f == null) {
                return null;
            }
            for (Name name : listM155635f.subList(1, listM155635f.size())) {
                if (!(classifierDescriptorMo153651f instanceof ClassDescriptor)) {
                    return null;
                }
                MemberScope memberScopeMo152681F = ((ClassDescriptor) classifierDescriptorMo153651f).mo152681F();
                Intrinsics.m151743i(name, "name");
                ClassifierDescriptor classifierDescriptorMo153651f2 = memberScopeMo152681F.mo153651f(name, NoLookupLocation.FROM_DESERIALIZATION);
                classifierDescriptorMo153651f = classifierDescriptorMo153651f2 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo153651f2 : null;
                if (classifierDescriptorMo153651f == null) {
                    return null;
                }
            }
        } else {
            FqName fqNameM155624h2 = classId.m155624h();
            Intrinsics.m151743i(fqNameM155624h2, "classId.packageFqName");
            PackageViewDescriptor packageViewDescriptorMo152772L2 = moduleDescriptorM156535a.mo152772L(fqNameM155624h2);
            List listM155635f2 = classId.m155625i().m155635f();
            Intrinsics.m151743i(listM155635f2, "classId.relativeClassName.pathSegments()");
            MemberScope memberScopeMo152803q2 = packageViewDescriptorMo152772L2.mo152803q();
            Object objU1 = CollectionsKt.m151148u0(listM155635f2);
            Intrinsics.m151743i(objU1, "segments.first()");
            ClassifierDescriptor classifierDescriptorMo153651f3 = memberScopeMo152803q2.mo153651f((Name) objU1, NoLookupLocation.FROM_DESERIALIZATION);
            if (classifierDescriptorMo153651f3 == null) {
                classifierDescriptorMo153651f3 = null;
                break;
            }
            for (Name name2 : listM155635f2.subList(1, listM155635f2.size())) {
                if (classifierDescriptorMo153651f3 instanceof ClassDescriptor) {
                    MemberScope memberScopeMo152681F2 = ((ClassDescriptor) classifierDescriptorMo153651f3).mo152681F();
                    Intrinsics.m151743i(name2, "name");
                    ClassifierDescriptor classifierDescriptorMo153651f4 = memberScopeMo152681F2.mo153651f(name2, NoLookupLocation.FROM_DESERIALIZATION);
                    classifierDescriptorMo153651f3 = classifierDescriptorMo153651f4 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo153651f4 : null;
                    if (classifierDescriptorMo153651f3 != null) {
                    }
                }
                classifierDescriptorMo153651f3 = null;
            }
            if (classifierDescriptorMo153651f3 != null) {
                return classifierDescriptorMo153651f3;
            }
            FqName fqNameM155624h3 = classId.m155624h();
            Intrinsics.m151743i(fqNameM155624h3, "classId.packageFqName");
            PackageViewDescriptor packageViewDescriptorMo152772L3 = moduleDescriptor.mo152772L(fqNameM155624h3);
            List listM155635f3 = classId.m155625i().m155635f();
            Intrinsics.m151743i(listM155635f3, "classId.relativeClassName.pathSegments()");
            MemberScope memberScopeMo152803q3 = packageViewDescriptorMo152772L3.mo152803q();
            Object objU2 = CollectionsKt.m151148u0(listM155635f3);
            Intrinsics.m151743i(objU2, "segments.first()");
            classifierDescriptorMo153651f = memberScopeMo152803q3.mo153651f((Name) objU2, NoLookupLocation.FROM_DESERIALIZATION);
            if (classifierDescriptorMo153651f == null) {
                return null;
            }
            for (Name name3 : listM155635f3.subList(1, listM155635f3.size())) {
                if (!(classifierDescriptorMo153651f instanceof ClassDescriptor)) {
                    return null;
                }
                MemberScope memberScopeMo152681F3 = ((ClassDescriptor) classifierDescriptorMo153651f).mo152681F();
                Intrinsics.m151743i(name3, "name");
                ClassifierDescriptor classifierDescriptorMo153651f5 = memberScopeMo152681F3.mo153651f(name3, NoLookupLocation.FROM_DESERIALIZATION);
                classifierDescriptorMo153651f = classifierDescriptorMo153651f5 instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo153651f5 : null;
                if (classifierDescriptorMo153651f == null) {
                    return null;
                }
            }
        }
        return classifierDescriptorMo153651f;
    }

    /* JADX INFO: renamed from: c */
    public static final ClassDescriptor m152735c(ModuleDescriptor moduleDescriptor, ClassId classId, NotFoundClasses notFoundClasses) {
        Intrinsics.m151744j(moduleDescriptor, "<this>");
        Intrinsics.m151744j(classId, "classId");
        Intrinsics.m151744j(notFoundClasses, "notFoundClasses");
        ClassDescriptor classDescriptorM152733a = m152733a(moduleDescriptor, classId);
        return classDescriptorM152733a != null ? classDescriptorM152733a : notFoundClasses.m152782d(classId, SequencesKt.m157807O(SequencesKt.m157796D(SequencesKt.m157785i(classId, C24902x24bfe126.f176760b), new Function1<ClassId, Integer>() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt$findNonGenericClassAcrossDependencies$typeParametersCount$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(ClassId it) {
                Intrinsics.m151744j(it, "it");
                return 0;
            }
        })));
    }

    /* JADX INFO: renamed from: d */
    public static final TypeAliasDescriptor m152736d(ModuleDescriptor moduleDescriptor, ClassId classId) {
        Intrinsics.m151744j(moduleDescriptor, "<this>");
        Intrinsics.m151744j(classId, "classId");
        ClassifierDescriptor classifierDescriptorM152734b = m152734b(moduleDescriptor, classId);
        if (classifierDescriptorM152734b instanceof TypeAliasDescriptor) {
            return (TypeAliasDescriptor) classifierDescriptorM152734b;
        }
        return null;
    }
}
