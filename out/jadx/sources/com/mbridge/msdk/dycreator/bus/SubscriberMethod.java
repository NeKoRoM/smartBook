package com.mbridge.msdk.dycreator.bus;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes9.dex */
final class SubscriberMethod {

    /* JADX INFO: renamed from: a */
    final Method f122564a;

    /* JADX INFO: renamed from: b */
    final ThreadMode f122565b;

    /* JADX INFO: renamed from: c */
    final Class<?> f122566c;

    /* JADX INFO: renamed from: d */
    String f122567d;

    SubscriberMethod(Method method, ThreadMode threadMode, Class<?> cls) {
        this.f122564a = method;
        this.f122565b = threadMode;
        this.f122566c = cls;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m111820a() {
        if (this.f122567d == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f122564a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f122564a.getName());
            sb.append('(');
            sb.append(this.f122566c.getName());
            this.f122567d = sb.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SubscriberMethod)) {
            return false;
        }
        m111820a();
        return this.f122567d.equals(((SubscriberMethod) obj).f122567d);
    }

    public final int hashCode() {
        return this.f122564a.hashCode();
    }
}
