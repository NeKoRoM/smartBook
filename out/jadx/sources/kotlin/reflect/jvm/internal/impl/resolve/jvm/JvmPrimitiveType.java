package kotlin.reflect.jvm.internal.impl.resolve.jvm;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes5.dex */
public enum JvmPrimitiveType {
    BOOLEAN(PrimitiveType.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(PrimitiveType.CHAR, "char", "C", "java.lang.Character"),
    BYTE(PrimitiveType.BYTE, "byte", "B", "java.lang.Byte"),
    SHORT(PrimitiveType.SHORT, "short", "S", "java.lang.Short"),
    INT(PrimitiveType.INT, "int", "I", "java.lang.Integer"),
    FLOAT(PrimitiveType.FLOAT, "float", "F", "java.lang.Float"),
    LONG(PrimitiveType.LONG, "long", "J", "java.lang.Long"),
    DOUBLE(PrimitiveType.DOUBLE, "double", "D", "java.lang.Double");


    /* JADX INFO: renamed from: o */
    private static final Set f179289o = new HashSet();

    /* JADX INFO: renamed from: p */
    private static final Map f179290p = new HashMap();

    /* JADX INFO: renamed from: q */
    private static final Map f179291q = new EnumMap(PrimitiveType.class);

    /* JADX INFO: renamed from: r */
    private static final Map f179292r = new HashMap();

    /* JADX INFO: renamed from: b */
    private final PrimitiveType f179294b;

    /* JADX INFO: renamed from: c */
    private final String f179295c;

    /* JADX INFO: renamed from: d */
    private final String f179296d;

    /* JADX INFO: renamed from: f */
    private final FqName f179297f;

    static {
        for (JvmPrimitiveType jvmPrimitiveType : values()) {
            f179289o.add(jvmPrimitiveType.m156668i());
            f179290p.put(jvmPrimitiveType.m156666e(), jvmPrimitiveType);
            f179291q.put(jvmPrimitiveType.m156667g(), jvmPrimitiveType);
            f179292r.put(jvmPrimitiveType.m156665d(), jvmPrimitiveType);
        }
    }

    JvmPrimitiveType(PrimitiveType primitiveType, String str, String str2, String str3) {
        if (primitiveType == null) {
            m156662a(6);
        }
        if (str == null) {
            m156662a(7);
        }
        if (str2 == null) {
            m156662a(8);
        }
        if (str3 == null) {
            m156662a(9);
        }
        this.f179294b = primitiveType;
        this.f179295c = str;
        this.f179296d = str2;
        this.f179297f = new FqName(str3);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m156662a(int i3) {
        String str;
        int i4;
        if (i3 != 2 && i3 != 4) {
            switch (i3) {
                case 10:
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i3 != 2 && i3 != 4) {
            switch (i3) {
                case 10:
                case 11:
                case 12:
                case 13:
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
            case 1:
            case 7:
                objArr[0] = "name";
                break;
            case 2:
            case 4:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            case 3:
                objArr[0] = "type";
                break;
            case 5:
            case 8:
                objArr[0] = CampaignEx.JSON_KEY_DESC;
                break;
            case 6:
                objArr[0] = "primitiveType";
                break;
            case 9:
                objArr[0] = "wrapperClassName";
                break;
            default:
                objArr[0] = "className";
                break;
        }
        if (i3 != 2 && i3 != 4) {
            switch (i3) {
                case 10:
                    objArr[1] = "getPrimitiveType";
                    break;
                case 11:
                    objArr[1] = "getJavaKeywordName";
                    break;
                case 12:
                    objArr[1] = "getDesc";
                    break;
                case 13:
                    objArr[1] = "getWrapperFqName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                    break;
            }
        } else {
            objArr[1] = "get";
        }
        switch (i3) {
            case 1:
            case 3:
                objArr[2] = "get";
                break;
            case 2:
            case 4:
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            case 5:
                objArr[2] = "getByDesc";
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "isWrapperClassName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i3 != 2 && i3 != 4) {
            switch (i3) {
                case 10:
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static JvmPrimitiveType m156663b(String str) {
        if (str == null) {
            m156662a(1);
        }
        JvmPrimitiveType jvmPrimitiveType = (JvmPrimitiveType) f179290p.get(str);
        if (jvmPrimitiveType != null) {
            return jvmPrimitiveType;
        }
        throw new AssertionError("Non-primitive type name passed: " + str);
    }

    /* JADX INFO: renamed from: c */
    public static JvmPrimitiveType m156664c(PrimitiveType primitiveType) {
        if (primitiveType == null) {
            m156662a(3);
        }
        JvmPrimitiveType jvmPrimitiveType = (JvmPrimitiveType) f179291q.get(primitiveType);
        if (jvmPrimitiveType == null) {
            m156662a(4);
        }
        return jvmPrimitiveType;
    }

    /* JADX INFO: renamed from: d */
    public String m156665d() {
        String str = this.f179296d;
        if (str == null) {
            m156662a(12);
        }
        return str;
    }

    /* JADX INFO: renamed from: e */
    public String m156666e() {
        String str = this.f179295c;
        if (str == null) {
            m156662a(11);
        }
        return str;
    }

    /* JADX INFO: renamed from: g */
    public PrimitiveType m156667g() {
        PrimitiveType primitiveType = this.f179294b;
        if (primitiveType == null) {
            m156662a(10);
        }
        return primitiveType;
    }

    /* JADX INFO: renamed from: i */
    public FqName m156668i() {
        FqName fqName = this.f179297f;
        if (fqName == null) {
            m156662a(13);
        }
        return fqName;
    }
}
