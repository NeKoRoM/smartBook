package com.bykv.p040vk.openvk.preload.p062b;

import com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.d */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC5574d<IN, OUT> {

    /* JADX INFO: renamed from: g */
    private static AtomicLong f62646g = new AtomicLong();

    /* JADX INFO: renamed from: a */
    AbstractC5574d f62647a;

    /* JADX INFO: renamed from: b */
    IN f62648b;

    /* JADX INFO: renamed from: c */
    public OUT f62649c;

    /* JADX INFO: renamed from: d */
    AbstractC5571a f62650d;

    /* JADX INFO: renamed from: e */
    InterfaceC5570b f62651e;

    /* JADX INFO: renamed from: f */
    public long f62652f;

    /* JADX INFO: renamed from: a */
    public abstract Object mo55971a(InterfaceC5570b<OUT> interfaceC5570b, IN in) throws Throwable;

    /* JADX INFO: renamed from: a */
    final void m55985a(InterfaceC5570b interfaceC5570b, AbstractC5574d abstractC5574d, IN in, AbstractC5571a abstractC5571a, Object[] objArr) {
        this.f62651e = new C5583m(interfaceC5570b);
        this.f62647a = abstractC5574d;
        this.f62648b = in;
        this.f62650d = abstractC5571a;
        if (abstractC5574d != null) {
            this.f62652f = abstractC5574d.f62652f;
        } else {
            long andIncrement = f62646g.getAndIncrement();
            this.f62652f = andIncrement;
            if (andIncrement < 0) {
                throw new RuntimeException("Pipeline ID use up!");
            }
        }
        mo55986a(objArr);
    }

    /* JADX INFO: renamed from: a */
    protected void mo55986a(Object... objArr) {
    }

    /* JADX INFO: renamed from: b */
    protected final void m55987b(Throwable th) {
        AbstractC5571a abstractC5571a = this.f62650d;
        if (abstractC5571a == null) {
            return;
        }
        abstractC5571a.mo55982c(this.f62651e, this, th);
    }
}
