package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class JvmAbi {

    /* JADX INFO: renamed from: a */
    public static final JvmAbi f177357a = new JvmAbi();

    /* JADX INFO: renamed from: b */
    public static final FqName f177358b;

    /* JADX INFO: renamed from: c */
    public static final ClassId f177359c;

    /* JADX INFO: renamed from: d */
    private static final ClassId f177360d;

    /* JADX INFO: renamed from: e */
    private static final ClassId f177361e;

    static {
        FqName fqName = new FqName("kotlin.jvm.JvmField");
        f177358b = fqName;
        ClassId classIdM155619m = ClassId.m155619m(fqName);
        Intrinsics.m151743i(classIdM155619m, "topLevel(JVM_FIELD_ANNOTATION_FQ_NAME)");
        f177359c = classIdM155619m;
        ClassId classIdM155619m2 = ClassId.m155619m(new FqName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        Intrinsics.m151743i(classIdM155619m2, "topLevel(FqName(\"kotlin.….ReflectionFactoryImpl\"))");
        f177360d = classIdM155619m2;
        ClassId classIdM155617e = ClassId.m155617e("kotlin/jvm/internal/RepeatableContainer");
        Intrinsics.m151743i(classIdM155617e, "fromString(\"kotlin/jvm/i…nal/RepeatableContainer\")");
        f177361e = classIdM155617e;
    }

    private JvmAbi() {
    }

    /* JADX INFO: renamed from: b */
    public static final String m153439b(String propertyName) {
        Intrinsics.m151744j(propertyName, "propertyName");
        if (m153443f(propertyName)) {
            return propertyName;
        }
        return "get" + CapitalizeDecapitalizeKt.m157687a(propertyName);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m153440c(String name) {
        Intrinsics.m151744j(name, "name");
        return StringsKt.m157971R(name, "get", false, 2, null) || StringsKt.m157971R(name, "is", false, 2, null);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m153441d(String name) {
        Intrinsics.m151744j(name, "name");
        return StringsKt.m157971R(name, "set", false, 2, null);
    }

    /* JADX INFO: renamed from: e */
    public static final String m153442e(String propertyName) {
        String strM157687a;
        Intrinsics.m151744j(propertyName, "propertyName");
        StringBuilder sb = new StringBuilder();
        sb.append("set");
        if (m153443f(propertyName)) {
            strM157687a = propertyName.substring(2);
            Intrinsics.m151743i(strM157687a, "this as java.lang.String).substring(startIndex)");
        } else {
            strM157687a = CapitalizeDecapitalizeKt.m157687a(propertyName);
        }
        sb.append(strM157687a);
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m153443f(String name) {
        Intrinsics.m151744j(name, "name");
        if (!StringsKt.m157971R(name, "is", false, 2, null) || name.length() == 2) {
            return false;
        }
        char cCharAt = name.charAt(2);
        return Intrinsics.m151746l(97, cCharAt) > 0 || Intrinsics.m151746l(cCharAt, 122) > 0;
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m153444a() {
        return f177361e;
    }
}
