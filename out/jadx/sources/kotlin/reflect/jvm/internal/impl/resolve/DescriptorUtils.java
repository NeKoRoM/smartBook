package kotlin.reflect.jvm.internal.impl.resolve;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes11.dex */
public class DescriptorUtils {

    /* JADX INFO: renamed from: a */
    public static final FqName f179182a = new FqName("kotlin.jvm.JvmName");

    /* JADX INFO: renamed from: A */
    public static boolean m156340A(DeclarationDescriptor declarationDescriptor) {
        return m156343D(declarationDescriptor, ClassKind.ENUM_CLASS);
    }

    /* JADX INFO: renamed from: B */
    public static boolean m156341B(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m156353a(36);
        }
        return m156343D(declarationDescriptor, ClassKind.ENUM_ENTRY);
    }

    /* JADX INFO: renamed from: C */
    public static boolean m156342C(DeclarationDescriptor declarationDescriptor) {
        return m156343D(declarationDescriptor, ClassKind.INTERFACE);
    }

    /* JADX INFO: renamed from: D */
    private static boolean m156343D(DeclarationDescriptor declarationDescriptor, ClassKind classKind) {
        if (classKind == null) {
            m156353a(37);
        }
        return (declarationDescriptor instanceof ClassDescriptor) && ((ClassDescriptor) declarationDescriptor).getKind() == classKind;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m156344E(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m156353a(1);
        }
        while (declarationDescriptor != null) {
            if (m156373u(declarationDescriptor) || m156377y(declarationDescriptor)) {
                return true;
            }
            declarationDescriptor = declarationDescriptor.mo152520b();
        }
        return false;
    }

    /* JADX INFO: renamed from: F */
    private static boolean m156345F(KotlinType kotlinType, DeclarationDescriptor declarationDescriptor) {
        if (kotlinType == null) {
            m156353a(30);
        }
        if (declarationDescriptor == null) {
            m156353a(31);
        }
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        if (classifierDescriptorMo152538d == null) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo152665a = classifierDescriptorMo152538d.mo152665a();
        return (declarationDescriptorMo152665a instanceof ClassifierDescriptor) && (declarationDescriptor instanceof ClassifierDescriptor) && ((ClassifierDescriptor) declarationDescriptor).mo152527m().equals(((ClassifierDescriptor) declarationDescriptorMo152665a).mo152527m());
    }

    /* JADX INFO: renamed from: G */
    public static boolean m156346G(DeclarationDescriptor declarationDescriptor) {
        return (m156343D(declarationDescriptor, ClassKind.CLASS) || m156343D(declarationDescriptor, ClassKind.INTERFACE)) && ((ClassDescriptor) declarationDescriptor).mo152525i() == Modality.SEALED;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m156347H(ClassDescriptor classDescriptor, ClassDescriptor classDescriptor2) {
        if (classDescriptor == null) {
            m156353a(28);
        }
        if (classDescriptor2 == null) {
            m156353a(29);
        }
        return m156348I(classDescriptor.mo152678r(), classDescriptor2.mo152665a());
    }

    /* JADX INFO: renamed from: I */
    public static boolean m156348I(KotlinType kotlinType, DeclarationDescriptor declarationDescriptor) {
        if (kotlinType == null) {
            m156353a(32);
        }
        if (declarationDescriptor == null) {
            m156353a(33);
        }
        if (m156345F(kotlinType, declarationDescriptor)) {
            return true;
        }
        Iterator it = kotlinType.mo156539J0().mo152897i().iterator();
        while (it.hasNext()) {
            if (m156348I((KotlinType) it.next(), declarationDescriptor)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m156349J(DeclarationDescriptor declarationDescriptor) {
        return declarationDescriptor != null && (declarationDescriptor.mo152520b() instanceof PackageFragmentDescriptor);
    }

    /* JADX INFO: renamed from: K */
    public static boolean m156350K(VariableDescriptor variableDescriptor, KotlinType kotlinType) {
        if (variableDescriptor == null) {
            m156353a(66);
        }
        if (kotlinType == null) {
            m156353a(67);
        }
        if (variableDescriptor.mo152838B() || KotlinTypeKt.m157237a(kotlinType)) {
            return false;
        }
        if (TypeUtils.m157387b(kotlinType)) {
            return true;
        }
        KotlinBuiltIns kotlinBuiltInsM156621j = DescriptorUtilsKt.m156621j(variableDescriptor);
        if (!KotlinBuiltIns.m152410s0(kotlinType)) {
            KotlinTypeChecker kotlinTypeChecker = KotlinTypeChecker.f179909a;
            if (!kotlinTypeChecker.mo157492a(kotlinBuiltInsM156621j.m152436W(), kotlinType) && !kotlinTypeChecker.mo157492a(kotlinBuiltInsM156621j.m152428K().mo152678r(), kotlinType) && !kotlinTypeChecker.mo157492a(kotlinBuiltInsM156621j.m152443i(), kotlinType) && !UnsignedTypes.m152497d(kotlinType)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: L */
    public static CallableMemberDescriptor m156351L(CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            m156353a(59);
        }
        while (callableMemberDescriptor.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            Collection collectionMo152667e = callableMemberDescriptor.mo152667e();
            if (collectionMo152667e.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + callableMemberDescriptor);
            }
            callableMemberDescriptor = (CallableMemberDescriptor) collectionMo152667e.iterator().next();
        }
        return callableMemberDescriptor;
    }

    /* JADX INFO: renamed from: M */
    public static DeclarationDescriptorWithVisibility m156352M(DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility) {
        if (declarationDescriptorWithVisibility == null) {
            m156353a(64);
        }
        if (declarationDescriptorWithVisibility instanceof CallableMemberDescriptor) {
            return m156351L((CallableMemberDescriptor) declarationDescriptorWithVisibility);
        }
        if (declarationDescriptorWithVisibility == null) {
            m156353a(65);
        }
        return declarationDescriptorWithVisibility;
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m156353a(int i3) {
        String str;
        int i4;
        switch (i3) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case C13864o6.f102389f /* 60 */:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
            case 76:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 86:
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
            case 94:
            case 96:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case C13864o6.f102389f /* 60 */:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
            case 76:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 86:
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
            case 94:
            case 96:
                i4 = 2;
                break;
            default:
                i4 = 3;
                break;
        }
        Object[] objArr = new Object[i4];
        switch (i3) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
            case 59:
            case 61:
            case 64:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
            case 95:
            case 97:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case C13864o6.f102389f /* 60 */:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
            case 76:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 86:
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
            case 94:
            case 96:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30:
            case 32:
            case 45:
            case 67:
                objArr[0] = "type";
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 41:
            case 44:
            case 48:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case 68:
            case 69:
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
            case 77:
            case 78:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                objArr[0] = "innerClassName";
                break;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                objArr[0] = "location";
                break;
            case 66:
                objArr[0] = "variable";
                break;
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                objArr[0] = "f";
                break;
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                objArr[0] = "current";
                break;
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                objArr[0] = "result";
                break;
            case 75:
                objArr[0] = "memberDescriptor";
                break;
            case 79:
            case 80:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                objArr[0] = "annotated";
                break;
            case 85:
            case 87:
            case 90:
            case 92:
                objArr[0] = "scope";
                break;
            case 88:
            case 91:
            case 93:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i3) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case 9:
            case 10:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case C13864o6.f102389f /* 60 */:
                objArr[1] = "unwrapFakeOverride";
                break;
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 76:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                objArr[1] = "getContainingSourceFile";
                break;
            case 86:
                objArr[1] = "getAllDescriptors";
                break;
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                objArr[1] = "getFunctionByName";
                break;
            case 94:
                objArr[1] = "getPropertyByName";
                break;
            case 96:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i3) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case C13864o6.f102389f /* 60 */:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
            case 76:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 86:
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
            case 94:
            case 96:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case 11:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                objArr[2] = "isAnonymousObject";
                break;
            case C24020c9.f164483J /* 35 */:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case C24020c9.f164484K /* 38 */:
                objArr[2] = "hasAbstractMembers";
                break;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                objArr[2] = "getInnerClassByName";
                break;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "isTopLevelOrInnerClass";
                break;
            case 59:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 61:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 66:
            case 67:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 69:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 75:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 77:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 78:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 79:
                objArr[2] = "getJvmName";
                break;
            case 80:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                objArr[2] = "getContainingSourceFile";
                break;
            case 85:
                objArr[2] = "getAllDescriptors";
                break;
            case 87:
            case 88:
                objArr[2] = "getFunctionByName";
                break;
            case 90:
            case 91:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 92:
            case 93:
                objArr[2] = "getPropertyByName";
                break;
            case 95:
                objArr[2] = "getDirectMember";
                break;
            case 97:
                objArr[2] = "isMethodOfAny";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 4:
            case 7:
            case 9:
            case 10:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case C13864o6.f102389f /* 60 */:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
            case 76:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 86:
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
            case 94:
            case 96:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m156354b(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            m156353a(16);
        }
        if (declarationDescriptor2 == null) {
            m156353a(17);
        }
        return m156359g(declarationDescriptor).equals(m156359g(declarationDescriptor2));
    }

    /* JADX INFO: renamed from: c */
    private static void m156355c(CallableDescriptor callableDescriptor, Set set) {
        if (callableDescriptor == null) {
            m156353a(73);
        }
        if (set == null) {
            m156353a(74);
        }
        if (set.contains(callableDescriptor)) {
            return;
        }
        Iterator it = callableDescriptor.mo152665a().mo152667e().iterator();
        while (it.hasNext()) {
            CallableDescriptor callableDescriptorMo152665a = ((CallableDescriptor) it.next()).mo152665a();
            m156355c(callableDescriptorMo152665a, set);
            set.add(callableDescriptorMo152665a);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Set m156356d(CallableDescriptor callableDescriptor) {
        if (callableDescriptor == null) {
            m156353a(71);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m156355c(callableDescriptor.mo152665a(), linkedHashSet);
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: e */
    public static ClassDescriptor m156357e(KotlinType kotlinType) {
        if (kotlinType == null) {
            m156353a(45);
        }
        return m156358f(kotlinType.mo156539J0());
    }

    /* JADX INFO: renamed from: f */
    public static ClassDescriptor m156358f(TypeConstructor typeConstructor) {
        if (typeConstructor == null) {
            m156353a(46);
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) typeConstructor.mo152538d();
        if (classDescriptor == null) {
            m156353a(47);
        }
        return classDescriptor;
    }

    /* JADX INFO: renamed from: g */
    public static ModuleDescriptor m156359g(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m156353a(21);
        }
        ModuleDescriptor moduleDescriptorM156360h = m156360h(declarationDescriptor);
        if (moduleDescriptorM156360h == null) {
            m156353a(22);
        }
        return moduleDescriptorM156360h;
    }

    /* JADX INFO: renamed from: h */
    public static ModuleDescriptor m156360h(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m156353a(23);
        }
        while (declarationDescriptor != null) {
            if (declarationDescriptor instanceof ModuleDescriptor) {
                return (ModuleDescriptor) declarationDescriptor;
            }
            if (declarationDescriptor instanceof PackageViewDescriptor) {
                return ((PackageViewDescriptor) declarationDescriptor).mo152800C0();
            }
            declarationDescriptor = declarationDescriptor.mo152520b();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static ModuleDescriptor m156361i(KotlinType kotlinType) {
        if (kotlinType == null) {
            m156353a(20);
        }
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        if (classifierDescriptorMo152538d == null) {
            return null;
        }
        return m156360h(classifierDescriptorMo152538d);
    }

    /* JADX INFO: renamed from: j */
    public static SourceFile m156362j(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m156353a(82);
        }
        if (declarationDescriptor instanceof PropertySetterDescriptor) {
            declarationDescriptor = ((PropertySetterDescriptor) declarationDescriptor).mo152808g0();
        }
        if (declarationDescriptor instanceof DeclarationDescriptorWithSource) {
            SourceFile sourceFileMo152819b = ((DeclarationDescriptorWithSource) declarationDescriptor).mo152521f().mo152819b();
            if (sourceFileMo152819b == null) {
                m156353a(83);
            }
            return sourceFileMo152819b;
        }
        SourceFile sourceFile = SourceFile.f176801a;
        if (sourceFile == null) {
            m156353a(84);
        }
        return sourceFile;
    }

    /* JADX INFO: renamed from: k */
    public static DescriptorVisibility m156363k(ClassDescriptor classDescriptor, boolean z2) {
        if (classDescriptor == null) {
            m156353a(48);
        }
        ClassKind kind = classDescriptor.getKind();
        if (kind == ClassKind.ENUM_CLASS || kind.m152687b()) {
            DescriptorVisibility descriptorVisibility = DescriptorVisibilities.f176742a;
            if (descriptorVisibility == null) {
                m156353a(49);
            }
            return descriptorVisibility;
        }
        if (m156346G(classDescriptor)) {
            if (z2) {
                DescriptorVisibility descriptorVisibility2 = DescriptorVisibilities.f176744c;
                if (descriptorVisibility2 == null) {
                    m156353a(50);
                }
                return descriptorVisibility2;
            }
            DescriptorVisibility descriptorVisibility3 = DescriptorVisibilities.f176742a;
            if (descriptorVisibility3 == null) {
                m156353a(51);
            }
            return descriptorVisibility3;
        }
        if (m156373u(classDescriptor)) {
            DescriptorVisibility descriptorVisibility4 = DescriptorVisibilities.f176753l;
            if (descriptorVisibility4 == null) {
                m156353a(52);
            }
            return descriptorVisibility4;
        }
        DescriptorVisibility descriptorVisibility5 = DescriptorVisibilities.f176746e;
        if (descriptorVisibility5 == null) {
            m156353a(53);
        }
        return descriptorVisibility5;
    }

    /* JADX INFO: renamed from: l */
    public static ReceiverParameterDescriptor m156364l(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m156353a(0);
        }
        if (declarationDescriptor instanceof ClassDescriptor) {
            return ((ClassDescriptor) declarationDescriptor).mo152683U();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static FqNameUnsafe m156365m(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m156353a(2);
        }
        FqName fqNameM156367o = m156367o(declarationDescriptor);
        return fqNameM156367o != null ? fqNameM156367o.m155639j() : m156368p(declarationDescriptor);
    }

    /* JADX INFO: renamed from: n */
    public static FqName m156366n(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m156353a(3);
        }
        FqName fqNameM156367o = m156367o(declarationDescriptor);
        if (fqNameM156367o == null) {
            fqNameM156367o = m156368p(declarationDescriptor).m155652l();
        }
        if (fqNameM156367o == null) {
            m156353a(4);
        }
        return fqNameM156367o;
    }

    /* JADX INFO: renamed from: o */
    private static FqName m156367o(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m156353a(5);
        }
        if ((declarationDescriptor instanceof ModuleDescriptor) || ErrorUtils.m157578m(declarationDescriptor)) {
            return FqName.f178755c;
        }
        if (declarationDescriptor instanceof PackageViewDescriptor) {
            return ((PackageViewDescriptor) declarationDescriptor).mo152802d();
        }
        if (declarationDescriptor instanceof PackageFragmentDescriptor) {
            return ((PackageFragmentDescriptor) declarationDescriptor).mo152790d();
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    private static FqNameUnsafe m156368p(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m156353a(6);
        }
        FqNameUnsafe fqNameUnsafeM155644c = m156365m(declarationDescriptor.mo152520b()).m155644c(declarationDescriptor.getName());
        if (fqNameUnsafeM155644c == null) {
            m156353a(7);
        }
        return fqNameUnsafeM155644c;
    }

    /* JADX INFO: renamed from: q */
    public static DeclarationDescriptor m156369q(DeclarationDescriptor declarationDescriptor, Class cls) {
        if (cls == null) {
            m156353a(18);
        }
        return m156370r(declarationDescriptor, cls, true);
    }

    /* JADX INFO: renamed from: r */
    public static DeclarationDescriptor m156370r(DeclarationDescriptor declarationDescriptor, Class cls, boolean z2) {
        if (cls == null) {
            m156353a(19);
        }
        if (declarationDescriptor == null) {
            return null;
        }
        if (z2) {
            declarationDescriptor = declarationDescriptor.mo152520b();
        }
        while (declarationDescriptor != null) {
            if (cls.isInstance(declarationDescriptor)) {
                return declarationDescriptor;
            }
            declarationDescriptor = declarationDescriptor.mo152520b();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static ClassDescriptor m156371s(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m156353a(44);
        }
        Iterator it = classDescriptor.mo152527m().mo152897i().iterator();
        while (it.hasNext()) {
            ClassDescriptor classDescriptorM156357e = m156357e((KotlinType) it.next());
            if (classDescriptorM156357e.getKind() != ClassKind.INTERFACE) {
                return classDescriptorM156357e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m156372t(DeclarationDescriptor declarationDescriptor) {
        return m156343D(declarationDescriptor, ClassKind.ANNOTATION_CLASS);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m156373u(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m156353a(34);
        }
        return m156374v(declarationDescriptor) && declarationDescriptor.getName().equals(SpecialNames.f178771b);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m156374v(DeclarationDescriptor declarationDescriptor) {
        return m156343D(declarationDescriptor, ClassKind.CLASS);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m156375w(DeclarationDescriptor declarationDescriptor) {
        return m156374v(declarationDescriptor) || m156340A(declarationDescriptor);
    }

    /* JADX INFO: renamed from: x */
    public static boolean m156376x(DeclarationDescriptor declarationDescriptor) {
        return m156343D(declarationDescriptor, ClassKind.OBJECT) && ((ClassDescriptor) declarationDescriptor).mo152526k0();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m156377y(DeclarationDescriptor declarationDescriptor) {
        return (declarationDescriptor instanceof DeclarationDescriptorWithVisibility) && ((DeclarationDescriptorWithVisibility) declarationDescriptor).getVisibility() == DescriptorVisibilities.f176747f;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m156378z(ClassDescriptor classDescriptor, ClassDescriptor classDescriptor2) {
        if (classDescriptor == null) {
            m156353a(26);
        }
        if (classDescriptor2 == null) {
            m156353a(27);
        }
        Iterator it = classDescriptor.mo152527m().mo152897i().iterator();
        while (it.hasNext()) {
            if (m156345F((KotlinType) it.next(), classDescriptor2.mo152665a())) {
                return true;
            }
        }
        return false;
    }
}
