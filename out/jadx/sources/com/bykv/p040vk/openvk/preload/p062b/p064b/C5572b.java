package com.bykv.p040vk.openvk.preload.p062b.p064b;

import com.bykv.p040vk.openvk.preload.p062b.AbstractC5574d;
import com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.b.b */
/* JADX INFO: loaded from: classes10.dex */
public final class C5572b extends AbstractC5571a {

    /* JADX INFO: renamed from: a */
    private List<AbstractC5571a> f62645a;

    public C5572b(AbstractC5571a... abstractC5571aArr) {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f62645a = copyOnWriteArrayList;
        copyOnWriteArrayList.addAll(Arrays.asList(abstractC5571aArr));
    }

    /* JADX INFO: renamed from: a */
    public final void m55983a(AbstractC5571a abstractC5571a) {
        if (abstractC5571a == null) {
            return;
        }
        this.f62645a.add(abstractC5571a);
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
    /* JADX INFO: renamed from: a */
    public final <T> void mo55977a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
        for (AbstractC5571a abstractC5571a : this.f62645a) {
            if (abstractC5571a != null) {
                abstractC5571a.mo55977a(interfaceC5570b, abstractC5574d);
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
    /* JADX INFO: renamed from: a */
    public final <T> void mo55978a(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
        for (AbstractC5571a abstractC5571a : this.f62645a) {
            if (abstractC5571a != null) {
                abstractC5571a.mo55978a(interfaceC5570b, abstractC5574d, th);
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
    /* JADX INFO: renamed from: b */
    public final <T> void mo55979b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
        for (AbstractC5571a abstractC5571a : this.f62645a) {
            if (abstractC5571a != null) {
                abstractC5571a.mo55979b(interfaceC5570b, abstractC5574d);
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
    /* JADX INFO: renamed from: b */
    public final <T> void mo55980b(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
        for (AbstractC5571a abstractC5571a : this.f62645a) {
            if (abstractC5571a != null) {
                abstractC5571a.mo55980b(interfaceC5570b, abstractC5574d, th);
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
    /* JADX INFO: renamed from: c */
    public final <T> void mo55981c(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d) {
        for (AbstractC5571a abstractC5571a : this.f62645a) {
            if (abstractC5571a != null) {
                abstractC5571a.mo55981c(interfaceC5570b, abstractC5574d);
            }
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a
    /* JADX INFO: renamed from: c */
    public final <T> void mo55982c(InterfaceC5570b<T> interfaceC5570b, AbstractC5574d abstractC5574d, Throwable th) {
        for (AbstractC5571a abstractC5571a : this.f62645a) {
            if (abstractC5571a != null) {
                abstractC5571a.mo55982c(interfaceC5570b, abstractC5574d, th);
            }
        }
    }
}
