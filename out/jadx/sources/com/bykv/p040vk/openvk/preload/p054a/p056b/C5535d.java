package com.bykv.p040vk.openvk.preload.p054a.p056b;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5513b;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5511d;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5512e;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.d */
/* JADX INFO: loaded from: classes8.dex */
public final class C5535d implements InterfaceC5567u, Cloneable {

    /* JADX INFO: renamed from: a */
    public static final C5535d f62496a = new C5535d();

    /* JADX INFO: renamed from: e */
    public boolean f62500e;

    /* JADX INFO: renamed from: b */
    public double f62497b = -1.0d;

    /* JADX INFO: renamed from: c */
    public int f62498c = 136;

    /* JADX INFO: renamed from: d */
    public boolean f62499d = true;

    /* JADX INFO: renamed from: f */
    public List<InterfaceC5513b> f62501f = Collections.emptyList();

    /* JADX INFO: renamed from: g */
    public List<InterfaceC5513b> f62502g = Collections.emptyList();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C5535d clone() {
        try {
            return (C5535d) super.clone();
        } catch (CloneNotSupportedException e3) {
            throw new AssertionError(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m55875a(InterfaceC5511d interfaceC5511d) {
        return interfaceC5511d == null || interfaceC5511d.m55782a() <= this.f62497b;
    }

    /* JADX INFO: renamed from: a */
    private boolean m55876a(InterfaceC5512e interfaceC5512e) {
        return interfaceC5512e == null || interfaceC5512e.m55783a() > this.f62497b;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m55877b(Class<?> cls) {
        if (Enum.class.isAssignableFrom(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m55878c(Class<?> cls) {
        return cls.isMemberClass() && !m55879d(cls);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m55879d(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u
    /* JADX INFO: renamed from: a */
    public final <T> AbstractC5566t<T> mo55788a(final C5552f c5552f, final C5545a<T> c5545a) {
        boolean zM55881a = m55881a(c5545a.f62546b);
        final boolean z2 = zM55881a || m55882a(true);
        final boolean z3 = zM55881a || m55882a(false);
        if (z2 || z3) {
            return new AbstractC5566t<T>() { // from class: com.bykv.vk.openvk.preload.a.b.d.1

                /* JADX INFO: renamed from: f */
                private AbstractC5566t<T> f62508f;

                /* JADX INFO: renamed from: b */
                private AbstractC5566t<T> m55883b() {
                    AbstractC5566t<T> abstractC5566t = this.f62508f;
                    if (abstractC5566t != null) {
                        return abstractC5566t;
                    }
                    AbstractC5566t<T> abstractC5566tM55951a = c5552f.m55951a(C5535d.this, c5545a);
                    this.f62508f = abstractC5566tM55951a;
                    return abstractC5566tM55951a;
                }

                @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
                /* JADX INFO: renamed from: a */
                public final T mo55774a(C5547a c5547a) throws IOException {
                    if (!z3) {
                        return m55883b().mo55774a(c5547a);
                    }
                    c5547a.mo55813o();
                    return null;
                }

                @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
                /* JADX INFO: renamed from: a */
                public final void mo55775a(C5549c c5549c, T t2) throws IOException {
                    if (z2) {
                        c5549c.mo55827e();
                    } else {
                        m55883b().mo55775a(c5549c, t2);
                    }
                }
            };
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m55880a(InterfaceC5511d interfaceC5511d, InterfaceC5512e interfaceC5512e) {
        return m55875a(interfaceC5511d) && m55876a(interfaceC5512e);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m55881a(Class<?> cls) {
        if (this.f62497b == -1.0d || m55880a((InterfaceC5511d) cls.getAnnotation(InterfaceC5511d.class), (InterfaceC5512e) cls.getAnnotation(InterfaceC5512e.class))) {
            return (!this.f62499d && m55878c(cls)) || m55877b(cls);
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m55882a(boolean z2) {
        Iterator<InterfaceC5513b> it = (z2 ? this.f62501f : this.f62502g).iterator();
        while (it.hasNext()) {
            if (it.next().m55785b()) {
                return true;
            }
        }
        return false;
    }
}
