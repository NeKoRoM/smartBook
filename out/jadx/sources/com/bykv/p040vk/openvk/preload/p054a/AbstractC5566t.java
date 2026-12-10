package com.bykv.p040vk.openvk.preload.p054a;

import com.bykv.p040vk.openvk.preload.p054a.p056b.p057a.C5521f;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5547a;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import com.bykv.p040vk.openvk.preload.p054a.p061d.EnumC5548b;
import java.io.IOException;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.t */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5566t<T> {
    /* JADX INFO: renamed from: a */
    public final AbstractC5557k m55969a(T t2) {
        try {
            C5521f c5521f = new C5521f();
            mo55775a(c5521f, t2);
            if (c5521f.f62345a.isEmpty()) {
                return c5521f.f62346b;
            }
            throw new IllegalStateException("Expected one JSON element but was " + c5521f.f62345a);
        } catch (IOException e3) {
            throw new C5558l(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC5566t<T> m55970a() {
        return new AbstractC5566t<T>() { // from class: com.bykv.vk.openvk.preload.a.t.1
            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final T mo55774a(C5547a c5547a) throws IOException {
                if (c5547a.mo55804f() != EnumC5548b.NULL) {
                    return (T) AbstractC5566t.this.mo55774a(c5547a);
                }
                c5547a.mo55809k();
                return null;
            }

            @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t
            /* JADX INFO: renamed from: a */
            public final void mo55775a(C5549c c5549c, T t2) throws IOException {
                if (t2 == null) {
                    c5549c.mo55827e();
                } else {
                    AbstractC5566t.this.mo55775a(c5549c, t2);
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo55774a(C5547a c5547a) throws IOException;

    /* JADX INFO: renamed from: a */
    public abstract void mo55775a(C5549c c5549c, T t2) throws IOException;
}
