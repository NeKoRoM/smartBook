package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilterKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureBuildingUtilsKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class JvmBuiltInsCustomizer implements AdditionalClassPartsProvider, PlatformDependentDeclarationFilter {

    /* JADX INFO: renamed from: h */
    static final /* synthetic */ KProperty[] f176690h = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(JvmBuiltInsCustomizer.class), "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(JvmBuiltInsCustomizer.class), "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(JvmBuiltInsCustomizer.class), "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"))};

    /* JADX INFO: renamed from: a */
    private final ModuleDescriptor f176691a;

    /* JADX INFO: renamed from: b */
    private final JavaToKotlinClassMapper f176692b;

    /* JADX INFO: renamed from: c */
    private final NotNullLazyValue f176693c;

    /* JADX INFO: renamed from: d */
    private final KotlinType f176694d;

    /* JADX INFO: renamed from: e */
    private final NotNullLazyValue f176695e;

    /* JADX INFO: renamed from: f */
    private final CacheWithNotNullValues f176696f;

    /* JADX INFO: renamed from: g */
    private final NotNullLazyValue f176697g;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes13.dex */
    enum JDKMemberStatus {
        HIDDEN,
        VISIBLE,
        NOT_CONSIDERED,
        DROP
    }

    /* JADX INFO: loaded from: classes2.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f176705a;

        static {
            int[] iArr = new int[JDKMemberStatus.values().length];
            try {
                iArr[JDKMemberStatus.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JDKMemberStatus.NOT_CONSIDERED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JDKMemberStatus.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[JDKMemberStatus.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f176705a = iArr;
        }
    }

    public JvmBuiltInsCustomizer(ModuleDescriptor moduleDescriptor, final StorageManager storageManager, Function0 settingsComputation) {
        Intrinsics.m151744j(moduleDescriptor, "moduleDescriptor");
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(settingsComputation, "settingsComputation");
        this.f176691a = moduleDescriptor;
        this.f176692b = JavaToKotlinClassMapper.f176662a;
        this.f176693c = storageManager.mo157058e(settingsComputation);
        this.f176694d = m152621l(storageManager);
        this.f176695e = storageManager.mo157058e(new Function0<SimpleType>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$cloneableType$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SimpleType invoke() {
                return FindClassInModuleKt.m152735c(this.f176706g.m152629u().m152610a(), JvmBuiltInClassDescriptorFactory.f176663d.m152601a(), new NotFoundClasses(storageManager, this.f176706g.m152629u().m152610a())).mo152678r();
            }
        });
        this.f176696f = storageManager.mo157057d();
        this.f176697g = storageManager.mo157058e(new Function0<Annotations>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$notConsideredDeprecation$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Annotations invoke() {
                return Annotations.f176841A8.m152861a(CollectionsKt.m151033e(AnnotationUtilKt.m152857b(this.f176715g.f176691a.mo152775o(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, 6, null)));
            }
        });
    }

    /* JADX INFO: renamed from: k */
    private final SimpleFunctionDescriptor m152620k(DeserializedClassDescriptor deserializedClassDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor) {
        FunctionDescriptor.CopyBuilder copyBuilderMo152741l = simpleFunctionDescriptor.mo152741l();
        copyBuilderMo152741l.mo152760r(deserializedClassDescriptor);
        copyBuilderMo152741l.mo152758p(DescriptorVisibilities.f176746e);
        copyBuilderMo152741l.mo152750h(deserializedClassDescriptor.mo152678r());
        copyBuilderMo152741l.mo152743a(deserializedClassDescriptor.mo152683U());
        FunctionDescriptor functionDescriptorBuild = copyBuilderMo152741l.build();
        Intrinsics.m151741g(functionDescriptorBuild);
        return (SimpleFunctionDescriptor) functionDescriptorBuild;
    }

    /* JADX INFO: renamed from: l */
    private final KotlinType m152621l(StorageManager storageManager) {
        final ModuleDescriptor moduleDescriptor = this.f176691a;
        final FqName fqName = new FqName("java.io");
        ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl(new PackageFragmentDescriptorImpl(moduleDescriptor, fqName) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$createMockJavaIoSerializableType$mockJavaIoPackageFragment$1
            @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor
            /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
            public MemberScope.Empty mo152642q() {
                return MemberScope.Empty.f179350b;
            }
        }, Name.m155663g("Serializable"), Modality.ABSTRACT, ClassKind.INTERFACE, CollectionsKt.m151033e(new LazyWrappedType(storageManager, new Function0<KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$createMockJavaIoSerializableType$superTypes$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final KotlinType invoke() {
                SimpleType simpleTypeM152443i = this.f176708g.f176691a.mo152775o().m152443i();
                Intrinsics.m151743i(simpleTypeM152443i, "moduleDescriptor.builtIns.anyType");
                return simpleTypeM152443i;
            }
        })), SourceElement.f176800a, false, storageManager);
        classDescriptorImpl.m152923G0(MemberScope.Empty.f179350b, SetsKt.m151242e(), null);
        SimpleType simpleTypeMo152678r = classDescriptorImpl.mo152678r();
        Intrinsics.m151743i(simpleTypeMo152678r, "mockSerializableClass.defaultType");
        return simpleTypeMo152678r;
    }

    /* JADX INFO: renamed from: m */
    private final Collection m152622m(ClassDescriptor classDescriptor, Function1 function1) {
        final LazyJavaClassDescriptor lazyJavaClassDescriptorM152625q = m152625q(classDescriptor);
        if (lazyJavaClassDescriptorM152625q == null) {
            return CollectionsKt.m151042n();
        }
        Collection collectionM152593g = this.f176692b.m152593g(DescriptorUtilsKt.m156623l(lazyJavaClassDescriptorM152625q), FallbackBuiltIns.f176640h.m152566a());
        final ClassDescriptor classDescriptor2 = (ClassDescriptor) CollectionsKt.m151094H0(collectionM152593g);
        if (classDescriptor2 == null) {
            return CollectionsKt.m151042n();
        }
        SmartSet.Companion companion = SmartSet.f180234d;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collectionM152593g, 10));
        Iterator it = collectionM152593g.iterator();
        while (it.hasNext()) {
            arrayList.add(DescriptorUtilsKt.m156623l((ClassDescriptor) it.next()));
        }
        SmartSet smartSetM157735b = companion.m157735b(arrayList);
        boolean zM152590c = this.f176692b.m152590c(classDescriptor);
        MemberScope memberScopeMo152682G = ((ClassDescriptor) this.f176696f.mo157047b(DescriptorUtilsKt.m156623l(lazyJavaClassDescriptorM152625q), new Function0<ClassDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$getAdditionalFunctions$fakeJavaClassDescriptor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptor invoke() {
                LazyJavaClassDescriptor lazyJavaClassDescriptor = lazyJavaClassDescriptorM152625q;
                JavaResolverCache EMPTY = JavaResolverCache.f177470a;
                Intrinsics.m151743i(EMPTY, "EMPTY");
                return lazyJavaClassDescriptor.m153674J0(EMPTY, classDescriptor2);
            }
        })).mo152682G();
        Intrinsics.m151743i(memberScopeMo152682G, "fakeJavaClassDescriptor.unsubstitutedMemberScope");
        Iterable iterable = (Iterable) function1.invoke(memberScopeMo152682G);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : iterable) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) obj;
            if (simpleFunctionDescriptor.getKind() == CallableMemberDescriptor.Kind.DECLARATION && simpleFunctionDescriptor.getVisibility().m152732d() && !KotlinBuiltIns.m152400k0(simpleFunctionDescriptor)) {
                Collection collectionMo152667e = simpleFunctionDescriptor.mo152667e();
                Intrinsics.m151743i(collectionMo152667e, "analogueMember.overriddenDescriptors");
                Collection collection = collectionMo152667e;
                if (!(collection instanceof Collection) || !collection.isEmpty()) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            DeclarationDescriptor declarationDescriptorMo152520b = ((FunctionDescriptor) it2.next()).mo152520b();
                            Intrinsics.m151743i(declarationDescriptorMo152520b, "it.containingDeclaration");
                            if (smartSetM157735b.contains(DescriptorUtilsKt.m156623l(declarationDescriptorMo152520b))) {
                            }
                        }
                    }
                }
                if (!m152630v(simpleFunctionDescriptor, zM152590c)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: n */
    private final SimpleType m152623n() {
        return (SimpleType) StorageKt.m157096a(this.f176695e, this, f176690h[1]);
    }

    /* JADX INFO: renamed from: o */
    private static final boolean m152624o(ConstructorDescriptor constructorDescriptor, TypeSubstitutor typeSubstitutor, ConstructorDescriptor constructorDescriptor2) {
        return OverridingUtil.m156425x(constructorDescriptor, constructorDescriptor2.mo152680c(typeSubstitutor)) == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
    }

    /* JADX INFO: renamed from: q */
    private final LazyJavaClassDescriptor m152625q(ClassDescriptor classDescriptor) {
        ClassId classIdM152580n;
        FqName fqNameM155620b;
        if (KotlinBuiltIns.m152386a0(classDescriptor) || !KotlinBuiltIns.m152378B0(classDescriptor)) {
            return null;
        }
        FqNameUnsafe fqNameUnsafeM156624m = DescriptorUtilsKt.m156624m(classDescriptor);
        if (!fqNameUnsafeM156624m.m155646f() || (classIdM152580n = JavaToKotlinClassMap.f176642a.m152580n(fqNameUnsafeM156624m)) == null || (fqNameM155620b = classIdM152580n.m155620b()) == null) {
            return null;
        }
        ClassDescriptor classDescriptorM152708d = DescriptorUtilKt.m152708d(m152629u().m152610a(), fqNameM155620b, NoLookupLocation.FROM_BUILTINS);
        if (classDescriptorM152708d instanceof LazyJavaClassDescriptor) {
            return (LazyJavaClassDescriptor) classDescriptorM152708d;
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    private final JDKMemberStatus m152626r(FunctionDescriptor functionDescriptor) {
        DeclarationDescriptor declarationDescriptorMo152520b = functionDescriptor.mo152520b();
        Intrinsics.m151742h(declarationDescriptorMo152520b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        final String strM154200c = MethodSignatureMappingKt.m154200c(functionDescriptor, false, false, 3, null);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object objM157703b = DFS.m157703b(CollectionsKt.m151033e((ClassDescriptor) declarationDescriptorMo152520b), new DFS.Neighbors(this) { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$$Lambda$1

            /* JADX INFO: renamed from: a */
            private final JvmBuiltInsCustomizer f176699a;

            {
                this.f176699a = this;
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
            /* JADX INFO: renamed from: a */
            public Iterable mo151978a(Object obj) {
                return JvmBuiltInsCustomizer.m152627s(this.f176699a, (ClassDescriptor) obj);
            }
        }, new DFS.AbstractNodeHandler<ClassDescriptor, JDKMemberStatus>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$getJdkMethodStatus$2
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public boolean mo151979b(ClassDescriptor javaClassDescriptor) {
                Intrinsics.m151744j(javaClassDescriptor, "javaClassDescriptor");
                String strM154197a = MethodSignatureBuildingUtilsKt.m154197a(SignatureBuildingComponents.f177932a, javaClassDescriptor, strM154200c);
                JvmBuiltInsSignatures jvmBuiltInsSignatures = JvmBuiltInsSignatures.f176717a;
                if (jvmBuiltInsSignatures.m152656e().contains(strM154197a)) {
                    objectRef.f175969b = JvmBuiltInsCustomizer.JDKMemberStatus.HIDDEN;
                } else if (jvmBuiltInsSignatures.m152659h().contains(strM154197a)) {
                    objectRef.f175969b = JvmBuiltInsCustomizer.JDKMemberStatus.VISIBLE;
                } else if (jvmBuiltInsSignatures.m152654c().contains(strM154197a)) {
                    objectRef.f175969b = JvmBuiltInsCustomizer.JDKMemberStatus.DROP;
                }
                return objectRef.f175969b == null;
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public JvmBuiltInsCustomizer.JDKMemberStatus mo152646a() {
                JvmBuiltInsCustomizer.JDKMemberStatus jDKMemberStatus = (JvmBuiltInsCustomizer.JDKMemberStatus) objectRef.f175969b;
                return jDKMemberStatus == null ? JvmBuiltInsCustomizer.JDKMemberStatus.NOT_CONSIDERED : jDKMemberStatus;
            }
        });
        Intrinsics.m151743i(objM157703b, "jvmDescriptor = computeJ…CONSIDERED\n            })");
        return (JDKMemberStatus) objM157703b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Iterable m152627s(JvmBuiltInsCustomizer this$0, ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(this$0, "this$0");
        Collection collectionMo152897i = classDescriptor.mo152527m().mo152897i();
        Intrinsics.m151743i(collectionMo152897i, "it.typeConstructor.supertypes");
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionMo152897i.iterator();
        while (it.hasNext()) {
            ClassifierDescriptor classifierDescriptorMo152538d = ((KotlinType) it.next()).mo156539J0().mo152538d();
            ClassifierDescriptor classifierDescriptorMo152665a = classifierDescriptorMo152538d != null ? classifierDescriptorMo152538d.mo152665a() : null;
            ClassDescriptor classDescriptor2 = classifierDescriptorMo152665a instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo152665a : null;
            LazyJavaClassDescriptor lazyJavaClassDescriptorM152625q = classDescriptor2 != null ? this$0.m152625q(classDescriptor2) : null;
            if (lazyJavaClassDescriptorM152625q != null) {
                arrayList.add(lazyJavaClassDescriptorM152625q);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    private final Annotations m152628t() {
        return (Annotations) StorageKt.m157096a(this.f176697g, this, f176690h[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final JvmBuiltIns.Settings m152629u() {
        return (JvmBuiltIns.Settings) StorageKt.m157096a(this.f176693c, this, f176690h[0]);
    }

    /* JADX INFO: renamed from: v */
    private final boolean m152630v(SimpleFunctionDescriptor simpleFunctionDescriptor, boolean z2) {
        DeclarationDescriptor declarationDescriptorMo152520b = simpleFunctionDescriptor.mo152520b();
        Intrinsics.m151742h(declarationDescriptorMo152520b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        String strM154200c = MethodSignatureMappingKt.m154200c(simpleFunctionDescriptor, false, false, 3, null);
        if (z2 ^ JvmBuiltInsSignatures.f176717a.m152657f().contains(MethodSignatureBuildingUtilsKt.m154197a(SignatureBuildingComponents.f177932a, (ClassDescriptor) declarationDescriptorMo152520b, strM154200c))) {
            return true;
        }
        Boolean boolM157706e = DFS.m157706e(CollectionsKt.m151033e(simpleFunctionDescriptor), new DFS.Neighbors() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$$Lambda$0
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
            /* JADX INFO: renamed from: a */
            public Iterable mo151978a(Object obj) {
                return JvmBuiltInsCustomizer.m152631w((CallableMemberDescriptor) obj);
            }
        }, new Function1<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$isMutabilityViolation$2
            {
                super(1);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0021  */
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
                boolean z3;
                if (callableMemberDescriptor.getKind() == CallableMemberDescriptor.Kind.DECLARATION) {
                    JavaToKotlinClassMapper javaToKotlinClassMapper = this.f176714g.f176692b;
                    DeclarationDescriptor declarationDescriptorMo152520b2 = callableMemberDescriptor.mo152520b();
                    Intrinsics.m151742h(declarationDescriptorMo152520b2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    if (javaToKotlinClassMapper.m152590c((ClassDescriptor) declarationDescriptorMo152520b2)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            }
        });
        Intrinsics.m151743i(boolM157706e, "private fun SimpleFuncti…scriptor)\n        }\n    }");
        return boolM157706e.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final Iterable m152631w(CallableMemberDescriptor callableMemberDescriptor) {
        return callableMemberDescriptor.mo152665a().mo152667e();
    }

    /* JADX INFO: renamed from: x */
    private final boolean m152632x(ConstructorDescriptor constructorDescriptor, ClassDescriptor classDescriptor) {
        if (constructorDescriptor.mo152669h().size() == 1) {
            List valueParameters = constructorDescriptor.mo152669h();
            Intrinsics.m151743i(valueParameters, "valueParameters");
            ClassifierDescriptor classifierDescriptorMo152538d = ((ValueParameterDescriptor) CollectionsKt.m151111Y0(valueParameters)).getType().mo156539J0().mo152538d();
            if (Intrinsics.m151739e(classifierDescriptorMo152538d != null ? DescriptorUtilsKt.m156624m(classifierDescriptorMo152538d) : null, DescriptorUtilsKt.m156624m(classDescriptor))) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter
    /* JADX INFO: renamed from: a */
    public boolean mo152633a(ClassDescriptor classDescriptor, SimpleFunctionDescriptor functionDescriptor) {
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        Intrinsics.m151744j(functionDescriptor, "functionDescriptor");
        LazyJavaClassDescriptor lazyJavaClassDescriptorM152625q = m152625q(classDescriptor);
        if (lazyJavaClassDescriptorM152625q == null || !functionDescriptor.getAnnotations().mo152859X1(PlatformDependentDeclarationFilterKt.m152874a())) {
            return true;
        }
        if (!m152629u().m152611b()) {
            return false;
        }
        String strM154200c = MethodSignatureMappingKt.m154200c(functionDescriptor, false, false, 3, null);
        LazyJavaClassMemberScope lazyJavaClassMemberScopeMo152682G = lazyJavaClassDescriptorM152625q.mo152682G();
        Name name = functionDescriptor.getName();
        Intrinsics.m151743i(name, "functionDescriptor.name");
        Collection collectionMo152943b = lazyJavaClassMemberScopeMo152682G.mo152943b(name, NoLookupLocation.FROM_BUILTINS);
        if (!(collectionMo152943b instanceof Collection) || !collectionMo152943b.isEmpty()) {
            Iterator it = collectionMo152943b.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m151739e(MethodSignatureMappingKt.m154200c((SimpleFunctionDescriptor) it.next(), false, false, 3, null), strM154200c)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: b */
    public Collection mo152634b(ClassDescriptor classDescriptor) {
        ClassDescriptor classDescriptorM152587f;
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        if (classDescriptor.getKind() != ClassKind.CLASS || !m152629u().m152611b()) {
            return CollectionsKt.m151042n();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorM152625q = m152625q(classDescriptor);
        if (lazyJavaClassDescriptorM152625q != null && (classDescriptorM152587f = JavaToKotlinClassMapper.m152587f(this.f176692b, DescriptorUtilsKt.m156623l(lazyJavaClassDescriptorM152625q), FallbackBuiltIns.f176640h.m152566a(), null, 4, null)) != null) {
            TypeSubstitutor typeSubstitutorM157353c = MappingUtilKt.m152662a(classDescriptorM152587f, lazyJavaClassDescriptorM152625q).m157353c();
            List listMo152523g = lazyJavaClassDescriptorM152625q.mo152523g();
            ArrayList<ClassConstructorDescriptor> arrayList = new ArrayList();
            for (Object obj : listMo152523g) {
                ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) obj;
                if (classConstructorDescriptor.getVisibility().m152732d()) {
                    Collection collectionMo152523g = classDescriptorM152587f.mo152523g();
                    Intrinsics.m151743i(collectionMo152523g, "defaultKotlinVersion.constructors");
                    Collection collection = collectionMo152523g;
                    if (!(collection instanceof Collection) || !collection.isEmpty()) {
                        Iterator it = collection.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                ClassConstructorDescriptor it2 = (ClassConstructorDescriptor) it.next();
                                Intrinsics.m151743i(it2, "it");
                                if (m152624o(it2, typeSubstitutorM157353c, classConstructorDescriptor)) {
                                }
                            }
                        }
                    }
                    if (!m152632x(classConstructorDescriptor, classDescriptor) && !KotlinBuiltIns.m152400k0(classConstructorDescriptor) && !JvmBuiltInsSignatures.f176717a.m152655d().contains(MethodSignatureBuildingUtilsKt.m154197a(SignatureBuildingComponents.f177932a, lazyJavaClassDescriptorM152625q, MethodSignatureMappingKt.m154200c(classConstructorDescriptor, false, false, 3, null)))) {
                        arrayList.add(obj);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
            for (ClassConstructorDescriptor classConstructorDescriptor2 : arrayList) {
                FunctionDescriptor.CopyBuilder copyBuilderMo152741l = classConstructorDescriptor2.mo152741l();
                copyBuilderMo152741l.mo152760r(classDescriptor);
                copyBuilderMo152741l.mo152750h(classDescriptor.mo152678r());
                copyBuilderMo152741l.mo152749g();
                copyBuilderMo152741l.mo152745c(typeSubstitutorM157353c.m157376j());
                if (!JvmBuiltInsSignatures.f176717a.m152658g().contains(MethodSignatureBuildingUtilsKt.m154197a(SignatureBuildingComponents.f177932a, lazyJavaClassDescriptorM152625q, MethodSignatureMappingKt.m154200c(classConstructorDescriptor2, false, false, 3, null)))) {
                    copyBuilderMo152741l.mo152754l(m152628t());
                }
                FunctionDescriptor functionDescriptorBuild = copyBuilderMo152741l.build();
                Intrinsics.m151742h(functionDescriptorBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
                arrayList2.add((ClassConstructorDescriptor) functionDescriptorBuild);
            }
            return arrayList2;
        }
        return CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: c */
    public Collection mo152635c(ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        FqNameUnsafe fqNameUnsafeM156624m = DescriptorUtilsKt.m156624m(classDescriptor);
        JvmBuiltInsSignatures jvmBuiltInsSignatures = JvmBuiltInsSignatures.f176717a;
        if (!jvmBuiltInsSignatures.m152660i(fqNameUnsafeM156624m)) {
            return jvmBuiltInsSignatures.m152661j(fqNameUnsafeM156624m) ? CollectionsKt.m151033e(this.f176694d) : CollectionsKt.m151042n();
        }
        SimpleType cloneableType = m152623n();
        Intrinsics.m151743i(cloneableType, "cloneableType");
        return CollectionsKt.m151045q(cloneableType, this.f176694d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: d */
    public Collection mo152636d(final Name name, ClassDescriptor classDescriptor) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        if (Intrinsics.m151739e(name, CloneableClassScope.f176638e.m152563a()) && (classDescriptor instanceof DeserializedClassDescriptor) && KotlinBuiltIns.m152392d0(classDescriptor)) {
            DeserializedClassDescriptor deserializedClassDescriptor = (DeserializedClassDescriptor) classDescriptor;
            List listM154452F0 = deserializedClassDescriptor.m156930W0().m154452F0();
            Intrinsics.m151743i(listM154452F0, "classDescriptor.classProto.functionList");
            List list = listM154452F0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.m151739e(NameResolverUtilKt.m156853b(deserializedClassDescriptor.m156929V0().m156819g(), ((ProtoBuf.Function) it.next()).m154735a0()), CloneableClassScope.f176638e.m152563a())) {
                        return CollectionsKt.m151042n();
                    }
                }
            }
            return CollectionsKt.m151033e(m152620k(deserializedClassDescriptor, (SimpleFunctionDescriptor) CollectionsKt.m151110X0(m152623n().mo153889q().mo152943b(name, NoLookupLocation.FROM_BUILTINS))));
        }
        if (!m152629u().m152611b()) {
            return CollectionsKt.m151042n();
        }
        Collection<SimpleFunctionDescriptor> collectionM152622m = m152622m(classDescriptor, new Function1<MemberScope, Collection<? extends SimpleFunctionDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer$getFunctions$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke(MemberScope it2) {
                Intrinsics.m151744j(it2, "it");
                return it2.mo152943b(name, NoLookupLocation.FROM_BUILTINS);
            }
        });
        ArrayList arrayList = new ArrayList();
        for (SimpleFunctionDescriptor simpleFunctionDescriptor : collectionM152622m) {
            DeclarationDescriptor declarationDescriptorMo152520b = simpleFunctionDescriptor.mo152520b();
            Intrinsics.m151742h(declarationDescriptorMo152520b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            FunctionDescriptor functionDescriptorMo152680c = simpleFunctionDescriptor.mo152680c(MappingUtilKt.m152662a((ClassDescriptor) declarationDescriptorMo152520b, classDescriptor).m157353c());
            Intrinsics.m151742h(functionDescriptorMo152680c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            FunctionDescriptor.CopyBuilder copyBuilderMo152741l = ((SimpleFunctionDescriptor) functionDescriptorMo152680c).mo152741l();
            copyBuilderMo152741l.mo152760r(classDescriptor);
            copyBuilderMo152741l.mo152743a(classDescriptor.mo152683U());
            copyBuilderMo152741l.mo152749g();
            int i3 = WhenMappings.f176705a[m152626r(simpleFunctionDescriptor).ordinal()];
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = null;
            if (i3 != 1) {
                if (i3 == 2) {
                    copyBuilderMo152741l.mo152754l(m152628t());
                } else if (i3 != 3) {
                }
                FunctionDescriptor functionDescriptorBuild = copyBuilderMo152741l.build();
                Intrinsics.m151741g(functionDescriptorBuild);
                simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) functionDescriptorBuild;
            } else if (!ModalityUtilsKt.m152770a(classDescriptor)) {
                copyBuilderMo152741l.mo152757o();
                FunctionDescriptor functionDescriptorBuild2 = copyBuilderMo152741l.build();
                Intrinsics.m151741g(functionDescriptorBuild2);
                simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) functionDescriptorBuild2;
            }
            if (simpleFunctionDescriptor2 != null) {
                arrayList.add(simpleFunctionDescriptor2);
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Set mo152637e(ClassDescriptor classDescriptor) {
        LazyJavaClassMemberScope lazyJavaClassMemberScopeMo152682G;
        Set setMo152942a;
        Intrinsics.m151744j(classDescriptor, "classDescriptor");
        if (!m152629u().m152611b()) {
            return SetsKt.m151242e();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptorM152625q = m152625q(classDescriptor);
        return (lazyJavaClassDescriptorM152625q == null || (lazyJavaClassMemberScopeMo152682G = lazyJavaClassDescriptorM152625q.mo152682G()) == null || (setMo152942a = lazyJavaClassMemberScopeMo152682G.mo152942a()) == null) ? SetsKt.m151242e() : setMo152942a;
    }
}
