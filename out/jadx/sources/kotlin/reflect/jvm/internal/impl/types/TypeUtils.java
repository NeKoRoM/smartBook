package kotlin.reflect.jvm.internal.impl.types;

import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes3.dex */
public class TypeUtils {

    /* JADX INFO: renamed from: a */
    public static final SimpleType f179894a = ErrorUtils.m157577d(ErrorTypeKind.f180003G, new String[0]);

    /* JADX INFO: renamed from: b */
    public static final SimpleType f179895b = ErrorUtils.m157577d(ErrorTypeKind.f180074z, new String[0]);

    /* JADX INFO: renamed from: c */
    public static final SimpleType f179896c = new SpecialType("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d */
    public static final SimpleType f179897d = new SpecialType("UNIT_EXPECTED_TYPE");

    /* JADX INFO: loaded from: classes11.dex */
    public static class SpecialType extends DelegatingSimpleType {

        /* JADX INFO: renamed from: c */
        private final String f179898c;

        public SpecialType(String str) {
            this.f179898c = str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0030  */
        /* JADX INFO: renamed from: V0 */
        private static /* synthetic */ void m157409V0(int i3) {
            String str = (i3 == 1 || i3 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i3 == 1 || i3 == 4) ? 2 : 3];
            if (i3 == 1) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else if (i3 == 2) {
                objArr[0] = "delegate";
            } else if (i3 == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i3 != 4) {
                objArr[0] = "newAttributes";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            }
            if (i3 == 1) {
                objArr[1] = "toString";
            } else if (i3 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
                objArr[1] = "refine";
            }
            if (i3 != 1) {
                if (i3 == 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i3 == 3) {
                    objArr[2] = "refine";
                } else if (i3 != 4) {
                    objArr[2] = "replaceAttributes";
                }
            }
            String str2 = String.format(str, objArr);
            if (i3 != 1 && i3 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
        /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
        public SimpleType mo153881N0(boolean z2) {
            throw new IllegalStateException(this.f179898c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.UnwrappedType
        /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
        public SimpleType mo153883P0(TypeAttributes typeAttributes) {
            if (typeAttributes == null) {
                m157409V0(0);
            }
            throw new IllegalStateException(this.f179898c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
        /* JADX INFO: renamed from: S0 */
        protected SimpleType mo153955S0() {
            throw new IllegalStateException(this.f179898c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
        /* JADX INFO: renamed from: U0 */
        public DelegatingSimpleType mo153956U0(SimpleType simpleType) {
            if (simpleType == null) {
                m157409V0(2);
            }
            throw new IllegalStateException(this.f179898c);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.DelegatingSimpleType
        /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public SpecialType mo157098T0(KotlinTypeRefiner kotlinTypeRefiner) {
            if (kotlinTypeRefiner == null) {
                m157409V0(3);
            }
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.SimpleType
        public String toString() {
            String str = this.f179898c;
            if (str == null) {
                m157409V0(1);
            }
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m157386a(int i3) {
        String str;
        int i4;
        if (i3 != 4 && i3 != 9 && i3 != 11 && i3 != 15 && i3 != 17 && i3 != 19 && i3 != 26 && i3 != 35 && i3 != 48 && i3 != 53 && i3 != 6 && i3 != 7) {
            switch (i3) {
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 4 && i3 != 9 && i3 != 11 && i3 != 15 && i3 != 17 && i3 != 19 && i3 != 26 && i3 != 35 && i3 != 48 && i3 != 53 && i3 != 6 && i3 != 7) {
            switch (i3) {
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                case 58:
                case 59:
                    i4 = 2;
                    break;
                default:
                    i4 = 3;
                    break;
            }
        } else {
            i4 = 2;
        }
        Object[] objArr = new Object[i4];
        switch (i3) {
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case C24020c9.f164483J /* 35 */:
            case 48:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case 18:
            case 23:
            case 25:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case C24020c9.f164484K /* 38 */:
            case 40:
            default:
                objArr[0] = "type";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                objArr[0] = "projections";
                break;
            case 36:
                objArr[0] = "a";
                break;
            case 37:
                objArr[0] = DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B;
                break;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case 50:
                objArr[0] = "supertypes";
                break;
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                objArr[0] = "expectedType";
                break;
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i3 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i3 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i3 == 11 || i3 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i3 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i3 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i3 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i3 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i3 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i3 != 53) {
            if (i3 != 6 && i3 != 7) {
                switch (i3) {
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                    case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i3) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case C24020c9.f164483J /* 35 */:
            case 48:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case 36:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case C13864o6.f102389f /* 60 */:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 4 && i3 != 9 && i3 != 11 && i3 != 15 && i3 != 17 && i3 != 19 && i3 != 26 && i3 != 35 && i3 != 48 && i3 != 53 && i3 != 6 && i3 != 7) {
            switch (i3) {
                case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m157387b(KotlinType kotlinType) {
        if (kotlinType == null) {
            m157386a(28);
        }
        if (kotlinType.mo153952K0()) {
            return true;
        }
        return FlexibleTypesKt.m157203b(kotlinType) && m157387b(FlexibleTypesKt.m157202a(kotlinType).m157195S0());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m157388c(KotlinType kotlinType, Function1 function1) {
        if (function1 == null) {
            m157386a(43);
        }
        return m157389d(kotlinType, function1, null);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m157389d(KotlinType kotlinType, Function1 function1, SmartSet smartSet) {
        if (function1 == null) {
            m157386a(44);
        }
        if (kotlinType == null) {
            return false;
        }
        UnwrappedType unwrappedTypeMo157219M0 = kotlinType.mo157219M0();
        if (m157408w(kotlinType)) {
            return ((Boolean) function1.invoke(unwrappedTypeMo157219M0)).booleanValue();
        }
        if (smartSet != null && smartSet.contains(kotlinType)) {
            return false;
        }
        if (((Boolean) function1.invoke(unwrappedTypeMo157219M0)).booleanValue()) {
            return true;
        }
        if (smartSet == null) {
            smartSet = SmartSet.m157730b();
        }
        smartSet.add(kotlinType);
        FlexibleType flexibleType = unwrappedTypeMo157219M0 instanceof FlexibleType ? (FlexibleType) unwrappedTypeMo157219M0 : null;
        if (flexibleType != null && (m157389d(flexibleType.m157194R0(), function1, smartSet) || m157389d(flexibleType.m157195S0(), function1, smartSet))) {
            return true;
        }
        if ((unwrappedTypeMo157219M0 instanceof DefinitelyNotNullType) && m157389d(((DefinitelyNotNullType) unwrappedTypeMo157219M0).m157173V0(), function1, smartSet)) {
            return true;
        }
        TypeConstructor typeConstructorMo156539J0 = kotlinType.mo156539J0();
        if (typeConstructorMo156539J0 instanceof IntersectionTypeConstructor) {
            Iterator it = ((IntersectionTypeConstructor) typeConstructorMo156539J0).mo152897i().iterator();
            while (it.hasNext()) {
                if (m157389d((KotlinType) it.next(), function1, smartSet)) {
                    return true;
                }
            }
            return false;
        }
        for (TypeProjection typeProjection : kotlinType.mo156537H0()) {
            if (!typeProjection.mo157263b()) {
                if (m157389d(typeProjection.getType(), function1, smartSet)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static KotlinType m157390e(KotlinType kotlinType, KotlinType kotlinType2, TypeSubstitutor typeSubstitutor) {
        if (kotlinType == null) {
            m157386a(20);
        }
        if (kotlinType2 == null) {
            m157386a(21);
        }
        if (typeSubstitutor == null) {
            m157386a(22);
        }
        KotlinType kotlinTypeM157380p = typeSubstitutor.m157380p(kotlinType2, Variance.INVARIANT);
        if (kotlinTypeM157380p != null) {
            return m157402q(kotlinTypeM157380p, kotlinType.mo153952K0());
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static ClassDescriptor m157391f(KotlinType kotlinType) {
        if (kotlinType == null) {
            m157386a(30);
        }
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        if (classifierDescriptorMo152538d instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo152538d;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static List m157392g(List list) {
        if (list == null) {
            m157386a(16);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TypeProjectionImpl(((TypeParameterDescriptor) it.next()).mo152678r()));
        }
        List listO1 = CollectionsKt.m151137o1(arrayList);
        if (listO1 == null) {
            m157386a(17);
        }
        return listO1;
    }

    /* JADX INFO: renamed from: h */
    public static List m157393h(KotlinType kotlinType) {
        if (kotlinType == null) {
            m157386a(18);
        }
        TypeSubstitutor typeSubstitutorM157367f = TypeSubstitutor.m157367f(kotlinType);
        Collection collectionMo152897i = kotlinType.mo156539J0().mo152897i();
        ArrayList arrayList = new ArrayList(collectionMo152897i.size());
        Iterator it = collectionMo152897i.iterator();
        while (it.hasNext()) {
            KotlinType kotlinTypeM157390e = m157390e(kotlinType, (KotlinType) it.next(), typeSubstitutorM157367f);
            if (kotlinTypeM157390e != null) {
                arrayList.add(kotlinTypeM157390e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static TypeParameterDescriptor m157394i(KotlinType kotlinType) {
        if (kotlinType == null) {
            m157386a(63);
        }
        if (kotlinType.mo156539J0().mo152538d() instanceof TypeParameterDescriptor) {
            return (TypeParameterDescriptor) kotlinType.mo156539J0().mo152538d();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m157395j(KotlinType kotlinType) {
        if (kotlinType == null) {
            m157386a(29);
        }
        if (kotlinType.mo156539J0().mo152538d() instanceof ClassDescriptor) {
            return false;
        }
        Iterator it = m157393h(kotlinType).iterator();
        while (it.hasNext()) {
            if (m157397l((KotlinType) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m157396k(KotlinType kotlinType) {
        return kotlinType != null && kotlinType.mo156539J0() == f179894a.mo156539J0();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m157397l(KotlinType kotlinType) {
        if (kotlinType == null) {
            m157386a(27);
        }
        if (kotlinType.mo153952K0()) {
            return true;
        }
        if (FlexibleTypesKt.m157203b(kotlinType) && m157397l(FlexibleTypesKt.m157202a(kotlinType).m157195S0())) {
            return true;
        }
        if (SpecialTypesKt.m157253c(kotlinType)) {
            return false;
        }
        if (m157398m(kotlinType)) {
            return m157395j(kotlinType);
        }
        if (kotlinType instanceof AbstractStubType) {
            TypeParameterDescriptor typeParameterDescriptorM157527b = ((AbstractStubType) kotlinType).m157114S0().m157527b();
            return typeParameterDescriptorM157527b == null || m157395j(typeParameterDescriptorM157527b.mo152678r());
        }
        TypeConstructor typeConstructorMo156539J0 = kotlinType.mo156539J0();
        if (typeConstructorMo156539J0 instanceof IntersectionTypeConstructor) {
            Iterator it = typeConstructorMo156539J0.mo152897i().iterator();
            while (it.hasNext()) {
                if (m157397l((KotlinType) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m157398m(KotlinType kotlinType) {
        if (kotlinType == null) {
            m157386a(60);
        }
        return m157394i(kotlinType) != null || (kotlinType.mo156539J0() instanceof NewTypeVariableConstructor);
    }

    /* JADX INFO: renamed from: n */
    public static KotlinType m157399n(KotlinType kotlinType) {
        if (kotlinType == null) {
            m157386a(2);
        }
        return m157401p(kotlinType, false);
    }

    /* JADX INFO: renamed from: o */
    public static KotlinType m157400o(KotlinType kotlinType) {
        if (kotlinType == null) {
            m157386a(1);
        }
        return m157401p(kotlinType, true);
    }

    /* JADX INFO: renamed from: p */
    public static KotlinType m157401p(KotlinType kotlinType, boolean z2) {
        if (kotlinType == null) {
            m157386a(3);
        }
        UnwrappedType unwrappedTypeMo153881N0 = kotlinType.mo157219M0().mo153881N0(z2);
        if (unwrappedTypeMo153881N0 == null) {
            m157386a(4);
        }
        return unwrappedTypeMo153881N0;
    }

    /* JADX INFO: renamed from: q */
    public static KotlinType m157402q(KotlinType kotlinType, boolean z2) {
        if (kotlinType == null) {
            m157386a(8);
        }
        if (z2) {
            return m157400o(kotlinType);
        }
        if (kotlinType == null) {
            m157386a(9);
        }
        return kotlinType;
    }

    /* JADX INFO: renamed from: r */
    public static SimpleType m157403r(SimpleType simpleType, boolean z2) {
        if (simpleType == null) {
            m157386a(5);
        }
        if (!z2) {
            if (simpleType == null) {
                m157386a(7);
            }
            return simpleType;
        }
        SimpleType simpleTypeMo153881N0 = simpleType.mo153881N0(true);
        if (simpleTypeMo153881N0 == null) {
            m157386a(6);
        }
        return simpleTypeMo153881N0;
    }

    /* JADX INFO: renamed from: s */
    public static TypeProjection m157404s(TypeParameterDescriptor typeParameterDescriptor) {
        if (typeParameterDescriptor == null) {
            m157386a(45);
        }
        return new StarProjectionImpl(typeParameterDescriptor);
    }

    /* JADX INFO: renamed from: t */
    public static TypeProjection m157405t(TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes) {
        if (typeParameterDescriptor == null) {
            m157386a(46);
        }
        return erasureTypeAttributes.mo153836b() == TypeUsage.SUPERTYPE ? new TypeProjectionImpl(StarProjectionImplKt.m157269b(typeParameterDescriptor)) : new StarProjectionImpl(typeParameterDescriptor);
    }

    /* JADX INFO: renamed from: u */
    public static SimpleType m157406u(ClassifierDescriptor classifierDescriptor, MemberScope memberScope, Function1 function1) {
        if (!ErrorUtils.m157578m(classifierDescriptor)) {
            return m157407v(classifierDescriptor.mo152527m(), memberScope, function1);
        }
        ErrorType errorTypeM157577d = ErrorUtils.m157577d(ErrorTypeKind.f180001F, classifierDescriptor.toString());
        if (errorTypeM157577d == null) {
            m157386a(11);
        }
        return errorTypeM157577d;
    }

    /* JADX INFO: renamed from: v */
    public static SimpleType m157407v(TypeConstructor typeConstructor, MemberScope memberScope, Function1 function1) {
        if (typeConstructor == null) {
            m157386a(12);
        }
        if (memberScope == null) {
            m157386a(13);
        }
        if (function1 == null) {
            m157386a(14);
        }
        SimpleType simpleTypeM157231l = KotlinTypeFactory.m157231l(TypeAttributes.f179844c.m157306h(), typeConstructor, m157392g(typeConstructor.getParameters()), false, memberScope, function1);
        if (simpleTypeM157231l == null) {
            m157386a(15);
        }
        return simpleTypeM157231l;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m157408w(KotlinType kotlinType) {
        if (kotlinType == null) {
            m157386a(0);
        }
        return kotlinType == f179896c || kotlinType == f179897d;
    }
}
