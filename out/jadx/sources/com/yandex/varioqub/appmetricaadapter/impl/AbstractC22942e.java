package com.yandex.varioqub.appmetricaadapter.impl;

/* JADX INFO: renamed from: com.yandex.varioqub.appmetricaadapter.impl.e */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC22942e {
    /* JADX INFO: renamed from: a */
    public static InterfaceC22941d m143673a() {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("io.appmetrica.analytics.AppMetrica", false, AbstractC22947j.class.getClassLoader());
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            return new C22940c();
        }
        try {
            cls2 = Class.forName("com.yandex.metrica.YandexMetrica", false, AbstractC22947j.class.getClassLoader());
        } catch (Throwable unused2) {
        }
        return cls2 != null ? new C22946i() : new C22943f();
    }
}
