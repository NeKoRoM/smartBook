package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
final class JvmTypeFactoryImpl implements JvmTypeFactory<JvmType> {

    /* JADX INFO: renamed from: a */
    public static final JvmTypeFactoryImpl f177919a = new JvmTypeFactoryImpl();

    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f177920a;

        static {
            int[] iArr = new int[PrimitiveType.values().length];
            try {
                iArr[PrimitiveType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimitiveType.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimitiveType.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrimitiveType.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PrimitiveType.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PrimitiveType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PrimitiveType.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PrimitiveType.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f177920a = iArr;
        }
    }

    private JvmTypeFactoryImpl() {
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public JvmType mo154175c(JvmType possiblyPrimitiveType) {
        Intrinsics.m151744j(possiblyPrimitiveType, "possiblyPrimitiveType");
        if (!(possiblyPrimitiveType instanceof JvmType.Primitive)) {
            return possiblyPrimitiveType;
        }
        JvmType.Primitive primitive = (JvmType.Primitive) possiblyPrimitiveType;
        if (primitive.m154172i() == null) {
            return possiblyPrimitiveType;
        }
        String strM156660f = JvmClassName.m156657c(primitive.m154172i().m156668i()).m156660f();
        Intrinsics.m151743i(strM156660f, "byFqNameWithoutInnerClas…apperFqName).internalName");
        return mo154178f(strM156660f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public JvmType mo154173a(String representation) {
        JvmPrimitiveType jvmPrimitiveType;
        JvmType object;
        Intrinsics.m151744j(representation, "representation");
        representation.length();
        char cCharAt = representation.charAt(0);
        JvmPrimitiveType[] jvmPrimitiveTypeArrValues = JvmPrimitiveType.values();
        int length = jvmPrimitiveTypeArrValues.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                jvmPrimitiveType = null;
                break;
            }
            jvmPrimitiveType = jvmPrimitiveTypeArrValues[i3];
            if (jvmPrimitiveType.m156665d().charAt(0) == cCharAt) {
                break;
            }
            i3++;
        }
        if (jvmPrimitiveType != null) {
            return new JvmType.Primitive(jvmPrimitiveType);
        }
        if (cCharAt == 'V') {
            return new JvmType.Primitive(null);
        }
        if (cCharAt == '[') {
            String strSubstring = representation.substring(1);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String).substring(startIndex)");
            object = new JvmType.Array(mo154173a(strSubstring));
        } else {
            if (cCharAt == 'L') {
                StringsKt.m158015a0(representation, ';', false, 2, null);
            }
            String strSubstring2 = representation.substring(1, representation.length() - 1);
            Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            object = new JvmType.Object(strSubstring2);
        }
        return object;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public JvmType.Object mo154178f(String internalName) {
        Intrinsics.m151744j(internalName, "internalName");
        return new JvmType.Object(internalName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public JvmType mo154176d(PrimitiveType primitiveType) {
        Intrinsics.m151744j(primitiveType, "primitiveType");
        switch (WhenMappings.f177920a[primitiveType.ordinal()]) {
            case 1:
                return JvmType.f177907a.m154163a();
            case 2:
                return JvmType.f177907a.m154165c();
            case 3:
                return JvmType.f177907a.m154164b();
            case 4:
                return JvmType.f177907a.m154170h();
            case 5:
                return JvmType.f177907a.m154168f();
            case 6:
                return JvmType.f177907a.m154167e();
            case 7:
                return JvmType.f177907a.m154169g();
            case 8:
                return JvmType.f177907a.m154166d();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public JvmType mo154174b() {
        return mo154178f("java/lang/Class");
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.JvmTypeFactory
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public String mo154177e(JvmType type) {
        String strM156665d;
        Intrinsics.m151744j(type, "type");
        if (type instanceof JvmType.Array) {
            return '[' + mo154177e(((JvmType.Array) type).m154162i());
        }
        if (type instanceof JvmType.Primitive) {
            JvmPrimitiveType jvmPrimitiveTypeM154172i = ((JvmType.Primitive) type).m154172i();
            return (jvmPrimitiveTypeM154172i == null || (strM156665d = jvmPrimitiveTypeM154172i.m156665d()) == null) ? "V" : strM156665d;
        }
        if (!(type instanceof JvmType.Object)) {
            throw new NoWhenBranchMatchedException();
        }
        return 'L' + ((JvmType.Object) type).m154171i() + ';';
    }
}
