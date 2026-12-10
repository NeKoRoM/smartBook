package kotlin.reflect.jvm.internal.impl.types;

import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C14170v8;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;

/* JADX INFO: loaded from: classes5.dex */
public class TypeSubstitutor {

    /* JADX INFO: renamed from: b */
    public static final TypeSubstitutor f179884b = m157368g(TypeSubstitution.f179882b);

    /* JADX INFO: renamed from: a */
    private final TypeSubstitution f179885a;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor$2 */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class C250942 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f179886a;

        static {
            int[] iArr = new int[VarianceConflictType.values().length];
            f179886a = iArr;
            try {
                iArr[VarianceConflictType.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f179886a[VarianceConflictType.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f179886a[VarianceConflictType.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class SubstitutionException extends Exception {
        public SubstitutionException(String str) {
            super(str);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private enum VarianceConflictType {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    protected TypeSubstitutor(TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            m157362a(7);
        }
        this.f179885a = typeSubstitution;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:24:0x003b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m157362a(int i3) {
        String str;
        int i4;
        if (i3 != 1 && i3 != 2 && i3 != 8 && i3 != 34 && i3 != 37) {
            switch (i3) {
                default:
                    switch (i3) {
                        default:
                            switch (i3) {
                                default:
                                    switch (i3) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30:
                                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 1 && i3 != 2 && i3 != 8 && i3 != 34 && i3 != 37) {
            switch (i3) {
                default:
                    switch (i3) {
                        default:
                            switch (i3) {
                                default:
                                    switch (i3) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            i4 = 3;
                                            break;
                                    }
                                case 29:
                                case 30:
                                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                case 32:
                                    i4 = 2;
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i4 = 2;
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    i4 = 2;
                    break;
            }
        } else {
            i4 = 2;
        }
        Object[] objArr = new Object[i4];
        switch (i3) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = "context";
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case C24020c9.f164483J /* 35 */:
            case C24020c9.f164484K /* 38 */:
                objArr[0] = "typeParameterVariance";
                break;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                objArr[0] = "projectionKind";
                break;
        }
        if (i3 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i3 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i3 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i3 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i3 != 37) {
            switch (i3) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i3) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i3) {
                                case 29:
                                case 30:
                                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i3) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i3) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case C24020c9.f164483J /* 35 */:
            case 36:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 1 && i3 != 2 && i3 != 8 && i3 != 34 && i3 != 37) {
            switch (i3) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i3) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i3) {
                                case 29:
                                case 30:
                                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                case 32:
                                    break;
                                default:
                                    switch (i3) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    private static void m157363b(int i3, TypeProjection typeProjection, TypeSubstitution typeSubstitution) {
        if (i3 <= 100) {
            return;
        }
        throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + m157372o(typeProjection) + "; substitution: " + m157372o(typeSubstitution));
    }

    /* JADX INFO: renamed from: c */
    public static Variance m157364c(Variance variance, TypeProjection typeProjection) {
        if (variance == null) {
            m157362a(35);
        }
        if (typeProjection == null) {
            m157362a(36);
        }
        if (!typeProjection.mo157263b()) {
            return m157365d(variance, typeProjection.mo157264c());
        }
        Variance variance2 = Variance.OUT_VARIANCE;
        if (variance2 == null) {
            m157362a(37);
        }
        return variance2;
    }

    /* JADX INFO: renamed from: d */
    public static Variance m157365d(Variance variance, Variance variance2) {
        if (variance == null) {
            m157362a(38);
        }
        if (variance2 == null) {
            m157362a(39);
        }
        Variance variance3 = Variance.INVARIANT;
        if (variance == variance3) {
            if (variance2 == null) {
                m157362a(40);
            }
            return variance2;
        }
        if (variance2 == variance3) {
            if (variance == null) {
                m157362a(41);
            }
            return variance;
        }
        if (variance == variance2) {
            if (variance2 == null) {
                m157362a(42);
            }
            return variance2;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + variance + "' and projection kind '" + variance2 + "' cannot be combined");
    }

    /* JADX INFO: renamed from: e */
    private static VarianceConflictType m157366e(Variance variance, Variance variance2) {
        Variance variance3 = Variance.IN_VARIANCE;
        if (variance == variance3 && variance2 == Variance.OUT_VARIANCE) {
            return VarianceConflictType.OUT_IN_IN_POSITION;
        }
        return (variance == Variance.OUT_VARIANCE && variance2 == variance3) ? VarianceConflictType.IN_IN_OUT_POSITION : VarianceConflictType.NO_CONFLICT;
    }

    /* JADX INFO: renamed from: f */
    public static TypeSubstitutor m157367f(KotlinType kotlinType) {
        if (kotlinType == null) {
            m157362a(6);
        }
        return m157368g(TypeConstructorSubstitution.m157332i(kotlinType.mo156539J0(), kotlinType.mo156537H0()));
    }

    /* JADX INFO: renamed from: g */
    public static TypeSubstitutor m157368g(TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            m157362a(0);
        }
        return new TypeSubstitutor(typeSubstitution);
    }

    /* JADX INFO: renamed from: h */
    public static TypeSubstitutor m157369h(TypeSubstitution typeSubstitution, TypeSubstitution typeSubstitution2) {
        if (typeSubstitution == null) {
            m157362a(3);
        }
        if (typeSubstitution2 == null) {
            m157362a(4);
        }
        return m157368g(DisjointKeysUnionTypeSubstitution.m157185i(typeSubstitution, typeSubstitution2));
    }

    /* JADX INFO: renamed from: i */
    private static Annotations m157370i(Annotations annotations) {
        if (annotations == null) {
            m157362a(33);
        }
        return !annotations.mo152859X1(StandardNames.FqNames.f176525Q) ? annotations : new FilteredAnnotations(annotations, new Function1<FqName, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor.1
            /* JADX INFO: renamed from: b */
            private static /* synthetic */ void m157383b(int i3) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Boolean invoke(FqName fqName) {
                if (fqName == null) {
                    m157383b(0);
                }
                return Boolean.valueOf(!fqName.equals(StandardNames.FqNames.f176525Q));
            }
        });
    }

    /* JADX INFO: renamed from: l */
    private static TypeProjection m157371l(KotlinType kotlinType, TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor, TypeProjection typeProjection2) {
        if (kotlinType == null) {
            m157362a(26);
        }
        if (typeProjection == null) {
            m157362a(27);
        }
        if (typeProjection2 == null) {
            m157362a(28);
        }
        if (!kotlinType.getAnnotations().mo152859X1(StandardNames.FqNames.f176525Q)) {
            if (typeProjection == null) {
                m157362a(29);
            }
            return typeProjection;
        }
        TypeConstructor typeConstructorMo156539J0 = typeProjection.getType().mo156539J0();
        if (!(typeConstructorMo156539J0 instanceof NewCapturedTypeConstructor)) {
            return typeProjection;
        }
        TypeProjection typeProjectionMo156543c = ((NewCapturedTypeConstructor) typeConstructorMo156539J0).mo156543c();
        Variance varianceMo157264c = typeProjectionMo156543c.mo157264c();
        VarianceConflictType varianceConflictTypeM157366e = m157366e(typeProjection2.mo157264c(), varianceMo157264c);
        VarianceConflictType varianceConflictType = VarianceConflictType.OUT_IN_IN_POSITION;
        if (varianceConflictTypeM157366e == varianceConflictType) {
            return new TypeProjectionImpl(typeProjectionMo156543c.getType());
        }
        return (typeParameterDescriptor != null && m157366e(typeParameterDescriptor.mo152677j(), varianceMo157264c) == varianceConflictType) ? new TypeProjectionImpl(typeProjectionMo156543c.getType()) : typeProjection;
    }

    /* JADX INFO: renamed from: o */
    private static String m157372o(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (ExceptionUtilsKt.m157713a(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: renamed from: r */
    private TypeProjection m157373r(TypeProjection typeProjection, int i3) {
        KotlinType type = typeProjection.getType();
        Variance varianceMo157264c = typeProjection.mo157264c();
        if (type.mo156539J0().mo152538d() instanceof TypeParameterDescriptor) {
            return typeProjection;
        }
        SimpleType simpleTypeM157252b = SpecialTypesKt.m157252b(type);
        KotlinType kotlinTypeM157380p = simpleTypeM157252b != null ? m157378m().m157380p(simpleTypeM157252b, Variance.INVARIANT) : null;
        KotlinType kotlinTypeM157357b = TypeSubstitutionKt.m157357b(type, m157374s(type.mo156539J0().getParameters(), type.mo156537H0(), i3), this.f179885a.mo157180d(type.getAnnotations()));
        if ((kotlinTypeM157357b instanceof SimpleType) && (kotlinTypeM157380p instanceof SimpleType)) {
            kotlinTypeM157357b = SpecialTypesKt.m157260j((SimpleType) kotlinTypeM157357b, (SimpleType) kotlinTypeM157380p);
        }
        return new TypeProjectionImpl(varianceMo157264c, kotlinTypeM157357b);
    }

    /* JADX INFO: renamed from: s */
    private List m157374s(List list, List list2, int i3) throws SubstitutionException {
        ArrayList arrayList = new ArrayList(list.size());
        boolean z2 = false;
        for (int i4 = 0; i4 < list.size(); i4++) {
            TypeParameterDescriptor typeParameterDescriptor = (TypeParameterDescriptor) list.get(i4);
            TypeProjection typeProjection = (TypeProjection) list2.get(i4);
            TypeProjection typeProjectionM157375u = m157375u(typeProjection, typeParameterDescriptor, i3 + 1);
            int i5 = C250942.f179886a[m157366e(typeParameterDescriptor.mo152677j(), typeProjectionM157375u.mo157264c()).ordinal()];
            if (i5 == 1 || i5 == 2) {
                typeProjectionM157375u = TypeUtils.m157404s(typeParameterDescriptor);
            } else if (i5 == 3) {
                Variance varianceMo152677j = typeParameterDescriptor.mo152677j();
                Variance variance = Variance.INVARIANT;
                if (varianceMo152677j != variance && !typeProjectionM157375u.mo157263b()) {
                    typeProjectionM157375u = new TypeProjectionImpl(variance, typeProjectionM157375u.getType());
                }
            }
            if (typeProjectionM157375u != typeProjection) {
                z2 = true;
            }
            arrayList.add(typeProjectionM157375u);
        }
        return !z2 ? list2 : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: u */
    private TypeProjection m157375u(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor, int i3) throws SubstitutionException {
        if (typeProjection == null) {
            m157362a(18);
        }
        m157363b(i3, typeProjection, this.f179885a);
        if (typeProjection.mo157263b()) {
            return typeProjection;
        }
        KotlinType type = typeProjection.getType();
        if (type instanceof TypeWithEnhancement) {
            TypeWithEnhancement typeWithEnhancement = (TypeWithEnhancement) type;
            UnwrappedType unwrappedTypeMo157198S = typeWithEnhancement.mo157198S();
            KotlinType kotlinTypeMo157201o0 = typeWithEnhancement.mo157201o0();
            TypeProjection typeProjectionM157375u = m157375u(new TypeProjectionImpl(typeProjection.mo157264c(), unwrappedTypeMo157198S), typeParameterDescriptor, i3 + 1);
            return typeProjectionM157375u.mo157263b() ? typeProjectionM157375u : new TypeProjectionImpl(typeProjectionM157375u.mo157264c(), TypeWithEnhancementKt.m157414d(typeProjectionM157375u.getType().mo157219M0(), m157380p(kotlinTypeMo157201o0, typeProjection.mo157264c())));
        }
        if (!DynamicTypesKt.m157190a(type) && !(type.mo157219M0() instanceof RawType)) {
            TypeProjection typeProjectionMo153873e = this.f179885a.mo153873e(type);
            TypeProjection typeProjectionM157371l = typeProjectionMo153873e != null ? m157371l(type, typeProjectionMo153873e, typeParameterDescriptor, typeProjection) : null;
            Variance varianceMo157264c = typeProjection.mo157264c();
            if (typeProjectionM157371l == null && FlexibleTypesKt.m157203b(type) && !TypeCapabilitiesKt.m157310b(type)) {
                FlexibleType flexibleTypeM157202a = FlexibleTypesKt.m157202a(type);
                int i4 = i3 + 1;
                TypeProjection typeProjectionM157375u2 = m157375u(new TypeProjectionImpl(varianceMo157264c, flexibleTypeM157202a.m157194R0()), typeParameterDescriptor, i4);
                TypeProjection typeProjectionM157375u3 = m157375u(new TypeProjectionImpl(varianceMo157264c, flexibleTypeM157202a.m157195S0()), typeParameterDescriptor, i4);
                return (typeProjectionM157375u2.getType() == flexibleTypeM157202a.m157194R0() && typeProjectionM157375u3.getType() == flexibleTypeM157202a.m157195S0()) ? typeProjection : new TypeProjectionImpl(typeProjectionM157375u2.mo157264c(), KotlinTypeFactory.m157223d(TypeSubstitutionKt.m157356a(typeProjectionM157375u2.getType()), TypeSubstitutionKt.m157356a(typeProjectionM157375u3.getType())));
            }
            if (!KotlinBuiltIns.m152403n0(type) && !KotlinTypeKt.m157237a(type)) {
                if (typeProjectionM157371l != null) {
                    VarianceConflictType varianceConflictTypeM157366e = m157366e(varianceMo157264c, typeProjectionM157371l.mo157264c());
                    if (!CapturedTypeConstructorKt.m156551d(type)) {
                        int i5 = C250942.f179886a[varianceConflictTypeM157366e.ordinal()];
                        if (i5 == 1) {
                            throw new SubstitutionException("Out-projection in in-position");
                        }
                        if (i5 == 2) {
                            return new TypeProjectionImpl(Variance.OUT_VARIANCE, type.mo156539J0().mo152898o().m152426I());
                        }
                    }
                    CustomTypeParameter customTypeParameterM157309a = TypeCapabilitiesKt.m157309a(type);
                    if (typeProjectionM157371l.mo157263b()) {
                        return typeProjectionM157371l;
                    }
                    KotlinType kotlinTypeMo153959p0 = customTypeParameterM157309a != null ? customTypeParameterM157309a.mo153959p0(typeProjectionM157371l.getType()) : TypeUtils.m157402q(typeProjectionM157371l.getType(), type.mo153952K0());
                    if (!type.getAnnotations().isEmpty()) {
                        kotlinTypeMo153959p0 = TypeUtilsKt.m157623x(kotlinTypeMo153959p0, new CompositeAnnotations(kotlinTypeMo153959p0.getAnnotations(), m157370i(this.f179885a.mo157180d(type.getAnnotations()))));
                    }
                    if (varianceConflictTypeM157366e == VarianceConflictType.NO_CONFLICT) {
                        varianceMo157264c = m157365d(varianceMo157264c, typeProjectionM157371l.mo157264c());
                    }
                    return new TypeProjectionImpl(varianceMo157264c, kotlinTypeMo153959p0);
                }
                typeProjection = m157373r(typeProjection, i3);
                if (typeProjection == null) {
                    m157362a(25);
                }
            }
        }
        return typeProjection;
    }

    /* JADX INFO: renamed from: j */
    public TypeSubstitution m157376j() {
        TypeSubstitution typeSubstitution = this.f179885a;
        if (typeSubstitution == null) {
            m157362a(8);
        }
        return typeSubstitution;
    }

    /* JADX INFO: renamed from: k */
    public boolean m157377k() {
        return this.f179885a.mo153874f();
    }

    /* JADX INFO: renamed from: m */
    public TypeSubstitutor m157378m() {
        TypeSubstitution typeSubstitution = this.f179885a;
        return ((typeSubstitution instanceof IndexedParametersSubstitution) && typeSubstitution.mo156555b()) ? new TypeSubstitutor(new IndexedParametersSubstitution(((IndexedParametersSubstitution) this.f179885a).m157207j(), ((IndexedParametersSubstitution) this.f179885a).m157206i(), false)) : this;
    }

    /* JADX INFO: renamed from: n */
    public KotlinType m157379n(KotlinType kotlinType, Variance variance) {
        if (kotlinType == null) {
            m157362a(9);
        }
        if (variance == null) {
            m157362a(10);
        }
        if (m157377k()) {
            if (kotlinType == null) {
                m157362a(11);
            }
            return kotlinType;
        }
        try {
            KotlinType type = m157375u(new TypeProjectionImpl(variance, kotlinType), null, 0).getType();
            if (type == null) {
                m157362a(12);
            }
            return type;
        } catch (SubstitutionException e3) {
            ErrorType errorTypeM157577d = ErrorUtils.m157577d(ErrorTypeKind.f180001F, e3.getMessage());
            if (errorTypeM157577d == null) {
                m157362a(13);
            }
            return errorTypeM157577d;
        }
    }

    /* JADX INFO: renamed from: p */
    public KotlinType m157380p(KotlinType kotlinType, Variance variance) {
        if (kotlinType == null) {
            m157362a(14);
        }
        if (variance == null) {
            m157362a(15);
        }
        TypeProjection typeProjectionM157381q = m157381q(new TypeProjectionImpl(variance, m157376j().mo157181g(kotlinType, variance)));
        if (typeProjectionM157381q == null) {
            return null;
        }
        return typeProjectionM157381q.getType();
    }

    /* JADX INFO: renamed from: q */
    public TypeProjection m157381q(TypeProjection typeProjection) {
        if (typeProjection == null) {
            m157362a(16);
        }
        TypeProjection typeProjectionM157382t = m157382t(typeProjection);
        return (this.f179885a.mo157179a() || this.f179885a.mo156555b()) ? CapturedTypeApproximationKt.m157636c(typeProjectionM157382t, this.f179885a.mo156555b()) : typeProjectionM157382t;
    }

    /* JADX INFO: renamed from: t */
    public TypeProjection m157382t(TypeProjection typeProjection) {
        if (typeProjection == null) {
            m157362a(17);
        }
        if (m157377k()) {
            return typeProjection;
        }
        try {
            return m157375u(typeProjection, null, 0);
        } catch (SubstitutionException unused) {
            return null;
        }
    }
}
