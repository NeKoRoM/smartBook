package com.google.common.reflect;

import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes12.dex */
@ElementTypesAreNonnullByDefault
public final class Reflection {
    /* JADX INFO: renamed from: a */
    public static Object m81800a(Class cls, InvocationHandler invocationHandler) {
        Preconditions.m79303q(invocationHandler);
        Preconditions.m79296j(cls.isInterface(), "%s is not an interface", cls);
        return cls.cast(Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, invocationHandler));
    }
}
