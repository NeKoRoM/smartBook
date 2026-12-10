package com.bykv.p040vk.openvk.preload.p062b;

import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.j */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC5580j<IN, OUT> extends AbstractC5582l<IN, OUT> {

    /* JADX INFO: renamed from: h */
    private String f62669h;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final Object mo55971a(InterfaceC5570b<OUT> interfaceC5570b, IN in) throws Throwable {
        new C5583m(interfaceC5570b);
        String strMo55992a = mo55992a(in);
        this.f62669h = strMo55992a;
        AbstractC5582l.a aVar = this.f62671g.get(strMo55992a);
        while (aVar != null) {
            List<C5578h> list = aVar.f62672a;
            try {
                Object objMo55975a = C5573c.m55984a(list, interfaceC5570b.f62665a, this).mo55975a(in);
                return !AbstractC5582l.m55997a(list) ? objMo55975a : interfaceC5570b.mo55975a(objMo55975a);
            } catch (C5579i.a e3) {
                Throwable cause = e3.getCause();
                new C5583m(interfaceC5570b);
                String strMo55993a = mo55993a(in, cause, this.f62669h);
                this.f62669h = strMo55993a;
                aVar = this.f62671g.get(strMo55993a);
            } catch (Throwable th) {
                new C5583m(interfaceC5570b);
                String strMo55993a2 = mo55993a(in, th, this.f62669h);
                this.f62669h = strMo55993a2;
                aVar = this.f62671g.get(strMo55993a2);
            }
        }
        throw new IllegalArgumentException("can not found branch，branch name is：" + this.f62669h);
    }

    /* JADX INFO: renamed from: a */
    protected abstract String mo55992a(IN in);

    /* JADX INFO: renamed from: a */
    protected abstract String mo55993a(IN in, Throwable th, String str);
}
