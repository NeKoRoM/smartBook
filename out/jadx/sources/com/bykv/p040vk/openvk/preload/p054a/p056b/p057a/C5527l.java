package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.C5559m;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5556j;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5563q;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5542k;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import java.io.IOException;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C5527l<T> extends AbstractC5566t<T> {

    /* JADX INFO: renamed from: a */
    final C5552f f62378a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5563q<T> f62379b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC5556j<T> f62380c;

    /* JADX INFO: renamed from: d */
    private final C5545a<T> f62381d;

    /* JADX INFO: renamed from: g */
    private AbstractC5566t<T> f62384g;

    /* JADX INFO: renamed from: f */
    private final C5527l<T>.a f62383f = new a(this, 0);

    /* JADX INFO: renamed from: e */
    private final InterfaceC5567u f62382e = null;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.l$a */
    final class a {
        private a() {
        }

        /* synthetic */ a(C5527l c5527l, byte b3) {
            this();
        }
    }

    public C5527l(InterfaceC5563q<T> interfaceC5563q, InterfaceC5556j<T> interfaceC5556j, C5552f c5552f, C5545a<T> c5545a) {
        this.f62379b = interfaceC5563q;
        this.f62380c = interfaceC5556j;
        this.f62378a = c5552f;
        this.f62381d = c5545a;
    }

    /* JADX INFO: renamed from: b */
    private AbstractC5566t<T> m55836b() {
        AbstractC5566t<T> abstractC5566t = this.f62384g;
        if (abstractC5566t != null) {
            return abstractC5566t;
        }
        AbstractC5566t<T> abstractC5566tM55951a = this.f62378a.m55951a(this.f62382e, this.f62381d);
        this.f62384g = abstractC5566tM55951a;
        return abstractC5566tM55951a;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final T mo55774a(C5547a c5547a) throws IOException {
        if (this.f62380c == null) {
            return m55836b().mo55774a(c5547a);
        }
        if (C5542k.m55902a(c5547a) instanceof C5559m) {
            return null;
        }
        return this.f62380c.m55964a();
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
    /* JADX INFO: renamed from: a */
    public final void mo55775a(C5549c c5549c, T t2) throws IOException {
        InterfaceC5563q<T> interfaceC5563q = this.f62379b;
        if (interfaceC5563q == null) {
            m55836b().mo55775a(c5549c, t2);
        } else if (t2 == null) {
            c5549c.mo55827e();
        } else {
            C5542k.m55904a(interfaceC5563q.m55968a(), c5549c);
        }
    }
}
