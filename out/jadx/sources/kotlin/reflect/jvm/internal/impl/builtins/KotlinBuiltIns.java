package kotlin.reflect.jvm.internal.impl.builtins;

import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.functions.BuiltInFictitiousFunctionClassFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes12.dex */
public abstract class KotlinBuiltIns {

    /* JADX INFO: renamed from: g */
    public static final Name f176423g = Name.m155665j("<built-ins module>");

    /* JADX INFO: renamed from: a */
    private ModuleDescriptorImpl f176424a;

    /* JADX INFO: renamed from: b */
    private NotNullLazyValue f176425b;

    /* JADX INFO: renamed from: c */
    private final NotNullLazyValue f176426c;

    /* JADX INFO: renamed from: d */
    private final NotNullLazyValue f176427d;

    /* JADX INFO: renamed from: e */
    private final MemoizedFunctionToNotNull f176428e;

    /* JADX INFO: renamed from: f */
    private final StorageManager f176429f;

    /* JADX INFO: loaded from: classes2.dex */
    private static class Primitives {

        /* JADX INFO: renamed from: a */
        public final Map f176435a;

        /* JADX INFO: renamed from: b */
        public final Map f176436b;

        /* JADX INFO: renamed from: c */
        public final Map f176437c;

        private Primitives(Map map, Map map2, Map map3) {
            if (map == null) {
                m152463a(0);
            }
            if (map2 == null) {
                m152463a(1);
            }
            if (map3 == null) {
                m152463a(2);
            }
            this.f176435a = map;
            this.f176436b = map2;
            this.f176437c = map3;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m152463a(int i3) {
            Object[] objArr = new Object[3];
            if (i3 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i3 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    protected KotlinBuiltIns(StorageManager storageManager) {
        if (storageManager == null) {
            m152385a(0);
        }
        this.f176429f = storageManager;
        this.f176427d = storageManager.mo157058e(new Function0<Collection<PackageViewDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Collection invoke() {
                return Arrays.asList(KotlinBuiltIns.this.m152450r().mo152772L(StandardNames.f176493v), KotlinBuiltIns.this.m152450r().mo152772L(StandardNames.f176495x), KotlinBuiltIns.this.m152450r().mo152772L(StandardNames.f176496y), KotlinBuiltIns.this.m152450r().mo152772L(StandardNames.f176494w));
            }
        });
        this.f176426c = storageManager.mo157058e(new Function0<Primitives>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Primitives invoke() {
                EnumMap enumMap = new EnumMap(PrimitiveType.class);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                for (PrimitiveType primitiveType : PrimitiveType.values()) {
                    SimpleType simpleTypeM152407q = KotlinBuiltIns.this.m152407q(primitiveType.m152468e().m155666b());
                    SimpleType simpleTypeM152407q2 = KotlinBuiltIns.this.m152407q(primitiveType.m152466c().m155666b());
                    enumMap.put(primitiveType, simpleTypeM152407q2);
                    map.put(simpleTypeM152407q, simpleTypeM152407q2);
                    map2.put(simpleTypeM152407q2, simpleTypeM152407q);
                }
                return new Primitives(enumMap, map, map2);
            }
        });
        this.f176428e = storageManager.mo157062i(new Function1<Name, ClassDescriptor>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ClassDescriptor invoke(Name name) {
                ClassifierDescriptor classifierDescriptorMo153651f = KotlinBuiltIns.this.m152451s().mo153651f(name, NoLookupLocation.FROM_BUILTINS);
                if (classifierDescriptorMo153651f == null) {
                    throw new AssertionError("Built-in class " + StandardNames.f176493v.m155632c(name) + " is not found");
                }
                if (classifierDescriptorMo153651f instanceof ClassDescriptor) {
                    return (ClassDescriptor) classifierDescriptorMo153651f;
                }
                throw new AssertionError("Must be a class descriptor " + name + ", but was " + classifierDescriptorMo153651f);
            }
        });
    }

    /* JADX INFO: renamed from: A */
    private static KotlinType m152376A(KotlinType kotlinType, ModuleDescriptor moduleDescriptor) {
        ClassId classIdM156622k;
        ClassId classIdM152498a;
        ClassDescriptor classDescriptorM152733a;
        if (kotlinType == null) {
            m152385a(71);
        }
        if (moduleDescriptor == null) {
            m152385a(72);
        }
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        if (classifierDescriptorMo152538d == null) {
            return null;
        }
        UnsignedTypes unsignedTypes = UnsignedTypes.f176603a;
        if (!unsignedTypes.m152499b(classifierDescriptorMo152538d.getName()) || (classIdM156622k = DescriptorUtilsKt.m156622k(classifierDescriptorMo152538d)) == null || (classIdM152498a = unsignedTypes.m152498a(classIdM156622k)) == null || (classDescriptorM152733a = FindClassInModuleKt.m152733a(moduleDescriptor, classIdM152498a)) == null) {
            return null;
        }
        return classDescriptorM152733a.mo152678r();
    }

