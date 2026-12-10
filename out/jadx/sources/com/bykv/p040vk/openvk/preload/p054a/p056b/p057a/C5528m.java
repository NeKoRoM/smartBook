package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.m */
/* JADX INFO: loaded from: classes9.dex */
final class C5528m<T> extends AbstractC5566t<T> {

    /* JADX INFO: renamed from: a */
    private final C5552f f62386a;

    /* JADX INFO: renamed from: b */
    private final AbstractC5566t<T> f62387b;

    /* JADX INFO: renamed from: c */
    private final Type f62388c;

    C5528m(C5552f c5552f, AbstractC5566t<T> abstractC5566t, Type type) {
        this.f62386a = c5552f;
        this.f62387b = abstractC5566t;
        this.f62388c = type;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final T mo55774a(C5547a c5547a) throws IOException {
        return this.f62387b.mo55774a(c5547a);
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final void mo55775a(C5549c c5549c, T t2) throws IOException {
        AbstractC5566t<T> abstractC5566tM55950a = this.f62387b;
        Type type = this.f62388c;
        if (t2 != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t2.getClass();
        }
        if (type != this.f62388c) {
            abstractC5566tM55950a = this.f62386a.m55950a((C5545a) C5545a.m55909a(type));
            if (abstractC5566tM55950a instanceof C5524i.a) {
                AbstractC5566t<T> abstractC5566t = this.f62387b;
                if (!(abstractC5566t instanceof C5524i.a)) {
                    abstractC5566tM55950a = abstractC5566t;
                }
            }
        }
        abstractC5566tM55950a.mo55775a(c5549c, t2);
    }
}
