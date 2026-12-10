package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
final class Java8ParameterNamesLoader {

    /* JADX INFO: renamed from: a */
    public static final Java8ParameterNamesLoader f177198a = new Java8ParameterNamesLoader();

    /* JADX INFO: renamed from: b */
    private static Cache f177199b;

    public static final class Cache {

        /* JADX INFO: renamed from: a */
        private final Method f177200a;

        /* JADX INFO: renamed from: b */
        private final Method f177201b;

        public Cache(Method method, Method method2) {
            this.f177200a = method;
            this.f177201b = method2;
        }

        /* JADX INFO: renamed from: a */
        public final Method m153212a() {
            return this.f177201b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m153213b() {
            return this.f177200a;
        }
    }

    private Java8ParameterNamesLoader() {
    }

    /* JADX INFO: renamed from: a */
    public final Cache m153210a(Member member) {
        Intrinsics.m151744j(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new Cache(cls.getMethod("getParameters", null), ReflectClassUtilKt.m153219f(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
        } catch (NoSuchMethodException unused) {
            return new Cache(null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final List m153211b(Member member) throws IllegalAccessException, InvocationTargetException {
        Method methodM153212a;
        Intrinsics.m151744j(member, "member");
        Cache cacheM153210a = f177199b;
        if (cacheM153210a == null) {
            synchronized (this) {
                cacheM153210a = f177199b;
                if (cacheM153210a == null) {
                    cacheM153210a = f177198a.m153210a(member);
                    f177199b = cacheM153210a;
                }
            }
        }
        Method methodM153213b = cacheM153210a.m153213b();
        if (methodM153213b == null || (methodM153212a = cacheM153210a.m153212a()) == null) {
            return null;
        }
        Object objInvoke = methodM153213b.invoke(member, null);
        Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = methodM153212a.invoke(obj, null);
            Intrinsics.m151742h(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
