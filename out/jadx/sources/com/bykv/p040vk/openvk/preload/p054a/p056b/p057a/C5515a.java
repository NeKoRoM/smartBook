package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5530b;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.a */
/* JADX INFO: loaded from: classes13.dex */
public final class C5515a<E> extends AbstractC5566t<Object> {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC5567u f62327a = new InterfaceC5567u() { // from class: com.bykv.vk.openvk.preload.a.b.a.a.1
        @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u
        /* JADX INFO: renamed from: a */
        public final <T> AbstractC5566t<T> mo55788a(C5552f c5552f, C5545a<T> c5545a) {
            Type type = c5545a.f62547c;
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type typeM55863d = C5530b.m55863d(type);
            return new C5515a(c5552f, c5552f.m55950a((C5545a) C5545a.m55909a(typeM55863d)), C5530b.m55859b(typeM55863d));
        }
    };

    /* JADX INFO: renamed from: b */
    private final Class<E> f62328b;

    /* JADX INFO: renamed from: c */
    private final AbstractC5566t<E> f62329c;

    public C5515a(C5552f c5552f, AbstractC5566t<E> abstractC5566t, Class<E> cls) {
        this.f62329c = new C5528m(c5552f, abstractC5566t, cls);
        this.f62328b = cls;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final Object mo55774a(C5547a c5547a) throws IOException {
        if (c5547a.mo55804f() == EnumC5548b.NULL) {
            c5547a.mo55809k();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c5547a.mo55797a();
        while (c5547a.mo55803e()) {
            arrayList.add(this.f62329c.mo55774a(c5547a));
        }
        c5547a.mo55800b();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.f62328b, size);
        for (int i3 = 0; i3 < size; i3++) {
            Array.set(objNewInstance, i3, arrayList.get(i3));
        }
        return objNewInstance;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final void mo55775a(C5549c c5549c, Object obj) throws IOException {
        if (obj == null) {
            c5549c.mo55827e();
            return;
        }
        c5549c.mo55817a();
        int length = Array.getLength(obj);
        for (int i3 = 0; i3 < length; i3++) {
            this.f62329c.mo55775a(c5549c, (E) Array.get(obj, i3));
        }
        c5549c.mo55823b();
    }
}
