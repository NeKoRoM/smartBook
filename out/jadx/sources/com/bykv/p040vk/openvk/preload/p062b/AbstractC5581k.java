package com.bykv.p040vk.openvk.preload.p062b;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.k */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC5581k<IN, OUT> extends AbstractC5574d<IN, OUT> {

    /* JADX INFO: renamed from: g */
    protected IN f62670g;

    /* JADX INFO: renamed from: a */
    private Object m55994a(InterfaceC5570b<OUT> interfaceC5570b, Throwable th) throws Throwable {
        while (mo55996a(th)) {
            try {
                return interfaceC5570b.mo55975a(mo55995a());
            } catch (C5579i.a e3) {
                th = e3.getCause();
            }
        }
        throw th;
    }

    /* JADX INFO: renamed from: a */
    protected OUT mo55995a() {
        return this.f62670g;
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final Object mo55971a(InterfaceC5570b<OUT> interfaceC5570b, IN in) throws Throwable {
        this.f62670g = in;
        try {
            return interfaceC5570b.mo55975a(mo55995a());
        } catch (C5579i.a e3) {
            return m55994a((InterfaceC5570b) interfaceC5570b, e3.getCause());
        } catch (Throwable th) {
            return m55994a((InterfaceC5570b) interfaceC5570b, th);
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo55996a(Throwable th);
}
