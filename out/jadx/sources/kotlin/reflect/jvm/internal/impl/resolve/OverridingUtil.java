package kotlin.reflect.jvm.internal.impl.resolve;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyAccessorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes13.dex */
public class OverridingUtil {

    /* JADX INFO: renamed from: e */
    private static final List f179197e = CollectionsKt.m151137o1(ServiceLoader.load(ExternalOverridabilityCondition.class, ExternalOverridabilityCondition.class.getClassLoader()));

    /* JADX INFO: renamed from: f */
    public static final OverridingUtil f179198f;

    /* JADX INFO: renamed from: g */
    private static final KotlinTypeChecker.TypeConstructorEquality f179199g;

    /* JADX INFO: renamed from: a */
    private final KotlinTypeRefiner f179200a;

    /* JADX INFO: renamed from: b */
    private final KotlinTypePreparator f179201b;

    /* JADX INFO: renamed from: c */
    private final KotlinTypeChecker.TypeConstructorEquality f179202c;

    /* JADX INFO: renamed from: d */
    private final Function2 f179203d;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$8 */
    /* JADX INFO: loaded from: classes14.dex */
    static /* synthetic */ class C250608 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f179208a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f179209b;

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ int[] f179210c;

        static {
            int[] iArr = new int[Modality.values().length];
            f179210c = iArr;
            try {
                iArr[Modality.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f179210c[Modality.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f179210c[Modality.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f179210c[Modality.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[OverrideCompatibilityInfo.Result.values().length];
            f179209b = iArr2;
            try {
                iArr2[OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f179209b[OverrideCompatibilityInfo.Result.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f179209b[OverrideCompatibilityInfo.Result.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[ExternalOverridabilityCondition.Result.values().length];
            f179208a = iArr3;
            try {
                iArr3[ExternalOverridabilityCondition.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f179208a[ExternalOverridabilityCondition.Result.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f179208a[ExternalOverridabilityCondition.Result.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f179208a[ExternalOverridabilityCondition.Result.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class OverrideCompatibilityInfo {

        /* JADX INFO: renamed from: c */
        private static final OverrideCompatibilityInfo f179211c = new OverrideCompatibilityInfo(Result.OVERRIDABLE, "SUCCESS");

        /* JADX INFO: renamed from: a */
        private final Result f179212a;

        /* JADX INFO: renamed from: b */
        private final String f179213b;

        /* JADX INFO: loaded from: classes9.dex */
        public enum Result {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public OverrideCompatibilityInfo(Result result, String str) {
            if (result == null) {
                m156439a(3);
            }
            if (str == null) {
                m156439a(4);
            }
            this.f179212a = result;
            this.f179213b = str;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0031  */
        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m156439a(int i3) {
            String str = (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) ? 3 : 2];
            if (i3 == 1 || i3 == 2) {
                objArr[0] = "debugMessage";
            } else if (i3 == 3) {
                objArr[0] = "success";
            } else if (i3 != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            } else {
                objArr[0] = "debugMessage";
            }
            switch (i3) {
                case 1:
                case 2:
                case 3:
                case 4:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                case 5:
                    objArr[1] = "getResult";
                    break;
                case 6:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = "success";
                    break;
            }
            if (i3 == 1) {
                objArr[2] = "incompatible";
            } else if (i3 == 2) {
                objArr[2] = "conflict";
            } else if (i3 == 3 || i3 == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        /* JADX INFO: renamed from: b */
        public static OverrideCompatibilityInfo m156440b(String str) {
            if (str == null) {
                m156439a(2);
            }
            return new OverrideCompatibilityInfo(Result.CONFLICT, str);
        }

        /* JADX INFO: renamed from: d */
        public static OverrideCompatibilityInfo m156441d(String str) {
            if (str == null) {
                m156439a(1);
            }
            return new OverrideCompatibilityInfo(Result.INCOMPATIBLE, str);
        }

        /* JADX INFO: renamed from: e */
        public static OverrideCompatibilityInfo m156442e() {
            OverrideCompatibilityInfo overrideCompatibilityInfo = f179211c;
            if (overrideCompatibilityInfo == null) {
                m156439a(0);
            }
            return overrideCompatibilityInfo;
        }

        /* JADX INFO: renamed from: c */
        public Result m156443c() {
            Result result = this.f179212a;
            if (result == null) {
                m156439a(5);
            }
            return result;
        }
    }

    static {
        KotlinTypeChecker.TypeConstructorEquality typeConstructorEquality = new KotlinTypeChecker.TypeConstructorEquality() { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.1
            /* JADX INFO: renamed from: b */
            private static /* synthetic */ void m156432b(int i3) {
                Object[] objArr = new Object[3];
                if (i3 != 1) {
                    objArr[0] = "a";
                } else {
                    objArr[0] = DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B;
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
                objArr[2] = "equals";
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker.TypeConstructorEquality
            /* JADX INFO: renamed from: a */
            public boolean mo156318a(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
                if (typeConstructor == null) {
                    m156432b(0);
                }
                if (typeConstructor2 == null) {
                    m156432b(1);
                }
                return typeConstructor.equals(typeConstructor2);
            }
        };
        f179199g = typeConstructorEquality;
        f179198f = new OverridingUtil(typeConstructorEquality, KotlinTypeRefiner.Default.f179911a, KotlinTypePreparator.Default.f179910a, null);
    }

    private OverridingUtil(KotlinTypeChecker.TypeConstructorEquality typeConstructorEquality, KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator, Function2 function2) {
        if (typeConstructorEquality == null) {
            m156403a(5);
        }
        if (kotlinTypeRefiner == null) {
            m156403a(6);
        }
        if (kotlinTypePreparator == null) {
            m156403a(7);
        }
        this.f179202c = typeConstructorEquality;
        this.f179200a = kotlinTypeRefiner;
        this.f179201b = kotlinTypePreparator;
        this.f179203d = function2;
    }

    /* JADX INFO: renamed from: A */
    private static boolean m156394A(PropertyAccessorDescriptor propertyAccessorDescriptor, PropertyAccessorDescriptor propertyAccessorDescriptor2) {
        if (propertyAccessorDescriptor == null || propertyAccessorDescriptor2 == null) {
            return true;
        }
        return m156398H(propertyAccessorDescriptor, propertyAccessorDescriptor2);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m156395B(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        if (callableDescriptor == null) {
            m156403a(67);
        }
        if (callableDescriptor2 == null) {
            m156403a(68);
        }
        KotlinType returnType = callableDescriptor.getReturnType();
        KotlinType returnType2 = callableDescriptor2.getReturnType();
        if (!m156398H(callableDescriptor, callableDescriptor2)) {
            return false;
        }
        TypeCheckerState typeCheckerStateM156414l = f179198f.m156414l(callableDescriptor.getTypeParameters(), callableDescriptor2.getTypeParameters());
        if (callableDescriptor instanceof FunctionDescriptor) {
            return m156397G(callableDescriptor, returnType, callableDescriptor2, returnType2, typeCheckerStateM156414l);
        }
        if (!(callableDescriptor instanceof PropertyDescriptor)) {
            throw new IllegalArgumentException("Unexpected callable: " + callableDescriptor.getClass());
        }
        PropertyDescriptor propertyDescriptor = (PropertyDescriptor) callableDescriptor;
        PropertyDescriptor propertyDescriptor2 = (PropertyDescriptor) callableDescriptor2;
        if (!m156394A(propertyDescriptor.getSetter(), propertyDescriptor2.getSetter())) {
            return false;
        }
        if (propertyDescriptor.mo152838B() && propertyDescriptor2.mo152838B()) {
            return AbstractTypeChecker.f179734a.m157135k(typeCheckerStateM156414l, returnType.mo157219M0(), returnType2.mo157219M0());
        }
        return (propertyDescriptor.mo152838B() || !propertyDescriptor2.mo152838B()) && m156397G(callableDescriptor, returnType, callableDescriptor2, returnType2, typeCheckerStateM156414l);
    }

    /* JADX INFO: renamed from: C */
    private static boolean m156396C(CallableDescriptor callableDescriptor, Collection collection) {
        if (callableDescriptor == null) {
            m156403a(71);
        }
        if (collection == null) {
            m156403a(72);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!m156395B(callableDescriptor, (CallableDescriptor) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: G */
    private static boolean m156397G(CallableDescriptor callableDescriptor, KotlinType kotlinType, CallableDescriptor callableDescriptor2, KotlinType kotlinType2, TypeCheckerState typeCheckerState) {
        if (callableDescriptor == null) {
            m156403a(73);
        }
        if (kotlinType == null) {
            m156403a(74);
        }
        if (callableDescriptor2 == null) {
            m156403a(75);
        }
        if (kotlinType2 == null) {
            m156403a(76);
        }
        if (typeCheckerState == null) {
            m156403a(77);
        }
        return AbstractTypeChecker.f179734a.m157138r(typeCheckerState, kotlinType.mo157219M0(), kotlinType2.mo157219M0());
    }

    /* JADX INFO: renamed from: H */
    private static boolean m156398H(DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility2) {
        if (declarationDescriptorWithVisibility == null) {
            m156403a(69);
        }
        if (declarationDescriptorWithVisibility2 == null) {
            m156403a(70);
        }
        Integer numM152712d = DescriptorVisibilities.m152712d(declarationDescriptorWithVisibility.getVisibility(), declarationDescriptorWithVisibility2.getVisibility());
        return numM152712d == null || numM152712d.intValue() >= 0;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m156399I(MemberDescriptor memberDescriptor, MemberDescriptor memberDescriptor2, boolean z2) {
        if (memberDescriptor == null) {
            m156403a(57);
        }
        if (memberDescriptor2 == null) {
            m156403a(58);
        }
        return !DescriptorVisibilities.m152715g(memberDescriptor2.getVisibility()) && DescriptorVisibilities.m152716h(memberDescriptor2, memberDescriptor, z2);
    }

    /* JADX INFO: renamed from: J */
    public static boolean m156400J(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, boolean z2, boolean z3) {
        if (callableDescriptor == null) {
            m156403a(13);
        }
        if (callableDescriptor2 == null) {
            m156403a(14);
        }
        if (!callableDescriptor.equals(callableDescriptor2) && DescriptorEquivalenceForOverrides.f179174a.m156315f(callableDescriptor.mo152665a(), callableDescriptor2.mo152665a(), z2, z3)) {
            return true;
        }
        CallableDescriptor callableDescriptorMo152665a = callableDescriptor2.mo152665a();
        Iterator it = DescriptorUtils.m156356d(callableDescriptor).iterator();
        while (it.hasNext()) {
            if (DescriptorEquivalenceForOverrides.f179174a.m156315f(callableDescriptorMo152665a, (CallableDescriptor) it.next(), z2, z3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public static void m156401K(CallableMemberDescriptor callableMemberDescriptor, Function1 function1) {
        DescriptorVisibility descriptorVisibility;
        if (callableMemberDescriptor == null) {
            m156403a(107);
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : callableMemberDescriptor.mo152667e()) {
            if (callableMemberDescriptor2.getVisibility() == DescriptorVisibilities.f176748g) {
                m156401K(callableMemberDescriptor2, function1);
            }
        }
        if (callableMemberDescriptor.getVisibility() != DescriptorVisibilities.f176748g) {
            return;
        }
        DescriptorVisibility descriptorVisibilityM156410h = m156410h(callableMemberDescriptor);
        if (descriptorVisibilityM156410h == null) {
            if (function1 != null) {
                function1.invoke(callableMemberDescriptor);
            }
            descriptorVisibility = DescriptorVisibilities.f176746e;
        } else {
            descriptorVisibility = descriptorVisibilityM156410h;
        }
        if (callableMemberDescriptor instanceof PropertyDescriptorImpl) {
            ((PropertyDescriptorImpl) callableMemberDescriptor).m153082Z0(descriptorVisibility);
            Iterator it = ((PropertyDescriptor) callableMemberDescriptor).mo152811u().iterator();
            while (it.hasNext()) {
                m156401K((PropertyAccessorDescriptor) it.next(), descriptorVisibilityM156410h == null ? null : function1);
            }
            return;
        }
        if (callableMemberDescriptor instanceof FunctionDescriptorImpl) {
            ((FunctionDescriptorImpl) callableMemberDescriptor).m152978f1(descriptorVisibility);
            return;
        }
        PropertyAccessorDescriptorImpl propertyAccessorDescriptorImpl = (PropertyAccessorDescriptorImpl) callableMemberDescriptor;
        propertyAccessorDescriptorImpl.m153061K0(descriptorVisibility);
        if (descriptorVisibility != propertyAccessorDescriptorImpl.mo152808g0().getVisibility()) {
            propertyAccessorDescriptorImpl.m153059I0(false);
        }
    }

    /* JADX INFO: renamed from: L */
    public static Object m156402L(Collection collection, Function1 function1) {
        Object next;
        if (collection == null) {
            m156403a(78);
        }
        if (function1 == null) {
            m156403a(79);
        }
        if (collection.size() == 1) {
            Object objT0 = CollectionsKt.m151146t0(collection);
            if (objT0 == null) {
                m156403a(80);
            }
            return objT0;
        }
        ArrayList arrayList = new ArrayList(2);
        List listJ0 = CollectionsKt.m151096J0(collection, function1);
        Object objT1 = CollectionsKt.m151146t0(collection);
        CallableDescriptor callableDescriptor = (CallableDescriptor) function1.invoke(objT1);
        for (Object obj : collection) {
            CallableDescriptor callableDescriptor2 = (CallableDescriptor) function1.invoke(obj);
            if (m156396C(callableDescriptor2, listJ0)) {
                arrayList.add(obj);
            }
            if (m156395B(callableDescriptor2, callableDescriptor) && !m156395B(callableDescriptor, callableDescriptor2)) {
                objT1 = obj;
            }
        }
        if (arrayList.isEmpty()) {
            if (objT1 == null) {
                m156403a(81);
            }
            return objT1;
        }
        if (arrayList.size() == 1) {
            Object objT2 = CollectionsKt.m151146t0(arrayList);
            if (objT2 == null) {
                m156403a(82);
            }
            return objT2;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (FlexibleTypesKt.m157203b(((CallableDescriptor) function1.invoke(next)).getReturnType()));
        if (next != null) {
            return next;
        }
        Object objT3 = CollectionsKt.m151146t0(arrayList);
        if (objT3 == null) {
            m156403a(84);
        }
        return objT3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:33:0x0058 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m156403a(int i3) {
        String str;
        int i4;
        if (i3 != 11 && i3 != 12 && i3 != 16 && i3 != 21 && i3 != 95 && i3 != 98 && i3 != 103 && i3 != 44 && i3 != 45) {
            switch (i3) {
                default:
                    switch (i3) {
                        default:
                            switch (i3) {
                                default:
                                    switch (i3) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 80:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 32:
                        case 33:
                        case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        case C24020c9.f164483J /* 35 */:
                        case 36:
                        case 37:
                        case C24020c9.f164484K /* 38 */:
                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 11 && i3 != 12 && i3 != 16 && i3 != 21 && i3 != 95 && i3 != 98 && i3 != 103 && i3 != 44 && i3 != 45) {
            switch (i3) {
                default:
                    switch (i3) {
                        default:
                            switch (i3) {
                                default:
                                    switch (i3) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            break;
                                        default:
                                            i4 = 3;
                                            break;
                                    }
                                case 80:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                                    i4 = 2;
                                    break;
                            }
                        case 32:
                        case 33:
                        case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        case C24020c9.f164483J /* 35 */:
                        case 36:
                        case 37:
                        case C24020c9.f164484K /* 38 */:
                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                            i4 = 2;
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                    i4 = 2;
                    break;
            }
        } else {
            i4 = 2;
        }
        Object[] objArr = new Object[i4];
        switch (i3) {
            case 1:
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case 9:
                objArr[0] = "candidateSet";
                break;
            case 10:
                objArr[0] = "transformFirst";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case 37:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 44:
            case 45:
            case 80:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 90:
            case 91:
            case 92:
            case 95:
            case 98:
            case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 30:
            case 40:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 41:
                objArr[0] = "subDescriptor";
                break;
            case 42:
                objArr[0] = "firstParameters";
                break;
            case 43:
                objArr[0] = "secondParameters";
                break;
            case 46:
                objArr[0] = "typeInSuper";
                break;
            case 47:
                objArr[0] = "typeInSub";
                break;
            case 48:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case 77:
                objArr[0] = "typeCheckerState";
                break;
            case 49:
                objArr[0] = "superTypeParameter";
                break;
            case 50:
                objArr[0] = "subTypeParameter";
                break;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                objArr[0] = "name";
                break;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                objArr[0] = "membersFromSupertypes";
                break;
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                objArr[0] = "membersFromCurrent";
                break;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case 61:
            case 64:
            case 86:
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
            case 96:
                objArr[0] = "current";
                break;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 66:
            case 87:
            case 106:
                objArr[0] = "strategy";
                break;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                objArr[0] = "overriding";
                break;
            case 58:
                objArr[0] = "fromSuper";
                break;
            case 59:
                objArr[0] = "fromCurrent";
                break;
            case C13864o6.f102389f /* 60 */:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 63:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                objArr[0] = "notOverridden";
                break;
            case 67:
            case 69:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                objArr[0] = "a";
                break;
            case 68:
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
            case 75:
                objArr[0] = DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B;
                break;
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                objArr[0] = "candidate";
                break;
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
            case 88:
            case 93:
            case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                objArr[0] = "descriptors";
                break;
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                objArr[0] = "aReturnType";
                break;
            case 76:
                objArr[0] = "bReturnType";
                break;
            case 78:
            case 85:
                objArr[0] = "overridables";
                break;
            case 79:
            case 101:
                objArr[0] = "descriptorByHandle";
                break;
            case 94:
                objArr[0] = "classModality";
                break;
            case 97:
                objArr[0] = "toFilter";
                break;
            case 99:
            case 104:
                objArr[0] = "overrider";
                break;
            case 100:
            case 105:
                objArr[0] = "extractFrom";
                break;
            case 102:
                objArr[0] = "onConflict";
                break;
            case 107:
            case 108:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i3 == 11 || i3 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i3 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i3 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i3 == 95) {
            objArr[1] = "getMinimalModality";
        } else if (i3 == 98) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i3 == 103) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i3 != 44 && i3 != 45) {
            switch (i3) {
                case 24:
                case 25:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i3) {
                        case 32:
                        case 33:
                        case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        case C24020c9.f164483J /* 35 */:
                        case 36:
                        case 37:
                        case C24020c9.f164484K /* 38 */:
                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i3) {
                                case 80:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i3) {
                                        case 90:
                                        case 91:
                                        case 92:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i3) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case 9:
            case 10:
                objArr[2] = "filterOverrides";
                break;
            case 11:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case 37:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 44:
            case 45:
            case 80:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 90:
            case 91:
            case 92:
            case 95:
            case 98:
            case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 40:
            case 41:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 42:
            case 43:
                objArr[2] = "createTypeCheckerState";
                break;
            case 46:
            case 47:
            case 48:
                objArr[2] = "areTypesEquivalent";
                break;
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
                objArr[2] = "isVisibleForOverride";
                break;
            case 59:
            case C13864o6.f102389f /* 60 */:
            case 61:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 63:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 67:
            case 68:
                objArr[2] = "isMoreSpecific";
                break;
            case 69:
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
            case 75:
            case 76:
            case 77:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 78:
            case 79:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 85:
            case 86:
            case 87:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 88:
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 93:
            case 94:
                objArr[2] = "getMinimalModality";
                break;
            case 96:
            case 97:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 99:
            case 100:
            case 101:
            case 102:
            case 104:
            case 105:
            case 106:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 107:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 108:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 11 && i3 != 12 && i3 != 16 && i3 != 21 && i3 != 95 && i3 != 98 && i3 != 103 && i3 != 44 && i3 != 45) {
            switch (i3) {
                case 24:
                case 25:
                case 26:
                case 27:
                case Service.MONITORING_FIELD_NUMBER /* 28 */:
                case 29:
                    break;
                default:
                    switch (i3) {
                        case 32:
                        case 33:
                        case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        case C24020c9.f164483J /* 35 */:
                        case 36:
                        case 37:
                        case C24020c9.f164484K /* 38 */:
                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                            break;
                        default:
                            switch (i3) {
                                case 80:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                                case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                                    break;
                                default:
                                    switch (i3) {
                                        case 90:
                                        case 91:
                                        case 92:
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
    private static boolean m156404b(Collection collection) {
        if (collection == null) {
            m156403a(63);
        }
        if (collection.size() < 2) {
            return true;
        }
        final DeclarationDescriptor declarationDescriptorMo152520b = ((CallableMemberDescriptor) collection.iterator().next()).mo152520b();
        return CollectionsKt.m151118f0(collection, new Function1<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
                return Boolean.valueOf(callableMemberDescriptor.mo152520b() == declarationDescriptorMo152520b);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private static boolean m156405c(TypeParameterDescriptor typeParameterDescriptor, TypeParameterDescriptor typeParameterDescriptor2, TypeCheckerState typeCheckerState) {
        if (typeParameterDescriptor == null) {
            m156403a(49);
        }
        if (typeParameterDescriptor2 == null) {
            m156403a(50);
        }
        if (typeCheckerState == null) {
            m156403a(51);
        }
        List<KotlinType> upperBounds = typeParameterDescriptor.getUpperBounds();
        ArrayList arrayList = new ArrayList(typeParameterDescriptor2.getUpperBounds());
        if (upperBounds.size() != arrayList.size()) {
            return false;
        }
        for (KotlinType kotlinType : upperBounds) {
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (m156406d(kotlinType, (KotlinType) listIterator.next(), typeCheckerState)) {
                    listIterator.remove();
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m156406d(KotlinType kotlinType, KotlinType kotlinType2, TypeCheckerState typeCheckerState) {
        if (kotlinType == null) {
            m156403a(46);
        }
        if (kotlinType2 == null) {
            m156403a(47);
        }
        if (typeCheckerState == null) {
            m156403a(48);
        }
        if (KotlinTypeKt.m157237a(kotlinType) && KotlinTypeKt.m157237a(kotlinType2)) {
            return true;
        }
        return AbstractTypeChecker.f179734a.m157135k(typeCheckerState, kotlinType.mo157219M0(), kotlinType2.mo157219M0());
    }

    /* JADX INFO: renamed from: e */
    private static OverrideCompatibilityInfo m156407e(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        if ((callableDescriptor.mo152668e0() == null) != (callableDescriptor2.mo152668e0() == null)) {
            return OverrideCompatibilityInfo.m156441d("Receiver presence mismatch");
        }
        if (callableDescriptor.mo152669h().size() != callableDescriptor2.mo152669h().size()) {
            return OverrideCompatibilityInfo.m156441d("Value parameter number mismatch");
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private static void m156408f(CallableMemberDescriptor callableMemberDescriptor, Set set) {
        if (callableMemberDescriptor == null) {
            m156403a(17);
        }
        if (set == null) {
            m156403a(18);
        }
        if (callableMemberDescriptor.getKind().m152673a()) {
            set.add(callableMemberDescriptor);
            return;
        }
        if (callableMemberDescriptor.mo152667e().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + callableMemberDescriptor);
        }
        Iterator it = callableMemberDescriptor.mo152667e().iterator();
        while (it.hasNext()) {
            m156408f((CallableMemberDescriptor) it.next(), set);
        }
    }

    /* JADX INFO: renamed from: g */
    private static List m156409g(CallableDescriptor callableDescriptor) {
        ReceiverParameterDescriptor receiverParameterDescriptorMo152668e0 = callableDescriptor.mo152668e0();
        ArrayList arrayList = new ArrayList();
        if (receiverParameterDescriptorMo152668e0 != null) {
            arrayList.add(receiverParameterDescriptorMo152668e0.getType());
        }
        Iterator it = callableDescriptor.mo152669h().iterator();
        while (it.hasNext()) {
            arrayList.add(((ValueParameterDescriptor) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private static DescriptorVisibility m156410h(CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            m156403a(108);
        }
        Collection<CallableMemberDescriptor> collectionMo152667e = callableMemberDescriptor.mo152667e();
        DescriptorVisibility descriptorVisibilityM156423u = m156423u(collectionMo152667e);
        if (descriptorVisibilityM156423u == null) {
            return null;
        }
        if (callableMemberDescriptor.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            return descriptorVisibilityM156423u.mo152704f();
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : collectionMo152667e) {
            if (callableMemberDescriptor2.mo152525i() != Modality.ABSTRACT && !callableMemberDescriptor2.getVisibility().equals(descriptorVisibilityM156423u)) {
                return null;
            }
        }
        return descriptorVisibilityM156423u;
    }

    /* JADX INFO: renamed from: i */
    public static OverridingUtil m156411i(KotlinTypeRefiner kotlinTypeRefiner, KotlinTypeChecker.TypeConstructorEquality typeConstructorEquality) {
        if (kotlinTypeRefiner == null) {
            m156403a(3);
        }
        if (typeConstructorEquality == null) {
            m156403a(4);
        }
        return new OverridingUtil(typeConstructorEquality, kotlinTypeRefiner, KotlinTypePreparator.Default.f179910a, null);
    }

    /* JADX INFO: renamed from: j */
    private static void m156412j(Collection collection, ClassDescriptor classDescriptor, OverridingStrategy overridingStrategy) {
        if (collection == null) {
            m156403a(85);
        }
        if (classDescriptor == null) {
            m156403a(86);
        }
        if (overridingStrategy == null) {
            m156403a(87);
        }
        Collection collectionM156422t = m156422t(classDescriptor, collection);
        boolean zIsEmpty = collectionM156422t.isEmpty();
        if (!zIsEmpty) {
            collection = collectionM156422t;
        }
        CallableMemberDescriptor callableMemberDescriptorMo152672d0 = ((CallableMemberDescriptor) m156402L(collection, new Function1<CallableMemberDescriptor, CallableDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CallableMemberDescriptor invoke(CallableMemberDescriptor callableMemberDescriptor) {
                return callableMemberDescriptor;
            }
        })).mo152672d0(classDescriptor, m156416n(collection, classDescriptor), zIsEmpty ? DescriptorVisibilities.f176749h : DescriptorVisibilities.f176748g, CallableMemberDescriptor.Kind.FAKE_OVERRIDE, false);
        overridingStrategy.mo153521d(callableMemberDescriptorMo152672d0, collection);
        overridingStrategy.mo152952a(callableMemberDescriptorMo152672d0);
    }

    /* JADX INFO: renamed from: k */
    private static void m156413k(ClassDescriptor classDescriptor, Collection collection, OverridingStrategy overridingStrategy) {
        if (classDescriptor == null) {
            m156403a(64);
        }
        if (collection == null) {
            m156403a(65);
        }
        if (overridingStrategy == null) {
            m156403a(66);
        }
        if (m156404b(collection)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                m156412j(Collections.singleton((CallableMemberDescriptor) it.next()), classDescriptor, overridingStrategy);
            }
        } else {
            LinkedList linkedList = new LinkedList(collection);
            while (!linkedList.isEmpty()) {
                m156412j(m156419q(VisibilityUtilKt.m156536a(linkedList), linkedList, overridingStrategy), classDescriptor, overridingStrategy);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private TypeCheckerState m156414l(List list, List list2) {
        if (list == null) {
            m156403a(42);
        }
        if (list2 == null) {
            m156403a(43);
        }
        if (list.isEmpty()) {
            TypeCheckerState typeCheckerStateM156461I0 = new OverridingUtilTypeSystemContext(null, this.f179202c, this.f179200a, this.f179201b, this.f179203d).m156461I0(true, true);
            if (typeCheckerStateM156461I0 == null) {
                m156403a(44);
            }
            return typeCheckerStateM156461I0;
        }
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < list.size(); i3++) {
            map.put(((TypeParameterDescriptor) list.get(i3)).mo152527m(), ((TypeParameterDescriptor) list2.get(i3)).mo152527m());
        }
        TypeCheckerState typeCheckerStateM156461I1 = new OverridingUtilTypeSystemContext(map, this.f179202c, this.f179200a, this.f179201b, this.f179203d).m156461I0(true, true);
        if (typeCheckerStateM156461I1 == null) {
            m156403a(45);
        }
        return typeCheckerStateM156461I1;
    }

    /* JADX INFO: renamed from: m */
    public static OverridingUtil m156415m(KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            m156403a(0);
        }
        return new OverridingUtil(f179199g, kotlinTypeRefiner, KotlinTypePreparator.Default.f179910a, null);
    }

    /* JADX INFO: renamed from: n */
    private static Modality m156416n(Collection collection, ClassDescriptor classDescriptor) {
        if (collection == null) {
            m156403a(88);
        }
        if (classDescriptor == null) {
            m156403a(89);
        }
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (it.hasNext()) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) it.next();
            int i3 = C250608.f179210c[callableMemberDescriptor.mo152525i().ordinal()];
            if (i3 == 1) {
                Modality modality = Modality.FINAL;
                if (modality == null) {
                    m156403a(90);
                }
                return modality;
            }
            if (i3 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + callableMemberDescriptor);
            }
            if (i3 == 3) {
                z3 = true;
            } else if (i3 == 4) {
                z4 = true;
            }
        }
        if (classDescriptor.mo152531q0() && classDescriptor.mo152525i() != Modality.ABSTRACT && classDescriptor.mo152525i() != Modality.SEALED) {
            z2 = true;
        }
        if (z3 && !z4) {
            Modality modality2 = Modality.OPEN;
            if (modality2 == null) {
                m156403a(91);
            }
            return modality2;
        }
        if (!z3 && z4) {
            Modality modalityMo152525i = z2 ? classDescriptor.mo152525i() : Modality.ABSTRACT;
            if (modalityMo152525i == null) {
                m156403a(92);
            }
            return modalityMo152525i;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            hashSet.addAll(m156427z((CallableMemberDescriptor) it2.next()));
        }
        return m156426y(m156420r(hashSet), z2, classDescriptor.mo152525i());
    }

    /* JADX INFO: renamed from: o */
    private Collection m156417o(CallableMemberDescriptor callableMemberDescriptor, Collection collection, ClassDescriptor classDescriptor, OverridingStrategy overridingStrategy) {
        if (callableMemberDescriptor == null) {
            m156403a(59);
        }
        if (collection == null) {
            m156403a(60);
        }
        if (classDescriptor == null) {
            m156403a(61);
        }
        if (overridingStrategy == null) {
            m156403a(62);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        SmartSet smartSetM157730b = SmartSet.m157730b();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            CallableMemberDescriptor callableMemberDescriptor2 = (CallableMemberDescriptor) it.next();
            OverrideCompatibilityInfo.Result resultM156443c = m156428D(callableMemberDescriptor2, callableMemberDescriptor, classDescriptor).m156443c();
            boolean zM156399I = m156399I(callableMemberDescriptor, callableMemberDescriptor2, false);
            int i3 = C250608.f179209b[resultM156443c.ordinal()];
            if (i3 == 1) {
                if (zM156399I) {
                    smartSetM157730b.add(callableMemberDescriptor2);
                }
                arrayList.add(callableMemberDescriptor2);
            } else if (i3 == 2) {
                if (zM156399I) {
                    overridingStrategy.mo156393c(callableMemberDescriptor2, callableMemberDescriptor);
                }
                arrayList.add(callableMemberDescriptor2);
            }
        }
        overridingStrategy.mo153521d(callableMemberDescriptor, smartSetM157730b);
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public static Collection m156418p(Object obj, Collection collection, Function1 function1, Function1 function2) {
        if (obj == null) {
            m156403a(99);
        }
        if (collection == null) {
            m156403a(100);
        }
        if (function1 == null) {
            m156403a(101);
        }
        if (function2 == null) {
            m156403a(102);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        CallableDescriptor callableDescriptor = (CallableDescriptor) function1.invoke(obj);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            CallableDescriptor callableDescriptor2 = (CallableDescriptor) function1.invoke(next);
            if (obj == next) {
                it.remove();
            } else {
                OverrideCompatibilityInfo.Result resultM156425x = m156425x(callableDescriptor, callableDescriptor2);
                if (resultM156425x == OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (resultM156425x == OverrideCompatibilityInfo.Result.CONFLICT) {
                    function2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    private static Collection m156419q(final CallableMemberDescriptor callableMemberDescriptor, Queue queue, final OverridingStrategy overridingStrategy) {
        if (callableMemberDescriptor == null) {
            m156403a(104);
        }
        if (queue == null) {
            m156403a(105);
        }
        if (overridingStrategy == null) {
            m156403a(106);
        }
        return m156418p(callableMemberDescriptor, queue, new Function1<CallableMemberDescriptor, CallableDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.6
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public CallableDescriptor invoke(CallableMemberDescriptor callableMemberDescriptor2) {
                return callableMemberDescriptor2;
            }
        }, new Function1<CallableMemberDescriptor, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.7
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Unit invoke(CallableMemberDescriptor callableMemberDescriptor2) {
                overridingStrategy.mo156392b(callableMemberDescriptor, callableMemberDescriptor2);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public static Set m156420r(Set set) {
        if (set == null) {
            m156403a(8);
        }
        return m156421s(set, !set.isEmpty() && DescriptorUtilsKt.m156632u(DescriptorUtilsKt.m156627p((DeclarationDescriptor) set.iterator().next())), null, new Function2<CallableDescriptor, CallableDescriptor, Pair<CallableDescriptor, CallableDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.2
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Pair invoke(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
                return new Pair(callableDescriptor, callableDescriptor2);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public static Set m156421s(Set set, boolean z2, Function0 function0, Function2 function2) {
        if (set == null) {
            m156403a(9);
        }
        if (function2 == null) {
            m156403a(10);
        }
        if (set.size() <= 1) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (function0 != null) {
                function0.invoke();
            }
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashSet.add(obj);
                    break;
                }
                Pair pair = (Pair) function2.invoke(obj, it.next());
                CallableDescriptor callableDescriptor = (CallableDescriptor) pair.getFirst();
                CallableDescriptor callableDescriptor2 = (CallableDescriptor) pair.getSecond();
                if (!m156400J(callableDescriptor, callableDescriptor2, z2, true)) {
                    if (m156400J(callableDescriptor2, callableDescriptor, z2, true)) {
                        break;
                    }
                } else {
                    it.remove();
                }
            }
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: t */
    private static Collection m156422t(final ClassDescriptor classDescriptor, Collection collection) {
        if (classDescriptor == null) {
            m156403a(96);
        }
        if (collection == null) {
            m156403a(97);
        }
        List listQ0 = CollectionsKt.m151140q0(collection, new Function1<CallableMemberDescriptor, Boolean>() { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
                boolean z2 = false;
                if (!DescriptorVisibilities.m152715g(callableMemberDescriptor.getVisibility()) && DescriptorVisibilities.m152716h(callableMemberDescriptor, classDescriptor, false)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            }
        });
        if (listQ0 == null) {
            m156403a(98);
        }
        return listQ0;
    }

    /* JADX INFO: renamed from: u */
    public static DescriptorVisibility m156423u(Collection collection) {
        DescriptorVisibility descriptorVisibility;
        if (collection == null) {
            m156403a(InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR);
        }
        if (collection.isEmpty()) {
            return DescriptorVisibilities.f176753l;
        }
        Iterator it = collection.iterator();
        loop0: while (true) {
            descriptorVisibility = null;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                DescriptorVisibility visibility = ((CallableMemberDescriptor) it.next()).getVisibility();
                if (descriptorVisibility != null) {
                    Integer numM152712d = DescriptorVisibilities.m152712d(visibility, descriptorVisibility);
                    if (numM152712d == null) {
                        break;
                    }
                    if (numM152712d.intValue() > 0) {
                    }
                }
                descriptorVisibility = visibility;
            }
        }
        if (descriptorVisibility == null) {
            return null;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Integer numM152712d2 = DescriptorVisibilities.m152712d(descriptorVisibility, ((CallableMemberDescriptor) it2.next()).getVisibility());
            if (numM152712d2 == null || numM152712d2.intValue() < 0) {
                return null;
            }
        }
        return descriptorVisibility;
    }

    /* JADX INFO: renamed from: w */
    public static OverrideCompatibilityInfo m156424w(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        boolean z2;
        if (callableDescriptor == null) {
            m156403a(40);
        }
        if (callableDescriptor2 == null) {
            m156403a(41);
        }
        boolean z3 = callableDescriptor instanceof FunctionDescriptor;
        if ((z3 && !(callableDescriptor2 instanceof FunctionDescriptor)) || (((z2 = callableDescriptor instanceof PropertyDescriptor)) && !(callableDescriptor2 instanceof PropertyDescriptor))) {
            return OverrideCompatibilityInfo.m156441d("Member kind mismatch");
        }
        if (!z3 && !z2) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + callableDescriptor);
        }
        if (!callableDescriptor.getName().equals(callableDescriptor2.getName())) {
            return OverrideCompatibilityInfo.m156441d("Name mismatch");
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM156407e = m156407e(callableDescriptor, callableDescriptor2);
        if (overrideCompatibilityInfoM156407e != null) {
            return overrideCompatibilityInfoM156407e;
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static OverrideCompatibilityInfo.Result m156425x(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        OverridingUtil overridingUtil = f179198f;
        OverrideCompatibilityInfo.Result resultM156443c = overridingUtil.m156428D(callableDescriptor2, callableDescriptor, null).m156443c();
        OverrideCompatibilityInfo.Result resultM156443c2 = overridingUtil.m156428D(callableDescriptor, callableDescriptor2, null).m156443c();
        OverrideCompatibilityInfo.Result result = OverrideCompatibilityInfo.Result.OVERRIDABLE;
        if (resultM156443c == result && resultM156443c2 == result) {
            return result;
        }
        OverrideCompatibilityInfo.Result result2 = OverrideCompatibilityInfo.Result.CONFLICT;
        return (resultM156443c == result2 || resultM156443c2 == result2) ? result2 : OverrideCompatibilityInfo.Result.INCOMPATIBLE;
    }

    /* JADX INFO: renamed from: y */
    private static Modality m156426y(Collection collection, boolean z2, Modality modality) {
        if (collection == null) {
            m156403a(93);
        }
        if (modality == null) {
            m156403a(94);
        }
        Modality modality2 = Modality.ABSTRACT;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) it.next();
            Modality modalityMo152525i = (z2 && callableMemberDescriptor.mo152525i() == Modality.ABSTRACT) ? modality : callableMemberDescriptor.mo152525i();
            if (modalityMo152525i.compareTo(modality2) < 0) {
                modality2 = modalityMo152525i;
            }
        }
        if (modality2 == null) {
            m156403a(95);
        }
        return modality2;
    }

    /* JADX INFO: renamed from: z */
    public static Set m156427z(CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            m156403a(15);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m156408f(callableMemberDescriptor, linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: D */
    public OverrideCompatibilityInfo m156428D(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor) {
        if (callableDescriptor == null) {
            m156403a(19);
        }
        if (callableDescriptor2 == null) {
            m156403a(20);
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM156429E = m156429E(callableDescriptor, callableDescriptor2, classDescriptor, false);
        if (overrideCompatibilityInfoM156429E == null) {
            m156403a(21);
        }
        return overrideCompatibilityInfoM156429E;
    }

    /* JADX INFO: renamed from: E */
    public OverrideCompatibilityInfo m156429E(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, ClassDescriptor classDescriptor, boolean z2) {
        if (callableDescriptor == null) {
            m156403a(22);
        }
        if (callableDescriptor2 == null) {
            m156403a(23);
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM156430F = m156430F(callableDescriptor, callableDescriptor2, z2);
        boolean z3 = overrideCompatibilityInfoM156430F.m156443c() == OverrideCompatibilityInfo.Result.OVERRIDABLE;
        for (ExternalOverridabilityCondition externalOverridabilityCondition : f179197e) {
            if (externalOverridabilityCondition.mo153384a() != ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY && (!z3 || externalOverridabilityCondition.mo153384a() != ExternalOverridabilityCondition.Contract.SUCCESS_ONLY)) {
                int i3 = C250608.f179208a[externalOverridabilityCondition.mo153385b(callableDescriptor, callableDescriptor2, classDescriptor).ordinal()];
                if (i3 == 1) {
                    z3 = true;
                } else {
                    if (i3 == 2) {
                        OverrideCompatibilityInfo overrideCompatibilityInfoM156440b = OverrideCompatibilityInfo.m156440b("External condition failed");
                        if (overrideCompatibilityInfoM156440b == null) {
                            m156403a(24);
                        }
                        return overrideCompatibilityInfoM156440b;
                    }
                    if (i3 == 3) {
                        OverrideCompatibilityInfo overrideCompatibilityInfoM156441d = OverrideCompatibilityInfo.m156441d("External condition");
                        if (overrideCompatibilityInfoM156441d == null) {
                            m156403a(25);
                        }
                        return overrideCompatibilityInfoM156441d;
                    }
                }
            }
        }
        if (!z3) {
            return overrideCompatibilityInfoM156430F;
        }
        for (ExternalOverridabilityCondition externalOverridabilityCondition2 : f179197e) {
            if (externalOverridabilityCondition2.mo153384a() == ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
                int i4 = C250608.f179208a[externalOverridabilityCondition2.mo153385b(callableDescriptor, callableDescriptor2, classDescriptor).ordinal()];
                if (i4 == 1) {
                    throw new IllegalStateException("Contract violation in " + externalOverridabilityCondition2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i4 == 2) {
                    OverrideCompatibilityInfo overrideCompatibilityInfoM156440b2 = OverrideCompatibilityInfo.m156440b("External condition failed");
                    if (overrideCompatibilityInfoM156440b2 == null) {
                        m156403a(27);
                    }
                    return overrideCompatibilityInfoM156440b2;
                }
                if (i4 == 3) {
                    OverrideCompatibilityInfo overrideCompatibilityInfoM156441d2 = OverrideCompatibilityInfo.m156441d("External condition");
                    if (overrideCompatibilityInfoM156441d2 == null) {
                        m156403a(28);
                    }
                    return overrideCompatibilityInfoM156441d2;
                }
            }
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM156442e = OverrideCompatibilityInfo.m156442e();
        if (overrideCompatibilityInfoM156442e == null) {
            m156403a(29);
        }
        return overrideCompatibilityInfoM156442e;
    }

    /* JADX INFO: renamed from: F */
    public OverrideCompatibilityInfo m156430F(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2, boolean z2) {
        if (callableDescriptor == null) {
            m156403a(30);
        }
        if (callableDescriptor2 == null) {
            m156403a(31);
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM156424w = m156424w(callableDescriptor, callableDescriptor2);
        if (overrideCompatibilityInfoM156424w != null) {
            return overrideCompatibilityInfoM156424w;
        }
        List listM156409g = m156409g(callableDescriptor);
        List listM156409g2 = m156409g(callableDescriptor2);
        List typeParameters = callableDescriptor.getTypeParameters();
        List typeParameters2 = callableDescriptor2.getTypeParameters();
        int i3 = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i3 < listM156409g.size()) {
                if (!KotlinTypeChecker.f179909a.mo157492a((KotlinType) listM156409g.get(i3), (KotlinType) listM156409g2.get(i3))) {
                    OverrideCompatibilityInfo overrideCompatibilityInfoM156441d = OverrideCompatibilityInfo.m156441d("Type parameter number mismatch");
                    if (overrideCompatibilityInfoM156441d == null) {
                        m156403a(33);
                    }
                    return overrideCompatibilityInfoM156441d;
                }
                i3++;
            }
            OverrideCompatibilityInfo overrideCompatibilityInfoM156440b = OverrideCompatibilityInfo.m156440b("Type parameter number mismatch");
            if (overrideCompatibilityInfoM156440b == null) {
                m156403a(34);
            }
            return overrideCompatibilityInfoM156440b;
        }
        TypeCheckerState typeCheckerStateM156414l = m156414l(typeParameters, typeParameters2);
        for (int i4 = 0; i4 < typeParameters.size(); i4++) {
            if (!m156405c((TypeParameterDescriptor) typeParameters.get(i4), (TypeParameterDescriptor) typeParameters2.get(i4), typeCheckerStateM156414l)) {
                OverrideCompatibilityInfo overrideCompatibilityInfoM156441d2 = OverrideCompatibilityInfo.m156441d("Type parameter bounds mismatch");
                if (overrideCompatibilityInfoM156441d2 == null) {
                    m156403a(35);
                }
                return overrideCompatibilityInfoM156441d2;
            }
        }
        while (i3 < listM156409g.size()) {
            if (!m156406d((KotlinType) listM156409g.get(i3), (KotlinType) listM156409g2.get(i3), typeCheckerStateM156414l)) {
                OverrideCompatibilityInfo overrideCompatibilityInfoM156441d3 = OverrideCompatibilityInfo.m156441d("Value parameter type mismatch");
                if (overrideCompatibilityInfoM156441d3 == null) {
                    m156403a(36);
                }
                return overrideCompatibilityInfoM156441d3;
            }
            i3++;
        }
        if ((callableDescriptor instanceof FunctionDescriptor) && (callableDescriptor2 instanceof FunctionDescriptor) && ((FunctionDescriptor) callableDescriptor).isSuspend() != ((FunctionDescriptor) callableDescriptor2).isSuspend()) {
            OverrideCompatibilityInfo overrideCompatibilityInfoM156440b2 = OverrideCompatibilityInfo.m156440b("Incompatible suspendability");
            if (overrideCompatibilityInfoM156440b2 == null) {
                m156403a(37);
            }
            return overrideCompatibilityInfoM156440b2;
        }
        if (z2) {
            KotlinType returnType = callableDescriptor.getReturnType();
            KotlinType returnType2 = callableDescriptor2.getReturnType();
            if (returnType != null && returnType2 != null && ((!KotlinTypeKt.m157237a(returnType2) || !KotlinTypeKt.m157237a(returnType)) && !AbstractTypeChecker.f179734a.m157138r(typeCheckerStateM156414l, returnType2.mo157219M0(), returnType.mo157219M0()))) {
                OverrideCompatibilityInfo overrideCompatibilityInfoM156440b3 = OverrideCompatibilityInfo.m156440b("Return type mismatch");
                if (overrideCompatibilityInfoM156440b3 == null) {
                    m156403a(38);
                }
                return overrideCompatibilityInfoM156440b3;
            }
        }
        OverrideCompatibilityInfo overrideCompatibilityInfoM156442e = OverrideCompatibilityInfo.m156442e();
        if (overrideCompatibilityInfoM156442e == null) {
            m156403a(39);
        }
        return overrideCompatibilityInfoM156442e;
    }

    /* JADX INFO: renamed from: v */
    public void m156431v(Name name, Collection collection, Collection collection2, ClassDescriptor classDescriptor, OverridingStrategy overridingStrategy) {
        if (name == null) {
            m156403a(52);
        }
        if (collection == null) {
            m156403a(53);
        }
        if (collection2 == null) {
            m156403a(54);
        }
        if (classDescriptor == null) {
            m156403a(55);
        }
        if (overridingStrategy == null) {
            m156403a(56);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            linkedHashSet.removeAll(m156417o((CallableMemberDescriptor) it.next(), collection, classDescriptor, overridingStrategy));
        }
        m156413k(classDescriptor, linkedHashSet, overridingStrategy);
    }
}
