package androidx.p507navigation.serialization;

import androidx.p507navigation.NavType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "Landroidx/navigation/NavType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Landroidx/navigation/NavType;", "Landroidx/navigation/serialization/InternalType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Landroidx/navigation/serialization/InternalType;", "Ljava/lang/Class;", "a", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/lang/Class;", "Lkotlin/reflect/KType;", "kType", "", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlin/reflect/KType;)Z", "navigation-common_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class NavTypeConverterKt {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f46103a;

        static {
            int[] iArr = new int[InternalType.values().length];
            try {
                iArr[InternalType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InternalType.BOOL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InternalType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[InternalType.LONG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[InternalType.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[InternalType.INT_NULLABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[InternalType.BOOL_NULLABLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[InternalType.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[InternalType.DOUBLE_NULLABLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[InternalType.FLOAT_NULLABLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[InternalType.LONG_NULLABLE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[InternalType.STRING_NULLABLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[InternalType.INT_ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[InternalType.BOOL_ARRAY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[InternalType.DOUBLE_ARRAY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[InternalType.FLOAT_ARRAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[InternalType.LONG_ARRAY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[InternalType.ARRAY.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[InternalType.LIST.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[InternalType.ENUM.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[InternalType.ENUM_NULLABLE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            f46103a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    private static final Class m39128a(SerialDescriptor serialDescriptor) {
        String strJ = StringsKt.m157963J(serialDescriptor.getSerialName(), "?", "", false, 4, null);
        try {
            Class<?> cls = Class.forName(strJ);
            Intrinsics.m151743i(cls, "forName(className)");
            return cls;
        } catch (ClassNotFoundException unused) {
            if (StringsKt.m158007W(strJ, ".", false, 2, null)) {
                Class<?> cls2 = Class.forName(new Regex("(\\.+)(?!.*\\.)").m157912j(strJ, "\\$"));
                Intrinsics.m151743i(cls2, "forName(className)");
                return cls2;
            }
            throw new IllegalArgumentException("Cannot find class with name \"" + serialDescriptor.getSerialName() + "\". Ensure that the serialName for this argument is the default fully qualified name");
        }
    }

    /* JADX INFO: renamed from: b */
    public static final NavType m39129b(SerialDescriptor serialDescriptor) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        InternalType internalTypeM39131d = m39131d(serialDescriptor);
        int[] iArr = WhenMappings.f46103a;
        switch (iArr[internalTypeM39131d.ordinal()]) {
            case 1:
                return NavType.f45915d;
            case 2:
                return NavType.f45925n;
            case 3:
                return NavType.f45922k;
            case 4:
                return NavType.f45919h;
            case 5:
                return InternalNavType.f46067a.m39079h();
            case 6:
                return InternalNavType.f46067a.m39077f();
            case 7:
                return InternalNavType.f46067a.m39072a();
            case 8:
                return InternalNavType.f46067a.m39075d();
            case 9:
                return InternalNavType.f46067a.m39074c();
            case 10:
                return InternalNavType.f46067a.m39076e();
            case 11:
                return InternalNavType.f46067a.m39078g();
            case 12:
                return NavType.f45928q;
            case 13:
                return NavType.f45917f;
            case 14:
                return NavType.f45926o;
            case 15:
                return InternalNavType.f46067a.m39073b();
            case 16:
                return NavType.f45923l;
            case 17:
                return NavType.f45920i;
            case 18:
                return m39131d(serialDescriptor.mo55169d(0)) == InternalType.STRING ? NavType.f45929r : UNKNOWN.f46130t;
            case 19:
                int i3 = iArr[m39131d(serialDescriptor.mo55169d(0)).ordinal()];
                if (i3 == 1) {
                    return NavType.f45918g;
                }
                if (i3 == 2) {
                    return NavType.f45927p;
                }
                if (i3 == 3) {
                    return NavType.f45924m;
                }
                if (i3 != 4) {
                    return i3 != 5 ? UNKNOWN.f46130t : NavType.f45930s;
                }
                return NavType.f45921j;
            case 20:
                NavType navTypeM38868d = NavType.INSTANCE.m38868d(m39128a(serialDescriptor), false);
                return navTypeM38868d == null ? UNKNOWN.f46130t : navTypeM38868d;
            case 21:
                Class clsM39128a = m39128a(serialDescriptor);
                if (!Enum.class.isAssignableFrom(clsM39128a)) {
                    return UNKNOWN.f46130t;
                }
                Intrinsics.m151742h(clsM39128a, "null cannot be cast to non-null type java.lang.Class<kotlin.Enum<*>?>");
                return new InternalNavType.EnumNullableType(clsM39128a);
            default:
                return UNKNOWN.f46130t;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m39130c(SerialDescriptor serialDescriptor, KType kType) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        Intrinsics.m151744j(kType, "kType");
        if (serialDescriptor.mo55167b() != kType.mo151826p()) {
            return false;
        }
        KSerializer kSerializerM159859f = SerializersKt.m159859f(kType);
        if (kSerializerM159859f != null) {
            return Intrinsics.m151739e(serialDescriptor, kSerializerM159859f.getDescriptor());
        }
        throw new IllegalStateException("Custom serializers declared directly on a class field via @Serializable(with = ...) is currently not supported by safe args for both custom types and third-party types. Please use @Serializable or @Serializable(with = ...) on the class or object declaration.");
    }

    /* JADX INFO: renamed from: d */
    private static final InternalType m39131d(SerialDescriptor serialDescriptor) {
        String strJ = StringsKt.m157963J(serialDescriptor.getSerialName(), "?", "", false, 4, null);
        if (Intrinsics.m151739e(serialDescriptor.getKind(), SerialKind.ENUM.f182609a)) {
            return serialDescriptor.mo55167b() ? InternalType.ENUM_NULLABLE : InternalType.ENUM;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.Int")) {
            return serialDescriptor.mo55167b() ? InternalType.INT_NULLABLE : InternalType.INT;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.Boolean")) {
            return serialDescriptor.mo55167b() ? InternalType.BOOL_NULLABLE : InternalType.BOOL;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.Double")) {
            return serialDescriptor.mo55167b() ? InternalType.DOUBLE_NULLABLE : InternalType.DOUBLE;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.Double")) {
            return InternalType.DOUBLE;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.Float")) {
            return serialDescriptor.mo55167b() ? InternalType.FLOAT_NULLABLE : InternalType.FLOAT;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.Long")) {
            return serialDescriptor.mo55167b() ? InternalType.LONG_NULLABLE : InternalType.LONG;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.String")) {
            return serialDescriptor.mo55167b() ? InternalType.STRING_NULLABLE : InternalType.STRING;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.IntArray")) {
            return InternalType.INT_ARRAY;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.DoubleArray")) {
            return InternalType.DOUBLE_ARRAY;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.BooleanArray")) {
            return InternalType.BOOL_ARRAY;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.FloatArray")) {
            return InternalType.FLOAT_ARRAY;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.LongArray")) {
            return InternalType.LONG_ARRAY;
        }
        if (Intrinsics.m151739e(strJ, "kotlin.Array")) {
            return InternalType.ARRAY;
        }
        return StringsKt.m157971R(strJ, "kotlin.collections.ArrayList", false, 2, null) ? InternalType.LIST : InternalType.UNKNOWN;
    }
}
