package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotationsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public abstract class LazyJavaScope extends MemberScopeImpl {

    /* JADX INFO: renamed from: m */
    static final /* synthetic */ KProperty[] f177653m = {Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(LazyJavaScope.class), "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(LazyJavaScope.class), "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;")), Reflection.m151775j(new PropertyReference1Impl(Reflection.m151767b(LazyJavaScope.class), "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;"))};

    /* JADX INFO: renamed from: b */
    private final LazyJavaResolverContext f177654b;

    /* JADX INFO: renamed from: c */
    private final LazyJavaScope f177655c;

    /* JADX INFO: renamed from: d */
    private final NotNullLazyValue f177656d;

    /* JADX INFO: renamed from: e */
    private final NotNullLazyValue f177657e;

    /* JADX INFO: renamed from: f */
    private final MemoizedFunctionToNotNull f177658f;

    /* JADX INFO: renamed from: g */
    private final MemoizedFunctionToNullable f177659g;

    /* JADX INFO: renamed from: h */
    private final MemoizedFunctionToNotNull f177660h;

    /* JADX INFO: renamed from: i */
    private final NotNullLazyValue f177661i;

    /* JADX INFO: renamed from: j */
    private final NotNullLazyValue f177662j;

    /* JADX INFO: renamed from: k */
    private final NotNullLazyValue f177663k;

    /* JADX INFO: renamed from: l */
    private final MemoizedFunctionToNotNull f177664l;

    /* JADX INFO: loaded from: classes5.dex */
    protected static final class MethodSignatureData {

        /* JADX INFO: renamed from: a */
        private final KotlinType f177665a;

        /* JADX INFO: renamed from: b */
        private final KotlinType f177666b;

        /* JADX INFO: renamed from: c */
        private final List f177667c;

        /* JADX INFO: renamed from: d */
        private final List f177668d;

        /* JADX INFO: renamed from: e */
        private final boolean f177669e;

        /* JADX INFO: renamed from: f */
        private final List f177670f;

        public MethodSignatureData(KotlinType returnType, KotlinType kotlinType, List valueParameters, List typeParameters, boolean z2, List errors) {
            Intrinsics.m151744j(returnType, "returnType");
            Intrinsics.m151744j(valueParameters, "valueParameters");
            Intrinsics.m151744j(typeParameters, "typeParameters");
            Intrinsics.m151744j(errors, "errors");
            this.f177665a = returnType;
            this.f177666b = kotlinType;
            this.f177667c = valueParameters;
            this.f177668d = typeParameters;
            this.f177669e = z2;
            this.f177670f = errors;
        }

        /* JADX INFO: renamed from: a */
        public final List m153800a() {
            return this.f177670f;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m153801b() {
            return this.f177669e;
        }

        /* JADX INFO: renamed from: c */
        public final KotlinType m153802c() {
            return this.f177666b;
        }

        /* JADX INFO: renamed from: d */
        public final KotlinType m153803d() {
            return this.f177665a;
        }

        /* JADX INFO: renamed from: e */
        public final List m153804e() {
            return this.f177668d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MethodSignatureData)) {
                return false;
            }
            MethodSignatureData methodSignatureData = (MethodSignatureData) obj;
            return Intrinsics.m151739e(this.f177665a, methodSignatureData.f177665a) && Intrinsics.m151739e(this.f177666b, methodSignatureData.f177666b) && Intrinsics.m151739e(this.f177667c, methodSignatureData.f177667c) && Intrinsics.m151739e(this.f177668d, methodSignatureData.f177668d) && this.f177669e == methodSignatureData.f177669e && Intrinsics.m151739e(this.f177670f, methodSignatureData.f177670f);
        }

        /* JADX INFO: renamed from: f */
        public final List m153805f() {
            return this.f177667c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v9, types: [int] */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v8, types: [int] */
        public int hashCode() {
            int iHashCode = this.f177665a.hashCode() * 31;
            KotlinType kotlinType = this.f177666b;
            int iHashCode2 = (((((iHashCode + (kotlinType == null ? 0 : kotlinType.hashCode())) * 31) + this.f177667c.hashCode()) * 31) + this.f177668d.hashCode()) * 31;
            boolean z2 = this.f177669e;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return ((iHashCode2 + r2) * 31) + this.f177670f.hashCode();
        }

        public String toString() {
            return "MethodSignatureData(returnType=" + this.f177665a + ", receiverType=" + this.f177666b + ", valueParameters=" + this.f177667c + ", typeParameters=" + this.f177668d + ", hasStableParameterNames=" + this.f177669e + ", errors=" + this.f177670f + ')';
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    protected static final class ResolvedValueParameters {

        /* JADX INFO: renamed from: a */
        private final List f177671a;

        /* JADX INFO: renamed from: b */
        private final boolean f177672b;

        public ResolvedValueParameters(List descriptors, boolean z2) {
            Intrinsics.m151744j(descriptors, "descriptors");
            this.f177671a = descriptors;
            this.f177672b = z2;
        }

        /* JADX INFO: renamed from: a */
        public final List m153806a() {
            return this.f177671a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m153807b() {
            return this.f177672b;
        }
    }

    public LazyJavaScope(LazyJavaResolverContext c3, LazyJavaScope lazyJavaScope) {
        Intrinsics.m151744j(c3, "c");
        this.f177654b = c3;
        this.f177655c = lazyJavaScope;
        this.f177656d = c3.m153626e().mo157054a(new Function0<Collection<? extends DeclarationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$allDescriptors$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke() {
                return this.f177673g.m153795m(DescriptorKindFilter.f179321o, MemberScope.f179346a.m156708a());
            }
        }, CollectionsKt.m151042n());
        this.f177657e = c3.m153626e().mo157058e(new Function0<DeclaredMemberIndex>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$declaredMemberIndex$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DeclaredMemberIndex invoke() {
                return this.f177677g.mo153740p();
            }
        });
        this.f177658f = c3.m153626e().mo157062i(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$declaredFunctions$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke(Name name) {
                Intrinsics.m151744j(name, "name");
                if (this.f177676g.m153792B() != null) {
                    return (Collection) this.f177676g.m153792B().f177658f.invoke(name);
                }
                ArrayList arrayList = new ArrayList();
                for (JavaMethod javaMethod : ((DeclaredMemberIndex) this.f177676g.m153799y().invoke()).mo153643e(name)) {
                    JavaMethodDescriptor javaMethodDescriptorM153793I = this.f177676g.m153793I(javaMethod);
                    if (this.f177676g.mo153732G(javaMethodDescriptorM153793I)) {
                        this.f177676g.m153798w().m153622a().m153593h().mo153541b(javaMethod, javaMethodDescriptorM153793I);
                        arrayList.add(javaMethodDescriptorM153793I);
                    }
                }
                this.f177676g.mo153739o(arrayList, name);
                return arrayList;
            }
        });
        this.f177659g = c3.m153626e().mo157056c(new Function1<Name, PropertyDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$declaredField$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PropertyDescriptor invoke(Name name) {
                Intrinsics.m151744j(name, "name");
                if (this.f177675g.m153792B() != null) {
                    return (PropertyDescriptor) this.f177675g.m153792B().f177659g.invoke(name);
                }
                JavaField javaFieldMo153641c = ((DeclaredMemberIndex) this.f177675g.m153799y().invoke()).mo153641c(name);
                if (javaFieldMo153641c == null || javaFieldMo153641c.mo153286L()) {
                    return null;
                }
                return this.f177675g.m153784J(javaFieldMo153641c);
            }
        });
        this.f177660h = c3.m153626e().mo157062i(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$functions$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke(Name name) {
                Intrinsics.m151744j(name, "name");
                LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) this.f177679g.f177658f.invoke(name));
                this.f177679g.m153785L(linkedHashSet);
                this.f177679g.mo153741r(linkedHashSet, name);
                return CollectionsKt.m151137o1(this.f177679g.m153798w().m153622a().m153603r().m154007g(this.f177679g.m153798w(), linkedHashSet));
            }
        });
        this.f177661i = c3.m153626e().mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$functionNamesLazy$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Set invoke() {
                return this.f177678g.mo153738n(DescriptorKindFilter.f179328v, null);
            }
        });
        this.f177662j = c3.m153626e().mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$propertyNamesLazy$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Set invoke() {
                return this.f177681g.mo153743t(DescriptorKindFilter.f179329w, null);
            }
        });
        this.f177663k = c3.m153626e().mo157058e(new Function0<Set<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$classNamesLazy$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Set invoke() {
                return this.f177674g.mo153737l(DescriptorKindFilter.f179326t, null);
            }
        });
        this.f177664l = c3.m153626e().mo157062i(new Function1<Name, List<? extends PropertyDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$properties$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(Name name) {
                Intrinsics.m151744j(name, "name");
                ArrayList arrayList = new ArrayList();
                kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(arrayList, this.f177680g.f177659g.invoke(name));
                this.f177680g.mo153742s(name, arrayList);
                return DescriptorUtils.m156372t(this.f177680g.mo153731C()) ? CollectionsKt.m151137o1(arrayList) : CollectionsKt.m151137o1(this.f177680g.m153798w().m153622a().m153603r().m154007g(this.f177680g.m153798w(), arrayList));
            }
        });
    }

    public /* synthetic */ LazyJavaScope(LazyJavaResolverContext lazyJavaResolverContext, LazyJavaScope lazyJavaScope, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyJavaResolverContext, (i3 & 2) != 0 ? null : lazyJavaScope);
    }

    /* JADX INFO: renamed from: A */
    private final Set m153780A() {
        return (Set) StorageKt.m157096a(this.f177661i, this, f177653m[0]);
    }

    /* JADX INFO: renamed from: D */
    private final Set m153781D() {
        return (Set) StorageKt.m157096a(this.f177662j, this, f177653m[1]);
    }

    /* JADX INFO: renamed from: E */
    private final KotlinType m153782E(JavaField javaField) {
        KotlinType kotlinTypeM153865o = this.f177654b.m153628g().m153865o(javaField.getType(), JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, false, false, null, 7, null));
        if ((!KotlinBuiltIns.m152410s0(kotlinTypeM153865o) && !KotlinBuiltIns.m152413v0(kotlinTypeM153865o)) || !m153783F(javaField) || !javaField.mo153285B()) {
            return kotlinTypeM153865o;
        }
        KotlinType kotlinTypeM157399n = TypeUtils.m157399n(kotlinTypeM153865o);
        Intrinsics.m151743i(kotlinTypeM157399n, "makeNotNullable(propertyType)");
        return kotlinTypeM157399n;
    }

    /* JADX INFO: renamed from: F */
    private final boolean m153783F(JavaField javaField) {
        return javaField.isFinal() && javaField.mo153260l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final PropertyDescriptor m153784J(final JavaField javaField) {
        final PropertyDescriptorImpl propertyDescriptorImplM153790u = m153790u(javaField);
        propertyDescriptorImplM153790u.m153076S0(null, null, null, null);
        propertyDescriptorImplM153790u.m153081Y0(m153782E(javaField), CollectionsKt.m151042n(), mo153745z(), null, CollectionsKt.m151042n());
        if (DescriptorUtils.m156350K(propertyDescriptorImplM153790u, propertyDescriptorImplM153790u.getType())) {
            propertyDescriptorImplM153790u.m153153I0(new Function0<NullableLazyValue<? extends ConstantValue<?>>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$resolveProperty$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final NullableLazyValue invoke() {
                    StorageManager storageManagerM153626e = this.f177682g.m153798w().m153626e();
                    final LazyJavaScope lazyJavaScope = this.f177682g;
                    final JavaField javaField2 = javaField;
                    final PropertyDescriptorImpl propertyDescriptorImpl = propertyDescriptorImplM153790u;
                    return storageManagerM153626e.mo157060g(new Function0<ConstantValue<?>>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$resolveProperty$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final ConstantValue invoke() {
                            return lazyJavaScope.m153798w().m153622a().m153592g().mo153539a(javaField2, propertyDescriptorImpl);
                        }
                    });
                }
            });
        }
        this.f177654b.m153622a().m153593h().mo153543d(javaField, propertyDescriptorImplM153790u);
        return propertyDescriptorImplM153790u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final void m153785L(Set set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            String strM154200c = MethodSignatureMappingKt.m154200c((SimpleFunctionDescriptor) obj, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strM154200c);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strM154200c, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                List list2 = list;
                Collection collectionM156532a = OverridingUtilsKt.m156532a(list2, new Function1<SimpleFunctionDescriptor, CallableDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope$retainMostSpecificMethods$mostSpecificMethods$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final CallableDescriptor invoke(SimpleFunctionDescriptor selectMostSpecificInEachOverridableGroup) {
                        Intrinsics.m151744j(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
                        return selectMostSpecificInEachOverridableGroup;
                    }
                });
                set.removeAll(list2);
                set.addAll(collectionM156532a);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private final PropertyDescriptorImpl m153790u(JavaField javaField) {
        JavaPropertyDescriptor javaPropertyDescriptorM153572c1 = JavaPropertyDescriptor.m153572c1(mo153731C(), LazyJavaAnnotationsKt.m153617a(this.f177654b, javaField), Modality.FINAL, UtilsKt.m153514d(javaField.getVisibility()), !javaField.isFinal(), javaField.getName(), this.f177654b.m153622a().m153605t().mo153188a(javaField), m153783F(javaField));
        Intrinsics.m151743i(javaPropertyDescriptorM153572c1, "create(\n            owne…d.isFinalStatic\n        )");
        return javaPropertyDescriptorM153572c1;
    }

    /* JADX INFO: renamed from: x */
    private final Set m153791x() {
        return (Set) StorageKt.m157096a(this.f177663k, this, f177653m[2]);
    }

    /* JADX INFO: renamed from: B */
    protected final LazyJavaScope m153792B() {
        return this.f177655c;
    }

    /* JADX INFO: renamed from: C */
    protected abstract DeclarationDescriptor mo153731C();

    /* JADX INFO: renamed from: G */
    protected boolean mo153732G(JavaMethodDescriptor javaMethodDescriptor) {
        Intrinsics.m151744j(javaMethodDescriptor, "<this>");
        return true;
    }

    /* JADX INFO: renamed from: H */
    protected abstract MethodSignatureData mo153734H(JavaMethod javaMethod, List list, KotlinType kotlinType, List list2);

    /* JADX INFO: renamed from: I */
    protected final JavaMethodDescriptor m153793I(JavaMethod method) {
        Intrinsics.m151744j(method, "method");
        JavaMethodDescriptor javaMethodDescriptorM153565l1 = JavaMethodDescriptor.m153565l1(mo153731C(), LazyJavaAnnotationsKt.m153617a(this.f177654b, method), method.getName(), this.f177654b.m153622a().m153605t().mo153188a(method), ((DeclaredMemberIndex) this.f177657e.invoke()).mo153644f(method.getName()) != null && method.mo153295h().isEmpty());
        Intrinsics.m151743i(javaMethodDescriptorM153565l1, "createJavaMethod(\n      …eters.isEmpty()\n        )");
        LazyJavaResolverContext lazyJavaResolverContextM153580f = ContextKt.m153580f(this.f177654b, javaMethodDescriptorM153565l1, method, 0, 4, null);
        List typeParameters = method.getTypeParameters();
        List arrayList = new ArrayList(CollectionsKt.m151055y(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            TypeParameterDescriptor typeParameterDescriptorMo153633a = lazyJavaResolverContextM153580f.m153627f().mo153633a((JavaTypeParameter) it.next());
            Intrinsics.m151741g(typeParameterDescriptorMo153633a);
            arrayList.add(typeParameterDescriptorMo153633a);
        }
        ResolvedValueParameters resolvedValueParametersM153794K = m153794K(lazyJavaResolverContextM153580f, javaMethodDescriptorM153565l1, method.mo153295h());
        MethodSignatureData methodSignatureDataMo153734H = mo153734H(method, arrayList, m153796q(method, lazyJavaResolverContextM153580f), resolvedValueParametersM153794K.m153806a());
        KotlinType kotlinTypeM153802c = methodSignatureDataMo153734H.m153802c();
        javaMethodDescriptorM153565l1.mo153119k1(kotlinTypeM153802c != null ? DescriptorFactory.m156330i(javaMethodDescriptorM153565l1, kotlinTypeM153802c, Annotations.f176841A8.m152862b()) : null, mo153745z(), CollectionsKt.m151042n(), methodSignatureDataMo153734H.m153804e(), methodSignatureDataMo153734H.m153805f(), methodSignatureDataMo153734H.m153803d(), Modality.f176765b.m152769a(false, method.isAbstract(), true ^ method.isFinal()), UtilsKt.m153514d(method.getVisibility()), methodSignatureDataMo153734H.m153802c() != null ? MapsKt.m151196g(TuplesKt.m150704a(JavaMethodDescriptor.f177489I, CollectionsKt.m151148u0(resolvedValueParametersM153794K.m153806a()))) : MapsKt.m151206k());
        javaMethodDescriptorM153565l1.m153568o1(methodSignatureDataMo153734H.m153801b(), resolvedValueParametersM153794K.m153807b());
        if (!methodSignatureDataMo153734H.m153800a().isEmpty()) {
            lazyJavaResolverContextM153580f.m153622a().m153604s().mo153549b(javaMethodDescriptorM153565l1, methodSignatureDataMo153734H.m153800a());
        }
        return javaMethodDescriptorM153565l1;
    }

    /* JADX INFO: renamed from: K */
    protected final ResolvedValueParameters m153794K(LazyJavaResolverContext lazyJavaResolverContext, FunctionDescriptor function, List jValueParameters) {
        Pair pairM150704a;
        Name name;
        LazyJavaResolverContext c3 = lazyJavaResolverContext;
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(function, "function");
        Intrinsics.m151744j(jValueParameters, "jValueParameters");
        Iterable<IndexedValue> iterableX1 = CollectionsKt.m151155x1(jValueParameters);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterableX1, 10));
        boolean z2 = false;
        for (IndexedValue indexedValue : iterableX1) {
            int index = indexedValue.getIndex();
            JavaValueParameter javaValueParameter = (JavaValueParameter) indexedValue.getValue();
            Annotations annotationsM153617a = LazyJavaAnnotationsKt.m153617a(c3, javaValueParameter);
            JavaTypeAttributes javaTypeAttributesM153848b = JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, false, false, null, 7, null);
            if (javaValueParameter.mo153305b()) {
                JavaType type = javaValueParameter.getType();
                JavaArrayType javaArrayType = type instanceof JavaArrayType ? (JavaArrayType) type : null;
                if (javaArrayType == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + javaValueParameter);
                }
                KotlinType kotlinTypeM153864k = lazyJavaResolverContext.m153628g().m153864k(javaArrayType, javaTypeAttributesM153848b, true);
                pairM150704a = TuplesKt.m150704a(kotlinTypeM153864k, lazyJavaResolverContext.m153625d().mo152775o().m152445k(kotlinTypeM153864k));
            } else {
                pairM150704a = TuplesKt.m150704a(lazyJavaResolverContext.m153628g().m153865o(javaValueParameter.getType(), javaTypeAttributesM153848b), null);
            }
            KotlinType kotlinType = (KotlinType) pairM150704a.getFirst();
            KotlinType kotlinType2 = (KotlinType) pairM150704a.getSecond();
            if (Intrinsics.m151739e(function.getName().m155666b(), "equals") && jValueParameters.size() == 1 && Intrinsics.m151739e(lazyJavaResolverContext.m153625d().mo152775o().m152426I(), kotlinType)) {
                name = Name.m155663g("other");
            } else {
                name = javaValueParameter.getName();
                if (name == null) {
                    z2 = true;
                }
                if (name == null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append('p');
                    sb.append(index);
                    name = Name.m155663g(sb.toString());
                    Intrinsics.m151743i(name, "identifier(\"p$index\")");
                }
            }
            boolean z3 = z2;
            Name name2 = name;
            Intrinsics.m151743i(name2, "if (function.name.asStri…(\"p$index\")\n            }");
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new ValueParameterDescriptorImpl(function, null, index, annotationsM153617a, name2, kotlinType, false, false, false, kotlinType2, lazyJavaResolverContext.m153622a().m153605t().mo153188a(javaValueParameter)));
            arrayList = arrayList2;
            z2 = z3;
            c3 = lazyJavaResolverContext;
        }
        return new ResolvedValueParameters(CollectionsKt.m151137o1(arrayList), z2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: a */
    public Set mo152942a() {
        return m153780A();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: b */
    public Collection mo152943b(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return !mo152942a().contains(name) ? CollectionsKt.m151042n() : (Collection) this.f177660h.invoke(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: c */
    public Collection mo152944c(Name name, LookupLocation location) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(location, "location");
        return !mo152945d().contains(name) ? CollectionsKt.m151042n() : (Collection) this.f177664l.invoke(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: d */
    public Set mo152945d() {
        return m153781D();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* JADX INFO: renamed from: e */
    public Set mo152946e() {
        return m153791x();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* JADX INFO: renamed from: g */
    public Collection mo152947g(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        return (Collection) this.f177656d.invoke();
    }

    /* JADX INFO: renamed from: l */
    protected abstract Set mo153737l(DescriptorKindFilter descriptorKindFilter, Function1 function1);

    /* JADX INFO: renamed from: m */
    protected final List m153795m(DescriptorKindFilter kindFilter, Function1 nameFilter) {
        Intrinsics.m151744j(kindFilter, "kindFilter");
        Intrinsics.m151744j(nameFilter, "nameFilter");
        NoLookupLocation noLookupLocation = NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (kindFilter.m156686a(DescriptorKindFilter.f179309c.m156693c())) {
            for (Name name : mo153737l(kindFilter, nameFilter)) {
                if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                    kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157695a(linkedHashSet, mo153651f(name, noLookupLocation));
                }
            }
        }
        if (kindFilter.m156686a(DescriptorKindFilter.f179309c.m156694d()) && !kindFilter.m156687l().contains(DescriptorKindExclude.NonExtensions.f179306a)) {
            for (Name name2 : mo153738n(kindFilter, nameFilter)) {
                if (((Boolean) nameFilter.invoke(name2)).booleanValue()) {
                    linkedHashSet.addAll(mo152943b(name2, noLookupLocation));
                }
            }
        }
        if (kindFilter.m156686a(DescriptorKindFilter.f179309c.m156699i()) && !kindFilter.m156687l().contains(DescriptorKindExclude.NonExtensions.f179306a)) {
            for (Name name3 : mo153743t(kindFilter, nameFilter)) {
                if (((Boolean) nameFilter.invoke(name3)).booleanValue()) {
                    linkedHashSet.addAll(mo152944c(name3, noLookupLocation));
                }
            }
        }
        return CollectionsKt.m151137o1(linkedHashSet);
    }

    /* JADX INFO: renamed from: n */
    protected abstract Set mo153738n(DescriptorKindFilter descriptorKindFilter, Function1 function1);

    /* JADX INFO: renamed from: o */
    protected void mo153739o(Collection result, Name name) {
        Intrinsics.m151744j(result, "result");
        Intrinsics.m151744j(name, "name");
    }

    /* JADX INFO: renamed from: p */
    protected abstract DeclaredMemberIndex mo153740p();

    /* JADX INFO: renamed from: q */
    protected final KotlinType m153796q(JavaMethod method, LazyJavaResolverContext c3) {
        Intrinsics.m151744j(method, "method");
        Intrinsics.m151744j(c3, "c");
        return c3.m153628g().m153865o(method.getReturnType(), JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, method.mo153289C().mo153262o(), false, null, 6, null));
    }

    /* JADX INFO: renamed from: r */
    protected abstract void mo153741r(Collection collection, Name name);

    /* JADX INFO: renamed from: s */
    protected abstract void mo153742s(Name name, Collection collection);

    /* JADX INFO: renamed from: t */
    protected abstract Set mo153743t(DescriptorKindFilter descriptorKindFilter, Function1 function1);

    public String toString() {
        return "Lazy scope for " + mo153731C();
    }

    /* JADX INFO: renamed from: v */
    protected final NotNullLazyValue m153797v() {
        return this.f177656d;
    }

    /* JADX INFO: renamed from: w */
    protected final LazyJavaResolverContext m153798w() {
        return this.f177654b;
    }

    /* JADX INFO: renamed from: y */
    protected final NotNullLazyValue m153799y() {
        return this.f177657e;
    }

    /* JADX INFO: renamed from: z */
    protected abstract ReceiverParameterDescriptor mo153745z();
}
