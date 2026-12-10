package com.bykv.p040vk.openvk.preload.p062b;

import com.bykv.p040vk.openvk.preload.p062b.p064b.AbstractC5571a;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.i */
/* JADX INFO: loaded from: classes8.dex */
final class C5579i implements InterfaceC5570b {

    /* JADX INFO: renamed from: a */
    protected InterfaceC5575e f62665a;

    /* JADX INFO: renamed from: b */
    private int f62666b;

    /* JADX INFO: renamed from: c */
    private List<C5578h> f62667c;

    /* JADX INFO: renamed from: d */
    private AbstractC5574d f62668d;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.i$a */
    /* JADX INFO: loaded from: classes11.dex */
    static final class a extends Exception {
        a(Throwable th) {
            super(th);
        }
    }

    C5579i(List<C5578h> list, int i3, InterfaceC5575e interfaceC5575e, AbstractC5574d abstractC5574d) {
        this.f62667c = list;
        this.f62666b = i3;
        this.f62665a = interfaceC5575e;
        this.f62668d = abstractC5574d;
    }

    /* JADX INFO: renamed from: c */
    private AbstractC5574d m55991c(Class cls) {
        AbstractC5574d abstractC5574d = this.f62668d;
        while (abstractC5574d != null && abstractC5574d.getClass() != cls) {
            abstractC5574d = abstractC5574d.f62647a;
        }
        return abstractC5574d;
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b
    /* JADX INFO: renamed from: a */
    public final Object mo55974a(Class cls) {
        AbstractC5574d abstractC5574dM55991c = m55991c(cls);
        if (abstractC5574dM55991c != null) {
            return abstractC5574dM55991c.f62648b;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b
    /* JADX INFO: renamed from: a */
    public final Object mo55975a(Object obj) throws Exception {
        AbstractC5574d abstractC5574d = this.f62668d;
        if (abstractC5574d != null) {
            abstractC5574d.f62649c = obj;
            AbstractC5571a abstractC5571a = abstractC5574d.f62650d;
            if (abstractC5571a != null) {
                abstractC5571a.mo55979b(abstractC5574d.f62651e, abstractC5574d);
            }
        }
        if (this.f62666b >= this.f62667c.size()) {
            return obj;
        }
        C5578h c5578h = this.f62667c.get(this.f62666b);
        Class<? extends AbstractC5574d> cls = c5578h.f62659a;
        AbstractC5574d abstractC5574d2 = (AbstractC5574d) this.f62665a.mo55988a(cls);
        if (abstractC5574d2 == null) {
            throw new IllegalArgumentException("interceptor == null , index = " + obj + " , class: " + cls);
        }
        AbstractC5571a abstractC5571a2 = c5578h.f62660b;
        C5579i c5579i = new C5579i(this.f62667c, this.f62666b + 1, this.f62665a, abstractC5574d2);
        abstractC5574d2.m55985a(c5579i, this.f62668d, obj, abstractC5571a2, c5578h.f62661c);
        AbstractC5571a abstractC5571a3 = abstractC5574d2.f62650d;
        if (abstractC5571a3 != null) {
            abstractC5571a3.mo55977a(abstractC5574d2.f62651e, abstractC5574d2);
        }
        try {
            Object objMo55971a = abstractC5574d2.mo55971a(c5579i, obj);
            AbstractC5571a abstractC5571a4 = abstractC5574d2.f62650d;
            if (abstractC5571a4 != null) {
                abstractC5571a4.mo55981c(abstractC5574d2.f62651e, abstractC5574d2);
            }
            return objMo55971a;
        } catch (a e3) {
            Throwable cause = e3.getCause();
            if (abstractC5574d2.f62650d != null) {
                abstractC5574d2.f62650d.mo55980b(abstractC5574d2.f62651e, abstractC5574d2, cause);
            }
            throw e3;
        } catch (Throwable th) {
            if (abstractC5574d2.f62650d != null) {
                abstractC5574d2.f62650d.mo55978a(abstractC5574d2.f62651e, abstractC5574d2, th);
            }
            throw new a(th);
        }
    }

    @Override // com.bykv.p040vk.openvk.preload.p062b.InterfaceC5570b
    /* JADX INFO: renamed from: b */
    public final Object mo55976b(Class cls) {
        AbstractC5574d abstractC5574dM55991c = m55991c(cls);
        if (abstractC5574dM55991c != null) {
            return abstractC5574dM55991c.f62649c;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
    }
}
