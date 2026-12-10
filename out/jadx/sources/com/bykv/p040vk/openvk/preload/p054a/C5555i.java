package com.bykv.p040vk.openvk.preload.p054a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C5555i extends AbstractC5557k implements Iterable<AbstractC5557k> {

    /* JADX INFO: renamed from: a */
    private final List<AbstractC5557k> f62636a = new ArrayList();

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: a */
    public final Number mo55957a() {
        if (this.f62636a.size() == 1) {
            return this.f62636a.get(0).mo55957a();
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: a */
    public final void m55958a(AbstractC5557k abstractC5557k) {
        if (abstractC5557k == null) {
            abstractC5557k = C5559m.f62637a;
        }
        this.f62636a.add(abstractC5557k);
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: b */
    public final String mo55959b() {
        if (this.f62636a.size() == 1) {
            return this.f62636a.get(0).mo55959b();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: c */
    public final double mo55960c() {
        if (this.f62636a.size() == 1) {
            return this.f62636a.get(0).mo55960c();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: d */
    public final long mo55961d() {
        if (this.f62636a.size() == 1) {
            return this.f62636a.get(0).mo55961d();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: e */
    public final int mo55962e() {
        if (this.f62636a.size() == 1) {
            return this.f62636a.get(0).mo55962e();
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C5555i) && ((C5555i) obj).f62636a.equals(this.f62636a);
        }
        return true;
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.AbstractC5557k
    /* JADX INFO: renamed from: f */
    public final boolean mo55963f() {
        if (this.f62636a.size() == 1) {
            return this.f62636a.get(0).mo55963f();
        }
        throw new IllegalStateException();
    }

    public final int hashCode() {
        return this.f62636a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<AbstractC5557k> iterator() {
        return this.f62636a.iterator();
    }
}
