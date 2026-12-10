package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5530b;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5534c;
import com.bykv.p040vk.openvk.preload.p054a.p056b.InterfaceC5540i;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.b */
/* JADX INFO: loaded from: classes9.dex */
public final class C5517b implements InterfaceC5567u {

    /* JADX INFO: renamed from: a */
    private final C5534c f62331a;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.b$a */
    /* JADX INFO: loaded from: classes4.dex */
    static final class a<E> extends AbstractC5566t<Collection<E>> {

        /* JADX INFO: renamed from: a */
        private final AbstractC5566t<E> f62332a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC5540i<? extends Collection<E>> f62333b;

        public a(C5552f c5552f, Type type, AbstractC5566t<E> abstractC5566t, InterfaceC5540i<? extends Collection<E>> interfaceC5540i) {
            this.f62332a = new C5528m(c5552f, abstractC5566t, type);
            this.f62333b = interfaceC5540i;
        }

        @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object mo55774a(C5547a c5547a) throws IOException {
            if (c5547a.mo55804f() == EnumC5548b.NULL) {
                c5547a.mo55809k();
                return null;
            }
            Collection<E> collectionMo55873a = this.f62333b.mo55873a();
            c5547a.mo55797a();
            while (c5547a.mo55803e()) {
                collectionMo55873a.add(this.f62332a.mo55774a(c5547a));
            }
            c5547a.mo55800b();
            return collectionMo55873a;
        }

        @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void mo55775a(C5549c c5549c, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                c5549c.mo55827e();
                return;
            }
            c5549c.mo55817a();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f62332a.mo55775a(c5549c, it.next());
            }
            c5549c.mo55823b();
        }
    }

    public C5517b(C5534c c5534c) {
        this.f62331a = c5534c;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u
    /* JADX INFO: renamed from: a */
    public final <T> AbstractC5566t<T> mo55788a(C5552f c5552f, C5545a<T> c5545a) {
        Type type = c5545a.f62547c;
        Class<? super T> cls = c5545a.f62546b;
        if (!Collection.class.isAssignableFrom(cls)) {
            return null;
        }
        Type typeM55854a = C5530b.m55854a(type, (Class<?>) cls);
        return new a(c5552f, typeM55854a, c5552f.m55950a((C5545a) C5545a.m55909a(typeM55854a)), this.f62331a.m55872a(c5545a));
    }
}
