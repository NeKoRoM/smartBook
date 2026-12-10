package com.bykv.p040vk.openvk.preload.p062b;

import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.a */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC5568a<IN, OUT> extends AbstractC5582l<IN, OUT> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d
    /* JADX INFO: renamed from: a */
    public final Object mo55971a(InterfaceC5570b<OUT> interfaceC5570b, IN in) throws Exception {
        new C5583m(interfaceC5570b);
        String strMo55972a = mo55972a(in);
        AbstractC5582l.a aVar = this.f62671g.get(strMo55972a);
        if (aVar == null) {
            throw new IllegalArgumentException("can not found branch, branch name is：".concat(String.valueOf(strMo55972a)));
        }
        List<C5578h> list = aVar.f62672a;
        Object objMo55975a = C5573c.m55984a(list, ((C5579i) interfaceC5570b).f62665a, this).mo55975a(in);
        return !AbstractC5582l.m55997a(list) ? objMo55975a : interfaceC5570b.mo55975a(objMo55975a);
    }

    /* JADX INFO: renamed from: a */
    protected abstract String mo55972a(IN in);
}
