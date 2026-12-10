package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class JavaTypeEnhancement {

    /* JADX INFO: renamed from: a */
    private final JavaResolverSettings f177746a;

    /* JADX INFO: loaded from: classes3.dex */
    private static final class Result {

        /* JADX INFO: renamed from: a */
        private final KotlinType f177747a;

        /* JADX INFO: renamed from: b */
        private final int f177748b;

        public Result(KotlinType kotlinType, int i3) {
            this.f177747a = kotlinType;
            this.f177748b = i3;
        }

        /* JADX INFO: renamed from: a */
        public final int m153938a() {
            return this.f177748b;
        }

        /* JADX INFO: renamed from: b */
        public final KotlinType m153939b() {
            return this.f177747a;
        }
    }

    private static final class SimpleResult {

        /* JADX INFO: renamed from: a */
        private final SimpleType f177749a;

        /* JADX INFO: renamed from: b */
        private final int f177750b;

        /* JADX INFO: renamed from: c */
        private final boolean f177751c;

        public SimpleResult(SimpleType simpleType, int i3, boolean z2) {
            this.f177749a = simpleType;
            this.f177750b = i3;
            this.f177751c = z2;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m153940a() {
            return this.f177751c;
        }

        /* JADX INFO: renamed from: b */
        public final int m153941b() {
            return this.f177750b;
        }

        /* JADX INFO: renamed from: c */
        public final SimpleType m153942c() {
            return this.f177749a;
        }
    }

    public JavaTypeEnhancement(JavaResolverSettings javaResolverSettings) {
        Intrinsics.m151744j(javaResolverSettings, "javaResolverSettings");
        this.f177746a = javaResolverSettings;
    }

    /* JADX INFO: renamed from: b */
    private final SimpleResult m153933b(SimpleType simpleType, Function1 function1, int i3, TypeComponentPosition typeComponentPosition, boolean z2, boolean z3) {
        ClassifierDescriptor classifierDescriptorMo152538d;
        TypeConstructor typeConstructorMo156539J0;
        boolean z4;
        Result result;
        TypeProjection typeProjectionM157404s;
        Function1 function2 = function1;
        boolean zM154028a = TypeComponentPositionKt.m154028a(typeComponentPosition);
        boolean z5 = (z3 && z2) ? false : true;
        KotlinType kotlinType = null;
        if ((zM154028a || !simpleType.mo156537H0().isEmpty()) && (classifierDescriptorMo152538d = simpleType.mo156539J0().mo152538d()) != null) {
            JavaTypeQualifiers javaTypeQualifiers = (JavaTypeQualifiers) function2.invoke(Integer.valueOf(i3));
            ClassifierDescriptor classifierDescriptorM154035f = TypeEnhancementKt.m154035f(classifierDescriptorMo152538d, javaTypeQualifiers, typeComponentPosition);
            Boolean boolM154037h = TypeEnhancementKt.m154037h(javaTypeQualifiers, typeComponentPosition);
            if (classifierDescriptorM154035f == null || (typeConstructorMo156539J0 = classifierDescriptorM154035f.mo152527m()) == null) {
                typeConstructorMo156539J0 = simpleType.mo156539J0();
            }
            TypeConstructor typeConstructor = typeConstructorMo156539J0;
            Intrinsics.m151743i(typeConstructor, "enhancedClassifier?.typeConstructor ?: constructor");
            int iM153938a = i3 + 1;
            List listMo156537H0 = simpleType.mo156537H0();
            List parameters = typeConstructor.getParameters();
            Intrinsics.m151743i(parameters, "typeConstructor.parameters");
            List list = parameters;
            Iterator it = listMo156537H0.iterator();
            Iterator it2 = list.iterator();
            ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.m151055y(listMo156537H0, 10), CollectionsKt.m151055y(list, 10)));
            while (it.hasNext() && it2.hasNext()) {
                Object next = it.next();
                TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) it2.next();
                TypeProjection typeProjection = (TypeProjection) next;
                if (z5) {
                    z4 = z5;
                    if (!typeProjection.mo157263b()) {
                        result = m153935d(typeProjection.getType().mo157219M0(), function2, iM153938a, z3);
                    } else if (((JavaTypeQualifiers) function2.invoke(Integer.valueOf(iM153938a))).m153946d() == NullabilityQualifier.FORCE_FLEXIBILITY) {
                        UnwrappedType unwrappedTypeMo157219M0 = typeProjection.getType().mo157219M0();
                        result = new Result(KotlinTypeFactory.m157223d(FlexibleTypesKt.m157204c(unwrappedTypeMo157219M0).mo153881N0(false), FlexibleTypesKt.m157205d(unwrappedTypeMo157219M0).mo153881N0(true)), 1);
                    } else {
                        result = new Result(null, 1);
                    }
                } else {
                    z4 = z5;
                    result = new Result(kotlinType, 0);
                }
                iM153938a += result.m153938a();
                if (result.m153939b() != null) {
                    KotlinType kotlinTypeM153939b = result.m153939b();
                    Variance varianceMo157264c = typeProjection.mo157264c();
                    Intrinsics.m151743i(varianceMo157264c, "arg.projectionKind");
                    typeProjectionM157404s = TypeUtilsKt.m157605f(kotlinTypeM153939b, varianceMo157264c, typeParameterDescriptor);
                } else if (classifierDescriptorM154035f == null || typeProjection.mo157263b()) {
                    typeProjectionM157404s = classifierDescriptorM154035f != null ? TypeUtils.m157404s(typeParameterDescriptor) : null;
                } else {
                    KotlinType type = typeProjection.getType();
                    Intrinsics.m151743i(type, "arg.type");
                    Variance varianceMo157264c2 = typeProjection.mo157264c();
                    Intrinsics.m151743i(varianceMo157264c2, "arg.projectionKind");
                    typeProjectionM157404s = TypeUtilsKt.m157605f(type, varianceMo157264c2, typeParameterDescriptor);
                }
                arrayList.add(typeProjectionM157404s);
                function2 = function1;
                z5 = z4;
                kotlinType = null;
            }
            int i4 = iM153938a - i3;
            if (classifierDescriptorM154035f == null && boolM154037h == null) {
                if (!arrayList.isEmpty()) {
                    Iterator it3 = arrayList.iterator();
                    do {
                        if (it3.hasNext()) {
                        }
                    } while (((TypeProjection) it3.next()) == null);
                }
                return new SimpleResult(null, i4, false);
            }
            Annotations annotations = simpleType.getAnnotations();
            EnhancedTypeAnnotations enhancedTypeAnnotations = TypeEnhancementKt.f177832b;
            if (classifierDescriptorM154035f == null) {
                enhancedTypeAnnotations = null;
            }
            boolean z6 = false;
            TypeAttributes typeAttributesM157308b = TypeAttributesKt.m157308b(TypeEnhancementKt.m154034e(CollectionsKt.m151047s(annotations, enhancedTypeAnnotations, boolM154037h != null ? TypeEnhancementKt.m154036g() : null)));
            List listMo156537H1 = simpleType.mo156537H0();
            Iterator it4 = arrayList.iterator();
            Iterator it5 = listMo156537H1.iterator();
            ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt.m151055y(arrayList, 10), CollectionsKt.m151055y(listMo156537H1, 10)));
            while (it4.hasNext() && it5.hasNext()) {
                Object next2 = it4.next();
                TypeProjection typeProjection2 = (TypeProjection) it5.next();
                TypeProjection typeProjection3 = (TypeProjection) next2;
                if (typeProjection3 != null) {
                    typeProjection2 = typeProjection3;
                }
                arrayList2.add(typeProjection2);
            }
            SimpleType simpleTypeM157229j = KotlinTypeFactory.m157229j(typeAttributesM157308b, typeConstructor, arrayList2, boolM154037h != null ? boolM154037h.booleanValue() : simpleType.mo153952K0(), null, 16, null);
            if (javaTypeQualifiers.m153944b()) {
                simpleTypeM157229j = m153936e(simpleTypeM157229j);
            }
            if (boolM154037h != null && javaTypeQualifiers.m153947e()) {
                z6 = true;
            }
            return new SimpleResult(simpleTypeM157229j, i4, z6);
        }
        return new SimpleResult(null, 1, false);
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ SimpleResult m153934c(JavaTypeEnhancement javaTypeEnhancement, SimpleType simpleType, Function1 function1, int i3, TypeComponentPosition typeComponentPosition, boolean z2, boolean z3, int i4, Object obj) {
        return javaTypeEnhancement.m153933b(simpleType, function1, i3, typeComponentPosition, (i4 & 8) != 0 ? false : z2, (i4 & 16) != 0 ? false : z3);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0098  */
    /* JADX INFO: renamed from: d */
    private final Result m153935d(UnwrappedType unwrappedType, Function1 function1, int i3, boolean z2) {
        KotlinType kotlinTypeM153942c;
        KotlinType kotlinTypeM157414d = null;
        if (KotlinTypeKt.m157237a(unwrappedType)) {
            return new Result(null, 1);
        }
        if (!(unwrappedType instanceof FlexibleType)) {
            if (!(unwrappedType instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            SimpleResult simpleResultM153934c = m153934c(this, (SimpleType) unwrappedType, function1, i3, TypeComponentPosition.INFLEXIBLE, false, z2, 8, null);
            return new Result(simpleResultM153934c.m153940a() ? TypeWithEnhancementKt.m157414d(unwrappedType, simpleResultM153934c.m153942c()) : simpleResultM153934c.m153942c(), simpleResultM153934c.m153941b());
        }
        boolean z3 = unwrappedType instanceof RawType;
        FlexibleType flexibleType = (FlexibleType) unwrappedType;
        SimpleResult simpleResultM153933b = m153933b(flexibleType.m157194R0(), function1, i3, TypeComponentPosition.FLEXIBLE_LOWER, z3, z2);
        SimpleResult simpleResultM153933b2 = m153933b(flexibleType.m157195S0(), function1, i3, TypeComponentPosition.FLEXIBLE_UPPER, z3, z2);
        simpleResultM153933b.m153941b();
        simpleResultM153933b2.m153941b();
        if (simpleResultM153933b.m153942c() != null || simpleResultM153933b2.m153942c() != null) {
            if (simpleResultM153933b.m153940a() || simpleResultM153933b2.m153940a()) {
                SimpleType simpleTypeM153942c = simpleResultM153933b2.m153942c();
                if (simpleTypeM153942c == null) {
                    kotlinTypeM153942c = simpleResultM153933b.m153942c();
                    Intrinsics.m151741g(kotlinTypeM153942c);
                } else {
                    SimpleType simpleTypeM153942c2 = simpleResultM153933b.m153942c();
                    if (simpleTypeM153942c2 == null) {
                        simpleTypeM153942c2 = simpleTypeM153942c;
                    }
                    kotlinTypeM153942c = KotlinTypeFactory.m157223d(simpleTypeM153942c2, simpleTypeM153942c);
                    if (kotlinTypeM153942c == null) {
                        kotlinTypeM153942c = simpleResultM153933b.m153942c();
                        Intrinsics.m151741g(kotlinTypeM153942c);
                    }
                }
                kotlinTypeM157414d = TypeWithEnhancementKt.m157414d(unwrappedType, kotlinTypeM153942c);
            } else if (z3) {
                SimpleType simpleTypeM153942c3 = simpleResultM153933b.m153942c();
                if (simpleTypeM153942c3 == null) {
                    simpleTypeM153942c3 = flexibleType.m157194R0();
                }
                SimpleType simpleTypeM153942c4 = simpleResultM153933b2.m153942c();
                if (simpleTypeM153942c4 == null) {
                    simpleTypeM153942c4 = flexibleType.m157195S0();
                }
                kotlinTypeM157414d = new RawTypeImpl(simpleTypeM153942c3, simpleTypeM153942c4);
            } else {
                SimpleType simpleTypeM153942c5 = simpleResultM153933b.m153942c();
                if (simpleTypeM153942c5 == null) {
                    simpleTypeM153942c5 = flexibleType.m157194R0();
                }
                SimpleType simpleTypeM153942c6 = simpleResultM153933b2.m153942c();
                if (simpleTypeM153942c6 == null) {
                    simpleTypeM153942c6 = flexibleType.m157195S0();
                }
                kotlinTypeM157414d = KotlinTypeFactory.m157223d(simpleTypeM153942c5, simpleTypeM153942c6);
            }
        }
        return new Result(kotlinTypeM157414d, simpleResultM153933b.m153941b());
    }

    /* JADX INFO: renamed from: e */
    private final SimpleType m153936e(SimpleType simpleType) {
        return this.f177746a.mo153610a() ? SpecialTypesKt.m157258h(simpleType, true) : new NotNullTypeParameterImpl(simpleType);
    }

    /* JADX INFO: renamed from: a */
    public final KotlinType m153937a(KotlinType kotlinType, Function1 qualifiers, boolean z2) {
        Intrinsics.m151744j(kotlinType, "<this>");
        Intrinsics.m151744j(qualifiers, "qualifiers");
        return m153935d(kotlinType.mo157219M0(), qualifiers, 0, z2).m153939b();
    }
}
