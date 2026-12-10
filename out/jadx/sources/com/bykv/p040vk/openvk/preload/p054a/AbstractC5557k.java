package com.bykv.p040vk.openvk.preload.p054a;

import com.bykv.p040vk.openvk.preload.p054a.p056b.C5542k;
import com.bykv.p040vk.openvk.preload.p054a.p061d.C5549c;
import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.k */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC5557k {
    /* JADX INFO: renamed from: a */
    public Number mo55957a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: b */
    public String mo55959b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: c */
    public double mo55960c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: d */
    public long mo55961d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: e */
    public int mo55962e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: f */
    public boolean mo55963f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: g */
    public final C5562p m55965g() {
        if (this instanceof C5562p) {
            return (C5562p) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: ".concat(String.valueOf(this)));
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C5549c c5549c = new C5549c(stringWriter);
            c5549c.f62584c = true;
            C5542k.m55904a(this, c5549c);
            return stringWriter.toString();
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }
}
