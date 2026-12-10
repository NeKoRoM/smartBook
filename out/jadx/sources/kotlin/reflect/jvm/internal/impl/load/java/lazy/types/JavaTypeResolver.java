package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.UtilsKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypesKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class JavaTypeResolver {

    /* JADX INFO: renamed from: a */
    private final LazyJavaResolverContext f177711a;

    /* JADX INFO: renamed from: b */
    private final TypeParameterResolver f177712b;

    /* JADX INFO: renamed from: c */
    private final RawProjectionComputer f177713c;

    /* JADX INFO: renamed from: d */
    private final TypeParameterUpperBoundEraser f177714d;

    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeResolver(LazyJavaResolverContext c3, TypeParameterResolver typeParameterResolver) {
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(typeParameterResolver, "typeParameterResolver");
        this.f177711a = c3;
        this.f177712b = typeParameterResolver;
        RawProjectionComputer rawProjectionComputer = new RawProjectionComputer();
        this.f177713c = rawProjectionComputer;
        this.f177714d = new TypeParameterUpperBoundEraser(rawProjectionComputer, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: b */
    private final boolean m153851b(JavaClassifierType javaClassifierType, ClassDescriptor classDescriptor) {
        Variance varianceMo152677j;
        if (!JavaTypesKt.m153894a((JavaType) CollectionsKt.m151095I0(javaClassifierType.mo153277s()))) {
            return false;
        }
        List parameters = JavaToKotlinClassMapper.f176662a.m152589b(classDescriptor).mo152527m().getParameters();
        Intrinsics.m151743i(parameters, "JavaToKotlinClassMapper.…ypeConstructor.parameters");
        TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) CollectionsKt.m151095I0(parameters);
        return (typeParameterDescriptor == null || (varianceMo152677j = typeParameterDescriptor.mo152677j()) == null || varianceMo152677j == Variance.OUT_VARIANCE) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX INFO: renamed from: c */
    private final List m153852c(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes, TypeConstructor typeConstructor) {
        boolean z2;
        if (!javaClassifierType.mo153275G()) {
            if (javaClassifierType.mo153277s().isEmpty()) {
                List parameters = typeConstructor.getParameters();
                Intrinsics.m151743i(parameters, "constructor.parameters");
                z2 = parameters.isEmpty() ? false : true;
            }
        }
        List parameters2 = typeConstructor.getParameters();
        Intrinsics.m151743i(parameters2, "constructor.parameters");
        if (z2) {
            return m153853d(javaClassifierType, parameters2, typeConstructor, javaTypeAttributes);
        }
        if (parameters2.size() != javaClassifierType.mo153277s().size()) {
            List<TypeParameterDescriptor> list = parameters2;
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
            for (TypeParameterDescriptor typeParameterDescriptor : list) {
                ErrorTypeKind errorTypeKind = ErrorTypeKind.f180026Y;
                String strM155666b = typeParameterDescriptor.getName().m155666b();
                Intrinsics.m151743i(strM155666b, "p.name.asString()");
                arrayList.add(new TypeProjectionImpl(ErrorUtils.m157577d(errorTypeKind, strM155666b)));
            }
            return CollectionsKt.m151137o1(arrayList);
        }
        Iterable<IndexedValue> iterableX1 = CollectionsKt.m151155x1(javaClassifierType.mo153277s());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(iterableX1, 10));
        for (IndexedValue indexedValue : iterableX1) {
            int index = indexedValue.getIndex();
            JavaType javaType = (JavaType) indexedValue.getValue();
            parameters2.size();
            TypeParameterDescriptor parameter = (TypeParameterDescriptor) parameters2.get(index);
            JavaTypeAttributes javaTypeAttributesM153848b = JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, false, false, null, 7, null);
            Intrinsics.m151743i(parameter, "parameter");
            arrayList2.add(m153863p(javaType, javaTypeAttributesM153848b, parameter));
        }
        return CollectionsKt.m151137o1(arrayList2);
    }

    /* JADX INFO: renamed from: d */
    private final List m153853d(final JavaClassifierType javaClassifierType, List list, final TypeConstructor typeConstructor, final JavaTypeAttributes javaTypeAttributes) {
        List<TypeParameterDescriptor> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        for (final TypeParameterDescriptor typeParameterDescriptor : list2) {
            arrayList.add(TypeUtilsKt.m157611l(typeParameterDescriptor, null, javaTypeAttributes.mo153837c()) ? TypeUtils.m157405t(typeParameterDescriptor, javaTypeAttributes) : this.f177713c.mo153868a(typeParameterDescriptor, javaTypeAttributes.m153843j(javaClassifierType.mo153275G()), this.f177714d, new LazyWrappedType(this.f177711a.m153626e(), new Function0<KotlinType>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver$computeRawTypeArguments$1$erasedUpperBound$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final KotlinType invoke() {
                    TypeParameterUpperBoundEraser typeParameterUpperBoundEraser = this.f177715g.f177714d;
                    TypeParameterDescriptor typeParameterDescriptor2 = typeParameterDescriptor;
                    JavaTypeAttributes javaTypeAttributes2 = javaTypeAttributes;
                    ClassifierDescriptor classifierDescriptorMo152538d = typeConstructor.mo152538d();
                    return typeParameterUpperBoundEraser.m157346c(typeParameterDescriptor2, javaTypeAttributes2.m153844k(classifierDescriptorMo152538d != null ? classifierDescriptorMo152538d.mo152678r() : null).m153843j(javaClassifierType.mo153275G()));
                }
            })));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private final SimpleType m153854e(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes, SimpleType simpleType) {
        TypeAttributes typeAttributesM157308b;
        if (simpleType == null || (typeAttributesM157308b = simpleType.mo156538I0()) == null) {
            typeAttributesM157308b = TypeAttributesKt.m157308b(new LazyJavaAnnotations(this.f177711a, javaClassifierType, false, 4, null));
        }
        TypeAttributes typeAttributes = typeAttributesM157308b;
        TypeConstructor typeConstructorM153855f = m153855f(javaClassifierType, javaTypeAttributes);
        if (typeConstructorM153855f == null) {
            return null;
        }
        boolean zM153858i = m153858i(javaTypeAttributes);
        return (Intrinsics.m151739e(simpleType != null ? simpleType.mo156539J0() : null, typeConstructorM153855f) && !javaClassifierType.mo153275G() && zM153858i) ? simpleType.mo153881N0(true) : KotlinTypeFactory.m157229j(typeAttributes, typeConstructorM153855f, m153852c(javaClassifierType, javaTypeAttributes, typeConstructorM153855f), zM153858i, null, 16, null);
    }

    /* JADX INFO: renamed from: f */
    private final TypeConstructor m153855f(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes) {
        TypeConstructor typeConstructorMo152527m;
        JavaClassifier javaClassifierMo153276f = javaClassifierType.mo153276f();
        if (javaClassifierMo153276f == null) {
            return m153856g(javaClassifierType);
        }
        if (!(javaClassifierMo153276f instanceof JavaClass)) {
            if (javaClassifierMo153276f instanceof JavaTypeParameter) {
                TypeParameterDescriptor typeParameterDescriptorMo153633a = this.f177712b.mo153633a((JavaTypeParameter) javaClassifierMo153276f);
                if (typeParameterDescriptorMo153633a != null) {
                    return typeParameterDescriptorMo153633a.mo152527m();
                }
                return null;
            }
            throw new IllegalStateException("Unknown classifier kind: " + javaClassifierMo153276f);
        }
        JavaClass javaClass = (JavaClass) javaClassifierMo153276f;
        FqName fqNameMo153257d = javaClass.mo153257d();
        if (fqNameMo153257d != null) {
            ClassDescriptor classDescriptorM153859j = m153859j(javaClassifierType, javaTypeAttributes, fqNameMo153257d);
            if (classDescriptorM153859j == null) {
                classDescriptorM153859j = this.f177711a.m153622a().m153599n().mo153635a(javaClass);
            }
            return (classDescriptorM153859j == null || (typeConstructorMo152527m = classDescriptorM153859j.mo152527m()) == null) ? m153856g(javaClassifierType) : typeConstructorMo152527m;
        }
        throw new AssertionError("Class type should have a FQ name: " + javaClassifierMo153276f);
    }

    /* JADX INFO: renamed from: g */
    private final TypeConstructor m153856g(JavaClassifierType javaClassifierType) {
        ClassId classIdM155619m = ClassId.m155619m(new FqName(javaClassifierType.mo153279z()));
        Intrinsics.m151743i(classIdM155619m, "topLevel(FqName(javaType.classifierQualifiedName))");
        TypeConstructor typeConstructorMo152527m = this.f177711a.m153622a().m153587b().m154134d().m156800q().m152782d(classIdM155619m, CollectionsKt.m151033e(0)).mo152527m();
        Intrinsics.m151743i(typeConstructorMo152527m, "c.components.deserialize…istOf(0)).typeConstructor");
        return typeConstructorMo152527m;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m153857h(Variance variance, TypeParameterDescriptor typeParameterDescriptor) {
        return (typeParameterDescriptor.mo152677j() == Variance.INVARIANT || variance == typeParameterDescriptor.mo152677j()) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    private final boolean m153858i(JavaTypeAttributes javaTypeAttributes) {
        return (javaTypeAttributes.m153840g() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || javaTypeAttributes.m153841h() || javaTypeAttributes.mo153836b() == TypeUsage.SUPERTYPE) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    private final ClassDescriptor m153859j(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes, FqName fqName) {
        if (javaTypeAttributes.m153841h() && Intrinsics.m151739e(fqName, JavaTypeResolverKt.f177720a)) {
            return this.f177711a.m153622a().m153601p().m152474c();
        }
        JavaToKotlinClassMapper javaToKotlinClassMapper = JavaToKotlinClassMapper.f176662a;
        ClassDescriptor classDescriptorM152587f = JavaToKotlinClassMapper.m152587f(javaToKotlinClassMapper, fqName, this.f177711a.m153625d().mo152775o(), null, 4, null);
        if (classDescriptorM152587f == null) {
            return null;
        }
        return (javaToKotlinClassMapper.m152591d(classDescriptorM152587f) && (javaTypeAttributes.m153840g() == JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND || javaTypeAttributes.mo153836b() == TypeUsage.SUPERTYPE || m153851b(javaClassifierType, classDescriptorM152587f))) ? javaToKotlinClassMapper.m152589b(classDescriptorM152587f) : classDescriptorM152587f;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ KotlinType m153860l(JavaTypeResolver javaTypeResolver, JavaArrayType javaArrayType, JavaTypeAttributes javaTypeAttributes, boolean z2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        return javaTypeResolver.m153864k(javaArrayType, javaTypeAttributes, z2);
    }

    /* JADX INFO: renamed from: m */
    private final KotlinType m153861m(JavaClassifierType javaClassifierType, JavaTypeAttributes javaTypeAttributes) {
        SimpleType simpleTypeM153854e;
        boolean z2 = (javaTypeAttributes.m153841h() || javaTypeAttributes.mo153836b() == TypeUsage.SUPERTYPE) ? false : true;
        boolean zMo153275G = javaClassifierType.mo153275G();
        if (!zMo153275G && !z2) {
            SimpleType simpleTypeM153854e2 = m153854e(javaClassifierType, javaTypeAttributes, null);
            return simpleTypeM153854e2 != null ? simpleTypeM153854e2 : m153862n(javaClassifierType);
        }
        SimpleType simpleTypeM153854e3 = m153854e(javaClassifierType, javaTypeAttributes.m153845l(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
        if (simpleTypeM153854e3 != null && (simpleTypeM153854e = m153854e(javaClassifierType, javaTypeAttributes.m153845l(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), simpleTypeM153854e3)) != null) {
            return zMo153275G ? new RawTypeImpl(simpleTypeM153854e3, simpleTypeM153854e) : KotlinTypeFactory.m157223d(simpleTypeM153854e3, simpleTypeM153854e);
        }
        return m153862n(javaClassifierType);
    }

    /* JADX INFO: renamed from: n */
    private static final ErrorType m153862n(JavaClassifierType javaClassifierType) {
        return ErrorUtils.m157577d(ErrorTypeKind.f180038h, javaClassifierType.mo153278x());
    }

    /* JADX INFO: renamed from: p */
    private final TypeProjection m153863p(JavaType javaType, JavaTypeAttributes javaTypeAttributes, TypeParameterDescriptor typeParameterDescriptor) {
        TypeProjection typeProjectionM157405t;
        if (!(javaType instanceof JavaWildcardType)) {
            return new TypeProjectionImpl(Variance.INVARIANT, m153865o(javaType, javaTypeAttributes));
        }
        JavaWildcardType javaWildcardType = (JavaWildcardType) javaType;
        JavaType javaTypeMo153309r = javaWildcardType.mo153309r();
        Variance variance = javaWildcardType.mo153306N() ? Variance.OUT_VARIANCE : Variance.IN_VARIANCE;
        if (javaTypeMo153309r == null || m153857h(variance, typeParameterDescriptor)) {
            typeProjectionM157405t = TypeUtils.m157405t(typeParameterDescriptor, javaTypeAttributes);
        } else {
            AnnotationDescriptor annotationDescriptorM153511a = UtilsKt.m153511a(this.f177711a, javaWildcardType);
            KotlinType kotlinTypeM153865o = m153865o(javaTypeMo153309r, JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, false, false, null, 7, null));
            if (annotationDescriptorM153511a != null) {
                kotlinTypeM153865o = TypeUtilsKt.m157623x(kotlinTypeM153865o, Annotations.f176841A8.m152861a(CollectionsKt.m151105S0(kotlinTypeM153865o.getAnnotations(), annotationDescriptorM153511a)));
            }
            typeProjectionM157405t = TypeUtilsKt.m157605f(kotlinTypeM153865o, variance, typeParameterDescriptor);
        }
        Intrinsics.m151743i(typeProjectionM157405t, "{\n                val bo…          }\n            }");
        return typeProjectionM157405t;
    }

    /* JADX INFO: renamed from: k */
    public final KotlinType m153864k(JavaArrayType arrayType, JavaTypeAttributes attr, boolean z2) {
        Intrinsics.m151744j(arrayType, "arrayType");
        Intrinsics.m151744j(attr, "attr");
        JavaType javaTypeMo153240n = arrayType.mo153240n();
        JavaPrimitiveType javaPrimitiveType = javaTypeMo153240n instanceof JavaPrimitiveType ? (JavaPrimitiveType) javaTypeMo153240n : null;
        PrimitiveType type = javaPrimitiveType != null ? javaPrimitiveType.getType() : null;
        LazyJavaAnnotations lazyJavaAnnotations = new LazyJavaAnnotations(this.f177711a, arrayType, true);
        if (type != null) {
            SimpleType it = this.f177711a.m153625d().mo152775o().m152431O(type);
            Intrinsics.m151743i(it, "it");
            KotlinType kotlinTypeM157623x = TypeUtilsKt.m157623x(it, new CompositeAnnotations(it.getAnnotations(), lazyJavaAnnotations));
            Intrinsics.m151742h(kotlinTypeM157623x, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            SimpleType simpleType = (SimpleType) kotlinTypeM157623x;
            return attr.m153841h() ? simpleType : KotlinTypeFactory.m157223d(simpleType, simpleType.mo153881N0(true));
        }
        KotlinType kotlinTypeM153865o = m153865o(javaTypeMo153240n, JavaTypeAttributesKt.m153848b(TypeUsage.COMMON, attr.m153841h(), false, null, 6, null));
        if (attr.m153841h()) {
            SimpleType simpleTypeM152447m = this.f177711a.m153625d().mo152775o().m152447m(z2 ? Variance.OUT_VARIANCE : Variance.INVARIANT, kotlinTypeM153865o, lazyJavaAnnotations);
            Intrinsics.m151743i(simpleTypeM152447m, "c.module.builtIns.getArr…mponentType, annotations)");
            return simpleTypeM152447m;
        }
        SimpleType simpleTypeM152447m2 = this.f177711a.m153625d().mo152775o().m152447m(Variance.INVARIANT, kotlinTypeM153865o, lazyJavaAnnotations);
        Intrinsics.m151743i(simpleTypeM152447m2, "c.module.builtIns.getArr…mponentType, annotations)");
        return KotlinTypeFactory.m157223d(simpleTypeM152447m2, this.f177711a.m153625d().mo152775o().m152447m(Variance.OUT_VARIANCE, kotlinTypeM153865o, lazyJavaAnnotations).mo153881N0(true));
    }

    /* JADX INFO: renamed from: o */
    public final KotlinType m153865o(JavaType javaType, JavaTypeAttributes attr) {
        KotlinType kotlinTypeM153865o;
        Intrinsics.m151744j(attr, "attr");
        if (javaType instanceof JavaPrimitiveType) {
            PrimitiveType type = ((JavaPrimitiveType) javaType).getType();
            SimpleType simpleTypeM152432R = type != null ? this.f177711a.m153625d().mo152775o().m152432R(type) : this.f177711a.m153625d().mo152775o().m152439Z();
            Intrinsics.m151743i(simpleTypeM152432R, "{\n                val pr…ns.unitType\n            }");
            return simpleTypeM152432R;
        }
        if (javaType instanceof JavaClassifierType) {
            return m153861m((JavaClassifierType) javaType, attr);
        }
        if (javaType instanceof JavaArrayType) {
            return m153860l(this, (JavaArrayType) javaType, attr, false, 4, null);
        }
        if (javaType instanceof JavaWildcardType) {
            JavaType javaTypeMo153309r = ((JavaWildcardType) javaType).mo153309r();
            if (javaTypeMo153309r != null && (kotlinTypeM153865o = m153865o(javaTypeMo153309r, attr)) != null) {
                return kotlinTypeM153865o;
            }
            SimpleType simpleTypeM152457y = this.f177711a.m153625d().mo152775o().m152457y();
            Intrinsics.m151743i(simpleTypeM152457y, "c.module.builtIns.defaultBound");
            return simpleTypeM152457y;
        }
        if (javaType == null) {
            SimpleType simpleTypeM152457y2 = this.f177711a.m153625d().mo152775o().m152457y();
            Intrinsics.m151743i(simpleTypeM152457y2, "c.module.builtIns.defaultBound");
            return simpleTypeM152457y2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + javaType);
    }
}
