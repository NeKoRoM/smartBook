package com.yandex.mobile.ads.impl;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nn */
/* JADX INFO: loaded from: classes4.dex */
public final class C22137nn {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final Method f155959a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Method f155960b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Method f155961c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nn$a */
    public static final class a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C22137nn m139198a() throws NoSuchMethodException {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod("get", null);
                method2 = cls.getMethod("open", String.class);
                method = cls.getMethod("warnIfOpen", null);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new C22137nn(method3, method2, method);
        }
    }

    public C22137nn(@Nullable Method method, @Nullable Method method2, @Nullable Method method3) {
        this.f155959a = method;
        this.f155960b = method2;
        this.f155961c = method3;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m139196a() {
        Intrinsics.m151744j("response.body().close()", "closer");
        Method method = this.f155959a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = this.f155960b;
                Intrinsics.m151741g(method2);
                method2.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m139197a(@Nullable Object obj) {
        if (obj != null) {
            try {
                Method method = this.f155961c;
                Intrinsics.m151741g(method);
                method.invoke(obj, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
