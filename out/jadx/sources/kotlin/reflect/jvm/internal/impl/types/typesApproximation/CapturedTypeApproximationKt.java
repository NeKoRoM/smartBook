package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class CapturedTypeApproximationKt {

    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f180102a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f180102a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ApproximationBounds m157634a(KotlinType type) {
        Object objM157638e;
        Intrinsics.m151744j(type, "type");
        if (FlexibleTypesKt.m157203b(type)) {
            ApproximationBounds approximationBoundsM157634a = m157634a(FlexibleTypesKt.m157204c(type));
            ApproximationBounds approximationBoundsM157634a2 = m157634a(FlexibleTypesKt.m157205d(type));
            return new ApproximationBounds(TypeWithEnhancementKt.m157412b(KotlinTypeFactory.m157223d(FlexibleTypesKt.m157204c((KotlinType) approximationBoundsM157634a.m157632c()), FlexibleTypesKt.m157205d((KotlinType) approximationBoundsM157634a2.m157632c())), type), TypeWithEnhancementKt.m157412b(KotlinTypeFactory.m157223d(FlexibleTypesKt.m157204c((KotlinType) approximationBoundsM157634a.m157633d()), FlexibleTypesKt.m157205d((KotlinType) approximationBoundsM157634a2.m157633d())), type));
        }
        TypeConstructor typeConstructorMo156539J0 = type.mo156539J0();
        if (CapturedTypeConstructorKt.m156551d(type)) {
            Intrinsics.m151742h(typeConstructorMo156539J0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            TypeProjection typeProjectionMo156543c = ((CapturedTypeConstructor) typeConstructorMo156539J0).mo156543c();
            KotlinType type2 = typeProjectionMo156543c.getType();
            Intrinsics.m151743i(type2, "typeProjection.type");
            KotlinType kotlinTypeM157635b = m157635b(type2, type);
            int i3 = WhenMappings.f180102a[typeProjectionMo156543c.mo157264c().ordinal()];
            if (i3 == 2) {
                SimpleType simpleTypeM152426I = TypeUtilsKt.m157608i(type).m152426I();
                Intrinsics.m151743i(simpleTypeM152426I, "type.builtIns.nullableAnyType");
                return new ApproximationBounds(kotlinTypeM157635b, simpleTypeM152426I);
            }
            if (i3 == 3) {
                SimpleType simpleTypeM152425H = TypeUtilsKt.m157608i(type).m152425H();
                Intrinsics.m151743i(simpleTypeM152425H, "type.builtIns.nothingType");
                return new ApproximationBounds(m157635b(simpleTypeM152425H, type), kotlinTypeM157635b);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + typeProjectionMo156543c);
        }
        if (type.mo156537H0().isEmpty() || type.mo156537H0().size() != typeConstructorMo156539J0.getParameters().size()) {
            return new ApproximationBounds(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listMo156537H0 = type.mo156537H0();
        List parameters = typeConstructorMo156539J0.getParameters();
        Intrinsics.m151743i(parameters, "typeConstructor.parameters");
        for (Pair pair : CollectionsKt.m151157y1(listMo156537H0, parameters)) {
            TypeProjection typeProjection = (TypeProjection) pair.getFirst();
            TypeParameterDescriptor typeParameter = (TypeParameterDescriptor) pair.getSecond();
            Intrinsics.m151743i(typeParameter, "typeParameter");
            TypeArgument typeArgumentM157640g = m157640g(typeProjection, typeParameter);
            if (typeProjection.mo157263b()) {
                arrayList.add(typeArgumentM157640g);
                arrayList2.add(typeArgumentM157640g);
            } else {
                ApproximationBounds approximationBoundsM157637d = m157637d(typeArgumentM157640g);
                TypeArgument typeArgument = (TypeArgument) approximationBoundsM157637d.m157630a();
                TypeArgument typeArgument2 = (TypeArgument) approximationBoundsM157637d.m157631b();
                arrayList.add(typeArgument);
                arrayList2.add(typeArgument2);
            }
        }
        boolean z2 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((TypeArgument) it.next()).m157648d()) {
                    z2 = true;
                    break;
                }
            }
        }
        if (z2) {
            objM157638e = TypeUtilsKt.m157608i(type).m152425H();
            Intrinsics.m151743i(objM157638e, "type.builtIns.nothingType");
        } else {
            objM157638e = m157638e(type, arrayList);
        }
        return new ApproximationBounds(objM157638e, m157638e(type, arrayList2));
    }

    /* JADX INFO: renamed from: b */
    private static final KotlinType m157635b(KotlinType kotlinType, KotlinType kotlinType2) {
        KotlinType kotlinTypeM157402q = TypeUtils.m157402q(kotlinType, kotlinType2.mo153952K0());
        Intrinsics.m151743i(kotlinTypeM157402q, "makeNullableIfNeeded(this, type.isMarkedNullable)");
        return kotlinTypeM157402q;
    }

    /* JADX INFO: renamed from: c */
    public static final TypeProjection m157636c(TypeProjection typeProjection, boolean z2) {
        if (typeProjection == null) {
            return null;
        }
        if (typeProjection.mo157263b()) {
            return typeProjection;
        }
        KotlinType type = typeProjection.getType();
        Intrinsics.m151743i(type, "typeProjection.type");
        if (!TypeUtils.m157388c(type, new Function1<UnwrappedType, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt$approximateCapturedTypesIfNecessary$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(UnwrappedType it) {
                Intrinsics.m151743i(it, "it");
                return Boolean.valueOf(CapturedTypeConstructorKt.m156551d(it));
            }
        })) {
            return typeProjection;
        }
        Variance varianceMo157264c = typeProjection.mo157264c();
        Intrinsics.m151743i(varianceMo157264c, "typeProjection.projectionKind");
        if (varianceMo157264c == Variance.OUT_VARIANCE) {
            return new TypeProjectionImpl(varianceMo157264c, (KotlinType) m157634a(type).m157633d());
        }
        return z2 ? new TypeProjectionImpl(varianceMo157264c, (KotlinType) m157634a(type).m157632c()) : m157639f(typeProjection);
    }

    /* JADX INFO: renamed from: d */
    private static final ApproximationBounds m157637d(TypeArgument typeArgument) {
        ApproximationBounds approximationBoundsM157634a = m157634a(typeArgument.m157645a());
        KotlinType kotlinType = (KotlinType) approximationBoundsM157634a.m157630a();
        KotlinType kotlinType2 = (KotlinType) approximationBoundsM157634a.m157631b();
        ApproximationBounds approximationBoundsM157634a2 = m157634a(typeArgument.m157646b());
        return new ApproximationBounds(new TypeArgument(typeArgument.m157647c(), kotlinType2, (KotlinType) approximationBoundsM157634a2.m157630a()), new TypeArgument(typeArgument.m157647c(), kotlinType, (KotlinType) approximationBoundsM157634a2.m157631b()));
    }

    /* JADX INFO: renamed from: e */
    private static final KotlinType m157638e(KotlinType kotlinType, List list) {
        kotlinType.mo156537H0().size();
        list.size();
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(m157641h((TypeArgument) it.next()));
        }
        return TypeSubstitutionKt.m157360e(kotlinType, arrayList, null, null, 6, null);
    }

    /* JADX INFO: renamed from: f */
    private static final TypeProjection m157639f(TypeProjection typeProjection) {
        TypeSubstitutor typeSubstitutorM157368g = TypeSubstitutor.m157368g(new TypeConstructorSubstitution() { // from class: kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt$substituteCapturedTypesWithProjections$typeSubstitutor$1
            @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution
            /* JADX INFO: renamed from: k */
            public TypeProjection mo157270k(TypeConstructor key) {
                Intrinsics.m151744j(key, "key");
                CapturedTypeConstructor capturedTypeConstructor = key instanceof CapturedTypeConstructor ? (CapturedTypeConstructor) key : null;
                if (capturedTypeConstructor == null) {
                    return null;
                }
                return capturedTypeConstructor.mo156543c().mo157263b() ? new TypeProjectionImpl(Variance.OUT_VARIANCE, capturedTypeConstructor.mo156543c().getType()) : capturedTypeConstructor.mo156543c();
            }
        });
        Intrinsics.m151743i(typeSubstitutorM157368g, "create(object : TypeCons…ojection\n        }\n    })");
        return typeSubstitutorM157368g.m157382t(typeProjection);
    }

    /* JADX INFO: renamed from: g */
    private static final TypeArgument m157640g(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor) {
        int i3 = WhenMappings.f180102a[TypeSubstitutor.m157364c(typeParameterDescriptor.mo152677j(), typeProjection).ordinal()];
        if (i3 == 1) {
            KotlinType type = typeProjection.getType();
            Intrinsics.m151743i(type, "type");
            KotlinType type2 = typeProjection.getType();
            Intrinsics.m151743i(type2, "type");
            return new TypeArgument(typeParameterDescriptor, type, type2);
        }
        if (i3 == 2) {
            KotlinType type3 = typeProjection.getType();
            Intrinsics.m151743i(type3, "type");
            SimpleType simpleTypeM152426I = DescriptorUtilsKt.m156621j(typeParameterDescriptor).m152426I();
            Intrinsics.m151743i(simpleTypeM152426I, "typeParameter.builtIns.nullableAnyType");
            return new TypeArgument(typeParameterDescriptor, type3, simpleTypeM152426I);
        }
        if (i3 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        SimpleType simpleTypeM152425H = DescriptorUtilsKt.m156621j(typeParameterDescriptor).m152425H();
        Intrinsics.m151743i(simpleTypeM152425H, "typeParameter.builtIns.nothingType");
        KotlinType type4 = typeProjection.getType();
        Intrinsics.m151743i(type4, "type");
        return new TypeArgument(typeParameterDescriptor, simpleTypeM152425H, type4);
    }

    /* JADX INFO: renamed from: h */
    private static final TypeProjection m157641h(TypeArgument typeArgument) {
        typeArgument.m157648d();
        if (!Intrinsics.m151739e(typeArgument.m157645a(), typeArgument.m157646b())) {
            Variance varianceMo152677j = typeArgument.m157647c().mo152677j();
            Variance variance = Variance.IN_VARIANCE;
            if (varianceMo152677j != variance) {
                if ((!KotlinBuiltIns.m152403n0(typeArgument.m157645a()) || typeArgument.m157647c().mo152677j() == variance) && KotlinBuiltIns.m152406p0(typeArgument.m157646b())) {
                    return new TypeProjectionImpl(m157642i(typeArgument, variance), typeArgument.m157645a());
                }
                return new TypeProjectionImpl(m157642i(typeArgument, Variance.OUT_VARIANCE), typeArgument.m157646b());
            }
        }
        return new TypeProjectionImpl(typeArgument.m157645a());
    }

    /* JADX INFO: renamed from: i */
    private static final Variance m157642i(TypeArgument typeArgument, Variance variance) {
        return variance == typeArgument.m157647c().mo152677j() ? Variance.INVARIANT : variance;
    }
}
