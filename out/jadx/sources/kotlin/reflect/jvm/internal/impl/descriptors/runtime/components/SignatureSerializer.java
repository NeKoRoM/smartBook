package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;

/* JADX INFO: loaded from: classes8.dex */
final class SignatureSerializer {

    /* JADX INFO: renamed from: a */
    public static final SignatureSerializer f177187a = new SignatureSerializer();

    private SignatureSerializer() {
    }

    /* JADX INFO: renamed from: a */
    public final String m153191a(Constructor constructor) {
        Intrinsics.m151744j(constructor, "constructor");
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        Intrinsics.m151743i(parameterTypes, "constructor.parameterTypes");
        for (Class<?> parameterType : parameterTypes) {
            Intrinsics.m151743i(parameterType, "parameterType");
            sb.append(ReflectClassUtilKt.m153215b(parameterType));
        }
        sb.append(")V");
        String string = sb.toString();
        Intrinsics.m151743i(string, "sb.toString()");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final String m153192b(Field field) {
        Intrinsics.m151744j(field, "field");
        Class<?> type = field.getType();
        Intrinsics.m151743i(type, "field.type");
        return ReflectClassUtilKt.m153215b(type);
    }

    /* JADX INFO: renamed from: c */
    public final String m153193c(Method method) {
        Intrinsics.m151744j(method, "method");
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.m151743i(parameterTypes, "method.parameterTypes");
        for (Class<?> parameterType : parameterTypes) {
            Intrinsics.m151743i(parameterType, "parameterType");
            sb.append(ReflectClassUtilKt.m153215b(parameterType));
        }
        sb.append(")");
        Class<?> returnType = method.getReturnType();
        Intrinsics.m151743i(returnType, "method.returnType");
        sb.append(ReflectClassUtilKt.m153215b(returnType));
        String string = sb.toString();
        Intrinsics.m151743i(string, "sb.toString()");
        return string;
    }
}
