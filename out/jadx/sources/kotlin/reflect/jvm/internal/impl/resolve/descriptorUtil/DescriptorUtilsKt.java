package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import kotlin.reflect.jvm.internal.impl.types.checker.TypeRefinementSupport;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DescriptorUtilsKt {

    /* JADX INFO: renamed from: a */
    private static final Name f179269a;

    static {
        Name nameM155663g = Name.m155663g("value");
        Intrinsics.m151743i(nameM155663g, "identifier(\"value\")");
        f179269a = nameM155663g;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m156614c(ValueParameterDescriptor valueParameterDescriptor) {
        Intrinsics.m151744j(valueParameterDescriptor, "<this>");
        Boolean boolM157706e = DFS.m157706e(CollectionsKt.m151033e(valueParameterDescriptor), new DFS.Neighbors() { // from class: kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt$$Lambda$0
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
            /* JADX INFO: renamed from: a */
            public Iterable mo151978a(Object obj) {
                return DescriptorUtilsKt.m156615d((ValueParameterDescriptor) obj);
            }
        }, DescriptorUtilsKt$declaresOrInheritsDefaultValue$2.f179272b);
        Intrinsics.m151743i(boolM157706e, "ifAny(\n        listOf(th…eclaresDefaultValue\n    )");
        return boolM157706e.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Iterable m156615d(ValueParameterDescriptor valueParameterDescriptor) {
        Collection collectionMo152667e = valueParameterDescriptor.mo152667e();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collectionMo152667e, 10));
        Iterator it = collectionMo152667e.iterator();
        while (it.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it.next()).mo152665a());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final CallableMemberDescriptor m156616e(CallableMemberDescriptor callableMemberDescriptor, final boolean z2, final Function1 predicate) {
        Intrinsics.m151744j(callableMemberDescriptor, "<this>");
        Intrinsics.m151744j(predicate, "predicate");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        return (CallableMemberDescriptor) DFS.m157703b(CollectionsKt.m151033e(callableMemberDescriptor), new DFS.Neighbors(z2) { // from class: kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt$$Lambda$1

            /* JADX INFO: renamed from: a */
            private final boolean f179271a;

            {
                this.f179271a = z2;
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
            /* JADX INFO: renamed from: a */
            public Iterable mo151978a(Object obj) {
                return DescriptorUtilsKt.m156618g(this.f179271a, (CallableMemberDescriptor) obj);
            }
        }, new DFS.AbstractNodeHandler<CallableMemberDescriptor, CallableMemberDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt$firstOverridden$2
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo156635c(CallableMemberDescriptor current) {
                Intrinsics.m151744j(current, "current");
                if (objectRef.f175969b == null && ((Boolean) predicate.invoke(current)).booleanValue()) {
                    objectRef.f175969b = current;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public boolean mo151979b(CallableMemberDescriptor current) {
                Intrinsics.m151744j(current, "current");
                return objectRef.f175969b == null;
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public CallableMemberDescriptor mo152646a() {
                return (CallableMemberDescriptor) objectRef.f175969b;
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ CallableMemberDescriptor m156617f(CallableMemberDescriptor callableMemberDescriptor, boolean z2, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        return m156616e(callableMemberDescriptor, z2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Iterable m156618g(boolean z2, CallableMemberDescriptor callableMemberDescriptor) {
        if (z2) {
            callableMemberDescriptor = callableMemberDescriptor != null ? callableMemberDescriptor.mo152665a() : null;
        }
        Collection collectionMo152667e = callableMemberDescriptor != null ? callableMemberDescriptor.mo152667e() : null;
        return collectionMo152667e == null ? CollectionsKt.m151042n() : collectionMo152667e;
    }

    /* JADX INFO: renamed from: h */
    public static final FqName m156619h(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        FqNameUnsafe fqNameUnsafeM156624m = m156624m(declarationDescriptor);
        if (!fqNameUnsafeM156624m.m155646f()) {
            fqNameUnsafeM156624m = null;
        }
        if (fqNameUnsafeM156624m != null) {
            return fqNameUnsafeM156624m.m155652l();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final ClassDescriptor m156620i(AnnotationDescriptor annotationDescriptor) {
        Intrinsics.m151744j(annotationDescriptor, "<this>");
        ClassifierDescriptor classifierDescriptorMo152538d = annotationDescriptor.getType().mo156539J0().mo152538d();
        if (classifierDescriptorMo152538d instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo152538d;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final KotlinBuiltIns m156621j(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        return m156627p(declarationDescriptor).mo152775o();
    }

    /* JADX INFO: renamed from: k */
    public static final ClassId m156622k(ClassifierDescriptor classifierDescriptor) {
        DeclarationDescriptor declarationDescriptorMo152520b;
        ClassId classIdM156622k;
        if (classifierDescriptor == null || (declarationDescriptorMo152520b = classifierDescriptor.mo152520b()) == null) {
            return null;
        }
        if (declarationDescriptorMo152520b instanceof PackageFragmentDescriptor) {
            return new ClassId(((PackageFragmentDescriptor) declarationDescriptorMo152520b).mo152790d(), classifierDescriptor.getName());
        }
        if (!(declarationDescriptorMo152520b instanceof ClassifierDescriptorWithTypeParameters) || (classIdM156622k = m156622k((ClassifierDescriptor) declarationDescriptorMo152520b)) == null) {
            return null;
        }
        return classIdM156622k.m155622d(classifierDescriptor.getName());
    }

    /* JADX INFO: renamed from: l */
    public static final FqName m156623l(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        FqName fqNameM156366n = DescriptorUtils.m156366n(declarationDescriptor);
        Intrinsics.m151743i(fqNameM156366n, "getFqNameSafe(this)");
        return fqNameM156366n;
    }

    /* JADX INFO: renamed from: m */
    public static final FqNameUnsafe m156624m(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        FqNameUnsafe fqNameUnsafeM156365m = DescriptorUtils.m156365m(declarationDescriptor);
        Intrinsics.m151743i(fqNameUnsafeM156365m, "getFqName(this)");
        return fqNameUnsafeM156365m;
    }

    /* JADX INFO: renamed from: n */
    public static final InlineClassRepresentation m156625n(ClassDescriptor classDescriptor) {
        ValueClassRepresentation valueClassRepresentationMo152522f0 = classDescriptor != null ? classDescriptor.mo152522f0() : null;
        if (valueClassRepresentationMo152522f0 instanceof InlineClassRepresentation) {
            return (InlineClassRepresentation) valueClassRepresentationMo152522f0;
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static final KotlinTypeRefiner m156626o(ModuleDescriptor moduleDescriptor) {
        Intrinsics.m151744j(moduleDescriptor, "<this>");
        kotlin.reflect.jvm.internal.impl.types.checker.Ref ref = (kotlin.reflect.jvm.internal.impl.types.checker.Ref) moduleDescriptor.mo152774T(KotlinTypeRefinerKt.m157505a());
        TypeRefinementSupport typeRefinementSupport = ref != null ? (TypeRefinementSupport) ref.m157529a() : null;
        return typeRefinementSupport instanceof TypeRefinementSupport.Enabled ? ((TypeRefinementSupport.Enabled) typeRefinementSupport).m157552b() : KotlinTypeRefiner.Default.f179911a;
    }

    /* JADX INFO: renamed from: p */
    public static final ModuleDescriptor m156627p(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        ModuleDescriptor moduleDescriptorM156359g = DescriptorUtils.m156359g(declarationDescriptor);
        Intrinsics.m151743i(moduleDescriptorM156359g, "getContainingModule(this)");
        return moduleDescriptorM156359g;
    }

    /* JADX INFO: renamed from: q */
    public static final Sequence m156628q(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        return SequencesKt.m157814q(m156629r(declarationDescriptor), 1);
    }

    /* JADX INFO: renamed from: r */
    public static final Sequence m156629r(DeclarationDescriptor declarationDescriptor) {
        Intrinsics.m151744j(declarationDescriptor, "<this>");
        return SequencesKt.m157785i(declarationDescriptor, new Function1<DeclarationDescriptor, DeclarationDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt$parentsWithSelf$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DeclarationDescriptor invoke(DeclarationDescriptor it) {
                Intrinsics.m151744j(it, "it");
                return it.mo152520b();
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public static final CallableMemberDescriptor m156630s(CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.m151744j(callableMemberDescriptor, "<this>");
        if (!(callableMemberDescriptor instanceof PropertyAccessorDescriptor)) {
            return callableMemberDescriptor;
        }
        PropertyDescriptor correspondingProperty = ((PropertyAccessorDescriptor) callableMemberDescriptor).mo152808g0();
        Intrinsics.m151743i(correspondingProperty, "correspondingProperty");
        return correspondingProperty;
    }

    /* JADX INFO: renamed from: t */
    public static final ClassDescriptor m156631t(ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(classDescriptor, "<this>");
        for (KotlinType kotlinType : classDescriptor.mo152678r().mo156539J0().mo152897i()) {
            if (!KotlinBuiltIns.m152388b0(kotlinType)) {
                ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
                if (DescriptorUtils.m156375w(classifierDescriptorMo152538d)) {
                    Intrinsics.m151742h(classifierDescriptorMo152538d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (ClassDescriptor) classifierDescriptorMo152538d;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m156632u(ModuleDescriptor moduleDescriptor) {
        TypeRefinementSupport typeRefinementSupport;
        Intrinsics.m151744j(moduleDescriptor, "<this>");
        kotlin.reflect.jvm.internal.impl.types.checker.Ref ref = (kotlin.reflect.jvm.internal.impl.types.checker.Ref) moduleDescriptor.mo152774T(KotlinTypeRefinerKt.m157505a());
        return (ref == null || (typeRefinementSupport = (TypeRefinementSupport) ref.m157529a()) == null || !typeRefinementSupport.m157551a()) ? false : true;
    }

    /* JADX INFO: renamed from: v */
    public static final ClassDescriptor m156633v(ModuleDescriptor moduleDescriptor, FqName topLevelClassFqName, LookupLocation location) {
        Intrinsics.m151744j(moduleDescriptor, "<this>");
        Intrinsics.m151744j(topLevelClassFqName, "topLevelClassFqName");
        Intrinsics.m151744j(location, "location");
        topLevelClassFqName.m155633d();
        FqName fqNameM155634e = topLevelClassFqName.m155634e();
        Intrinsics.m151743i(fqNameM155634e, "topLevelClassFqName.parent()");
        MemberScope memberScopeMo152803q = moduleDescriptor.mo152772L(fqNameM155634e).mo152803q();
        Name nameM155636g = topLevelClassFqName.m155636g();
        Intrinsics.m151743i(nameM155636g, "topLevelClassFqName.shortName()");
        ClassifierDescriptor classifierDescriptorMo153651f = memberScopeMo152803q.mo153651f(nameM155636g, location);
        if (classifierDescriptorMo153651f instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo153651f;
        }
        return null;
    }
}
