package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithSpecialGenericSignature;
import kotlin.reflect.jvm.internal.impl.load.java.ClassicBuiltinSpecialProperties;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.JavaIncompatibilityRulesOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.PropertiesConventionUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialGenericSignatures;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaForKotlinOverridePropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class LazyJavaClassMemberScope extends LazyJavaScope {

    /* JADX INFO: renamed from: n */
    private final ClassDescriptor f177605n;

    /* JADX INFO: renamed from: o */
    private final JavaClass f177606o;

    /* JADX INFO: renamed from: p */
    private final boolean f177607p;

    /* JADX INFO: renamed from: q */
    private final NotNullLazyValue f177608q;

    /* JADX INFO: renamed from: r */
    private final NotNullLazyValue f177609r;

    /* JADX INFO: renamed from: s */
    private final NotNullLazyValue f177610s;

    /* JADX INFO: renamed from: t */
    private final NotNullLazyValue f177611t;

    /* JADX INFO: renamed from: u */
    private final MemoizedFunctionToNullable f177612u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaClassMemberScope(final LazyJavaResolverContext c3, ClassDescriptor ownerDescriptor, JavaClass jClass, boolean z2, LazyJavaClassMemberScope lazyJavaClassMemberScope) {
        super(c3, lazyJavaClassMemberScope);
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(ownerDescriptor, "ownerDescriptor");
        Intrinsics.m151744j(jClass, "jClass");
        this.f177605n = ownerDescriptor;
        this.f177606o = jClass;
        this.f177607p = z2;
        this.f177608q = c3.m153626e().mo157058e(new Function0<List<? extends ClassConstructorDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$constructors$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                Collection collectionMo153258g = this.f177616g.f177606o.mo153258g();
                ArrayList arrayList = new ArrayList(collectionMo153258g.size());
                Iterator it = collectionMo153258g.iterator();
                while (it.hasNext()) {
                    arrayList.add(this.f177616g.m153690H0((JavaConstructor) it.next()));
                }
                if (this.f177616g.f177606o.mo153246E()) {
                    ClassConstructorDescriptor classConstructorDescriptorM153712f0 = this.f177616g.m153712f0();
                    String strM154200c = MethodSignatureMappingKt.m154200c(classConstructorDescriptorM153712f0, false, false, 2, null);
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        do {
                            if (!it2.hasNext()) {
                                arrayList.add(classConstructorDescriptorM153712f0);
                                c3.m153622a().m153593h().mo153540a(this.f177616g.f177606o, classConstructorDescriptorM153712f0);
                                break;
                            }
                        } while (!Intrinsics.m151739e(MethodSignatureMappingKt.m154200c((ClassConstructorDescriptor) it2.next(), false, false, 2, null), strM154200c));
                    } else {
                        arrayList.add(classConstructorDescriptorM153712f0);
                        c3.m153622a().m153593h().mo153540a(this.f177616g.f177606o, classConstructorDescriptorM153712f0);
                        break;
                    }
                }
                LazyJavaResolverContext lazyJavaResolverContext = c3;
                lazyJavaResolverContext.m153622a().m153608w().mo156640a(lazyJavaResolverContext, this.f177616g.mo153731C(), arrayList);
                SignatureEnhancement signatureEnhancementM153603r = c3.m153622a().m153603r();
                LazyJavaResolverContext lazyJavaResolverContext2 = c3;
                LazyJavaClassMemberScope lazyJavaClassMemberScope2 = this.f177616g;
                boolean zIsEmpty = arrayList.isEmpty();
                List listR = arrayList;
                if (zIsEmpty) {
                    listR = CollectionsKt.m151046r(lazyJavaClassMemberScope2.m153711e0());
                }
                return CollectionsKt.m151137o1(signatureEnhancementM153603r.m154007g(lazyJavaResolverContext2, listR));
            }
        });
        this.f177609r = c3.m153626e().mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$nestedClassIndex$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Set invoke() {
                return CollectionsKt.m151147t1(this.f177623g.f177606o.mo153263t());
            }
        });
        this.f177610s = c3.m153626e().mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$generatedNestedClassNames$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Set invoke() {
                LazyJavaResolverContext lazyJavaResolverContext = c3;
                return CollectionsKt.m151147t1(lazyJavaResolverContext.m153622a().m153608w().mo156646g(lazyJavaResolverContext, this.mo153731C()));
            }
        });
        this.f177611t = c3.m153626e().mo157058e(new Function0<Map<Name, ? extends JavaField>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$enumEntryIndex$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Map invoke() {
                Collection fields = this.f177618g.f177606o.getFields();
                ArrayList arrayList = new ArrayList();
                for (Object obj : fields) {
                    if (((JavaField) obj).mo153286L()) {
                        arrayList.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(CollectionsKt.m151055y(arrayList, 10)), 16));
                for (Object obj2 : arrayList) {
                    linkedHashMap.put(((JavaField) obj2).getName(), obj2);
                }
                return linkedHashMap;
            }
        });
        this.f177612u = c3.m153626e().mo157056c(new Function1<Name, ClassDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$nestedClasses$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ClassDescriptor invoke(Name name) {
                Intrinsics.m151744j(name, "name");
                if (((Set) this.f177624g.f177609r.invoke()).contains(name)) {
                    JavaClassFinder javaClassFinderM153589d = c3.m153622a().m153589d();
                    ClassId classIdM156622k = DescriptorUtilsKt.m156622k(this.f177624g.mo153731C());
                    Intrinsics.m151741g(classIdM156622k);
                    ClassId classIdM155622d = classIdM156622k.m155622d(name);
                    Intrinsics.m151743i(classIdM155622d, "ownerDescriptor.classId!…createNestedClassId(name)");
                    JavaClass javaClassMo153166b = javaClassFinderM153589d.mo153166b(new JavaClassFinder.Request(classIdM155622d, null, this.f177624g.f177606o, 2, null));
                    if (javaClassMo153166b == null) {
                        return null;
                    }
                    LazyJavaResolverContext lazyJavaResolverContext = c3;
                    LazyJavaClassDescriptor lazyJavaClassDescriptor = new LazyJavaClassDescriptor(lazyJavaResolverContext, this.f177624g.mo153731C(), javaClassMo153166b, null, 8, null);
                    lazyJavaResolverContext.m153622a().m153590e().mo153392a(lazyJavaClassDescriptor);
                    return lazyJavaClassDescriptor;
                }
                if (!((Set) this.f177624g.f177610s.invoke()).contains(name)) {
                    JavaField javaField = (JavaField) ((Map) this.f177624g.f177611t.invoke()).get(name);
                    if (javaField == null) {
                        return null;
                    }
                    StorageManager storageManagerM153626e = c3.m153626e();
                    final LazyJavaClassMemberScope lazyJavaClassMemberScope2 = this.f177624g;
                    return EnumEntrySyntheticClassDescriptor.m152931H0(c3.m153626e(), this.f177624g.mo153731C(), name, storageManagerM153626e.mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$nestedClasses$1$enumMemberNames$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Set invoke() {
                            return SetsKt.m151249l(lazyJavaClassMemberScope2.mo152942a(), lazyJavaClassMemberScope2.mo152945d());
                        }
                    }), LazyJavaAnnotationsKt.m153617a(c3, javaField), c3.m153622a().m153605t().mo153188a(javaField));
                }
                LazyJavaResolverContext lazyJavaResolverContext2 = c3;
                LazyJavaClassMemberScope lazyJavaClassMemberScope3 = this.f177624g;
                List listC = CollectionsKt.m151031c();
                lazyJavaResolverContext2.m153622a().m153608w().mo156645f(lazyJavaResolverContext2, lazyJavaClassMemberScope3.mo153731C(), name, listC);
                List listA = CollectionsKt.m151029a(listC);
                int size = listA.size();
                if (size == 0) {
                    return null;
                }
                if (size == 1) {
                    return (ClassDescriptor) CollectionsKt.m151111Y0(listA);
                }
                throw new IllegalStateException(("Multiple classes with same name are generated: " + listA).toString());
            }
        });
    }

    public /* synthetic */ LazyJavaClassMemberScope(LazyJavaResolverContext lazyJavaResolverContext, ClassDescriptor classDescriptor, JavaClass javaClass, boolean z2, LazyJavaClassMemberScope lazyJavaClassMemberScope, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, classDescriptor, javaClass, z2, (i3 & 16) != 0 ? null : lazyJavaClassMemberScope);
    }

    /* JADX INFO: renamed from: A0 */
    private final Set m153684A0(Name name) {
        Collection collectionM153709c0 = m153709c0();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionM153709c0.iterator();
        while (it.hasNext()) {
            Collection collectionMo152944c = ((KotlinType) it.next()).mo153889q().mo152944c(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(collectionMo152944c, 10));
            Iterator it2 = collectionMo152944c.iterator();
            while (it2.hasNext()) {
                arrayList2.add((PropertyDescriptor) it2.next());
            }
            CollectionsKt.m151060E(arrayList, arrayList2);
        }
        return CollectionsKt.m151147t1(arrayList);
    }

    /* JADX INFO: renamed from: B0 */
    private final boolean m153685B0(SimpleFunctionDescriptor simpleFunctionDescriptor, FunctionDescriptor functionDescriptor) {
        String strM154200c = MethodSignatureMappingKt.m154200c(simpleFunctionDescriptor, false, false, 2, null);
        FunctionDescriptor functionDescriptorMo152665a = functionDescriptor.mo152665a();
        Intrinsics.m151743i(functionDescriptorMo152665a, "builtinWithErasedParameters.original");
        return Intrinsics.m151739e(strM154200c, MethodSignatureMappingKt.m154200c(functionDescriptorMo152665a, false, false, 2, null)) && !m153722p0(simpleFunctionDescriptor, functionDescriptor);
    }

    /* JADX INFO: renamed from: C0 */
    private final boolean m153686C0(final SimpleFunctionDescriptor simpleFunctionDescriptor) {
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.m151743i(name, "function.name");
        List listM153465a = PropertiesConventionUtilKt.m153465a(name);
        if (!(listM153465a instanceof Collection) || !listM153465a.isEmpty()) {
            Iterator it = listM153465a.iterator();
            while (it.hasNext()) {
                Set<PropertyDescriptor> setM153684A0 = m153684A0((Name) it.next());
                if (!(setM153684A0 instanceof Collection) || !setM153684A0.isEmpty()) {
                    for (PropertyDescriptor propertyDescriptor : setM153684A0) {
                        if (m153721o0(propertyDescriptor, new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$isVisibleAsFunctionInCurrentClass$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Collection invoke(Name accessorName) {
                                Intrinsics.m151744j(accessorName, "accessorName");
                                return Intrinsics.m151739e(simpleFunctionDescriptor.getName(), accessorName) ? CollectionsKt.m151033e(simpleFunctionDescriptor) : CollectionsKt.m151106T0(this.m153692J0(accessorName), this.m153693K0(accessorName));
                            }
                        })) {
                            if (!propertyDescriptor.mo152838B()) {
                                String strM155666b = simpleFunctionDescriptor.getName().m155666b();
                                Intrinsics.m151743i(strM155666b, "function.name.asString()");
                                if (!JvmAbi.m153441d(strM155666b)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return (m153723q0(simpleFunctionDescriptor) || m153694L0(simpleFunctionDescriptor) || m153725s0(simpleFunctionDescriptor)) ? false : true;
    }

    /* JADX INFO: renamed from: D0 */
    private final SimpleFunctionDescriptor m153687D0(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1 function1, Collection collection) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM153714h0;
        FunctionDescriptor functionDescriptorM153361k = BuiltinMethodsWithSpecialGenericSignature.m153361k(simpleFunctionDescriptor);
        if (functionDescriptorM153361k == null || (simpleFunctionDescriptorM153714h0 = m153714h0(functionDescriptorM153361k, function1)) == null) {
            return null;
        }
        if (!m153686C0(simpleFunctionDescriptorM153714h0)) {
            simpleFunctionDescriptorM153714h0 = null;
        }
        if (simpleFunctionDescriptorM153714h0 != null) {
            return m153713g0(simpleFunctionDescriptorM153714h0, functionDescriptorM153361k, collection);
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    private final SimpleFunctionDescriptor m153688E0(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1 function1, Name name, Collection collection) {
        SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) SpecialBuiltinMembers.m153478d(simpleFunctionDescriptor);
        if (simpleFunctionDescriptor2 == null) {
            return null;
        }
        String strM153476b = SpecialBuiltinMembers.m153476b(simpleFunctionDescriptor2);
        Intrinsics.m151741g(strM153476b);
        Name nameM155663g = Name.m155663g(strM153476b);
        Intrinsics.m151743i(nameM155663g, "identifier(nameInJava)");
        Iterator it = ((Collection) function1.invoke(nameM155663g)).iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptorM153719m0 = m153719m0((SimpleFunctionDescriptor) it.next(), name);
            if (m153724r0(simpleFunctionDescriptor2, simpleFunctionDescriptorM153719m0)) {
                return m153713g0(simpleFunctionDescriptorM153719m0, simpleFunctionDescriptor2, collection);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    private final SimpleFunctionDescriptor m153689F0(SimpleFunctionDescriptor simpleFunctionDescriptor, Function1 function1) {
        if (!simpleFunctionDescriptor.isSuspend()) {
            return null;
        }
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.m151743i(name, "descriptor.name");
        Iterator it = ((Iterable) function1.invoke(name)).iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptorM153720n0 = m153720n0((SimpleFunctionDescriptor) it.next());
            if (simpleFunctionDescriptorM153720n0 == null || !m153722p0(simpleFunctionDescriptorM153720n0, simpleFunctionDescriptor)) {
                simpleFunctionDescriptorM153720n0 = null;
            }
            if (simpleFunctionDescriptorM153720n0 != null) {
                return simpleFunctionDescriptorM153720n0;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public final JavaClassConstructorDescriptor m153690H0(JavaConstructor javaConstructor) {
        ClassDescriptor classDescriptorMo153731C = mo153731C();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM153560p1 = JavaClassConstructorDescriptor.m153560p1(classDescriptorMo153731C, LazyJavaAnnotationsKt.m153617a(m153798w(), javaConstructor), false, m153798w().m153622a().m153605t().mo153188a(javaConstructor));
        Intrinsics.m151743i(javaClassConstructorDescriptorM153560p1, "createJavaConstructor(\n …ce(constructor)\n        )");
        LazyJavaResolverContext lazyJavaResolverContextM153579e = ContextKt.m153579e(m153798w(), javaClassConstructorDescriptorM153560p1, javaConstructor, classDescriptorMo153731C.mo152533s().size());
        LazyJavaScope.ResolvedValueParameters resolvedValueParametersM153794K = m153794K(lazyJavaResolverContextM153579e, javaClassConstructorDescriptorM153560p1, javaConstructor.mo153282h());
        List listMo152533s = classDescriptorMo153731C.mo152533s();
        Intrinsics.m151743i(listMo152533s, "classDescriptor.declaredTypeParameters");
        List list = listMo152533s;
        List typeParameters = javaConstructor.getTypeParameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptorMo153633a = lazyJavaResolverContextM153579e.m153627f().mo153633a((JavaTypeParameter) it.next());
            Intrinsics.m151741g(typeParameterDescriptorMo153633a);
            arrayList.add(typeParameterDescriptorMo153633a);
        }
        javaClassConstructorDescriptorM153560p1.m152920n1(resolvedValueParametersM153794K.m153806a(), UtilsKt.m153514d(javaConstructor.getVisibility()), CollectionsKt.m151106T0(list, arrayList));
        javaClassConstructorDescriptorM153560p1.mo152970U0(false);
        javaClassConstructorDescriptorM153560p1.mo152971V0(resolvedValueParametersM153794K.m153807b());
        javaClassConstructorDescriptorM153560p1.m152975c1(classDescriptorMo153731C.mo152678r());
        lazyJavaResolverContextM153579e.m153622a().m153593h().mo153540a(javaConstructor, javaClassConstructorDescriptorM153560p1);
        return javaClassConstructorDescriptorM153560p1;
    }

    /* JADX INFO: renamed from: I0 */
    private final JavaMethodDescriptor m153691I0(JavaRecordComponent javaRecordComponent) {
        JavaMethodDescriptor javaMethodDescriptorM153565l1 = JavaMethodDescriptor.m153565l1(mo153731C(), LazyJavaAnnotationsKt.m153617a(m153798w(), javaRecordComponent), javaRecordComponent.getName(), m153798w().m153622a().m153605t().mo153188a(javaRecordComponent), true);
        Intrinsics.m151743i(javaMethodDescriptorM153565l1, "createJavaMethod(\n      …omponent), true\n        )");
        javaMethodDescriptorM153565l1.mo153119k1(null, mo153745z(), CollectionsKt.m151042n(), CollectionsKt.m151042n(), CollectionsKt.m151042n(), m153798w().m153628g().m153865o(javaRecordComponent.getType(), JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, false, false, null, 6, null)), Modality.f176765b.m152769a(false, false, true), DescriptorVisibilities.f176746e, null);
        javaMethodDescriptorM153565l1.m153568o1(false, false);
        m153798w().m153622a().m153593h().mo153541b(javaRecordComponent, javaMethodDescriptorM153565l1);
        return javaMethodDescriptorM153565l1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public final Collection m153692J0(Name name) {
        Collection collectionMo153643e = ((DeclaredMemberIndex) m153799y().invoke()).mo153643e(name);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collectionMo153643e, 10));
        Iterator it = collectionMo153643e.iterator();
        while (it.hasNext()) {
            arrayList.add(m153793I((JavaMethod) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public final Collection m153693K0(Name name) {
        Set setM153730y0 = m153730y0(name);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM153730y0) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) obj;
            if (!SpecialBuiltinMembers.m153475a(simpleFunctionDescriptor) && BuiltinMethodsWithSpecialGenericSignature.m153361k(simpleFunctionDescriptor) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: L0 */
    private final boolean m153694L0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        BuiltinMethodsWithSpecialGenericSignature builtinMethodsWithSpecialGenericSignature = BuiltinMethodsWithSpecialGenericSignature.f177303n;
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.m151743i(name, "name");
        if (!builtinMethodsWithSpecialGenericSignature.m153363l(name)) {
            return false;
        }
        Name name2 = simpleFunctionDescriptor.getName();
        Intrinsics.m151743i(name2, "name");
        Set setM153730y0 = m153730y0(name2);
        ArrayList arrayList = new ArrayList();
        Iterator it = setM153730y0.iterator();
        while (it.hasNext()) {
            FunctionDescriptor functionDescriptorM153361k = BuiltinMethodsWithSpecialGenericSignature.m153361k((SimpleFunctionDescriptor) it.next());
            if (functionDescriptorM153361k != null) {
                arrayList.add(functionDescriptorM153361k);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (m153685B0(simpleFunctionDescriptor, (FunctionDescriptor) it2.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: V */
    private final void m153704V(List list, ConstructorDescriptor constructorDescriptor, int i3, JavaMethod javaMethod, KotlinType kotlinType, KotlinType kotlinType2) {
        Annotations annotationsM152862b = Annotations.f176841A8.m152862b();
        Name name = javaMethod.getName();
        KotlinType kotlinTypeM157399n = TypeUtils.m157399n(kotlinType);
        Intrinsics.m151743i(kotlinTypeM157399n, "makeNotNullable(returnType)");
        list.add(new ValueParameterDescriptorImpl(constructorDescriptor, null, i3, annotationsM152862b, name, kotlinTypeM157399n, javaMethod.mo153292O(), false, false, kotlinType2 != null ? TypeUtils.m157399n(kotlinType2) : null, m153798w().m153622a().m153605t().mo153188a(javaMethod)));
    }

    /* JADX INFO: renamed from: W */
    private final void m153705W(Collection collection, Name name, Collection collection2, boolean z2) {
        Collection collectionM153518d = DescriptorResolverUtils.m153518d(name, collection2, collection, mo153731C(), m153798w().m153622a().m153588c(), m153798w().m153622a().m153596k().mo157521b());
        Intrinsics.m151743i(collectionM153518d, "resolveOverridesForNonSt….overridingUtil\n        )");
        if (!z2) {
            collection.addAll(collectionM153518d);
            return;
        }
        Collection<SimpleFunctionDescriptor> collection3 = collectionM153518d;
        List listT0 = CollectionsKt.m151106T0(collection, collection3);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(collection3, 10));
        for (SimpleFunctionDescriptor resolvedOverride : collection3) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) SpecialBuiltinMembers.m153479e(resolvedOverride);
            if (simpleFunctionDescriptor == null) {
                Intrinsics.m151743i(resolvedOverride, "resolvedOverride");
            } else {
                Intrinsics.m151743i(resolvedOverride, "resolvedOverride");
                resolvedOverride = m153713g0(resolvedOverride, simpleFunctionDescriptor, listT0);
            }
            arrayList.add(resolvedOverride);
        }
        collection.addAll(arrayList);
    }

    /* JADX INFO: renamed from: X */
    private final void m153706X(Name name, Collection collection, Collection collection2, Collection collection3, Function1 function1) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) it.next();
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(collection3, m153688E0(simpleFunctionDescriptor, function1, name, collection));
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(collection3, m153687D0(simpleFunctionDescriptor, function1, collection));
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(collection3, m153689F0(simpleFunctionDescriptor, function1));
        }
    }

    /* JADX INFO: renamed from: Y */
    private final void m153707Y(Set set, Collection collection, Set set2, Function1 function1) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            PropertyDescriptor propertyDescriptor = (PropertyDescriptor) it.next();
            JavaPropertyDescriptor javaPropertyDescriptorM153715i0 = m153715i0(propertyDescriptor, function1);
            if (javaPropertyDescriptorM153715i0 != null) {
                collection.add(javaPropertyDescriptorM153715i0);
                if (set2 != null) {
                    set2.add(propertyDescriptor);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    private final void m153708Z(Name name, Collection collection) {
        JavaMethod javaMethod = (JavaMethod) CollectionsKt.m151112Z0(((DeclaredMemberIndex) m153799y().invoke()).mo153643e(name));
        if (javaMethod == null) {
            return;
        }
        collection.add(m153717k0(this, javaMethod, null, Modality.FINAL, 2, null));
    }

    /* JADX INFO: renamed from: c0 */
    private final Collection m153709c0() {
        if (!this.f177607p) {
            return m153798w().m153622a().m153596k().mo157522c().mo157502g(mo153731C());
        }
        Collection collectionMo152897i = mo153731C().mo152527m().mo152897i();
        Intrinsics.m151743i(collectionMo152897i, "ownerDescriptor.typeConstructor.supertypes");
        return collectionMo152897i;
    }

    /* JADX INFO: renamed from: d0 */
    private final List m153710d0(ClassConstructorDescriptorImpl classConstructorDescriptorImpl) {
        Pair pair;
        Collection collectionMo153264u = this.f177606o.mo153264u();
        ArrayList arrayList = new ArrayList(collectionMo153264u.size());
        JavaTypeAttributes javaTypeAttributesM153848b = JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, true, false, null, 6, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : collectionMo153264u) {
            if (Intrinsics.m151739e(((JavaMethod) obj).getName(), JvmAnnotationNames.f177364c)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Pair pair2 = new Pair(arrayList2, arrayList3);
        List list = (List) pair2.getFirst();
        List<JavaMethod> list2 = (List) pair2.getSecond();
        list.size();
        JavaMethod javaMethod = (JavaMethod) CollectionsKt.m151152w0(list);
        if (javaMethod != null) {
            JavaType returnType = javaMethod.getReturnType();
            if (returnType instanceof JavaArrayType) {
                JavaArrayType javaArrayType = (JavaArrayType) returnType;
                pair = new Pair(m153798w().m153628g().m153864k(javaArrayType, javaTypeAttributesM153848b, true), m153798w().m153628g().m153865o(javaArrayType.mo153240n(), javaTypeAttributesM153848b));
            } else {
                pair = new Pair(m153798w().m153628g().m153865o(returnType, javaTypeAttributesM153848b), null);
            }
            m153704V(arrayList, classConstructorDescriptorImpl, 0, javaMethod, (KotlinType) pair.getFirst(), (KotlinType) pair.getSecond());
        }
        int i3 = 0;
        int i4 = javaMethod == null ? 0 : 1;
        for (JavaMethod javaMethod2 : list2) {
            m153704V(arrayList, classConstructorDescriptorImpl, i3 + i4, javaMethod2, m153798w().m153628g().m153865o(javaMethod2.getReturnType(), javaTypeAttributesM153848b), null);
            i3++;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final ClassConstructorDescriptor m153711e0() {
        boolean zMo153262o = this.f177606o.mo153262o();
        if ((this.f177606o.mo153250M() || !this.f177606o.mo153247F()) && !zMo153262o) {
            return null;
        }
        ClassDescriptor classDescriptorMo153731C = mo153731C();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM153560p1 = JavaClassConstructorDescriptor.m153560p1(classDescriptorMo153731C, Annotations.f176841A8.m152862b(), true, m153798w().m153622a().m153605t().mo153188a(this.f177606o));
        Intrinsics.m151743i(javaClassConstructorDescriptorM153560p1, "createJavaConstructor(\n ….source(jClass)\n        )");
        List listM153710d0 = zMo153262o ? m153710d0(javaClassConstructorDescriptorM153560p1) : Collections.emptyList();
        javaClassConstructorDescriptorM153560p1.mo152971V0(false);
        javaClassConstructorDescriptorM153560p1.m152919m1(listM153710d0, m153729w0(classDescriptorMo153731C));
        javaClassConstructorDescriptorM153560p1.mo152970U0(true);
        javaClassConstructorDescriptorM153560p1.m152975c1(classDescriptorMo153731C.mo152678r());
        m153798w().m153622a().m153593h().mo153540a(this.f177606o, javaClassConstructorDescriptorM153560p1);
        return javaClassConstructorDescriptorM153560p1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final ClassConstructorDescriptor m153712f0() {
        ClassDescriptor classDescriptorMo153731C = mo153731C();
        JavaClassConstructorDescriptor javaClassConstructorDescriptorM153560p1 = JavaClassConstructorDescriptor.m153560p1(classDescriptorMo153731C, Annotations.f176841A8.m152862b(), true, m153798w().m153622a().m153605t().mo153188a(this.f177606o));
        Intrinsics.m151743i(javaClassConstructorDescriptorM153560p1, "createJavaConstructor(\n ….source(jClass)\n        )");
        List listM153718l0 = m153718l0(javaClassConstructorDescriptorM153560p1);
        javaClassConstructorDescriptorM153560p1.mo152971V0(false);
        javaClassConstructorDescriptorM153560p1.m152919m1(listM153718l0, m153729w0(classDescriptorMo153731C));
        javaClassConstructorDescriptorM153560p1.mo152970U0(false);
        javaClassConstructorDescriptorM153560p1.m152975c1(classDescriptorMo153731C.mo152678r());
        return javaClassConstructorDescriptorM153560p1;
    }

    /* JADX INFO: renamed from: g0 */
    private final SimpleFunctionDescriptor m153713g0(SimpleFunctionDescriptor simpleFunctionDescriptor, CallableDescriptor callableDescriptor, Collection collection) {
        Collection<SimpleFunctionDescriptor> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return simpleFunctionDescriptor;
        }
        for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : collection2) {
            if (!Intrinsics.m151739e(simpleFunctionDescriptor, simpleFunctionDescriptor2) && simpleFunctionDescriptor2.mo152742x0() == null && m153722p0(simpleFunctionDescriptor2, callableDescriptor)) {
                FunctionDescriptor functionDescriptorBuild = simpleFunctionDescriptor.mo152741l().mo152747e().build();
                Intrinsics.m151741g(functionDescriptorBuild);
                return (SimpleFunctionDescriptor) functionDescriptorBuild;
            }
        }
        return simpleFunctionDescriptor;
    }

    /* JADX INFO: renamed from: h0 */
    private final SimpleFunctionDescriptor m153714h0(FunctionDescriptor functionDescriptor, Function1 function1) {
        Object next;
        Name name = functionDescriptor.getName();
        Intrinsics.m151743i(name, "overridden.name");
        Iterator it = ((Iterable) function1.invoke(name)).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!m153685B0((SimpleFunctionDescriptor) next, functionDescriptor));
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) next;
        if (simpleFunctionDescriptor == null) {
            return null;
        }
        FunctionDescriptor.CopyBuilder copyBuilderMo152741l = simpleFunctionDescriptor.mo152741l();
        List listMo152669h = functionDescriptor.mo152669h();
        Intrinsics.m151743i(listMo152669h, "overridden.valueParameters");
        List list = listMo152669h;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it2.next()).getType());
        }
        List listMo152669h2 = simpleFunctionDescriptor.mo152669h();
        Intrinsics.m151743i(listMo152669h2, "override.valueParameters");
        copyBuilderMo152741l.mo152756n(UtilKt.m153573a(arrayList, listMo152669h2, functionDescriptor));
        copyBuilderMo152741l.mo152762t();
        copyBuilderMo152741l.mo152749g();
        copyBuilderMo152741l.mo152746d(JavaMethodDescriptor.f177490J, Boolean.TRUE);
        return (SimpleFunctionDescriptor) copyBuilderMo152741l.build();
    }

    /* JADX INFO: renamed from: i0 */
    private final JavaPropertyDescriptor m153715i0(PropertyDescriptor propertyDescriptor, Function1 function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM153728v0;
        PropertySetterDescriptorImpl propertySetterDescriptorImplM156334m = null;
        if (!m153721o0(propertyDescriptor, function1)) {
            return null;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM153727u0 = m153727u0(propertyDescriptor, function1);
        Intrinsics.m151741g(simpleFunctionDescriptorM153727u0);
        if (propertyDescriptor.mo152838B()) {
            simpleFunctionDescriptorM153728v0 = m153728v0(propertyDescriptor, function1);
            Intrinsics.m151741g(simpleFunctionDescriptorM153728v0);
        } else {
            simpleFunctionDescriptorM153728v0 = null;
        }
        if (simpleFunctionDescriptorM153728v0 != null) {
            simpleFunctionDescriptorM153728v0.mo152525i();
            simpleFunctionDescriptorM153727u0.mo152525i();
        }
        JavaForKotlinOverridePropertyDescriptor javaForKotlinOverridePropertyDescriptor = new JavaForKotlinOverridePropertyDescriptor(mo153731C(), simpleFunctionDescriptorM153727u0, simpleFunctionDescriptorM153728v0, propertyDescriptor);
        KotlinType returnType = simpleFunctionDescriptorM153727u0.getReturnType();
        Intrinsics.m151741g(returnType);
        javaForKotlinOverridePropertyDescriptor.m153081Y0(returnType, CollectionsKt.m151042n(), mo153745z(), null, CollectionsKt.m151042n());
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplM156332k = DescriptorFactory.m156332k(javaForKotlinOverridePropertyDescriptor, simpleFunctionDescriptorM153727u0.getAnnotations(), false, false, false, simpleFunctionDescriptorM153727u0.mo152521f());
        propertyGetterDescriptorImplM156332k.m153060J0(simpleFunctionDescriptorM153727u0);
        propertyGetterDescriptorImplM156332k.m153108M0(javaForKotlinOverridePropertyDescriptor.getType());
        Intrinsics.m151743i(propertyGetterDescriptorImplM156332k, "createGetter(\n          …escriptor.type)\n        }");
        if (simpleFunctionDescriptorM153728v0 != null) {
            List listMo152669h = simpleFunctionDescriptorM153728v0.mo152669h();
            Intrinsics.m151743i(listMo152669h, "setterMethod.valueParameters");
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) CollectionsKt.m151152w0(listMo152669h);
            if (valueParameterDescriptor == null) {
                throw new AssertionError("No parameter found for " + simpleFunctionDescriptorM153728v0);
            }
            propertySetterDescriptorImplM156334m = DescriptorFactory.m156334m(javaForKotlinOverridePropertyDescriptor, simpleFunctionDescriptorM153728v0.getAnnotations(), valueParameterDescriptor.getAnnotations(), false, false, false, simpleFunctionDescriptorM153728v0.getVisibility(), simpleFunctionDescriptorM153728v0.mo152521f());
            propertySetterDescriptorImplM156334m.m153060J0(simpleFunctionDescriptorM153728v0);
        }
        javaForKotlinOverridePropertyDescriptor.m153075R0(propertyGetterDescriptorImplM156332k, propertySetterDescriptorImplM156334m);
        return javaForKotlinOverridePropertyDescriptor;
    }

    /* JADX INFO: renamed from: j0 */
    private final JavaPropertyDescriptor m153716j0(JavaMethod javaMethod, KotlinType kotlinType, Modality modality) {
        JavaPropertyDescriptor javaPropertyDescriptorM153572c1 = JavaPropertyDescriptor.m153572c1(mo153731C(), LazyJavaAnnotationsKt.m153617a(m153798w(), javaMethod), modality, UtilsKt.m153514d(javaMethod.getVisibility()), false, javaMethod.getName(), m153798w().m153622a().m153605t().mo153188a(javaMethod), false);
        Intrinsics.m151743i(javaPropertyDescriptorM153572c1, "create(\n            owne…inal = */ false\n        )");
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplM156325d = DescriptorFactory.m156325d(javaPropertyDescriptorM153572c1, Annotations.f176841A8.m152862b());
        Intrinsics.m151743i(propertyGetterDescriptorImplM156325d, "createDefaultGetter(prop…iptor, Annotations.EMPTY)");
        javaPropertyDescriptorM153572c1.m153075R0(propertyGetterDescriptorImplM156325d, null);
        KotlinType kotlinTypeM153796q = kotlinType == null ? m153796q(javaMethod, ContextKt.m153580f(m153798w(), javaPropertyDescriptorM153572c1, javaMethod, 0, 4, null)) : kotlinType;
        javaPropertyDescriptorM153572c1.m153081Y0(kotlinTypeM153796q, CollectionsKt.m151042n(), mo153745z(), null, CollectionsKt.m151042n());
        propertyGetterDescriptorImplM156325d.m153108M0(kotlinTypeM153796q);
        return javaPropertyDescriptorM153572c1;
    }

    /* JADX INFO: renamed from: k0 */
    static /* synthetic */ JavaPropertyDescriptor m153717k0(LazyJavaClassMemberScope lazyJavaClassMemberScope, JavaMethod javaMethod, KotlinType kotlinType, Modality modality, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            kotlinType = null;
        }
        return lazyJavaClassMemberScope.m153716j0(javaMethod, kotlinType, modality);
    }

    /* JADX INFO: renamed from: l0 */
    private final List m153718l0(ClassConstructorDescriptorImpl classConstructorDescriptorImpl) {
        Collection<JavaRecordComponent> collectionMo153245D = this.f177606o.mo153245D();
        ArrayList arrayList = new ArrayList(collectionMo153245D.size());
        JavaTypeAttributes javaTypeAttributesM153848b = JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, false, false, null, 6, null);
        int i3 = 0;
        for (JavaRecordComponent javaRecordComponent : collectionMo153245D) {
            int i4 = i3 + 1;
            KotlinType kotlinTypeM153865o = m153798w().m153628g().m153865o(javaRecordComponent.getType(), javaTypeAttributesM153848b);
            arrayList.add(new ValueParameterDescriptorImpl(classConstructorDescriptorImpl, null, i3, Annotations.f176841A8.m152862b(), javaRecordComponent.getName(), kotlinTypeM153865o, false, false, false, javaRecordComponent.mo153301b() ? m153798w().m153622a().m153598m().mo152775o().m152445k(kotlinTypeM153865o) : null, m153798w().m153622a().m153605t().mo153188a(javaRecordComponent)));
            i3 = i4;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m0 */
    private final SimpleFunctionDescriptor m153719m0(SimpleFunctionDescriptor simpleFunctionDescriptor, Name name) {
        FunctionDescriptor.CopyBuilder copyBuilderMo152741l = simpleFunctionDescriptor.mo152741l();
        copyBuilderMo152741l.mo152748f(name);
        copyBuilderMo152741l.mo152762t();
        copyBuilderMo152741l.mo152749g();
        FunctionDescriptor functionDescriptorBuild = copyBuilderMo152741l.build();
        Intrinsics.m151741g(functionDescriptorBuild);
        return (SimpleFunctionDescriptor) functionDescriptorBuild;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX INFO: renamed from: n0 */
    private final SimpleFunctionDescriptor m153720n0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        FqName fqNameM155652l;
        FqNameUnsafe fqNameUnsafeM156624m;
        List valueParameters = simpleFunctionDescriptor.mo152669h();
        Intrinsics.m151743i(valueParameters, "valueParameters");
        ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) CollectionsKt.m151095I0(valueParameters);
        if (valueParameterDescriptor != null) {
            ClassifierDescriptor classifierDescriptorMo152538d = valueParameterDescriptor.getType().mo156539J0().mo152538d();
            if (classifierDescriptorMo152538d == null || (fqNameUnsafeM156624m = DescriptorUtilsKt.m156624m(classifierDescriptorMo152538d)) == null) {
                fqNameM155652l = null;
            } else {
                if (!fqNameUnsafeM156624m.m155646f()) {
                    fqNameUnsafeM156624m = null;
                }
                if (fqNameUnsafeM156624m != null) {
                    fqNameM155652l = fqNameUnsafeM156624m.m155652l();
                } else {
                    fqNameM155652l = null;
                }
            }
            if (!Intrinsics.m151739e(fqNameM155652l, StandardNames.f176488q)) {
                valueParameterDescriptor = null;
            }
            if (valueParameterDescriptor != null) {
                FunctionDescriptor.CopyBuilder copyBuilderMo152741l = simpleFunctionDescriptor.mo152741l();
                List valueParameters2 = simpleFunctionDescriptor.mo152669h();
                Intrinsics.m151743i(valueParameters2, "valueParameters");
                SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) copyBuilderMo152741l.mo152756n(CollectionsKt.m151134n0(valueParameters2, 1)).mo152750h(((TypeProjection) valueParameterDescriptor.getType().mo156537H0().get(0)).getType()).build();
                SimpleFunctionDescriptorImpl simpleFunctionDescriptorImpl = (SimpleFunctionDescriptorImpl) simpleFunctionDescriptor2;
                if (simpleFunctionDescriptorImpl != null) {
                    simpleFunctionDescriptorImpl.m152976d1(true);
                }
                return simpleFunctionDescriptor2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    private final boolean m153721o0(PropertyDescriptor propertyDescriptor, Function1 function1) {
        if (JavaDescriptorUtilKt.m153647a(propertyDescriptor)) {
            return false;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM153727u0 = m153727u0(propertyDescriptor, function1);
        SimpleFunctionDescriptor simpleFunctionDescriptorM153728v0 = m153728v0(propertyDescriptor, function1);
        if (simpleFunctionDescriptorM153727u0 == null) {
            return false;
        }
        if (propertyDescriptor.mo152838B()) {
            return simpleFunctionDescriptorM153728v0 != null && simpleFunctionDescriptorM153728v0.mo152525i() == simpleFunctionDescriptorM153727u0.mo152525i();
        }
        return true;
    }

    /* JADX INFO: renamed from: p0 */
    private final boolean m153722p0(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        OverridingUtil.OverrideCompatibilityInfo.Result resultM156443c = OverridingUtil.f179198f.m156430F(callableDescriptor2, callableDescriptor, true).m156443c();
        Intrinsics.m151743i(resultM156443c, "DEFAULT.isOverridableByW…iptor, this, true).result");
        return resultM156443c == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && !JavaIncompatibilityRulesOverridabilityCondition.f177330a.m153411a(callableDescriptor2, callableDescriptor);
    }

    /* JADX INFO: renamed from: q0 */
    private final boolean m153723q0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        SpecialGenericSignatures.Companion companion = SpecialGenericSignatures.f177418a;
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.m151743i(name, "name");
        Name nameM153496b = companion.m153496b(name);
        if (nameM153496b == null) {
            return false;
        }
        Set setM153730y0 = m153730y0(nameM153496b);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM153730y0) {
            if (SpecialBuiltinMembers.m153475a((SimpleFunctionDescriptor) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        SimpleFunctionDescriptor simpleFunctionDescriptorM153719m0 = m153719m0(simpleFunctionDescriptor, nameM153496b);
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (m153724r0((SimpleFunctionDescriptor) it.next(), simpleFunctionDescriptorM153719m0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r0 */
    private final boolean m153724r0(SimpleFunctionDescriptor simpleFunctionDescriptor, FunctionDescriptor functionDescriptor) {
        if (BuiltinMethodsWithDifferentJvmName.f177301n.m153357k(simpleFunctionDescriptor)) {
            functionDescriptor = functionDescriptor.mo152665a();
        }
        Intrinsics.m151743i(functionDescriptor, "if (superDescriptor.isRe…iginal else subDescriptor");
        return m153722p0(functionDescriptor, simpleFunctionDescriptor);
    }

    /* JADX INFO: renamed from: s0 */
    private final boolean m153725s0(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        SimpleFunctionDescriptor simpleFunctionDescriptorM153720n0 = m153720n0(simpleFunctionDescriptor);
        if (simpleFunctionDescriptorM153720n0 == null) {
            return false;
        }
        Name name = simpleFunctionDescriptor.getName();
        Intrinsics.m151743i(name, "name");
        Set<SimpleFunctionDescriptor> setM153730y0 = m153730y0(name);
        if ((setM153730y0 instanceof Collection) && setM153730y0.isEmpty()) {
            return false;
        }
        for (SimpleFunctionDescriptor simpleFunctionDescriptor2 : setM153730y0) {
            if (simpleFunctionDescriptor2.isSuspend() && m153722p0(simpleFunctionDescriptorM153720n0, simpleFunctionDescriptor2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t0 */
    private final SimpleFunctionDescriptor m153726t0(PropertyDescriptor propertyDescriptor, String str, Function1 function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        Name nameM155663g = Name.m155663g(str);
        Intrinsics.m151743i(nameM155663g, "identifier(getterName)");
        Iterator it = ((Iterable) function1.invoke(nameM155663g)).iterator();
        do {
            simpleFunctionDescriptor = null;
            if (!it.hasNext()) {
                break;
            }
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) it.next();
            if (simpleFunctionDescriptor2.mo152669h().size() == 0) {
                KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f179909a;
                KotlinType returnType = simpleFunctionDescriptor2.getReturnType();
                if (returnType == null ? false : kotlinTypeChecker.mo157493d(returnType, propertyDescriptor.getType())) {
                    simpleFunctionDescriptor = simpleFunctionDescriptor2;
                }
            }
        } while (simpleFunctionDescriptor == null);
        return simpleFunctionDescriptor;
    }

    /* JADX INFO: renamed from: u0 */
    private final SimpleFunctionDescriptor m153727u0(PropertyDescriptor propertyDescriptor, Function1 function1) {
        PropertyGetterDescriptor getter = propertyDescriptor.getGetter();
        PropertyGetterDescriptor propertyGetterDescriptor = getter != null ? (PropertyGetterDescriptor) SpecialBuiltinMembers.m153478d(getter) : null;
        String strM153375a = propertyGetterDescriptor != null ? ClassicBuiltinSpecialProperties.f177311a.m153375a(propertyGetterDescriptor) : null;
        if (strM153375a != null && !SpecialBuiltinMembers.m153480f(mo153731C(), propertyGetterDescriptor)) {
            return m153726t0(propertyDescriptor, strM153375a, function1);
        }
        String strM155666b = propertyDescriptor.getName().m155666b();
        Intrinsics.m151743i(strM155666b, "name.asString()");
        return m153726t0(propertyDescriptor, JvmAbi.m153439b(strM155666b), function1);
    }

    /* JADX INFO: renamed from: v0 */
    private final SimpleFunctionDescriptor m153728v0(PropertyDescriptor propertyDescriptor, Function1 function1) {
        SimpleFunctionDescriptor simpleFunctionDescriptor;
        KotlinType returnType;
        String strM155666b = propertyDescriptor.getName().m155666b();
        Intrinsics.m151743i(strM155666b, "name.asString()");
        Name nameM155663g = Name.m155663g(JvmAbi.m153442e(strM155666b));
        Intrinsics.m151743i(nameM155663g, "identifier(JvmAbi.setterName(name.asString()))");
        Iterator it = ((Iterable) function1.invoke(nameM155663g)).iterator();
        do {
            simpleFunctionDescriptor = null;
            if (!it.hasNext()) {
                break;
            }
            SimpleFunctionDescriptor simpleFunctionDescriptor2 = (SimpleFunctionDescriptor) it.next();
            if (simpleFunctionDescriptor2.mo152669h().size() == 1 && (returnType = simpleFunctionDescriptor2.getReturnType()) != null && KotlinBuiltIns.m152379C0(returnType)) {
                KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f179909a;
                List listMo152669h = simpleFunctionDescriptor2.mo152669h();
                Intrinsics.m151743i(listMo152669h, "descriptor.valueParameters");
                if (kotlinTypeChecker.mo157492a(((ValueParameterDescriptor) CollectionsKt.m151111Y0(listMo152669h)).getType(), propertyDescriptor.getType())) {
                    simpleFunctionDescriptor = simpleFunctionDescriptor2;
                }
            }
        } while (simpleFunctionDescriptor == null);
        return simpleFunctionDescriptor;
    }

    /* JADX INFO: renamed from: w0 */
    private final DescriptorVisibility m153729w0(ClassDescriptor classDescriptor) {
        DescriptorVisibility visibility = classDescriptor.getVisibility();
        Intrinsics.m151743i(visibility, "classDescriptor.visibility");
        if (!Intrinsics.m151739e(visibility, JavaDescriptorVisibilities.f177327b)) {
            return visibility;
        }
        DescriptorVisibility PROTECTED_AND_PACKAGE = JavaDescriptorVisibilities.f177328c;
        Intrinsics.m151743i(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
        return PROTECTED_AND_PACKAGE;
    }

    /* JADX INFO: renamed from: y0 */
    private final Set m153730y0(Name name) {
        Collection collectionM153709c0 = m153709c0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionM153709c0.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(linkedHashSet, ((KotlinType) it.next()).mo153889q().mo152943b(name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: G */
    protected boolean mo153732G(JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics.m151744j(javaMethodDescriptor, "<this>");
        if (this.f177606o.mo153262o()) {
            return false;
        }
        return m153686C0(javaMethodDescriptor);
    }

    /* JADX INFO: renamed from: G0 */
    public void m153733G0(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        kotlin.reflect.jvm.internal.impl.incremental.UtilsKt.m153310a(m153798w().m153622a().m153597l(), location, mo153731C(), name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: H */
    protected LazyJavaScope.MethodSignatureData mo153734H(JavaMethod method, List methodTypeParameters, KotlinType returnType, List valueParameters) {
        Intrinsics.m151744j(method, "method");
        Intrinsics.m151744j(methodTypeParameters, "methodTypeParameters");
        Intrinsics.m151744j(returnType, "returnType");
        Intrinsics.m151744j(valueParameters, "valueParameters");
        SignaturePropagator.PropagatedSignature propagatedSignatureMo153548a = m153798w().m153622a().m153604s().mo153548a(method, mo153731C(), returnType, null, valueParameters, methodTypeParameters);
        Intrinsics.m151743i(propagatedSignatureMo153548a, "c.components.signaturePr…dTypeParameters\n        )");
        KotlinType kotlinTypeM153554d = propagatedSignatureMo153548a.m153554d();
        Intrinsics.m151743i(kotlinTypeM153554d, "propagated.returnType");
        KotlinType kotlinTypeM153553c = propagatedSignatureMo153548a.m153553c();
        List listM153556f = propagatedSignatureMo153548a.m153556f();
        Intrinsics.m151743i(listM153556f, "propagated.valueParameters");
        List listM153555e = propagatedSignatureMo153548a.m153555e();
        Intrinsics.m151743i(listM153555e, "propagated.typeParameters");
        boolean zM153557g = propagatedSignatureMo153548a.m153557g();
        List listM153552b = propagatedSignatureMo153548a.m153552b();
        Intrinsics.m151743i(listM153552b, "propagated.errors");
        return new LazyJavaScope.MethodSignatureData(kotlinTypeM153554d, kotlinTypeM153553c, listM153556f, listM153555e, zM153557g, listM153552b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet mo153738n(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Collection collectionMo152897i = mo153731C().mo152527m().mo152897i();
        Intrinsics.m151743i(collectionMo152897i, "ownerDescriptor.typeConstructor.supertypes");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionMo152897i.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(linkedHashSet, ((KotlinType) it.next()).mo153889q().mo152942a());
        }
        linkedHashSet.addAll(((DeclaredMemberIndex) m153799y().invoke()).mo153639a());
        linkedHashSet.addAll(((DeclaredMemberIndex) m153799y().invoke()).mo153640b());
        linkedHashSet.addAll(mo153737l(kindFilter, function1));
        linkedHashSet.addAll(m153798w().m153622a().m153608w().mo156642c(m153798w(), mo153731C()));
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: b */
    public Collection mo152943b(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        m153733G0(name, location);
        return super.mo152943b(name, location);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public ClassDeclaredMemberIndex mo153740p() {
        return new ClassDeclaredMemberIndex(this.f177606o, new Function1<JavaMember, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$computeMemberIndex$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(JavaMember it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(!it.mo153260l());
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: c */
    public Collection mo152944c(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        m153733G0(name, location);
        return super.mo152944c(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: f */
    public ClassifierDescriptor mo153651f(Name name, LookupLocation location) {
        MemoizedFunctionToNullable memoizedFunctionToNullable;
        ClassDescriptor classDescriptor;
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        m153733G0(name, location);
        LazyJavaClassMemberScope lazyJavaClassMemberScope = (LazyJavaClassMemberScope) m153792B();
        return (lazyJavaClassMemberScope == null || (memoizedFunctionToNullable = lazyJavaClassMemberScope.f177612u) == null || (classDescriptor = (ClassDescriptor) memoizedFunctionToNullable.invoke(name)) == null) ? (ClassifierDescriptor) this.f177612u.invoke(name) : classDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: l */
    protected Set mo153737l(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        return SetsKt.m151249l((Set) this.f177609r.invoke(), ((Map) this.f177611t.invoke()).keySet());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: o */
    protected void mo153739o(Collection result, Name name) {
        Intrinsics.m151744j(result, "result");
        Intrinsics.m151744j(name, "name");
        if (this.f177606o.mo153246E() && ((DeclaredMemberIndex) m153799y().invoke()).mo153644f(name) != null) {
            Collection collection = result;
            if (collection.isEmpty()) {
                JavaRecordComponent javaRecordComponentMo153644f = ((DeclaredMemberIndex) m153799y().invoke()).mo153644f(name);
                Intrinsics.m151741g(javaRecordComponentMo153644f);
                result.add(m153691I0(javaRecordComponentMo153644f));
            } else {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (((SimpleFunctionDescriptor) it.next()).mo152669h().isEmpty()) {
                    }
                }
                JavaRecordComponent javaRecordComponentMo153644f2 = ((DeclaredMemberIndex) m153799y().invoke()).mo153644f(name);
                Intrinsics.m151741g(javaRecordComponentMo153644f2);
                result.add(m153691I0(javaRecordComponentMo153644f2));
            }
        }
        m153798w().m153622a().m153608w().mo156641b(m153798w(), mo153731C(), name, result);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: r */
    protected void mo153741r(Collection result, Name name) {
        Intrinsics.m151744j(result, "result");
        Intrinsics.m151744j(name, "name");
        Set setM153730y0 = m153730y0(name);
        if (!SpecialGenericSignatures.f177418a.m153505k(name) && !BuiltinMethodsWithSpecialGenericSignature.f177303n.m153363l(name)) {
            Set set = setM153730y0;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((FunctionDescriptor) it.next()).isSuspend()) {
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (m153686C0((SimpleFunctionDescriptor) obj)) {
                    arrayList.add(obj);
                }
            }
            m153705W(result, name, arrayList, false);
            return;
        }
        SmartSet smartSetM157734a = SmartSet.f180234d.m157734a();
        Collection collectionM153518d = DescriptorResolverUtils.m153518d(name, setM153730y0, CollectionsKt.m151042n(), mo153731C(), ErrorReporter.f179469a, m153798w().m153622a().m153596k().mo157521b());
        Intrinsics.m151743i(collectionM153518d, "resolveOverridesForNonSt….overridingUtil\n        )");
        m153706X(name, result, collectionM153518d, result, new LazyJavaClassMemberScope$computeNonDeclaredFunctions$3(this));
        m153706X(name, result, collectionM153518d, smartSetM157734a, new LazyJavaClassMemberScope$computeNonDeclaredFunctions$4(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setM153730y0) {
            if (m153686C0((SimpleFunctionDescriptor) obj2)) {
                arrayList2.add(obj2);
            }
        }
        m153705W(result, name, CollectionsKt.m151106T0(arrayList2, smartSetM157734a), true);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: s */
    protected void mo153742s(Name name, Collection result) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(result, "result");
        if (this.f177606o.mo153262o()) {
            m153708Z(name, result);
        }
        Set setM153684A0 = m153684A0(name);
        if (setM153684A0.isEmpty()) {
            return;
        }
        SmartSet.Companion companion = SmartSet.f180234d;
        SmartSet smartSetM157734a = companion.m157734a();
        SmartSet smartSetM157734a2 = companion.m157734a();
        m153707Y(setM153684A0, result, smartSetM157734a, new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$computeNonDeclaredProperties$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke(Name it) {
                Intrinsics.m151744j(it, "it");
                return this.f177614g.m153692J0(it);
            }
        });
        m153707Y(SetsKt.m151247j(setM153684A0, smartSetM157734a), smartSetM157734a2, null, new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassMemberScope$computeNonDeclaredProperties$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke(Name it) {
                Intrinsics.m151744j(it, "it");
                return this.f177615g.m153693K0(it);
            }
        });
        Collection collectionM153518d = DescriptorResolverUtils.m153518d(name, SetsKt.m151249l(setM153684A0, smartSetM157734a2), result, mo153731C(), m153798w().m153622a().m153588c(), m153798w().m153622a().m153596k().mo157521b());
        Intrinsics.m151743i(collectionM153518d, "resolveOverridesForNonSt…rridingUtil\n            )");
        result.addAll(collectionM153518d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: t */
    protected Set mo153743t(DescriptorKindFilter kindFilter, Function1 function1) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        if (this.f177606o.mo153262o()) {
            return mo152942a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((DeclaredMemberIndex) m153799y().invoke()).mo153642d());
        Collection collectionMo152897i = mo153731C().mo152527m().mo152897i();
        Intrinsics.m151743i(collectionMo152897i, "ownerDescriptor.typeConstructor.supertypes");
        Iterator it = collectionMo152897i.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(linkedHashSet, ((KotlinType) it.next()).mo153889q().mo152945d());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    public String toString() {
        return "Lazy Java member scope for " + this.f177606o.mo153257d();
    }

    /* JADX INFO: renamed from: x0 */
    public final NotNullLazyValue m153744x0() {
        return this.f177608q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: z */
    protected ReceiverParameterDescriptor mo153745z() {
        return DescriptorUtils.m156364l(mo153731C());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor mo153731C() {
        return this.f177605n;
    }
}
