package com.bykv.p040vk.openvk.preload.p054a.p060c;

import com.bykv.p040vk.openvk.preload.p054a.p056b.C5514a;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5530b;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.c.a */
/* JADX INFO: loaded from: classes9.dex */
public class C5545a<T> {

    /* JADX INFO: renamed from: b */
    public final Class<? super T> f62546b;

    /* JADX INFO: renamed from: c */
    public final Type f62547c;

    /* JADX INFO: renamed from: d */
    final int f62548d;

    protected C5545a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof Class) {
            throw new RuntimeException("Missing type parameter.");
        }
        Type typeM55853a = C5530b.m55853a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
        this.f62547c = typeM55853a;
        this.f62546b = (Class<? super T>) C5530b.m55859b(typeM55853a);
        this.f62548d = typeM55853a.hashCode();
    }

    private C5545a(Type type) {
        Type typeM55853a = C5530b.m55853a((Type) C5514a.m55786a(type));
        this.f62547c = typeM55853a;
        this.f62546b = (Class<? super T>) C5530b.m55859b(typeM55853a);
        this.f62548d = typeM55853a.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public static <T> C5545a<T> m55908a(Class<T> cls) {
        return new C5545a<>(cls);
    }

    /* JADX INFO: renamed from: a */
    public static C5545a<?> m55909a(Type type) {
        return new C5545a<>(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C5545a) && C5530b.m55858a(this.f62547c, ((C5545a) obj).f62547c);
    }

    public final int hashCode() {
        return this.f62548d;
    }

    public final String toString() {
        return C5530b.m55862c(this.f62547c);
    }
}
