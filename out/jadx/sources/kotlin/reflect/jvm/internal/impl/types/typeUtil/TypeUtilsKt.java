package kotlin.reflect.jvm.internal.impl.types.typeUtil;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.AbstractStubType;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class TypeUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final TypeProjection m157600a(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return new TypeProjectionImpl(kotlinType);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m157601b(KotlinType kotlinType, Function1 predicate) {
        Intrinsics.m151744j(kotlinType, "<this>");
        Intrinsics.m151744j(predicate, "predicate");
        return TypeUtils.m157388c(kotlinType, predicate);
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m157602c(KotlinType kotlinType, TypeConstructor typeConstructor, Set set) {
        boolean zM157602c;
        if (Intrinsics.m151739e(kotlinType.mo156539J0(), typeConstructor)) {
            return true;
        }
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorMo152538d instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo152538d : null;
        List listMo152533s = classifierDescriptorWithTypeParameters != null ? classifierDescriptorWithTypeParameters.mo152533s() : null;
        Iterable<IndexedValue> iterableX1 = CollectionsKt.m151155x1(kotlinType.mo156537H0());
        if (!(iterableX1 instanceof Collection) || !((Collection) iterableX1).isEmpty()) {
            for (IndexedValue indexedValue : iterableX1) {
                int index = indexedValue.getIndex();
                TypeProjection typeProjection = (TypeProjection) indexedValue.getValue();
                TypeParameterDescriptor typeParameterDescriptor = listMo152533s != null ? (TypeParameterDescriptor) CollectionsKt.m151154x0(listMo152533s, index) : null;
                if ((typeParameterDescriptor == null || set == null || !set.contains(typeParameterDescriptor)) && !typeProjection.mo157263b()) {
                    KotlinType type = typeProjection.getType();
                    Intrinsics.m151743i(type, "argument.type");
                    zM157602c = m157602c(type, typeConstructor, set);
                } else {
                    zM157602c = false;
                }
                if (zM157602c) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m157603d(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return m157601b(kotlinType, new Function1<UnwrappedType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt$containsTypeAliasParameters$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(UnwrappedType it) {
                Intrinsics.m151744j(it, "it");
                ClassifierDescriptor classifierDescriptorMo152538d = it.mo156539J0().mo152538d();
                return Boolean.valueOf(classifierDescriptorMo152538d != null ? TypeUtilsKt.m157618s(classifierDescriptorMo152538d) : false);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m157604e(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return TypeUtils.m157388c(kotlinType, new Function1<UnwrappedType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt$containsTypeParameter$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(UnwrappedType unwrappedType) {
                return Boolean.valueOf(TypeUtils.m157398m(unwrappedType));
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static final TypeProjection m157605f(KotlinType type, Variance projectionKind, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(projectionKind, "projectionKind");
        if ((typeParameterDescriptor != null ? typeParameterDescriptor.mo152677j() : null) == projectionKind) {
            projectionKind = Variance.INVARIANT;
        }
        return new TypeProjectionImpl(projectionKind, type);
    }

    /* JADX INFO: renamed from: g */
    public static final Set m157606g(KotlinType kotlinType, Set set) {
        Intrinsics.m151744j(kotlinType, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m157607h(kotlinType, kotlinType, linkedHashSet, set);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: h */
    private static final void m157607h(KotlinType kotlinType, KotlinType kotlinType2, Set set, Set set2) {
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        if (classifierDescriptorMo152538d instanceof TypeParameterDescriptor) {
            if (!Intrinsics.m151739e(kotlinType.mo156539J0(), kotlinType2.mo156539J0())) {
                set.add(classifierDescriptorMo152538d);
                return;
            }
            for (KotlinType upperBound : ((TypeParameterDescriptor) classifierDescriptorMo152538d).getUpperBounds()) {
                Intrinsics.m151743i(upperBound, "upperBound");
                m157607h(upperBound, kotlinType2, set, set2);
            }
            return;
        }
        ClassifierDescriptor classifierDescriptorMo152538d2 = kotlinType.mo156539J0().mo152538d();
        ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters = classifierDescriptorMo152538d2 instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo152538d2 : null;
        List listMo152533s = classifierDescriptorWithTypeParameters != null ? classifierDescriptorWithTypeParameters.mo152533s() : null;
        int i3 = 0;
        for (TypeProjection typeProjection : kotlinType.mo156537H0()) {
            int i4 = i3 + 1;
            TypeParameterDescriptor typeParameterDescriptor = listMo152533s != null ? (TypeParameterDescriptor) CollectionsKt.m151154x0(listMo152533s, i3) : null;
            if ((typeParameterDescriptor == null || set2 == null || !set2.contains(typeParameterDescriptor)) && !typeProjection.mo157263b() && !CollectionsKt.m151126j0(set, typeProjection.getType().mo156539J0().mo152538d()) && !Intrinsics.m151739e(typeProjection.getType().mo156539J0(), kotlinType2.mo156539J0())) {
                KotlinType type = typeProjection.getType();
                Intrinsics.m151743i(type, "argument.type");
                m157607h(type, kotlinType2, set, set2);
            }
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final KotlinBuiltIns m157608i(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        KotlinBuiltIns kotlinBuiltInsMo152898o = kotlinType.mo156539J0().mo152898o();
        Intrinsics.m151743i(kotlinBuiltInsMo152898o, "constructor.builtIns");
        return kotlinBuiltInsMo152898o;
    }

    /* JADX INFO: renamed from: j */
    public static final KotlinType m157609j(TypeParameterDescriptor typeParameterDescriptor) {
        Object obj;
        Intrinsics.m151744j(typeParameterDescriptor, "<this>");
        List upperBounds = typeParameterDescriptor.getUpperBounds();
        Intrinsics.m151743i(upperBounds, "upperBounds");
        upperBounds.isEmpty();
        List upperBounds2 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.m151743i(upperBounds2, "upperBounds");
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ClassifierDescriptor classifierDescriptorMo152538d = ((KotlinType) next).mo156539J0().mo152538d();
            ClassDescriptor classDescriptor = classifierDescriptorMo152538d instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo152538d : null;
            if (classDescriptor != null && classDescriptor.getKind() != ClassKind.INTERFACE && classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        KotlinType kotlinType = (KotlinType) obj;
        if (kotlinType != null) {
            return kotlinType;
        }
        List upperBounds3 = typeParameterDescriptor.getUpperBounds();
        Intrinsics.m151743i(upperBounds3, "upperBounds");
        Object objU0 = CollectionsKt.m151148u0(upperBounds3);
        Intrinsics.m151743i(objU0, "upperBounds.first()");
        return (KotlinType) objU0;
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m157610k(TypeParameterDescriptor typeParameter) {
        Intrinsics.m151744j(typeParameter, "typeParameter");
        return m157612m(typeParameter, null, null, 6, null);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m157611l(TypeParameterDescriptor typeParameter, TypeConstructor typeConstructor, Set set) {
        Intrinsics.m151744j(typeParameter, "typeParameter");
        List upperBounds = typeParameter.getUpperBounds();
        Intrinsics.m151743i(upperBounds, "typeParameter.upperBounds");
        List<KotlinType> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (KotlinType upperBound : list) {
            Intrinsics.m151743i(upperBound, "upperBound");
            if (m157602c(upperBound, typeParameter.mo152678r().mo156539J0(), set) && (typeConstructor == null || Intrinsics.m151739e(upperBound.mo156539J0(), typeConstructor))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ boolean m157612m(TypeParameterDescriptor typeParameterDescriptor, TypeConstructor typeConstructor, Set set, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            typeConstructor = null;
        }
        if ((i3 & 4) != 0) {
            set = null;
        }
        return m157611l(typeParameterDescriptor, typeConstructor, set);
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m157613n(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return KotlinBuiltIns.m152395f0(kotlinType);
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m157614o(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return KotlinBuiltIns.m152403n0(kotlinType);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m157615p(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return (kotlinType instanceof AbstractStubType) || ((kotlinType instanceof DefinitelyNotNullType) && (((DefinitelyNotNullType) kotlinType).m157173V0() instanceof AbstractStubType));
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m157616q(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return (kotlinType instanceof StubTypeForBuilderInference) || ((kotlinType instanceof DefinitelyNotNullType) && (((DefinitelyNotNullType) kotlinType).m157173V0() instanceof StubTypeForBuilderInference));
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m157617r(KotlinType kotlinType, KotlinType superType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        Intrinsics.m151744j(superType, "superType");
        return KotlinTypeChecker.f179909a.mo157493d(kotlinType, superType);
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m157618s(ClassifierDescriptor classifierDescriptor) {
        Intrinsics.m151744j(classifierDescriptor, "<this>");
        return (classifierDescriptor instanceof TypeParameterDescriptor) && (((TypeParameterDescriptor) classifierDescriptor).mo152520b() instanceof TypeAliasDescriptor);
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m157619t(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return TypeUtils.m157398m(kotlinType);
    }

    /* JADX INFO: renamed from: u */
    public static final boolean m157620u(KotlinType type) {
        Intrinsics.m151744j(type, "type");
        return (type instanceof ErrorType) && ((ErrorType) type).m157567T0().m157574c();
    }

    /* JADX INFO: renamed from: v */
    public static final KotlinType m157621v(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        KotlinType kotlinTypeM157399n = TypeUtils.m157399n(kotlinType);
        Intrinsics.m151743i(kotlinTypeM157399n, "makeNotNullable(this)");
        return kotlinTypeM157399n;
    }

    /* JADX INFO: renamed from: w */
    public static final KotlinType m157622w(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        KotlinType kotlinTypeM157400o = TypeUtils.m157400o(kotlinType);
        Intrinsics.m151743i(kotlinTypeM157400o, "makeNullable(this)");
        return kotlinTypeM157400o;
    }

    /* JADX INFO: renamed from: x */
    public static final KotlinType m157623x(KotlinType kotlinType, Annotations newAnnotations) {
        Intrinsics.m151744j(kotlinType, "<this>");
        Intrinsics.m151744j(newAnnotations, "newAnnotations");
        return (kotlinType.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? kotlinType : kotlinType.mo157219M0().mo153883P0(TypeAttributesKt.m157307a(kotlinType.mo156538I0(), newAnnotations));
    }

    /* JADX INFO: renamed from: y */
    public static final KotlinType m157624y(KotlinType kotlinType) {
        UnwrappedType unwrappedTypeM157361f;
        Intrinsics.m151744j(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
        if (unwrappedTypeMo157219M0 instanceof FlexibleType) {
            FlexibleType flexibleType = (FlexibleType) unwrappedTypeMo157219M0;
            SimpleType simpleTypeM157194R0 = flexibleType.m157194R0();
            if (!simpleTypeM157194R0.mo156539J0().getParameters().isEmpty() && simpleTypeM157194R0.mo156539J0().mo152538d() != null) {
                List parameters = simpleTypeM157194R0.mo156539J0().getParameters();
                Intrinsics.m151743i(parameters, "constructor.parameters");
                List list = parameters;
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new StarProjectionImpl((TypeParameterDescriptor) it.next()));
                }
                simpleTypeM157194R0 = TypeSubstitutionKt.m157361f(simpleTypeM157194R0, arrayList, null, 2, null);
            }
            SimpleType simpleTypeM157195S0 = flexibleType.m157195S0();
            if (!simpleTypeM157195S0.mo156539J0().getParameters().isEmpty() && simpleTypeM157195S0.mo156539J0().mo152538d() != null) {
                List parameters2 = simpleTypeM157195S0.mo156539J0().getParameters();
                Intrinsics.m151743i(parameters2, "constructor.parameters");
                List list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new StarProjectionImpl((TypeParameterDescriptor) it2.next()));
                }
                simpleTypeM157195S0 = TypeSubstitutionKt.m157361f(simpleTypeM157195S0, arrayList2, null, 2, null);
            }
            unwrappedTypeM157361f = KotlinTypeFactory.m157223d(simpleTypeM157194R0, simpleTypeM157195S0);
        } else {
            if (!(unwrappedTypeMo157219M0 instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            SimpleType simpleType = (SimpleType) unwrappedTypeMo157219M0;
            boolean zIsEmpty = simpleType.mo156539J0().getParameters().isEmpty();
            unwrappedTypeM157361f = simpleType;
            if (!zIsEmpty) {
                ClassifierDescriptor classifierDescriptorMo152538d = simpleType.mo156539J0().mo152538d();
                unwrappedTypeM157361f = simpleType;
                if (classifierDescriptorMo152538d != null) {
                    List parameters3 = simpleType.mo156539J0().getParameters();
                    Intrinsics.m151743i(parameters3, "constructor.parameters");
                    List list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new StarProjectionImpl((TypeParameterDescriptor) it3.next()));
                    }
                    unwrappedTypeM157361f = TypeSubstitutionKt.m157361f(simpleType, arrayList3, null, 2, null);
                }
            }
        }
        return TypeWithEnhancementKt.m157412b(unwrappedTypeM157361f, unwrappedTypeMo157219M0);
    }

    /* JADX INFO: renamed from: z */
    public static final boolean m157625z(KotlinType kotlinType) {
        Intrinsics.m151744j(kotlinType, "<this>");
        return m157601b(kotlinType, new Function1<UnwrappedType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt$requiresTypeAliasExpansion$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(UnwrappedType it) {
                Intrinsics.m151744j(it, "it");
                ClassifierDescriptor classifierDescriptorMo152538d = it.mo156539J0().mo152538d();
                boolean z2 = false;
                if (classifierDescriptorMo152538d != null && ((classifierDescriptorMo152538d instanceof TypeAliasDescriptor) || (classifierDescriptorMo152538d instanceof TypeParameterDescriptor))) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            }
        });
    }
}