    /* JADX INFO: renamed from: A0 */
    public static boolean m152377A0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(TsExtractor.TS_STREAM_TYPE_AC3);
        }
        return m152398i0(kotlinType, StandardNames.FqNames.f176507E0.m155639j());
    }

    /* JADX INFO: renamed from: B0 */
    public static boolean m152378B0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m152385a(10);
        }
        while (declarationDescriptor != null) {
            if (declarationDescriptor instanceof PackageFragmentDescriptor) {
                return ((PackageFragmentDescriptor) declarationDescriptor).mo152790d().m155638i(StandardNames.f176492u);
            }
            declarationDescriptor = declarationDescriptor.mo152520b();
        }
        return false;
    }

    /* JADX INFO: renamed from: C0 */
    public static boolean m152379C0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(142);
        }
        return m152402m0(kotlinType, StandardNames.FqNames.f176545f);
    }

    /* JADX INFO: renamed from: D0 */
    public static boolean m152380D0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(132);
        }
        return m152415x0(kotlinType) || m152377A0(kotlinType) || m152416y0(kotlinType) || m152417z0(kotlinType);
    }

    /* JADX INFO: renamed from: N */
    public static PrimitiveType m152381N(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(92);
        }
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        if (classifierDescriptorMo152538d == null) {
            return null;
        }
        return m152382P(classifierDescriptorMo152538d);
    }

    /* JADX INFO: renamed from: P */
    public static PrimitiveType m152382P(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m152385a(77);
        }
        if (StandardNames.FqNames.f176515I0.contains(declarationDescriptor.getName())) {
            return (PrimitiveType) StandardNames.FqNames.f176519K0.get(DescriptorUtils.m156365m(declarationDescriptor));
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    private ClassDescriptor m152383Q(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m152385a(16);
        }
        return m152405p(primitiveType.m152468e().m155666b());
    }

    /* JADX INFO: renamed from: S */
    public static PrimitiveType m152384S(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m152385a(76);
        }
        if (StandardNames.FqNames.f176513H0.contains(declarationDescriptor.getName())) {
            return (PrimitiveType) StandardNames.FqNames.f176517J0.get(DescriptorUtils.m156365m(declarationDescriptor));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m152385a(int i3) {
        String str;
        int i4;
        switch (i3) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case 37:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
            case 59:
            case C13864o6.f102389f /* 60 */:
            case 61:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 68:
            case 69:
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 86:
            case 87:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case 67:
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case 85:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i3) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case 37:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
            case 59:
            case C13864o6.f102389f /* 60 */:
            case 61:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 68:
            case 69:
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 86:
            case 87:
                i4 = 2;
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case 67:
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case 85:
            default:
                i4 = 3;
                break;
        }
        Object[] objArr = new Object[i4];
        switch (i3) {
            case 1:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case 37:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
            case 59:
            case C13864o6.f102389f /* 60 */:
            case 61:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 68:
            case 69:
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 9:
            case 10:
            case 76:
            case 77:
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
            case 96:
            case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
            case 107:
            case 108:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
            case 160:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case 102:
            case 104:
            case 106:
            case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case 88:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
            case InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS /* 110 */:
            case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL /* 111 */:
            case 113:
            case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
            case BuildConfig.API_LEVEL /* 115 */:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
            case 125:
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
            case 127:
            case 128:
            case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
            case 131:
            case 132:
            case 133:
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case 136:
            case 137:
            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
            case 139:
            case IronSourceConstants.USING_CACHE_FOR_INIT_EVENT /* 140 */:
            case 141:
            case 142:
            case 144:
            case 145:
            case 148:
            case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 162:
                objArr[0] = "type";
                break;
            case 46:
                objArr[0] = "classSimpleName";
                break;
            case 67:
                objArr[0] = "arrayType";
                break;
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                objArr[0] = "notNullArrayType";
                break;
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                objArr[0] = "projectionType";
                break;
            case 79:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case InterfaceC13347c3.d.b.INSTANCE_DESTROYED /* 112 */:
                objArr[0] = "classDescriptor";
                break;
            case 161:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i3) {
            case 3:
                objArr[1] = "getAdditionalClassPartsProvider";
                break;
            case 4:
                objArr[1] = "getPlatformDependentDeclarationFilter";
                break;
            case 5:
                objArr[1] = "getClassDescriptorFactories";
                break;
            case 6:
                objArr[1] = "getStorageManager";
                break;
            case 7:
                objArr[1] = "getBuiltInsModule";
                break;
            case 8:
                objArr[1] = "getBuiltInPackagesImportedByDefault";
                break;
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case 67:
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case 85:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case 11:
                objArr[1] = "getBuiltInsPackageScope";
                break;
            case 13:
                objArr[1] = "getBuiltInClassByFqName";
                break;
            case 15:
                objArr[1] = "getBuiltInClassByName";
                break;
            case 18:
                objArr[1] = "getSuspendFunction";
                break;
            case 19:
                objArr[1] = "getKFunction";
                break;
            case 20:
                objArr[1] = "getKSuspendFunction";
                break;
            case 21:
                objArr[1] = "getKClass";
                break;
            case 22:
                objArr[1] = "getKCallable";
                break;
            case 23:
                objArr[1] = "getKProperty";
                break;
            case 24:
                objArr[1] = "getKProperty0";
                break;
            case 25:
                objArr[1] = "getKProperty1";
                break;
            case 26:
                objArr[1] = "getKProperty2";
                break;
            case 27:
                objArr[1] = "getKMutableProperty0";
                break;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                objArr[1] = "getKMutableProperty1";
                break;
            case 29:
                objArr[1] = "getKMutableProperty2";
                break;
            case 30:
                objArr[1] = "getIterator";
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                objArr[1] = "getIterable";
                break;
            case 32:
                objArr[1] = "getMutableIterable";
                break;
            case 33:
                objArr[1] = "getMutableIterator";
                break;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                objArr[1] = "getCollection";
                break;
            case C24020c9.f164483J /* 35 */:
                objArr[1] = "getMutableCollection";
                break;
            case 36:
                objArr[1] = "getList";
                break;
            case 37:
                objArr[1] = "getMutableList";
                break;
            case C24020c9.f164484K /* 38 */:
                objArr[1] = "getSet";
                break;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                objArr[1] = "getMutableSet";
                break;
            case 40:
                objArr[1] = "getMap";
                break;
            case 41:
                objArr[1] = "getMutableMap";
                break;
            case 42:
                objArr[1] = "getMapEntry";
                break;
            case 43:
                objArr[1] = "getMutableMapEntry";
                break;
            case 44:
                objArr[1] = "getListIterator";
                break;
            case 45:
                objArr[1] = "getMutableListIterator";
                break;
            case 47:
                objArr[1] = "getBuiltInTypeByClassName";
                break;
            case 48:
                objArr[1] = "getNothingType";
                break;
            case 49:
                objArr[1] = "getNullableNothingType";
                break;
            case 50:
                objArr[1] = "getAnyType";
                break;
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                objArr[1] = "getNullableAnyType";
                break;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                objArr[1] = "getDefaultBound";
                break;
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                objArr[1] = "getPrimitiveKotlinType";
                break;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                objArr[1] = "getNumberType";
                break;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                objArr[1] = "getByteType";
                break;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                objArr[1] = "getShortType";
                break;
            case 58:
                objArr[1] = "getIntType";
                break;
            case 59:
                objArr[1] = "getLongType";
                break;
            case C13864o6.f102389f /* 60 */:
                objArr[1] = "getFloatType";
                break;
            case 61:
                objArr[1] = "getDoubleType";
                break;
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                objArr[1] = "getCharType";
                break;
            case 63:
                objArr[1] = "getBooleanType";
                break;
            case 64:
                objArr[1] = "getUnitType";
                break;
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                objArr[1] = "getStringType";
                break;
            case 66:
                objArr[1] = "getIterableType";
                break;
            case 68:
            case 69:
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                objArr[1] = "getArrayElementType";
                break;
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                objArr[1] = "getPrimitiveArrayKotlinType";
                break;
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                objArr[1] = "getArrayType";
                break;
            case 86:
                objArr[1] = "getEnumType";
                break;
            case 87:
                objArr[1] = "getAnnotationType";
                break;
        }
        switch (i3) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case 37:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
            case 59:
            case C13864o6.f102389f /* 60 */:
            case 61:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 68:
            case 69:
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 86:
            case 87:
                break;
            case 9:
                objArr[2] = "isBuiltIn";
                break;
            case 10:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 46:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 67:
                objArr[2] = "getArrayElementType";
                break;
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                objArr[2] = "isAny";
                break;
            case InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS /* 110 */:
            case InterfaceC13347c3.d.b.INSTANCE_DESTROYED /* 112 */:
                objArr[2] = "isBoolean";
                break;
            case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL /* 111 */:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                objArr[2] = "isChar";
                break;
            case BuildConfig.API_LEVEL /* 115 */:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case 128:
                objArr[2] = "isUByteArray";
                break;
            case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                objArr[2] = "isUShortArray";
                break;
            case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
            case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case IronSourceConstants.USING_CACHE_FOR_INIT_EVENT /* 140 */:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isCloneable";
                break;
            case 161:
                objArr[2] = "isDeprecated";
                break;
            case 162:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i3) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 11:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
            case 33:
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
            case C24020c9.f164483J /* 35 */:
            case 36:
            case 37:
            case C24020c9.f164484K /* 38 */:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 47:
            case 48:
            case 49:
            case 50:
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
            case IronSourceConstants.SET_USER_ID /* 52 */:
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
            case 58:
            case 59:
            case C13864o6.f102389f /* 60 */:
            case 61:
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
            case 63:
            case 64:
            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
            case 66:
            case 68:
            case 69:
            case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
            case 86:
            case 87:
                throw new IllegalStateException(str2);
            case 9:
            case 10:
            case 12:
            case 14:
            case 16:
            case 17:
            case 46:
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
            case 67:
            case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
            case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
            case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
            case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
            case 85:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static boolean m152386a0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m152385a(108);
        }
        return m152393e(classDescriptor, StandardNames.FqNames.f176537b);
    }

    /* JADX INFO: renamed from: b0 */
    public static boolean m152388b0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(139);
        }
        return m152397h0(kotlinType, StandardNames.FqNames.f176537b);
    }

    /* JADX INFO: renamed from: c0 */
    public static boolean m152390c0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(88);
        }
        return m152397h0(kotlinType, StandardNames.FqNames.f176551i);
    }

    /* JADX INFO: renamed from: d0 */
    public static boolean m152392d0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m152385a(89);
        }
        return m152393e(classDescriptor, StandardNames.FqNames.f176551i) || m152382P(classDescriptor) != null;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m152393e(ClassifierDescriptor classifierDescriptor, FqNameUnsafe fqNameUnsafe) {
        if (classifierDescriptor == null) {
            m152385a(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS);
        }
        if (fqNameUnsafe == null) {
            m152385a(104);
        }
        return classifierDescriptor.getName().equals(fqNameUnsafe.m155649i()) && fqNameUnsafe.equals(DescriptorUtils.m156365m(classifierDescriptor));
    }

    /* JADX INFO: renamed from: e0 */
    public static boolean m152394e0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(90);
        }
        return m152390c0(kotlinType) || m152408q0(kotlinType);
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m152395f0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS);
        }
        return m152398i0(kotlinType, StandardNames.FqNames.f176553j);
    }

    /* JADX INFO: renamed from: g0 */
    public static boolean m152396g0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m152385a(9);
        }
        return DescriptorUtils.m156370r(declarationDescriptor, BuiltInsPackageFragment.class, false) != null;
    }

    /* JADX INFO: renamed from: h0 */
    private static boolean m152397h0(KotlinType kotlinType, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType == null) {
            m152385a(97);
        }
        if (fqNameUnsafe == null) {
            m152385a(98);
        }
        return m152414w0(kotlinType.mo156539J0(), fqNameUnsafe);
    }

    /* JADX INFO: renamed from: i0 */
    private static boolean m152398i0(KotlinType kotlinType, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType == null) {
            m152385a(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO);
        }
        if (fqNameUnsafe == null) {
            m152385a(TsExtractor.TS_STREAM_TYPE_E_AC3);
        }
        return m152397h0(kotlinType, fqNameUnsafe) && !kotlinType.mo153952K0();
    }

    /* JADX INFO: renamed from: j0 */
    public static boolean m152399j0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(141);
        }
        return m152406p0(kotlinType);
    }

    /* JADX INFO: renamed from: k0 */
    public static boolean m152400k0(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor == null) {
            m152385a(161);
        }
        if (declarationDescriptor.mo152665a().getAnnotations().mo152859X1(StandardNames.FqNames.f176583y)) {
            return true;
        }
        if (!(declarationDescriptor instanceof PropertyDescriptor)) {
            return false;
        }
        PropertyDescriptor propertyDescriptor = (PropertyDescriptor) declarationDescriptor;
        boolean zMo152838B = propertyDescriptor.mo152838B();
        PropertyGetterDescriptor getter = propertyDescriptor.getGetter();
        PropertySetterDescriptor setter = propertyDescriptor.getSetter();
        if (getter != null && m152400k0(getter)) {
            if (!zMo152838B) {
                return true;
            }
            if (setter != null && m152400k0(setter)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l0 */
    public static boolean m152401l0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m152385a(158);
        }
        return m152393e(classDescriptor, StandardNames.FqNames.f176554j0);
    }

    /* JADX INFO: renamed from: m0 */
    private static boolean m152402m0(KotlinType kotlinType, FqNameUnsafe fqNameUnsafe) {
        if (kotlinType == null) {
            m152385a(105);
        }
        if (fqNameUnsafe == null) {
            m152385a(106);
        }
        return !kotlinType.mo153952K0() && m152397h0(kotlinType, fqNameUnsafe);
    }

    /* JADX INFO: renamed from: n0 */
    public static boolean m152403n0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(136);
        }
        return m152404o0(kotlinType) && !TypeUtils.m157397l(kotlinType);
    }

    /* JADX INFO: renamed from: o0 */
    public static boolean m152404o0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(TsExtractor.TS_STREAM_TYPE_DTS);
        }
        return m152397h0(kotlinType, StandardNames.FqNames.f176539c);
    }

    /* JADX INFO: renamed from: p */
    private ClassDescriptor m152405p(String str) {
        if (str == null) {
            m152385a(14);
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) this.f176428e.invoke(Name.m155663g(str));
        if (classDescriptor == null) {
            m152385a(15);
        }
        return classDescriptor;
    }

    /* JADX INFO: renamed from: p0 */
    public static boolean m152406p0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT);
        }
        return m152388b0(kotlinType) && kotlinType.mo153952K0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public SimpleType m152407q(String str) {
        if (str == null) {
            m152385a(46);
        }
        SimpleType simpleTypeMo152678r = m152405p(str).mo152678r();
        if (simpleTypeMo152678r == null) {
            m152385a(47);
        }
        return simpleTypeMo152678r;
    }

    /* JADX INFO: renamed from: q0 */
    public static boolean m152408q0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(91);
        }
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        return (classifierDescriptorMo152538d == null || m152382P(classifierDescriptorMo152538d) == null) ? false : true;
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m152409r0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m152385a(96);
        }
        return m152384S(classDescriptor) != null;
    }

    /* JADX INFO: renamed from: s0 */
    public static boolean m152410s0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(94);
        }
        return !kotlinType.mo153952K0() && m152411t0(kotlinType);
    }

    /* JADX INFO: renamed from: t0 */
    public static boolean m152411t0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(95);
        }
        ClassifierDescriptor classifierDescriptorMo152538d = kotlinType.mo156539J0().mo152538d();
        return (classifierDescriptorMo152538d instanceof ClassDescriptor) && m152409r0((ClassDescriptor) classifierDescriptorMo152538d);
    }

    /* JADX INFO: renamed from: u0 */
    public static boolean m152412u0(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m152385a(107);
        }
        return m152393e(classDescriptor, StandardNames.FqNames.f176537b) || m152393e(classDescriptor, StandardNames.FqNames.f176539c);
    }

    /* JADX INFO: renamed from: v0 */
    public static boolean m152413v0(KotlinType kotlinType) {
        return kotlinType != null && m152402m0(kotlinType, StandardNames.FqNames.f176549h);
    }

    /* JADX INFO: renamed from: w0 */
    public static boolean m152414w0(TypeConstructor typeConstructor, FqNameUnsafe fqNameUnsafe) {
        if (typeConstructor == null) {
            m152385a(101);
        }
        if (fqNameUnsafe == null) {
            m152385a(102);
        }
        ClassifierDescriptor classifierDescriptorMo152538d = typeConstructor.mo152538d();
        return (classifierDescriptorMo152538d instanceof ClassDescriptor) && m152393e(classifierDescriptorMo152538d, fqNameUnsafe);
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m152415x0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(128);
        }
        return m152398i0(kotlinType, StandardNames.FqNames.f176505D0.m155639j());
    }

    /* JADX INFO: renamed from: y0 */
    public static boolean m152416y0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        }
        return m152398i0(kotlinType, StandardNames.FqNames.f176509F0.m155639j());
    }

    /* JADX INFO: renamed from: z0 */
    public static boolean m152417z0(KotlinType kotlinType) {
        if (kotlinType == null) {
            m152385a(131);
        }
        return m152398i0(kotlinType, StandardNames.FqNames.f176511G0.m155639j());
    }

    /* JADX INFO: renamed from: B */
    public SimpleType m152418B() {
        SimpleType simpleTypeM152432R = m152432R(PrimitiveType.FLOAT);
        if (simpleTypeM152432R == null) {
            m152385a(60);
        }
        return simpleTypeM152432R;
    }

    /* JADX INFO: renamed from: C */
    public ClassDescriptor m152419C(int i3) {
        return m152405p(StandardNames.m152479b(i3));
    }

    /* JADX INFO: renamed from: D */
    public SimpleType m152420D() {
        SimpleType simpleTypeM152432R = m152432R(PrimitiveType.INT);
        if (simpleTypeM152432R == null) {
            m152385a(58);
        }
        return simpleTypeM152432R;
    }

    /* JADX INFO: renamed from: E */
    public ClassDescriptor m152421E() {
        ClassDescriptor classDescriptorM152449o = m152449o(StandardNames.FqNames.f176554j0.m155652l());
        if (classDescriptorM152449o == null) {
            m152385a(21);
        }
        return classDescriptorM152449o;
    }

    /* JADX INFO: renamed from: E0 */
    public void m152422E0(final ModuleDescriptorImpl moduleDescriptorImpl) {
        if (moduleDescriptorImpl == null) {
            m152385a(1);
        }
        this.f176429f.mo157059f(new Function0<Void>() { // from class: kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns.4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void invoke() {
                if (KotlinBuiltIns.this.f176424a == null) {
                    KotlinBuiltIns.this.f176424a = moduleDescriptorImpl;
                    return null;
                }
                throw new AssertionError("Built-ins module is already set: " + KotlinBuiltIns.this.f176424a + " (attempting to reset to " + moduleDescriptorImpl + ")");
            }
        });
    }

    /* JADX INFO: renamed from: F */
    public SimpleType m152423F() {
        SimpleType simpleTypeM152432R = m152432R(PrimitiveType.LONG);
        if (simpleTypeM152432R == null) {
            m152385a(59);
        }
        return simpleTypeM152432R;
    }

    /* JADX INFO: renamed from: G */
    public ClassDescriptor m152424G() {
        return m152405p("Nothing");
    }

    /* JADX INFO: renamed from: H */
    public SimpleType m152425H() {
        SimpleType simpleTypeMo152678r = m152424G().mo152678r();
        if (simpleTypeMo152678r == null) {
            m152385a(48);
        }
        return simpleTypeMo152678r;
    }

    /* JADX INFO: renamed from: I */
    public SimpleType m152426I() {
        SimpleType simpleTypeMo153953Q0 = m152443i().mo153881N0(true);
        if (simpleTypeMo153953Q0 == null) {
            m152385a(51);
        }
        return simpleTypeMo153953Q0;
    }

    /* JADX INFO: renamed from: J */
    public SimpleType m152427J() {
        SimpleType simpleTypeMo153953Q0 = m152425H().mo153881N0(true);
        if (simpleTypeMo153953Q0 == null) {
            m152385a(49);
        }
        return simpleTypeMo153953Q0;
    }

    /* JADX INFO: renamed from: K */
    public ClassDescriptor m152428K() {
        return m152405p("Number");
    }

    /* JADX INFO: renamed from: L */
    public SimpleType m152429L() {
        SimpleType simpleTypeMo152678r = m152428K().mo152678r();
        if (simpleTypeMo152678r == null) {
            m152385a(55);
        }
        return simpleTypeMo152678r;
    }

    /* JADX INFO: renamed from: M */
    protected PlatformDependentDeclarationFilter mo152430M() {
        PlatformDependentDeclarationFilter.NoPlatformDependent noPlatformDependent = PlatformDependentDeclarationFilter.NoPlatformDependent.f176925a;
        if (noPlatformDependent == null) {
            m152385a(4);
        }
        return noPlatformDependent;
    }

    /* JADX INFO: renamed from: O */
    public SimpleType m152431O(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m152385a(73);
        }
        SimpleType simpleType = (SimpleType) ((Primitives) this.f176426c.invoke()).f176435a.get(primitiveType);
        if (simpleType == null) {
            m152385a(74);
        }
        return simpleType;
    }

    /* JADX INFO: renamed from: R */
    public SimpleType m152432R(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m152385a(53);
        }
        SimpleType simpleTypeMo152678r = m152383Q(primitiveType).mo152678r();
        if (simpleTypeMo152678r == null) {
            m152385a(54);
        }
        return simpleTypeMo152678r;
    }

    /* JADX INFO: renamed from: T */
    public SimpleType m152433T() {
        SimpleType simpleTypeM152432R = m152432R(PrimitiveType.SHORT);
        if (simpleTypeM152432R == null) {
            m152385a(57);
        }
        return simpleTypeM152432R;
    }

    /* JADX INFO: renamed from: U */
    protected StorageManager m152434U() {
        StorageManager storageManager = this.f176429f;
        if (storageManager == null) {
            m152385a(6);
        }
        return storageManager;
    }

    /* JADX INFO: renamed from: V */
    public ClassDescriptor m152435V() {
        return m152405p("String");
    }

    /* JADX INFO: renamed from: W */
    public SimpleType m152436W() {
        SimpleType simpleTypeMo152678r = m152435V().mo152678r();
        if (simpleTypeMo152678r == null) {
            m152385a(65);
        }
        return simpleTypeMo152678r;
    }

    /* JADX INFO: renamed from: X */
    public ClassDescriptor m152437X(int i3) {
        ClassDescriptor classDescriptorM152449o = m152449o(StandardNames.f176485n.m155632c(Name.m155663g(StandardNames.m152481d(i3))));
        if (classDescriptorM152449o == null) {
            m152385a(18);
        }
        return classDescriptorM152449o;
    }

    /* JADX INFO: renamed from: Y */
    public ClassDescriptor m152438Y() {
        return m152405p("Unit");
    }

    /* JADX INFO: renamed from: Z */
    public SimpleType m152439Z() {
        SimpleType simpleTypeMo152678r = m152438Y().mo152678r();
        if (simpleTypeMo152678r == null) {
            m152385a(64);
        }
        return simpleTypeMo152678r;
    }

    /* JADX INFO: renamed from: f */
    protected void m152440f(boolean z2) {
        ModuleDescriptorImpl moduleDescriptorImpl = new ModuleDescriptorImpl(f176423g, this.f176429f, this, null);
        this.f176424a = moduleDescriptorImpl;
        moduleDescriptorImpl.m153039O0(BuiltInsLoader.f176415a.m152349a().mo152348a(this.f176429f, this.f176424a, mo152454v(), mo152430M(), mo152441g(), z2));
        ModuleDescriptorImpl moduleDescriptorImpl2 = this.f176424a;
        moduleDescriptorImpl2.m153044U0(moduleDescriptorImpl2);
    }

    /* JADX INFO: renamed from: g */
    protected AdditionalClassPartsProvider mo152441g() {
        AdditionalClassPartsProvider.None none = AdditionalClassPartsProvider.None.f176923a;
        if (none == null) {
            m152385a(3);
        }
        return none;
    }

    /* JADX INFO: renamed from: h */
    public ClassDescriptor m152442h() {
        return m152405p("Any");
    }

    /* JADX INFO: renamed from: i */
    public SimpleType m152443i() {
        SimpleType simpleTypeMo152678r = m152442h().mo152678r();
        if (simpleTypeMo152678r == null) {
            m152385a(50);
        }
        return simpleTypeMo152678r;
    }

    /* JADX INFO: renamed from: j */
    public ClassDescriptor m152444j() {
        return m152405p("Array");
    }

    /* JADX INFO: renamed from: k */
    public KotlinType m152445k(KotlinType kotlinType) {
        KotlinType kotlinTypeM152376A;
        if (kotlinType == null) {
            m152385a(67);
        }
        if (m152390c0(kotlinType)) {
            if (kotlinType.mo156537H0().size() != 1) {
                throw new IllegalStateException();
            }
            KotlinType type = ((TypeProjection) kotlinType.mo156537H0().get(0)).getType();
            if (type == null) {
                m152385a(68);
            }
            return type;
        }
        KotlinType kotlinTypeM157399n = TypeUtils.m157399n(kotlinType);
        KotlinType kotlinType2 = (KotlinType) ((Primitives) this.f176426c.invoke()).f176437c.get(kotlinTypeM157399n);
        if (kotlinType2 != null) {
            return kotlinType2;
        }
        ModuleDescriptor moduleDescriptorM156361i = DescriptorUtils.m156361i(kotlinTypeM157399n);
        if (moduleDescriptorM156361i != null && (kotlinTypeM152376A = m152376A(kotlinTypeM157399n, moduleDescriptorM156361i)) != null) {
            return kotlinTypeM152376A;
        }
        throw new IllegalStateException("not array: " + kotlinType);
    }

    /* JADX INFO: renamed from: l */
    public SimpleType m152446l(Variance variance, KotlinType kotlinType) {
        if (variance == null) {
            m152385a(82);
        }
        if (kotlinType == null) {
            m152385a(83);
        }
        SimpleType simpleTypeM152447m = m152447m(variance, kotlinType, Annotations.f176841A8.m152862b());
        if (simpleTypeM152447m == null) {
            m152385a(84);
        }
        return simpleTypeM152447m;
    }

    /* JADX INFO: renamed from: m */
    public SimpleType m152447m(Variance variance, KotlinType kotlinType, Annotations annotations) {
        if (variance == null) {
            m152385a(78);
        }
        if (kotlinType == null) {
            m152385a(79);
        }
        if (annotations == null) {
            m152385a(80);
        }
        SimpleType simpleTypeM157226g = KotlinTypeFactory.m157226g(TypeAttributesKt.m157308b(annotations), m152444j(), Collections.singletonList(new TypeProjectionImpl(variance, kotlinType)));
        if (simpleTypeM157226g == null) {
            m152385a(81);
        }
        return simpleTypeM157226g;
    }

    /* JADX INFO: renamed from: n */
    public SimpleType m152448n() {
        SimpleType simpleTypeM152432R = m152432R(PrimitiveType.BOOLEAN);
        if (simpleTypeM152432R == null) {
            m152385a(63);
        }
        return simpleTypeM152432R;
    }

    /* JADX INFO: renamed from: o */
    public ClassDescriptor m152449o(FqName fqName) {
        if (fqName == null) {
            m152385a(12);
        }
        ClassDescriptor classDescriptorM152708d = DescriptorUtilKt.m152708d(m152450r(), fqName, NoLookupLocation.FROM_BUILTINS);
        if (classDescriptorM152708d == null) {
            m152385a(13);
        }
        return classDescriptorM152708d;
    }

    /* JADX INFO: renamed from: r */
    public ModuleDescriptorImpl m152450r() {
        if (this.f176424a == null) {
            this.f176424a = (ModuleDescriptorImpl) this.f176425b.invoke();
        }
        ModuleDescriptorImpl moduleDescriptorImpl = this.f176424a;
        if (moduleDescriptorImpl == null) {
            m152385a(7);
        }
        return moduleDescriptorImpl;
    }

    /* JADX INFO: renamed from: s */
    public MemberScope m152451s() {
        MemberScope memberScopeMo152803q = m152450r().mo152772L(StandardNames.f176493v).mo152803q();
        if (memberScopeMo152803q == null) {
            m152385a(11);
        }
        return memberScopeMo152803q;
    }

    /* JADX INFO: renamed from: t */
    public SimpleType m152452t() {
        SimpleType simpleTypeM152432R = m152432R(PrimitiveType.BYTE);
        if (simpleTypeM152432R == null) {
            m152385a(56);
        }
        return simpleTypeM152432R;
    }

    /* JADX INFO: renamed from: u */
    public SimpleType m152453u() {
        SimpleType simpleTypeM152432R = m152432R(PrimitiveType.CHAR);
        if (simpleTypeM152432R == null) {
            m152385a(62);
        }
        return simpleTypeM152432R;
    }

    /* JADX INFO: renamed from: v */
    protected Iterable mo152454v() {
        List listSingletonList = Collections.singletonList(new BuiltInFictitiousFunctionClassFactory(this.f176429f, m152450r()));
        if (listSingletonList == null) {
            m152385a(5);
        }
        return listSingletonList;
    }

    /* JADX INFO: renamed from: w */
    public ClassDescriptor m152455w() {
        ClassDescriptor classDescriptorM152449o = m152449o(StandardNames.FqNames.f176530V);
        if (classDescriptorM152449o == null) {
            m152385a(34);
        }
        return classDescriptorM152449o;
    }

    /* JADX INFO: renamed from: x */
    public ClassDescriptor m152456x() {
        return m152405p("Comparable");
    }

    /* JADX INFO: renamed from: y */
    public SimpleType m152457y() {
        SimpleType simpleTypeM152426I = m152426I();
        if (simpleTypeM152426I == null) {
            m152385a(52);
        }
        return simpleTypeM152426I;
    }

    /* JADX INFO: renamed from: z */
    public SimpleType m152458z() {
        SimpleType simpleTypeM152432R = m152432R(PrimitiveType.DOUBLE);
        if (simpleTypeM152432R == null) {
            m152385a(61);
        }
        return simpleTypeM152432R;
    }
}
